package com.google.android.gms.internal.location;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
final class zzbq<E> extends zzbo<E> {
    public final zzbs c;

    public zzbq(zzbs zzbsVar, int i) {
        super(zzbsVar.size(), i);
        this.c = zzbsVar;
    }

    @Override // com.google.android.gms.internal.location.zzbo
    public final Object a(int i) {
        return this.c.get(i);
    }
}
