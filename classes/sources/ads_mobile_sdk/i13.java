package ads_mobile_sdk;

import defpackage.o64;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
final class i13 implements o64 {
    private final eo a;
    private final String b;
    private final Object[] c;
    private final int d;

    public i13(eo eoVar, String str, Object[] objArr) {
        this.a = eoVar;
        this.b = str;
        this.c = objArr;
        char cCharAt = str.charAt(0);
        if (cCharAt < '\ud800') {
            this.d = cCharAt;
            return;
        }
        int i = cCharAt & '\u1fff';
        int i2 = 13;
        int i3 = 1;
        while (true) {
            int i4 = i3 + 1;
            char cCharAt2 = str.charAt(i3);
            if (cCharAt2 < '\ud800') {
                this.d = i | (cCharAt2 << i2);
                return;
            } else {
                i |= (cCharAt2 & '\u1fff') << i2;
                i2 += 13;
                i3 = i4;
            }
        }
    }

    @Override // defpackage.o64
    public zv2 a() {
        int i = this.d;
        return (i & 1) != 0 ? zv2.PROTO2 : (i & 4) == 4 ? zv2.EDITIONS : zv2.PROTO3;
    }

    @Override // defpackage.o64
    public eo b() {
        return this.a;
    }

    @Override // defpackage.o64
    public boolean c() {
        return (this.d & 2) == 2;
    }

    public Object[] d() {
        return this.c;
    }

    public String e() {
        return this.b;
    }
}
