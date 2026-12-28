package com.zhanganzhi.mcdrcommandbridge.forge;

import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Map;

import com.google.gson.JsonElement;
import com.mojang.brigadier.Command;
import com.mojang.brigadier.CommandDispatcher;
import com.mojang.brigadier.context.CommandContext;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import com.mojang.brigadier.tree.CommandNode;
import com.mojang.brigadier.tree.LiteralCommandNode;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.players.PlayerList;

public class RegisterCommandHandler implements Command<CommandSourceStack> {
    private final ArrayList<String> registeredCommands = new ArrayList<>();
    private final CommandDispatcher<CommandSourceStack> dispatcher;

    public RegisterCommandHandler(CommandDispatcher<CommandSourceStack> dispatcher) {
        this.dispatcher = dispatcher;
    }

    @Override
    public int run(CommandContext<CommandSourceStack> context) throws CommandSyntaxException {
        MinecraftServer server = context.getSource().getServer();

        // Unregister previously registered commands by removing their literal
        // nodes from the dispatcher root. Brigadier does not expose the backing
        // maps publicly, so they are reached reflectively.
        CommandNode<?> root = dispatcher.getRoot();
        Map<String, CommandNode<?>> children = children(root);
        Map<String, LiteralCommandNode<?>> literals = literals(root);

        for (String literal : this.registeredCommands) {
            children.remove(literal);
            literals.remove(literal);
        }
        this.registeredCommands.clear();

        // Register the new command tree from the MCDR JSON payload.
        String data = Compat.getString(context, "data");
        JsonElement rootJson = Compat.parseJson(data);
        JsonElement array = (rootJson != null && rootJson.isJsonObject())
                ? rootJson.getAsJsonObject().get("data")
                : null;

        int count = 0;
        if (array != null && array.isJsonArray()) {
            for (JsonElement element : array.getAsJsonArray()) {
                if (!element.isJsonObject()) {
                    continue;
                }
                Node node = new Node(element.getAsJsonObject());
                this.registeredCommands.add(node.getName());
                dispatcher.register(node.buildRoot());
                count++;
            }
        }

        if (count > 0) {
            Compat.sendSuccess(context.getSource(), String.format("Registered %s commands", count));
        }

        // Refresh player command trees so newly registered commands are usable.
        PlayerList playerList = server.getPlayerList();
        playerList.getPlayers().forEach(playerList::sendPlayerPermissionLevel);
        return Command.SINGLE_SUCCESS;
    }

    @SuppressWarnings("unchecked")
    private static Map<String, CommandNode<?>> children(CommandNode<?> node) {
        return (Map<String, CommandNode<?>>) fieldValue(node, "children");
    }

    @SuppressWarnings("unchecked")
    private static Map<String, LiteralCommandNode<?>> literals(CommandNode<?> node) {
        return (Map<String, LiteralCommandNode<?>>) fieldValue(node, "literals");
    }

    private static Object fieldValue(Object target, String name) {
        try {
            Field field = CommandNode.class.getDeclaredField(name);
            field.setAccessible(true);
            return field.get(target);
        } catch (ReflectiveOperationException e) {
            throw new IllegalStateException("Failed to access CommandNode." + name, e);
        }
    }
}
