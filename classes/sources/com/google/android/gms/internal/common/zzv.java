package com.google.android.gms.internal.common;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
abstract class zzv extends zzk {
    public final CharSequence c;
    public final zzp d;
    public final boolean e;
    public int f = 0;
    public int g = Integer.MAX_VALUE;

    public zzv(zzw zzwVar, CharSequence charSequence) {
        this.d = zzwVar.b();
        this.e = zzwVar.c();
        this.c = charSequence;
    }

    @Override // com.google.android.gms.internal.common.zzk
    public final /* bridge */ /* synthetic */ Object b() {
        int iD;
        int iE;
        int i = this.f;
        while (true) {
            int i2 = this.f;
            if (i2 == -1) {
                c();
                return null;
            }
            iD = d(i2);
            if (iD == -1) {
                iD = this.c.length();
                this.f = -1;
                iE = -1;
            } else {
                iE = e(iD);
                this.f = iE;
            }
            if (iE == i) {
                int i3 = iE + 1;
                this.f = i3;
                if (i3 > this.c.length()) {
                    this.f = -1;
                }
            } else {
                if (i < iD) {
                    this.c.charAt(i);
                }
                if (i < iD) {
                    this.c.charAt(iD - 1);
                }
                if (!this.e || i != iD) {
                    break;
                }
                i = this.f;
            }
        }
        int i4 = this.g;
        if (i4 == 1) {
            CharSequence charSequence = this.c;
            int length = charSequence.length();
            this.f = -1;
            if (length > i) {
                charSequence.charAt(length - 1);
            }
            iD = length;
        } else {
            this.g = i4 - 1;
        }
        return this.c.subSequence(i, iD).toString();
    }

    public abstract int d(int i);

    public abstract int e(int i);
}
