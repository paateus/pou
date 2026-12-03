package com.google.android.gms.internal.play_billing;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class zzgc {
    public static final zzgc b = new zzgc(true);
    public final Map a;

    public zzgc() {
        this.a = new HashMap();
    }

    public static boolean b() {
        return false;
    }

    public final zzgo a(zzhr zzhrVar, int i) {
        return (zzgo) this.a.get(new zzgb(zzhrVar, i));
    }

    public zzgc(boolean z) {
        this.a = Collections.EMPTY_MAP;
    }
}
