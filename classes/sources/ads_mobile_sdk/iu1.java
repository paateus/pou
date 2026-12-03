package ads_mobile_sdk;

import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class iu1 extends e {
    public static final vh1 b = vh1.a(Collections.EMPTY_MAP);

    public iu1(LinkedHashMap linkedHashMap) {
        super(linkedHashMap);
    }

    @Override // defpackage.kj3
    public final Object get() {
        int size = this.a.size();
        LinkedHashMap linkedHashMap = new LinkedHashMap(size < 3 ? size + 1 : size < 1073741824 ? (int) ((size / 0.75f) + 1.0f) : Integer.MAX_VALUE);
        for (Map.Entry entry : this.a.entrySet()) {
            linkedHashMap.put(entry.getKey(), ((defpackage.vl3) entry.getValue()).get());
        }
        return Collections.unmodifiableMap(linkedHashMap);
    }
}
