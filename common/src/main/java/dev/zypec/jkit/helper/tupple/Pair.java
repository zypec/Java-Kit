package dev.zypec.jkit.helper.tupple;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
public class Pair<K, V> {
    K key;
    V value;
}
