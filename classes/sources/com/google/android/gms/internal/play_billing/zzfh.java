package com.google.android.gms.internal.play_billing;

import defpackage.nl3;
import java.util.Objects;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
final class zzfh extends zzfi {
    public int a;
    public final int b;
    public final /* synthetic */ zzfp c;

    public zzfh(zzfp zzfpVar) {
        Objects.requireNonNull(zzfpVar);
        this.c = zzfpVar;
        this.a = 0;
        this.b = zzfpVar.f();
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.a < this.b;
    }

    @Override // com.google.android.gms.internal.play_billing.zzfk
    public final byte zza() {
        int i = this.a;
        if (i < this.b) {
            this.a = i + 1;
            return this.c.d(i);
        }
        nl3.a();
        return (byte) 0;
    }
}
