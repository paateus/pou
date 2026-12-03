package defpackage;

import org.chromium.net.ApiVersion;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes3.dex */
public abstract class x23 {
    public static String a() {
        return ApiVersion.getCronetVersion();
    }

    public static int b() {
        return Integer.parseInt(a().split("\\.")[0]) < 59 ? ApiVersion.getApiLevel() : ApiVersion.getMaximumAvailableApiLevel();
    }
}
