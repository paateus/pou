package defpackage;

import java.util.List;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class n10 implements y82 {
    public final y82 a;
    public final l61 b;
    public final String c;

    public n10(y82 y82Var, l61 l61Var) {
        y82Var.getClass();
        l61Var.getClass();
        this.a = y82Var;
        this.b = l61Var;
        this.c = y82Var.a() + '<' + l61Var.c() + '>';
    }

    @Override // defpackage.y82
    public String a() {
        return this.c;
    }

    @Override // defpackage.y82
    public boolean c() {
        return this.a.c();
    }

    @Override // defpackage.y82
    public int d(String str) {
        str.getClass();
        return this.a.d(str);
    }

    @Override // defpackage.y82
    public int e() {
        return this.a.e();
    }

    public boolean equals(Object obj) {
        n10 n10Var = obj instanceof n10 ? (n10) obj : null;
        return n10Var != null && vz0.a(this.a, n10Var.a) && vz0.a(n10Var.b, this.b);
    }

    @Override // defpackage.y82
    public String f(int i) {
        return this.a.f(i);
    }

    @Override // defpackage.y82
    public List g(int i) {
        return this.a.g(i);
    }

    @Override // defpackage.y82
    public List getAnnotations() {
        return this.a.getAnnotations();
    }

    @Override // defpackage.y82
    public f92 getKind() {
        return this.a.getKind();
    }

    @Override // defpackage.y82
    public y82 h(int i) {
        return this.a.h(i);
    }

    public int hashCode() {
        return (this.b.hashCode() * 31) + a().hashCode();
    }

    @Override // defpackage.y82
    public boolean i(int i) {
        return this.a.i(i);
    }

    @Override // defpackage.y82
    public boolean isInline() {
        return this.a.isInline();
    }

    public String toString() {
        return "ContextDescriptor(kClass: " + this.b + ", original: " + this.a + ')';
    }
}
