package ads_mobile_sdk;

import java.util.Map;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class kl2 extends t71 implements nm0 {
    public static final kl2 a = new kl2();

    public kl2() {
        super(1);
    }

    public static String a(Map.Entry entry) {
        return entry.getKey() + ":" + entry.getValue();
    }

    public final /* bridge */ /* synthetic */ Object invoke(Object obj) {
        return a((Map.Entry) obj);
    }
}
