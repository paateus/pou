package com.fyber.inneractive.sdk.ignite;

import java.util.HashMap;
import java.util.Map;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public enum r {
    TRUE_SINGLE_TAP("tst"),
    SINGLE_TAP("st"),
    NONE("none");

    private static final Map<String, r> CONSTANTS = new HashMap();
    private final String value;

    static {
        for (r rVar : values()) {
            CONSTANTS.put(rVar.value, rVar);
        }
    }

    r(String str) {
        this.value = str;
    }

    public static r a(String str) {
        return CONSTANTS.get(str);
    }

    public final String b() {
        return this.value;
    }

    public final boolean a() {
        return this == TRUE_SINGLE_TAP;
    }
}
