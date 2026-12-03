package defpackage;

import java.util.Objects;
import org.chromium.net.ProxyOptions;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes3.dex */
public final class c33 {
    public final ProxyOptions a;

    public c33(ProxyOptions proxyOptions) {
        if (!a()) {
            throw new AssertionError(String.format("This should have not been created: the Cronet API being used has an ApiLevel of %s, but setProxyOptions was added in ApiLevel %s", Integer.valueOf(x23.b()), 38));
        }
        Objects.requireNonNull(proxyOptions);
        this.a = proxyOptions;
        if (proxyOptions.getProxyList().isEmpty()) {
            mn.a("The list of proxies should never be empty, this is checked in the API layer");
            throw null;
        }
    }

    public static boolean a() {
        return x23.b() >= 38;
    }
}
