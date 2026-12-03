package com.google.crypto.tink;

import com.google.errorprone.annotations.Immutable;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
@Immutable
/* loaded from: /content/classes2.dex */
public final class KeyStatus {
    public static final KeyStatus b = new KeyStatus("ENABLED");
    public static final KeyStatus c = new KeyStatus("DISABLED");
    public static final KeyStatus d = new KeyStatus("DESTROYED");
    public final String a;

    public KeyStatus(String str) {
        this.a = str;
    }

    public String toString() {
        return this.a;
    }
}
