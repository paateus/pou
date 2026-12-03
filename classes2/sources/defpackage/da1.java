package defpackage;

import defpackage.js2;
import defpackage.y82;
import java.util.List;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public abstract class da1 implements y82 {
    public final y82 a;
    public final int b;

    public da1(y82 y82Var) {
        this.a = y82Var;
        this.b = 1;
    }

    @Override // defpackage.y82
    public boolean c() {
        return y82.a.c(this);
    }

    @Override // defpackage.y82
    public int d(String str) {
        str.getClass();
        Integer numQ = zr2.q(str);
        if (numQ != null) {
            return numQ.intValue();
        }
        y81.a(str, " is not a valid list index");
        return 0;
    }

    @Override // defpackage.y82
    public int e() {
        return this.b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof da1)) {
            return false;
        }
        da1 da1Var = (da1) obj;
        return vz0.a(this.a, da1Var.a) && vz0.a(a(), da1Var.a());
    }

    @Override // defpackage.y82
    public String f(int i) {
        return String.valueOf(i);
    }

    @Override // defpackage.y82
    public List g(int i) {
        if (i >= 0) {
            return tv.l();
        }
        xb1.a(i, a());
        return null;
    }

    @Override // defpackage.y82
    public List getAnnotations() {
        return y82.a.a(this);
    }

    @Override // defpackage.y82
    public f92 getKind() {
        return js2.b.a;
    }

    @Override // defpackage.y82
    public y82 h(int i) {
        if (i >= 0) {
            return this.a;
        }
        xb1.a(i, a());
        return null;
    }

    public int hashCode() {
        return (this.a.hashCode() * 31) + a().hashCode();
    }

    @Override // defpackage.y82
    public boolean i(int i) {
        if (i >= 0) {
            return false;
        }
        xb1.a(i, a());
        return false;
    }

    @Override // defpackage.y82
    public boolean isInline() {
        return y82.a.b(this);
    }

    public String toString() {
        return a() + '(' + this.a + ')';
    }

    public /* synthetic */ da1(y82 y82Var, d50 d50Var) {
        this(y82Var);
    }
}
