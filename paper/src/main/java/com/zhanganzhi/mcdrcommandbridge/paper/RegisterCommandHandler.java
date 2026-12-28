package com.zhanganzhi.mcdrcommandbridge.paper;

import com.google.gson.JsonElement;
import com.google.gson.JsonParser;
import com.google.gson.JsonSyntaxException;
import com.mojang.brigadier.Command;
import com.mojang.brigadier.CommandDispatcher;
import com.mojang.brigadier.arguments.StringArgumentType;
import com.mojang.brigadier.context.CommandContext;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import com.mojang.brigadier.tree.RootCommandNode;
import io.papermc.paper.command.brigadier.CommandSourceStack;
import net.kyori.adventure.text.Component;
import org.bukkit.entity.Player;

import java.lang.reflect.Method;
import java.util.ArrayList;

public class RegisterCommandHandler implements Command<CommandSourceStack> {

    private final MCDRCommandPaper plugin;
    private final ArrayList<String> registeredCommands = new ArrayList<>();

    public RegisterCommandHandler(MCDRCommandPaper plugin) {
        this.plugin = plugin;
    }

    @Override
    public int run(CommandContext<CommandSourceStack> context) throws CommandSyntaxException {
        CommandDispatcher<CommandSourceStack> dispatcher = plugin.getDispatcher();
        if (dispatcher == null) {
            context.getSource().sendFailure(Component.text("Command dispatcher is not ready yet."));
            return 0;
        }

        // Parse the JSON payload.
        String data = StringArgumentType.getString(context, "data");
        JsonElement array;
        try {
            JsonElement root = JsonParser.parseString(data);
            if (!root.isJsonObject() || !root.getAsJsonObject().has("data")) {
                throw new JsonSyntaxException("missing \"data\" field");
            }
            array = root.getAsJsonObject().get("data");
        } catch (JsonSyntaxException | IllegalStateException e) {
            context.getSource().sendFailure(Component.text("Invalid JSON: " + e.getMessage()));
            return 0;
        }

        // Unregister previously registered root commands.
        RootCommandNode<CommandSourceStack> root = dispatcher.getRoot();
        for (String literal : this.registeredCommands) {
            removeCommand(root, literal);
        }
        this.registeredCommands.clear();

        // Register new commands.
        int count = 0;
        if (array != null && array.isJsonArray()) {
            for (JsonElement element : array.getAsJsonArray()) {
                try {
                    Node node = new Node(element.getAsJsonObject());
                    this.registeredCommands.add(node.getName());
                    dispatcher.register(node.buildRoot());
                    count++;
                } catch (CommandSyntaxException | IllegalStateException | NullPointerException e) {
                    context.getSource().sendFailure(Component.text("Failed to register command: " + e.getMessage()));
                }
            }
        }

        if (count > 0) {
            context.getSource().sendSuccess(Component.text("Registered " + count + " commands"), false);
        }

        // Refresh online players' command trees.
        for (Player player : plugin.getServer().getOnlinePlayers()) {
            player.updateCommands();
        }

        return Command.SINGLE_SUCCESS;
    }

    /**
     * Removes a root command by its literal name.
     * <p>
     * Paper's Brigadier dispatcher uses an {@code ApiMirrorRootNode} as its root, which
     * overrides {@code addChild}/{@code removeCommand} to delegate into the real NMS
     * dispatcher. The {@code removeCommand(String)} method is not part of the public
     * Brigadier {@code RootCommandNode} API (it is added by Paper), so we invoke it
     * reflectively. This is the same mechanism Paper itself uses when re-registering
     * commands via {@link io.papermc.paper.command.brigadier.Commands#register}.
     */
    private static void removeCommand(RootCommandNode<CommandSourceStack> root, String name) {
        try {
            Method method = root.getClass().getMethod("removeCommand", String.class);
            method.setAccessible(true);
            method.invoke(root, name);
        } catch (ReflectiveOperationException e) {
            MCDRCommandPaper.LOGGER.warn("Failed to remove command '{}': {}", name, e.getMessage());
        }
    }
}
