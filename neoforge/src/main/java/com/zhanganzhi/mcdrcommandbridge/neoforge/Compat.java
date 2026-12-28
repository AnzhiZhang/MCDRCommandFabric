package com.zhanganzhi.mcdrcommandbridge.neoforge;

import java.util.function.Predicate;

import com.google.gson.JsonElement;
import com.google.gson.JsonParser;
import com.mojang.brigadier.arguments.ArgumentType;
import com.mojang.brigadier.context.CommandContext;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.network.chat.Component;

public class Compat {
    public static Predicate<CommandSourceStack> consoleOnly() {
        return source -> source.getEntity() == null;
    }

    public static ArgumentType<String> greedyString() {
        return com.mojang.brigadier.arguments.StringArgumentType.greedyString();
    }

    public static ArgumentType<String> string() {
        return com.mojang.brigadier.arguments.StringArgumentType.string();
    }

    public static ArgumentType<String> word() {
        return com.mojang.brigadier.arguments.StringArgumentType.word();
    }

    public static ArgumentType<Integer> integer() {
        return com.mojang.brigadier.arguments.IntegerArgumentType.integer();
    }

    public static ArgumentType<Double> doubleArg() {
        return com.mojang.brigadier.arguments.DoubleArgumentType.doubleArg();
    }

    public static String getString(CommandContext<?> context, String name) {
        return com.mojang.brigadier.arguments.StringArgumentType.getString(context, name);
    }

    public static String getInput(CommandContext<CommandSourceStack> context) {
        return context.getInput();
    }

    public static Component literal(String text) {
        return Component.literal(text);
    }

    public static void sendSuccess(CommandSourceStack source, String message) {
        source.sendSuccess(() -> Compat.literal(message), false);
    }

    public static JsonElement parseJson(String data) {
        return JsonParser.parseString(data);
    }
}
