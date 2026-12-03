package defpackage;

import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class y21 {
    public boolean a;
    public boolean b;
    public boolean c;
    public boolean d;
    public boolean e;
    public boolean f;
    public String g;
    public boolean h;
    public boolean i;
    public String j;
    public boolean k;
    public boolean l;
    public u92 m;

    public y21(v21 v21Var) {
        v21Var.getClass();
        this.a = v21Var.e().e();
        this.b = v21Var.e().f();
        this.c = v21Var.e().g();
        this.d = v21Var.e().l();
        this.e = v21Var.e().b();
        this.f = v21Var.e().h();
        this.g = v21Var.e().i();
        this.h = v21Var.e().d();
        this.i = v21Var.e().k();
        this.j = v21Var.e().c();
        this.k = v21Var.e().a();
        this.l = v21Var.e().j();
        this.m = v21Var.a();
    }

    public final a31 a() {
        if (this.i && !vz0.a(this.j, HandleInvocationsFromAdViewer.KEY_AD_TYPE)) {
            kn.a("Class discriminator should not be specified when array polymorphism is specified");
            return null;
        }
        boolean z = this.f;
        String str = this.g;
        if (z) {
            if (!vz0.a(str, "    ")) {
                String str2 = this.g;
                for (int i = 0; i < str2.length(); i++) {
                    char cCharAt = str2.charAt(i);
                    if (cCharAt != ' ' && cCharAt != '\t' && cCharAt != '\r' && cCharAt != '\n') {
                        dn1.a("Only whitespace, tab, newline and carriage return are allowed as pretty print symbols. Had ", this.g);
                        return null;
                    }
                }
            }
        } else if (!vz0.a(str, "    ")) {
            kn.a("Indent should not be specified when default printing mode is used");
            return null;
        }
        return new a31(this.a, this.c, this.d, this.e, this.f, this.b, this.g, this.h, this.i, this.j, this.k, this.l);
    }

    public final u92 b() {
        return this.m;
    }

    public final void c(boolean z) {
        this.e = z;
    }

    public final void d(boolean z) {
        this.a = z;
    }

    public final void e(boolean z) {
        this.b = z;
    }

    public final void f(boolean z) {
        this.c = z;
    }

    public final void g(boolean z) {
        this.f = z;
    }
}
