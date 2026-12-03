package defpackage;

import java.util.Arrays;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public class ov2 {
    public static final /* synthetic */ AtomicIntegerFieldUpdater b = AtomicIntegerFieldUpdater.newUpdater(ov2.class, "_size$volatile");
    private volatile /* synthetic */ int _size$volatile;
    public pv2[] a;

    public final void a(pv2 pv2Var) {
        pv2Var.f(this);
        pv2[] pv2VarArrG = g();
        int iC = c();
        k(iC + 1);
        pv2VarArrG[iC] = pv2Var;
        pv2Var.setIndex(iC);
        m(iC);
    }

    public final pv2 b() {
        pv2[] pv2VarArr = this.a;
        if (pv2VarArr != null) {
            return pv2VarArr[0];
        }
        return null;
    }

    public final int c() {
        return b.get(this);
    }

    public final boolean e() {
        return c() == 0;
    }

    public final pv2 f() {
        pv2 pv2VarB;
        synchronized (this) {
            pv2VarB = b();
        }
        return pv2VarB;
    }

    public final pv2[] g() {
        pv2[] pv2VarArr = this.a;
        if (pv2VarArr == null) {
            pv2[] pv2VarArr2 = new pv2[4];
            this.a = pv2VarArr2;
            return pv2VarArr2;
        }
        if (c() < pv2VarArr.length) {
            return pv2VarArr;
        }
        pv2[] pv2VarArr3 = (pv2[]) Arrays.copyOf(pv2VarArr, c() * 2);
        this.a = pv2VarArr3;
        return pv2VarArr3;
    }

    public final boolean h(pv2 pv2Var) {
        boolean z;
        synchronized (this) {
            if (pv2Var.d() == null) {
                z = false;
            } else {
                i(pv2Var.getIndex());
                z = true;
            }
        }
        return z;
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x003a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final pv2 i(int i) {
        pv2[] pv2VarArr = this.a;
        pv2VarArr.getClass();
        k(c() - 1);
        if (i < c()) {
            n(i, c());
            int i2 = (i - 1) / 2;
            if (i > 0) {
                pv2 pv2Var = pv2VarArr[i];
                pv2Var.getClass();
                pv2 pv2Var2 = pv2VarArr[i2];
                pv2Var2.getClass();
                if (((Comparable) pv2Var).compareTo(pv2Var2) < 0) {
                    n(i, i2);
                    m(i2);
                } else {
                    l(i);
                }
            }
        }
        pv2 pv2Var3 = pv2VarArr[c()];
        pv2Var3.getClass();
        pv2Var3.f(null);
        pv2Var3.setIndex(-1);
        pv2VarArr[c()] = null;
        return pv2Var3;
    }

    public final pv2 j() {
        pv2 pv2VarI;
        synchronized (this) {
            pv2VarI = c() > 0 ? i(0) : null;
        }
        return pv2VarI;
    }

    public final void k(int i) {
        b.set(this, i);
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x002b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void l(int i) {
        while (true) {
            int i2 = i * 2;
            int i3 = i2 + 1;
            if (i3 >= c()) {
                return;
            }
            pv2[] pv2VarArr = this.a;
            pv2VarArr.getClass();
            int i4 = i2 + 2;
            if (i4 < c()) {
                pv2 pv2Var = pv2VarArr[i4];
                pv2Var.getClass();
                pv2 pv2Var2 = pv2VarArr[i3];
                pv2Var2.getClass();
                if (((Comparable) pv2Var).compareTo(pv2Var2) >= 0) {
                    i4 = i3;
                }
            }
            pv2 pv2Var3 = pv2VarArr[i];
            pv2Var3.getClass();
            pv2 pv2Var4 = pv2VarArr[i4];
            pv2Var4.getClass();
            if (((Comparable) pv2Var3).compareTo(pv2Var4) <= 0) {
                return;
            }
            n(i, i4);
            i = i4;
        }
    }

    public final void m(int i) {
        while (i > 0) {
            pv2[] pv2VarArr = this.a;
            pv2VarArr.getClass();
            int i2 = (i - 1) / 2;
            pv2 pv2Var = pv2VarArr[i2];
            pv2Var.getClass();
            pv2 pv2Var2 = pv2VarArr[i];
            pv2Var2.getClass();
            if (((Comparable) pv2Var).compareTo(pv2Var2) <= 0) {
                return;
            }
            n(i, i2);
            i = i2;
        }
    }

    public final void n(int i, int i2) {
        pv2[] pv2VarArr = this.a;
        pv2VarArr.getClass();
        pv2 pv2Var = pv2VarArr[i2];
        pv2Var.getClass();
        pv2 pv2Var2 = pv2VarArr[i];
        pv2Var2.getClass();
        pv2VarArr[i] = pv2Var;
        pv2VarArr[i2] = pv2Var2;
        pv2Var.setIndex(i);
        pv2Var2.setIndex(i2);
    }
}
