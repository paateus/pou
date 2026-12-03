package ads_mobile_sdk;

import org.chromium.net.CronetProvider;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class s60 extends t71 implements nm0 {
    public static final s60 a = new s60();

    public s60() {
        super(1);
    }

    public final Object invoke(Object obj) {
        return Boolean.valueOf(vz0.a(((CronetProvider) obj).getName(), "Google-Play-Services-Cronet-Provider"));
    }
}
