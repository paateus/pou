package defpackage;

import defpackage.f92;
import defpackage.js2;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public abstract class s extends vi1 implements o31 {
    public final v21 b;
    public final nm0 c;
    public final a31 d;
    public String e;

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class a extends t71 implements nm0 {
        public a() {
            super(1);
        }

        public final void a(i31 i31Var) {
            i31Var.getClass();
            s sVar = s.this;
            sVar.s0(s.e0(sVar), i31Var);
        }

        @Override // defpackage.nm0
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a((i31) obj);
            return j03.a;
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class b extends k {
        public final u92 a;
        public final /* synthetic */ String c;

        public b(String str) {
            this.c = str;
            this.a = s.this.d().a();
        }

        @Override // defpackage.k, defpackage.yb0
        public void A(long j) {
            K(w.a(lz2.c(j), 10));
        }

        public final void K(String str) {
            str.getClass();
            s.this.s0(this.c, new v31(str, false));
        }

        @Override // defpackage.yb0
        public u92 a() {
            return this.a;
        }

        @Override // defpackage.k, defpackage.yb0
        public void h(short s) {
            K(rz2.f(rz2.c(s)));
        }

        @Override // defpackage.k, defpackage.yb0
        public void k(byte b) {
            K(xy2.f(xy2.c(b)));
        }

        @Override // defpackage.k, defpackage.yb0
        public void w(int i) {
            K(Long.toString(gz2.c(i) & 4294967295L, 10));
        }
    }

    public s(v21 v21Var, nm0 nm0Var) {
        this.b = v21Var;
        this.c = nm0Var;
        this.d = v21Var.e();
    }

    public static final /* synthetic */ String e0(s sVar) {
        return (String) sVar.V();
    }

    @Override // defpackage.o31
    public void D(i31 i31Var) {
        i31Var.getClass();
        p(m31.a, i31Var);
    }

    @Override // defpackage.ju2
    public void U(y82 y82Var) {
        y82Var.getClass();
        this.c.invoke(r0());
    }

    @Override // defpackage.yb0
    public final u92 a() {
        return this.b.a();
    }

    @Override // defpackage.vi1
    public String a0(String str, String str2) {
        str.getClass();
        str2.getClass();
        return str2;
    }

    @Override // defpackage.yb0
    public yx c(y82 y82Var) {
        s o41Var;
        y82Var.getClass();
        nm0 aVar = W() == null ? this.c : new a();
        f92 kind = y82Var.getKind();
        if (vz0.a(kind, js2.b.a) ? true : kind instanceof ws1) {
            o41Var = new q41(this.b, aVar);
        } else {
            boolean zA = vz0.a(kind, js2.c.a);
            v21 v21Var = this.b;
            if (zA) {
                y82 y82VarA = bb3.a(y82Var.h(0), v21Var.a());
                f92 kind2 = y82VarA.getKind();
                if ((kind2 instanceof ex1) || vz0.a(kind2, f92.b.a)) {
                    o41Var = new s41(this.b, aVar);
                } else {
                    if (!v21Var.e().b()) {
                        throw r31.d(y82VarA);
                    }
                    o41Var = new q41(this.b, aVar);
                }
            } else {
                o41Var = new o41(v21Var, aVar);
            }
        }
        String str = this.e;
        if (str != null) {
            str.getClass();
            o41Var.s0(str, k31.c(y82Var.a()));
            this.e = null;
        }
        return o41Var;
    }

    @Override // defpackage.o31
    public final v21 d() {
        return this.b;
    }

    @Override // defpackage.yx
    public boolean e(y82 y82Var, int i) {
        y82Var.getClass();
        return this.d.e();
    }

    @Override // defpackage.yb0
    public void f() {
        String str = (String) W();
        if (str == null) {
            this.c.invoke(z31.c);
        } else {
            o0(str);
        }
    }

    @Override // defpackage.ju2
    /* renamed from: f0, reason: merged with bridge method [inline-methods] */
    public void J(String str, boolean z) {
        str.getClass();
        s0(str, k31.a(Boolean.valueOf(z)));
    }

    @Override // defpackage.ju2
    /* renamed from: g0, reason: merged with bridge method [inline-methods] */
    public void K(String str, byte b2) {
        str.getClass();
        s0(str, k31.b(Byte.valueOf(b2)));
    }

    @Override // defpackage.ju2
    /* renamed from: h0, reason: merged with bridge method [inline-methods] */
    public void L(String str, char c) {
        str.getClass();
        s0(str, k31.c(String.valueOf(c)));
    }

    @Override // defpackage.ju2
    /* renamed from: i0, reason: merged with bridge method [inline-methods] */
    public void M(String str, double d) {
        str.getClass();
        s0(str, k31.b(Double.valueOf(d)));
        if (this.d.a()) {
            return;
        }
        if (Double.isInfinite(d) || Double.isNaN(d)) {
            throw r31.c(Double.valueOf(d), str, r0().toString());
        }
    }

    @Override // defpackage.ju2
    /* renamed from: j0, reason: merged with bridge method [inline-methods] */
    public void N(String str, y82 y82Var, int i) {
        str.getClass();
        y82Var.getClass();
        s0(str, k31.c(y82Var.f(i)));
    }

    @Override // defpackage.ju2
    /* renamed from: k0, reason: merged with bridge method [inline-methods] */
    public void O(String str, float f) {
        str.getClass();
        s0(str, k31.b(Float.valueOf(f)));
        if (this.d.a()) {
            return;
        }
        if (Float.isInfinite(f) || Float.isNaN(f)) {
            throw r31.c(Float.valueOf(f), str, r0().toString());
        }
    }

    @Override // defpackage.ju2
    /* renamed from: l0, reason: merged with bridge method [inline-methods] */
    public yb0 P(String str, y82 y82Var) {
        str.getClass();
        y82Var.getClass();
        return gr2.a(y82Var) ? new b(str) : super.P(str, y82Var);
    }

    @Override // defpackage.ju2
    /* renamed from: m0, reason: merged with bridge method [inline-methods] */
    public void Q(String str, int i) {
        str.getClass();
        s0(str, k31.b(Integer.valueOf(i)));
    }

    @Override // defpackage.ju2
    /* renamed from: n0, reason: merged with bridge method [inline-methods] */
    public void R(String str, long j) {
        str.getClass();
        s0(str, k31.b(Long.valueOf(j)));
    }

    public void o0(String str) {
        str.getClass();
        s0(str, z31.c);
    }

    @Override // defpackage.ju2, defpackage.yb0
    public void p(l92 l92Var, Object obj) {
        l92Var.getClass();
        if (W() == null && ix2.b(bb3.a(l92Var.getDescriptor(), a()))) {
            h41 h41Var = new h41(this.b, this.c);
            h41Var.p(l92Var, obj);
            h41Var.U(l92Var.getDescriptor());
        } else {
            if (!(l92Var instanceof f0) || d().e().k()) {
                l92Var.serialize(this, obj);
                return;
            }
            f0 f0Var = (f0) l92Var;
            String strC = xs1.c(l92Var.getDescriptor(), d());
            obj.getClass();
            l92 l92VarB = zs1.b(f0Var, this, obj);
            xs1.f(f0Var, l92VarB, strC);
            xs1.b(l92VarB.getDescriptor().getKind());
            this.e = strC;
            l92VarB.serialize(this, obj);
        }
    }

    @Override // defpackage.ju2
    /* renamed from: p0, reason: merged with bridge method [inline-methods] */
    public void S(String str, short s) {
        str.getClass();
        s0(str, k31.b(Short.valueOf(s)));
    }

    @Override // defpackage.ju2
    /* renamed from: q0, reason: merged with bridge method [inline-methods] */
    public void T(String str, String str2) {
        str.getClass();
        str2.getClass();
        s0(str, k31.c(str2));
    }

    public abstract i31 r0();

    public abstract void s0(String str, i31 i31Var);

    @Override // defpackage.yb0
    public void s() {
    }

    public /* synthetic */ s(v21 v21Var, nm0 nm0Var, d50 d50Var) {
        this(v21Var, nm0Var);
    }
}
