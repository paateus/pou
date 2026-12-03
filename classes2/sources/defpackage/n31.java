package defpackage;

import defpackage.y82;
import java.util.List;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public abstract class n31 {

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class a implements y82 {
        public final g81 a;

        public a(lm0 lm0Var) {
            this.a = i81.a(lm0Var);
        }

        @Override // defpackage.y82
        public String a() {
            return b().a();
        }

        public final y82 b() {
            return (y82) this.a.getValue();
        }

        @Override // defpackage.y82
        public boolean c() {
            return y82.a.c(this);
        }

        @Override // defpackage.y82
        public int d(String str) {
            str.getClass();
            return b().d(str);
        }

        @Override // defpackage.y82
        public int e() {
            return b().e();
        }

        @Override // defpackage.y82
        public String f(int i) {
            return b().f(i);
        }

        @Override // defpackage.y82
        public List g(int i) {
            return b().g(i);
        }

        @Override // defpackage.y82
        public List getAnnotations() {
            return y82.a.a(this);
        }

        @Override // defpackage.y82
        public f92 getKind() {
            return b().getKind();
        }

        @Override // defpackage.y82
        public y82 h(int i) {
            return b().h(i);
        }

        @Override // defpackage.y82
        public boolean i(int i) {
            return b().i(i);
        }

        @Override // defpackage.y82
        public boolean isInline() {
            return y82.a.b(this);
        }
    }

    public static final e31 d(w40 w40Var) {
        w40Var.getClass();
        e31 e31Var = w40Var instanceof e31 ? (e31) w40Var : null;
        if (e31Var != null) {
            return e31Var;
        }
        i42.a("This serializer can be used only with Json format.Expected Decoder to be JsonDecoder, got ", g12.b(w40Var.getClass()));
        return null;
    }

    public static final o31 e(yb0 yb0Var) {
        yb0Var.getClass();
        o31 o31Var = yb0Var instanceof o31 ? (o31) yb0Var : null;
        if (o31Var != null) {
            return o31Var;
        }
        i42.a("This serializer can be used only with Json format.Expected Encoder to be JsonEncoder, got ", g12.b(yb0Var.getClass()));
        return null;
    }

    public static final y82 f(lm0 lm0Var) {
        return new a(lm0Var);
    }

    public static final void g(w40 w40Var) {
        d(w40Var);
    }

    public static final void h(yb0 yb0Var) {
        e(yb0Var);
    }
}
