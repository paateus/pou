package defpackage;

import defpackage.f92;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public abstract class ix2 {

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class a extends t71 implements nm0 {
        public final /* synthetic */ e12 i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(e12 e12Var) {
            super(1);
            this.i = e12Var;
        }

        public final void a(i31 i31Var) {
            i31Var.getClass();
            this.i.a = i31Var;
        }

        @Override // defpackage.nm0
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a((i31) obj);
            return j03.a;
        }
    }

    public static final boolean b(y82 y82Var) {
        return (y82Var.getKind() instanceof ex1) || y82Var.getKind() == f92.b.a;
    }

    public static final i31 c(v21 v21Var, Object obj, l92 l92Var) {
        v21Var.getClass();
        l92Var.getClass();
        e12 e12Var = new e12();
        new o41(v21Var, new a(e12Var)).p(l92Var, obj);
        Object obj2 = e12Var.a;
        if (obj2 != null) {
            return (i31) obj2;
        }
        vz0.l("result");
        return null;
    }
}
