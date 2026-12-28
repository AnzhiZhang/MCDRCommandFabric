package com.zhanganzhi.mcdrcommand.fabric;

import java.util.function.Predicate;
import java.util.function.Supplier;

import com.mojang.brigadier.arguments.ArgumentType;
import com.mojang.brigadier.context.CommandContext;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.network.chat.Component;
//? if >=26.4 {
import net.fabricmc.fabric.api.permission.v1.PermissionContext;
import net.fabricmc.fabric.api.permission.v1.PermissionPredicates;
import net.minecraft.commands.arguments.DoubleArgument;
import net.minecraft.commands.arguments.IntegerArgument;
import net.minecraft.commands.arguments.StringArgument;
//?} else {
import com.mojang.brigadier.arguments.DoubleArgumentType;
import com.mojang.brigadier.arguments.IntegerArgumentType;
import com.mojang.brigadier.arguments.StringArgumentType;
//?}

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

    public static void sendSuccess(CommandSourceStack source, Supplier<Component> message, boolean allowLogging) {
        //? if >=1.20 {
        source.sendSuccess(message, allowLogging);
        //?} else {
        /*source.sendSuccess(message.get(), allowLogging);*///?}
    }
}
