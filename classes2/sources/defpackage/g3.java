package defpackage;

/* loaded from: /content/classes2.dex */
public final class g3 {
    public final nc3 a;

    public g3(nc3 nc3Var) {
        this.a = nc3Var;
    }

    public static g3 a(k3 k3Var) {
        nc3 nc3Var = (nc3) k3Var;
        zo3.d(k3Var, "AdSession is null");
        zo3.l(nc3Var);
        zo3.g(nc3Var);
        g3 g3Var = new g3(nc3Var);
        nc3Var.n().c(g3Var);
        return g3Var;
    }

    public void b() {
        zo3.g(this.a);
        zo3.j(this.a);
        if (!this.a.r()) {
            try {
                this.a.f();
            } catch (Exception unused) {
            }
        }
        if (this.a.r()) {
            this.a.w();
        }
    }

    public void c() {
        zo3.c(this.a);
        zo3.j(this.a);
        this.a.x();
    }

    public void d(p23 p23Var) {
        zo3.d(p23Var, "VastProperties is null");
        zo3.c(this.a);
        zo3.j(this.a);
        this.a.j(p23Var.a());
    }
}
