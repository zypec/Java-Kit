package dev.zypec.jkit.message.style;

import dev.zypec.jkit.message.Messages;
import dev.zypec.jkit.registry.BuiltinRegistry;
import net.kyori.adventure.text.format.NamedTextColor;
import net.kyori.adventure.text.format.StyleBuilderApplicable;
import net.kyori.adventure.text.minimessage.tag.resolver.Placeholder;

public record MessageStyle(String id, StyleBuilderApplicable style) {

    private static final BuiltinRegistry<MessageStyle> REGISTRY = new BuiltinRegistry<>("messages");

    public static final MessageStyle NORMAL = register("normal", NamedTextColor.WHITE);
    public static final MessageStyle SUCCESS = register("success", NamedTextColor.GREEN);
    public static final MessageStyle WARNING = register("warning", NamedTextColor.YELLOW);
    public static final MessageStyle ERROR = register("error", NamedTextColor.RED);

    public static MessageStyle register(String id, StyleBuilderApplicable styler) {
        var style = REGISTRY.register(id, new MessageStyle(id, styler));
        Messages.registerResolver(Placeholder.styling(id, styler));
        return style;
    }

    public static BuiltinRegistry<MessageStyle> registry() {
        return REGISTRY;
    }
}
