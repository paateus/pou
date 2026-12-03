package com.google.android.gms.internal.consent_sdk;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
abstract class zzdn extends zzdc {
    public final CharSequence c;
    public int d = 0;
    public int e = Integer.MAX_VALUE;

    public zzdn(zzdo zzdoVar, CharSequence charSequence) {
        this.c = charSequence;
    }

    @Override // com.google.android.gms.internal.consent_sdk.zzdc
    public final /* bridge */ /* synthetic */ Object b() {
        int iD;
        int i = this.d;
        while (true) {
            int i2 = this.d;
            if (i2 == -1) {
                c();
                return null;
            }
            int iE = e(i2);
            if (iE == -1) {
                iE = this.c.length();
                this.d = -1;
                iD = -1;
            } else {
                iD = d(iE);
                this.d = iD;
            }
            if (iD != i) {
                if (i < iE) {
                    this.c.charAt(i);
                }
                if (i < iE) {
                    this.c.charAt(iE - 1);
                }
                int i3 = this.e;
                if (i3 == 1) {
                    CharSequence charSequence = this.c;
                    int length = charSequence.length();
                    this.d = -1;
                    if (length > i) {
                        charSequence.charAt(length - 1);
                    }
                    iE = length;
                } else {
                    this.e = i3 - 1;
                }
                return this.c.subSequence(i, iE).toString();
            }
            int i4 = iD + 1;
            this.d = i4;
            if (i4 > this.c.length()) {
                this.d = -1;
            }
        }
    }

    public abstract int d(int i);

    public abstract int e(int i);
}
