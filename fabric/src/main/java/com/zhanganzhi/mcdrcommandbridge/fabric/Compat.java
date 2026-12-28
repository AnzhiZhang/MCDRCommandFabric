package com.zhanganzhi.mcdrcommandbridge.fabric;

import java.util.function.Predicate;

import com.google.gson.JsonElement;
import com.google.gson.JsonParser;
import com.mojang.brigadier.arguments.ArgumentType;
import com.mojang.brigadier.context.CommandContext;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.network.chat.Component;
//? if <1.19 {
/*import net.minecraft.network.chat.TextComponent;*///?}
//? if >=26.4 {
import net.fabricmc.fabric.api.permission.v1.PermissionContext;
import net.fabricmc.fabric.api.permission.v1.PermissionPredicates;
import net.minecraft.commands.arguments.DoubleArgument;
import net.minecraft.commands.arguments.IntegerArgument;
import net.minecraft.commands.arguments.StringArgument;
//?} else {
/*import com.mojang.brigadier.arguments.DoubleArgumentType;
import com.mojang.brigadier.arguments.IntegerArgumentType;
import com.mojang.brigadier.arguments.StringArgumentType;
*///?}

public class Compat {
    public static Predicate<CommandSourceStack> consoleOnly() {
        //? if >=26.4 {
        return PermissionPredicates.custom(
                ctx -> ctx.get(PermissionContext.COMMAND_SOURCE_STACK).getEntity() == null,
                false
        );
        //?} else {
        /*return source -> source.getEntity() == null;*///?}
    }

    public static ArgumentType<String> greedyString() {
        //? if >=26.4 {
        return StringArgument.greedyString();
        //?} else {
        /*return StringArgumentType.greedyString();*///?}
    }

    public static ArgumentType<String> string() {
        //? if >=26.4 {
        return StringArgument.string();
        //?} else {
        /*return StringArgumentType.string();*///?}
    }

    public static ArgumentType<String> word() {
        //? if >=26.4 {
        return StringArgument.word();
        //?} else {
        /*return StringArgumentType.word();*///?}
    }

    public static ArgumentType<Integer> integer() {
        //? if >=26.4 {
        return IntegerArgument.integer();
        //?} else {
        /*return IntegerArgumentType.integer();*///?}
    }

    public static ArgumentType<Double> doubleArg() {
        //? if >=26.4 {
        return DoubleArgument.doubleArg();
        //?} else {
        /*return DoubleArgumentType.doubleArg();*///?}
    }

    public static String getString(CommandContext<?> context, String name) {
        //? if >=26.4 {
        return StringArgument.getString(context, name);
        //?} else {
        /*return StringArgumentType.getString(context, name);*///?}
    }

    public static String getInput(CommandContext<CommandSourceStack> context) {
        //? if <1.19 {
        String input = context.getInput();
        return input.startsWith("/") ? input.substring(1) : input;
        //?} else {
        /*return context.getInput();*///?}
    }

    public static Component literal(String text) {
        //? if >=1.19 {
        return Component.literal(text);
        //?} else {
        /*return new TextComponent(text);*///?}
    }

    public static void sendSuccess(CommandSourceStack source, String message) {
        //? if >=1.20 {
        source.sendSuccess(() -> Compat.literal(message), false);
        //?} else {
        /*source.sendSuccess(Compat.literal(message), false);*///?}
    }

    public static JsonElement parseJson(String data) {
        //? if >=1.17 {
        return JsonParser.parseString(data);
        //?} else {
        /*return new JsonParser().parse(data);*///?}
    }
}
