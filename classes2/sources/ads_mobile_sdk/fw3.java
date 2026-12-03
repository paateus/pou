package ads_mobile_sdk;

import defpackage.p61;
import java.util.Map;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class fw3<K, V> implements Map.Entry<K, V>, p61 {
    private final /* synthetic */ Map.Entry<K, V> a;

    /* JADX WARN: Multi-variable type inference failed */
    public fw3(Map.Entry<? extends K, ? extends V> entry) {
        entry.getClass();
        this.a = entry;
    }

    @Override // java.util.Map.Entry
    public K getKey() {
        return this.a.getKey();
    }

    @Override // java.util.Map.Entry
    public V getValue() {
        return this.a.getValue();
    }

    @Override // java.util.Map.Entry
    public V setValue(V v) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
