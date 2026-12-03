package defpackage;

import defpackage.l32;
import java.util.Arrays;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public abstract class j0 {
    public l0[] a;
    public int b;
    public int c;
    public ns2 d;

    public final bq2 e() {
        ns2 ns2Var;
        synchronized (this) {
            ns2Var = this.d;
            if (ns2Var == null) {
                ns2Var = new ns2(this.b);
                this.d = ns2Var;
            }
        }
        return ns2Var;
    }

    public final l0 h() {
        l0 l0VarI;
        ns2 ns2Var;
        synchronized (this) {
            try {
                l0[] l0VarArrJ = this.a;
                if (l0VarArrJ == null) {
                    l0VarArrJ = j(2);
                    this.a = l0VarArrJ;
                } else if (this.b >= l0VarArrJ.length) {
                    Object[] objArrCopyOf = Arrays.copyOf(l0VarArrJ, l0VarArrJ.length * 2);
                    this.a = (l0[]) objArrCopyOf;
                    l0VarArrJ = (l0[]) objArrCopyOf;
                }
                int i = this.c;
                do {
                    l0VarI = l0VarArrJ[i];
                    if (l0VarI == null) {
                        l0VarI = i();
                        l0VarArrJ[i] = l0VarI;
                    }
                    i++;
                    if (i >= l0VarArrJ.length) {
                        i = 0;
                    }
                    l0VarI.getClass();
                } while (!l0VarI.a(this));
                this.c = i;
                this.b++;
                ns2Var = this.d;
            } catch (Throwable th) {
                throw th;
            }
        }
        if (ns2Var != null) {
            ns2Var.Z(1);
        }
        return l0VarI;
    }

    public abstract l0 i();

    public abstract l0[] j(int i);

    public final void k(l0 l0Var) {
        ns2 ns2Var;
        int i;
        r10[] r10VarArrB;
        synchronized (this) {
            try {
                int i2 = this.b - 1;
                this.b = i2;
                ns2Var = this.d;
                if (i2 == 0) {
                    this.c = 0;
                }
                l0Var.getClass();
                r10VarArrB = l0Var.b(this);
            } catch (Throwable th) {
                throw th;
            }
        }
        for (r10 r10Var : r10VarArrB) {
            if (r10Var != null) {
                l32.a aVar = l32.b;
                r10Var.resumeWith(l32.b(j03.a));
            }
        }
        if (ns2Var != null) {
            ns2Var.Z(-1);
        }
    }

    public final int l() {
        return this.b;
    }

    public final l0[] m() {
        return this.a;
    }
}
