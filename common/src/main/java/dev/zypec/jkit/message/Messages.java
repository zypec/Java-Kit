package dev.zypec.jkit.message;

import net.kyori.adventure.audience.Audience;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.minimessage.MiniMessage;
import net.kyori.adventure.text.minimessage.tag.resolver.TagResolver;

import java.util.ArrayList;
import java.util.List;

public class Messages {

    private static MiniMessage MINI;
    private static final List<TagResolver> RESOLVERS = new ArrayList<>();

    public static void registerResolver(TagResolver resolver) {
        if (resolver instanceof TagResolver.Single single && RESOLVERS.stream()
                .filter(r -> r instanceof TagResolver.Single)
                .map(r -> (TagResolver.Single) r)
                .anyMatch(r -> r.key().equals(single.key())))
            throw new IllegalArgumentException("Duplicate resolver: " + single.key());

        RESOLVERS.add(resolver);
    }

    public static void initialize() {
        MINI = MiniMessage.builder()
                .tags(TagResolver.builder()
                        .resolver(TagResolver.standard())
                        .resolvers(RESOLVERS)
                        .build())
                .build();
    }

    public static Component parse(String message, TagResolver... resolvers) {
        return MINI.deserialize(message, resolvers);
    }

    public static void send(Audience audience, String message, TagResolver... resolvers) {
        audience.sendMessage(parse(message, resolvers));
    }
}
