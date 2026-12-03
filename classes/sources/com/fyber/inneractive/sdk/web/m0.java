package com.fyber.inneractive.sdk.web;

import android.util.LruCache;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class m0 extends LruCache {
    public m0() {
        super(1048576);
    }

    @Override // android.util.LruCache
    public final int sizeOf(Object obj, Object obj2) {
        String str;
        p0 p0Var = (p0) obj2;
        int length = 0;
        for (String str2 : p0Var.b.keySet()) {
            if (str2 != null && (str = (String) p0Var.b.get(str2)) != null) {
                length += str.length() + str2.length();
            }
        }
        return length + p0Var.a.length;
    }
}
