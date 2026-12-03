package defpackage;

import defpackage.js2;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public abstract class c92 {

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class a extends t71 implements nm0 {
        public static final a i = new a();

        public a() {
            super(1);
        }

        public final void a(ot otVar) {
            otVar.getClass();
        }

        @Override // defpackage.nm0
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a((ot) obj);
            return j03.a;
        }
    }

    public static final y82 a(String str, ex1 ex1Var) {
        str.getClass();
        ex1Var.getClass();
        if (!es2.f0(str)) {
            return hx1.a(str, ex1Var);
        }
        kn.a("Blank serial names are prohibited");
        return null;
    }

    public static final y82 b(String str, y82[] y82VarArr, nm0 nm0Var) {
        str.getClass();
        y82VarArr.getClass();
        nm0Var.getClass();
        if (es2.f0(str)) {
            kn.a("Blank serial names are prohibited");
            return null;
        }
        ot otVar = new ot(str);
        nm0Var.invoke(otVar);
        return new a92(str, js2.a.a, otVar.f().size(), oj.k0(y82VarArr), otVar);
    }

    public static final y82 c(String str, f92 f92Var, y82[] y82VarArr, nm0 nm0Var) {
        str.getClass();
        f92Var.getClass();
        y82VarArr.getClass();
        nm0Var.getClass();
        if (es2.f0(str)) {
            kn.a("Blank serial names are prohibited");
            return null;
        }
        if (vz0.a(f92Var, js2.a.a)) {
            kn.a("For StructureKind.CLASS please use 'buildClassSerialDescriptor' instead");
            return null;
        }
        ot otVar = new ot(str);
        nm0Var.invoke(otVar);
        return new a92(str, f92Var, otVar.f().size(), oj.k0(y82VarArr), otVar);
    }

    public static /* synthetic */ y82 d(String str, f92 f92Var, y82[] y82VarArr, nm0 nm0Var, int i, Object obj) {
        if ((i & 8) != 0) {
            nm0Var = a.i;
        }
        return c(str, f92Var, y82VarArr, nm0Var);
    }
}
