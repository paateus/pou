package defpackage;

import java.util.Random;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public abstract class e0 extends d02 {
    @Override // defpackage.d02
    public int b(int i) {
        return e02.e(j().nextInt(), i);
    }

    @Override // defpackage.d02
    public double c() {
        return j().nextDouble();
    }

    @Override // defpackage.d02
    public int f() {
        return j().nextInt();
    }

    @Override // defpackage.d02
    public int g(int i) {
        return j().nextInt(i);
    }

    @Override // defpackage.d02
    public long h() {
        return j().nextLong();
    }

    public abstract Random j();
}
