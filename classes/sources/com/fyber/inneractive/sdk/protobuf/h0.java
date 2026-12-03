package com.fyber.inneractive.sdk.protobuf;

import java.util.Collections;
import java.util.Map;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class h0 {
    public static volatile h0 b;
    public static final h0 c = new h0();
    public final Map a = Collections.EMPTY_MAP;

    public static h0 a() {
        h0 h0Var;
        h0 h0Var2 = b;
        if (h0Var2 != null) {
            return h0Var2;
        }
        synchronized (h0.class) {
            h0Var = b;
            if (h0Var == null) {
                Class cls = f0.a;
                h0 h0Var3 = null;
                if (cls != null) {
                    try {
                        h0Var3 = (h0) cls.getDeclaredMethod("getEmptyRegistry", null).invoke(null, null);
                    } catch (Exception unused) {
                    }
                }
                h0Var = h0Var3 != null ? h0Var3 : c;
                b = h0Var;
            }
        }
        return h0Var;
    }

    public final x0 a(int i, d2 d2Var) {
        return (x0) this.a.get(new g0(i, d2Var));
    }
}
