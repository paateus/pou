package com.google.android.gms.internal.play_billing;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
final class zzia implements zzhp {
    public final zzhr a;
    public final String b;
    public final Object[] c;
    public final int d;

    public zzia(zzhr zzhrVar, String str, Object[] objArr) {
        this.a = zzhrVar;
        this.b = str;
        this.c = objArr;
        char cCharAt = str.charAt(0);
        if (cCharAt < '\ud800') {
            this.d = cCharAt;
            return;
        }
        int i = cCharAt & '\u1fff';
        int i2 = 1;
        int i3 = 13;
        while (true) {
            int i4 = i2 + 1;
            char cCharAt2 = str.charAt(i2);
            if (cCharAt2 < '\ud800') {
                this.d = i | (cCharAt2 << i3);
                return;
            } else {
                i |= (cCharAt2 & '\u1fff') << i3;
                i3 += 13;
                i2 = i4;
            }
        }
    }

    public final String a() {
        return this.b;
    }

    public final Object[] b() {
        return this.c;
    }

    @Override // com.google.android.gms.internal.play_billing.zzhp
    public final boolean l() {
        return (this.d & 2) == 2;
    }

    @Override // com.google.android.gms.internal.play_billing.zzhp
    public final int m() {
        int i = this.d;
        if ((i & 1) != 0) {
            return 1;
        }
        return (i & 4) == 4 ? 3 : 2;
    }

    @Override // com.google.android.gms.internal.play_billing.zzhp
    public final zzhr zza() {
        return this.a;
    }
}
