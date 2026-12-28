package com.zhanganzhi.mcdrcommand.fabric;

import java.util.ArrayList;
import java.util.Map;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import com.zhanganzhi.mcdrcommand.fabric.mixin.CommandNodeAccessor;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.network.chat.Component;
import net.minecraft.server.MinecraftServer;
import com.mojang.brigadier.tree.CommandNode;
import com.mojang.brigadier.tree.LiteralCommandNode;
import com.mojang.brigadier.Command;
import com.mojang.brigadier.CommandDispatcher;
import com.mojang.brigadier.context.CommandContext;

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

        // unregister commands
        CommandNodeAccessor root = (CommandNodeAccessor) dispatcher.getRoot();

        Map<String, CommandNode<?>> children = root.getChildren();
        Map<String, LiteralCommandNode<?>> literals = root.getLiterals();

        for (String literal : this.registeredCommands) {
            children.remove(literal);
            literals.remove(literal);
        }
        this.registeredCommands.clear();

        // register commands
        String data = Compat.getString(context, "data");
        JsonElement array = JsonParser.parseString(data).getAsJsonObject().get("data");

        int count = 0;
        if (array != null && array.isJsonArray()) {
            for (JsonElement element : array.getAsJsonArray()) {
                Node node = new Node(element.getAsJsonObject());
                this.registeredCommands.add(node.getName());
                dispatcher.register(node.buildRoot());
                count++;
            }
        }

        if (count > 0) {
            final int registeredCount = count;
            context.getSource().sendSuccess(
                    () -> Component.literal("Registered %s commands".formatted(registeredCount)),
                    false
            );
        }

        // send command tree
        PlayerList playerList = server.getPlayerList();
        playerList.getPlayers().forEach(playerList::sendPlayerPermissionLevel);
        return Command.SINGLE_SUCCESS;
    }
}
