package com.zhanganzhi.mcdrcommandbridge.neoforge;

import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.mojang.brigadier.Command;
import com.mojang.brigadier.CommandDispatcher;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import com.mojang.brigadier.context.CommandContext;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import com.mojang.brigadier.tree.CommandNode;
import com.mojang.brigadier.tree.RootCommandNode;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.players.PlayerList;

public class RegisterCommandHandler implements Command<CommandSourceStack> {
    private final ArrayList<String> registeredCommands = new ArrayList<>();
    private final CommandDispatcher<CommandSourceStack> dispatcher;

    public RegisterCommandHandler(CommandDispatcher<CommandSourceStack> dispatcher) {
        this.dispatcher = dispatcher;
    }

    @SuppressWarnings("unchecked")
    private static Map<String, CommandNode<CommandSourceStack>> fieldMap(
            RootCommandNode<CommandSourceStack> root, String name) {
        try {
            Field field = CommandNode.class.getDeclaredField(name);
            field.setAccessible(true);
            return (Map<String, CommandNode<CommandSourceStack>>) field.get(root);
        } catch (ReflectiveOperationException e) {
            throw new RuntimeException("Failed to access CommandNode." + name, e);
        }
    }

    @Override
    public int run(CommandContext<CommandSourceStack> context) throws CommandSyntaxException {
        MinecraftServer server = context.getSource().getServer();

        // parse JSON and build all root nodes first, so a malformed payload
        // never leaves the player with a partially-updated command tree.
        String data = Compat.getString(context, "data");
        final List<LiteralArgumentBuilder<CommandSourceStack>> roots = new ArrayList<>();
        final List<String> names = new ArrayList<>();
        try {
            JsonElement parsed = Compat.parseJson(data);
            JsonObject obj = parsed.isJsonObject() ? parsed.getAsJsonObject() : null;
            JsonElement array = obj != null ? obj.get("data") : null;
            if (array != null && array.isJsonArray()) {
                JsonArray dataArray = array.getAsJsonArray();
                for (JsonElement element : dataArray) {
                    Node node = new Node(element.getAsJsonObject());
                    roots.add(node.buildRoot());
                    names.add(node.getName());
                }
            }
        } catch (Exception e) {
            Compat.sendSuccess(context.getSource(), "Failed to register commands: " + e.getMessage());
            return Command.SINGLE_SUCCESS;
        }

        // unregister previously registered commands
        RootCommandNode<CommandSourceStack> root = dispatcher.getRoot();
        Map<String, CommandNode<CommandSourceStack>> children = fieldMap(root, "children");
        Map<String, CommandNode<CommandSourceStack>> literals = fieldMap(root, "literals");
        for (String literal : this.registeredCommands) {
            children.remove(literal);
            literals.remove(literal);
        }
        this.registeredCommands.clear();

        // register the new commands
        for (int i = 0; i < roots.size(); i++) {
            dispatcher.register(roots.get(i));
            this.registeredCommands.add(names.get(i));
        }

        if (!roots.isEmpty()) {
            Compat.sendSuccess(context.getSource(), String.format("Registered %s commands", roots.size()));
        }

        // send command tree
        PlayerList playerList = server.getPlayerList();
        playerList.getPlayers().forEach(playerList::sendPlayerPermissionLevel);
        return Command.SINGLE_SUCCESS;
    }
}
