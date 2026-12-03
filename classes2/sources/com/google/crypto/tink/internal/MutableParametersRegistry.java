package com.google.crypto.tink.internal;

import com.google.crypto.tink.Parameters;
import java.security.GeneralSecurityException;
import java.util.HashMap;
import java.util.Map;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class MutableParametersRegistry {
    public static final MutableParametersRegistry b = new MutableParametersRegistry();
    public final Map a = new HashMap();

    public static MutableParametersRegistry a() {
        return b;
    }

    public synchronized void b(String str, Parameters parameters) {
        try {
            boolean zContainsKey = this.a.containsKey(str);
            Map map = this.a;
            if (!zContainsKey) {
                map.put(str, parameters);
                return;
            }
            if (((Parameters) map.get(str)).equals(parameters)) {
                return;
            }
            throw new GeneralSecurityException("Parameters object with name " + str + " already exists (" + this.a.get(str) + "), cannot insert " + parameters);
        } catch (Throwable th) {
            throw th;
        }
    }

    public synchronized void c(Map map) {
        for (Map.Entry entry : map.entrySet()) {
            b((String) entry.getKey(), (Parameters) entry.getValue());
        }
    }
}
