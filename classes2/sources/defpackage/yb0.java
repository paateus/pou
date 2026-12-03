package defpackage;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public interface yb0 {
    void A(long j);

    void E(String str);

    yx G(y82 y82Var, int i);

    u92 a();

    yx c(y82 y82Var);

    void f();

    void g(double d);

    void h(short s);

    void k(byte b);

    void l(boolean z);

    yb0 m(y82 y82Var);

    void o(float f);

    void p(l92 l92Var, Object obj);

    void r(char c);

    void s();

    void t(y82 y82Var, int i);

    void w(int i);

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class a {
        public static yx a(yb0 yb0Var, y82 y82Var, int i) {
            y82Var.getClass();
            return yb0Var.c(y82Var);
        }

        public static void c(yb0 yb0Var, l92 l92Var, Object obj) {
            l92Var.getClass();
            if (l92Var.getDescriptor().c()) {
                yb0Var.p(l92Var, obj);
            } else if (obj == null) {
                yb0Var.f();
            } else {
                yb0Var.s();
                yb0Var.p(l92Var, obj);
            }
        }

        public static void d(yb0 yb0Var, l92 l92Var, Object obj) {
            l92Var.getClass();
            l92Var.serialize(yb0Var, obj);
        }

        public static void b(yb0 yb0Var) {
        }
    }
}
