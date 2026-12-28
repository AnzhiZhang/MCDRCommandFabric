package com.zhanganzhi.mcdrcommandbridge.paper;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.mojang.brigadier.Command;
import com.mojang.brigadier.LiteralMessage;
import com.mojang.brigadier.arguments.DoubleArgumentType;
import com.mojang.brigadier.arguments.IntegerArgumentType;
import com.mojang.brigadier.arguments.StringArgumentType;
import com.mojang.brigadier.builder.ArgumentBuilder;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import com.mojang.brigadier.context.CommandContext;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import com.mojang.brigadier.exceptions.DynamicCommandExceptionType;
import io.papermc.paper.command.brigadier.CommandSourceStack;
import io.papermc.paper.command.brigadier.Commands;

import java.util.ArrayList;
import java.util.List;

public class Node {
    private static final DynamicCommandExceptionType NOT_LITERAL =
            new DynamicCommandExceptionType(arg -> new LiteralMessage("Invalid type, expected LITERAL but found '" + arg + "'"));

    private final String name;
    private final String type;
    private final List<Node> children;

    public Node(JsonObject json) {
        this.name = json.get("name").getAsString();
        this.type = json.get("type").getAsString();

        this.children = new ArrayList<>();
        if (json.has("children")) {
            JsonArray childrenJson = json.getAsJsonArray("children");
            for (JsonElement child : childrenJson) {
                this.children.add(new Node(child.getAsJsonObject()));
            }
        }
    }

    public String getName() {
        return name;
    }

    public LiteralArgumentBuilder<CommandSourceStack> buildRoot() throws CommandSyntaxException {
        if (!"LITERAL".equals(this.type)) {
            throw NOT_LITERAL.create(this.type);
        }

        LiteralArgumentBuilder<CommandSourceStack> root = Commands.literal(this.name).executes(this::commonHandler);
        for (Node child : this.children) {
            root.then(child.build());
        }
        return root;
    }

    public ArgumentBuilder<CommandSourceStack, ?> build() {
        ArgumentBuilder<CommandSourceStack, ?> builder;
        switch (this.type) {
            case "LITERAL":
                builder = Commands.literal(this.name);
                break;
            case "INTEGER":
                builder = Commands.argument(this.name, IntegerArgumentType.integer());
                break;
            case "FLOAT":
                builder = Commands.argument(this.name, DoubleArgumentType.doubleArg());
                break;
            case "QUOTABLE_TEXT":
                builder = Commands.argument(this.name, StringArgumentType.string());
                break;
            case "GREEDY_TEXT":
                builder = Commands.argument(this.name, StringArgumentType.greedyString());
                break;
            default:
                builder = Commands.argument(this.name, StringArgumentType.word());
                break;
        }
        for (Node child : this.children) {
            builder.then(child.build());
        }
        return builder.executes(this::commonHandler);
    }

    public int commonHandler(CommandContext<CommandSourceStack> context) {
        String input = context.getInput();
        if (input.startsWith("/")) {
            input = input.substring(1);
        }
        MCDRCommandPaper.LOGGER.info(
                "<{}> {}",
                context.getSource().getSender().getName(),
                input
        );
        return Command.SINGLE_SUCCESS;
    }
}
