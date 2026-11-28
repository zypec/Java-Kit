package src.main.java.dev.zypec.jkit.registry;

import lombok.Getter;
import lombok.RequiredArgsConstructor;

import java.util.Collection;
import java.util.HashMap;

@Getter
@RequiredArgsConstructor
public class MappedRegistry<R> {

    private final HashMap<String, R> REGISTRY = new HashMap<>();
    private final String id;
    private boolean frozen;

    public R register(String id, R value) {
        if (frozen)
            throw new UnsupportedOperationException(value.getClass().getSimpleName() + " registry is frozen but tried to register '" + id + "'");
        REGISTRY.put(id, value);
        return value;
    }

    public R unregister(String id) {
        if (frozen)
            throw new UnsupportedOperationException(" registry is frozen but tried to unregister '" + id + "'");
        return REGISTRY.remove(id);
    }

    public R byId(String id) {
        return REGISTRY.get(id);
    }

    public Collection<R> values() {
        return REGISTRY.values();
    }

    public void freeze() {
        frozen = true;
    }
}
