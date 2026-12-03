package defpackage;

import defpackage.js2;
import defpackage.y82;
import java.util.List;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public abstract class yb1 implements y82 {
    public final String a;
    public final y82 b;
    public final y82 c;
    public final int d;

    public yb1(String str, y82 y82Var, y82 y82Var2) {
        this.a = str;
        this.b = y82Var;
        this.c = y82Var2;
        this.d = 2;
    }

    @Override // defpackage.y82
    public String a() {
        return this.a;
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
        y81.a(str, " is not a valid map index");
        return 0;
    }

    @Override // defpackage.y82
    public int e() {
        return this.d;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof yb1)) {
            return false;
        }
        yb1 yb1Var = (yb1) obj;
        return vz0.a(a(), yb1Var.a()) && vz0.a(this.b, yb1Var.b) && vz0.a(this.c, yb1Var.c);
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
        return js2.c.a;
    }

    @Override // defpackage.y82
    public y82 h(int i) {
        if (i < 0) {
            xb1.a(i, a());
            return null;
        }
        int i2 = i % 2;
        if (i2 == 0) {
            return this.b;
        }
        if (i2 == 1) {
            return this.c;
        }
        t72.a("Unreached");
        return null;
    }

    public int hashCode() {
        return (((a().hashCode() * 31) + this.b.hashCode()) * 31) + this.c.hashCode();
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
        return a() + '(' + this.b + ", " + this.c + ')';
    }

    public /* synthetic */ yb1(String str, y82 y82Var, y82 y82Var2, d50 d50Var) {
        this(str, y82Var, y82Var2);
    }
}
