package co.vine.android.util;

import java.util.HashMap;

public class FlexibleStringHashMap<K, V> extends HashMap<K, V> {
    private static final long serialVersionUID = -1378998403357321549L;

    @Override
    public V get(Object obj) {
        if (obj instanceof String) {
            V v = super.get(obj);
            if (v == null) {
                for (K k : keySet()) {
                    if (((String) obj).contains((CharSequence) k)) {
                        return super.get(k);
                    }
                }
                return null;
            }
            return v;
        }
        return super.get(obj);
    }
}
