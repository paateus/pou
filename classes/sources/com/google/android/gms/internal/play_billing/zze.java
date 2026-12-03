package com.google.android.gms.internal.play_billing;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
final class zze {
    public static final zze b;
    public static final zze c;
    public final Throwable a;

    static {
        if (zzo.d) {
            c = null;
            b = null;
        } else {
            c = new zze(false, null);
            b = new zze(true, null);
        }
    }

    public zze(boolean z, Throwable th) {
        this.a = th;
    }
}
