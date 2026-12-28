package com.zhanganzhi.mcdrcommandbridge.forge;

import java.util.function.Predicate;

import com.google.gson.JsonElement;
import com.google.gson.JsonParser;
import com.mojang.brigadier.arguments.ArgumentType;
import com.mojang.brigadier.arguments.DoubleArgumentType;
import com.mojang.brigadier.arguments.IntegerArgumentType;
import com.mojang.brigadier.arguments.StringArgumentType;
import com.mojang.brigadier.context.CommandContext;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.network.chat.Component;

public class Compat {
    public static Predicate<CommandSourceStack> consoleOnly() {
        return source -> source.getEntity() == null;
    }

    public static ArgumentType<String> greedyString() {
        return StringArgumentType.greedyString();
    }

    public static ArgumentType<String> string() {
        return StringArgumentType.string();
    }

    public static ArgumentType<String> word() {
        return StringArgumentType.word();
    }

    public static ArgumentType<Integer> integer() {
        return IntegerArgumentType.integer();
    }

    public static ArgumentType<Double> doubleArg() {
        return DoubleArgumentType.doubleArg();
    }

    public static String getString(CommandContext<?> context, String name) {
        return StringArgumentType.getString(context, name);
    }

    public static String getInput(CommandContext<CommandSourceStack> context) {
        String input = context.getInput();
        return input.startsWith("/") ? input.substring(1) : input;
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
