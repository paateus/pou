package defpackage;

/* loaded from: /content/classes2.dex */
public final class f3 {
    public final yc3 a;

    public f3(yc3 yc3Var) {
        this.a = yc3Var;
    }

    public static f3 a(j3 j3Var) {
        yc3 yc3Var = (yc3) j3Var;
        cp3.d(j3Var, "AdSession is null");
        cp3.j(yc3Var);
        cp3.g(yc3Var);
        f3 f3Var = new f3(yc3Var);
        yc3Var.p().c(f3Var);
        return f3Var;
    }

    public void b() {
        cp3.g(this.a);
        cp3.i(this.a);
        if (!this.a.m()) {
            try {
                this.a.d();
            } catch (Exception unused) {
            }
        }
        if (this.a.m()) {
            this.a.s();
        }
    }

    public void c() {
        cp3.c(this.a);
        cp3.i(this.a);
        this.a.t();
    }
}
