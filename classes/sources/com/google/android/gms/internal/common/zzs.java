package com.google.android.gms.internal.common;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
final class zzs extends zzv {
    public final /* synthetic */ zzp h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzs(zzw zzwVar, CharSequence charSequence, zzp zzpVar) {
        super(zzwVar, charSequence);
        this.h = zzpVar;
    }

    @Override // com.google.android.gms.internal.common.zzv
    public final int d(int i) {
        CharSequence charSequence = this.c;
        int length = charSequence.length();
        zzr.c(i, length, "index");
        while (i < length) {
            if (this.h.a(charSequence.charAt(i))) {
                return i;
            }
            i++;
        }
        return -1;
    }

    @Override // com.google.android.gms.internal.common.zzv
    public final int e(int i) {
        return i + 1;
    }
}
