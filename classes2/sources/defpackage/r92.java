package defpackage;

import java.util.List;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public abstract class r92 {
    public static final q92 a = fp.a(c.i);
    public static final q92 b = fp.a(d.i);
    public static final qo1 c = fp.b(a.i);
    public static final qo1 d = fp.b(b.i);

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class a extends t71 implements bn0 {
        public static final a i = new a();

        public a() {
            super(2);
        }

        @Override // defpackage.bn0
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final y61 invoke(l61 l61Var, List list) {
            l61Var.getClass();
            list.getClass();
            List listE = s92.e(v92.a(), list, true);
            listE.getClass();
            return s92.a(l61Var, list, listE);
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class b extends t71 implements bn0 {
        public static final b i = new b();

        public b() {
            super(2);
        }

        @Override // defpackage.bn0
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final y61 invoke(l61 l61Var, List list) {
            y61 y61VarS;
            l61Var.getClass();
            list.getClass();
            List listE = s92.e(v92.a(), list, true);
            listE.getClass();
            y61 y61VarA = s92.a(l61Var, list, listE);
            if (y61VarA == null || (y61VarS = co.s(y61VarA)) == null) {
                return null;
            }
            return y61VarS;
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class c extends t71 implements nm0 {
        public static final c i = new c();

        public c() {
            super(1);
        }

        @Override // defpackage.nm0
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final y61 invoke(l61 l61Var) {
            l61Var.getClass();
            return s92.c(l61Var);
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class d extends t71 implements nm0 {
        public static final d i = new d();

        public d() {
            super(1);
        }

        @Override // defpackage.nm0
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final y61 invoke(l61 l61Var) {
            y61 y61VarS;
            l61Var.getClass();
            y61 y61VarC = s92.c(l61Var);
            if (y61VarC == null || (y61VarS = co.s(y61VarC)) == null) {
                return null;
            }
            return y61VarS;
        }
    }

    public static final y61 a(l61 l61Var, boolean z) {
        l61Var.getClass();
        if (z) {
            return b.a(l61Var);
        }
        y61 y61VarA = a.a(l61Var);
        if (y61VarA != null) {
            return y61VarA;
        }
        return null;
    }

    public static final Object b(l61 l61Var, List list, boolean z) {
        l61Var.getClass();
        list.getClass();
        return !z ? c.a(l61Var, list) : d.a(l61Var, list);
    }
}
