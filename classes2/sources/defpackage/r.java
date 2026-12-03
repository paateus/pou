package defpackage;

import com.unity3d.services.UnityAdsConstants;
import defpackage.f92;
import defpackage.js2;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public abstract class r extends ui1 implements e31 {
    public final v21 c;
    public final i31 d;
    public final a31 e;

    public r(v21 v21Var, i31 i31Var) {
        this.c = v21Var;
        this.d = i31Var;
        this.e = d().e();
    }

    @Override // defpackage.ui1
    public String Z(String str, String str2) {
        str.getClass();
        str2.getClass();
        return str2;
    }

    @Override // defpackage.w40, defpackage.xx
    public u92 a() {
        return d().a();
    }

    public void b(y82 y82Var) {
        y82Var.getClass();
    }

    @Override // defpackage.w40
    public xx c(y82 y82Var) {
        y82Var.getClass();
        i31 i31VarF0 = f0();
        f92 kind = y82Var.getKind();
        if (vz0.a(kind, js2.b.a) ? true : kind instanceof ws1) {
            v21 v21VarD = d();
            if (i31VarF0 instanceof w21) {
                return new p41(v21VarD, (w21) i31VarF0);
            }
            throw r31.e(-1, "Expected " + g12.b(w21.class) + " as the serialized body of " + y82Var.a() + ", but had " + g12.b(i31VarF0.getClass()));
        }
        if (!vz0.a(kind, js2.c.a)) {
            v21 v21VarD2 = d();
            if (i31VarF0 instanceof b41) {
                return new n41(v21VarD2, (b41) i31VarF0, null, null, 12, null);
            }
            throw r31.e(-1, "Expected " + g12.b(b41.class) + " as the serialized body of " + y82Var.a() + ", but had " + g12.b(i31VarF0.getClass()));
        }
        v21 v21VarD3 = d();
        y82 y82VarA = bb3.a(y82Var.h(0), v21VarD3.a());
        f92 kind2 = y82VarA.getKind();
        if ((kind2 instanceof ex1) || vz0.a(kind2, f92.b.a)) {
            v21 v21VarD4 = d();
            if (i31VarF0 instanceof b41) {
                return new r41(v21VarD4, (b41) i31VarF0);
            }
            throw r31.e(-1, "Expected " + g12.b(b41.class) + " as the serialized body of " + y82Var.a() + ", but had " + g12.b(i31VarF0.getClass()));
        }
        if (!v21VarD3.e().b()) {
            throw r31.d(y82VarA);
        }
        v21 v21VarD5 = d();
        if (i31VarF0 instanceof w21) {
            return new p41(v21VarD5, (w21) i31VarF0);
        }
        throw r31.e(-1, "Expected " + g12.b(w21.class) + " as the serialized body of " + y82Var.a() + ", but had " + g12.b(i31VarF0.getClass()));
    }

    @Override // defpackage.e31
    public v21 d() {
        return this.c;
    }

    public final v31 d0(f41 f41Var, String str) {
        v31 v31Var = f41Var instanceof v31 ? (v31) f41Var : null;
        if (v31Var != null) {
            return v31Var;
        }
        throw r31.e(-1, "Unexpected 'null' when " + str + " was expected");
    }

    public abstract i31 e0(String str);

    public final i31 f0() {
        i31 i31VarE0;
        String str = (String) U();
        return (str == null || (i31VarE0 = e0(str)) == null) ? s0() : i31VarE0;
    }

    @Override // defpackage.iu2
    /* renamed from: g0, reason: merged with bridge method [inline-methods] */
    public boolean J(String str) {
        str.getClass();
        f41 f41VarR0 = r0(str);
        if (!d().e().l() && d0(f41VarR0, "boolean").e()) {
            throw r31.f(-1, "Boolean literal for key '" + str + "' should be unquoted.\nUse 'isLenient = true' in 'Json {}` builder to accept non-compliant JSON.", f0().toString());
        }
        try {
            Boolean boolE = k31.e(f41VarR0);
            if (boolE != null) {
                return boolE.booleanValue();
            }
            throw new IllegalArgumentException();
        } catch (IllegalArgumentException unused) {
            t0("boolean");
            jb4.a();
            return false;
        }
    }

    @Override // defpackage.iu2
    /* renamed from: h0, reason: merged with bridge method [inline-methods] */
    public byte K(String str) {
        str.getClass();
        try {
            int iJ = k31.j(r0(str));
            Byte bValueOf = (-128 > iJ || iJ > 127) ? null : Byte.valueOf((byte) iJ);
            if (bValueOf != null) {
                return bValueOf.byteValue();
            }
            t0("byte");
            throw new l71();
        } catch (IllegalArgumentException unused) {
            t0("byte");
            jb4.a();
            return (byte) 0;
        }
    }

    @Override // defpackage.iu2
    /* renamed from: i0, reason: merged with bridge method [inline-methods] */
    public char L(String str) {
        str.getClass();
        try {
            return hs2.e1(r0(str).d());
        } catch (IllegalArgumentException unused) {
            this.t0("char");
            jb4.a();
            return (char) 0;
        }
    }

    @Override // defpackage.e31
    public i31 j() {
        return f0();
    }

    @Override // defpackage.iu2
    /* renamed from: j0, reason: merged with bridge method [inline-methods] */
    public double M(String str) {
        str.getClass();
        try {
            double dG = k31.g(r0(str));
            if (d().e().a()) {
                return dG;
            }
            if (Double.isInfinite(dG) || Double.isNaN(dG)) {
                throw r31.a(Double.valueOf(dG), str, f0().toString());
            }
            return dG;
        } catch (IllegalArgumentException unused) {
            t0("double");
            jb4.a();
            return 0.0d;
        }
    }

    @Override // defpackage.iu2
    /* renamed from: k0, reason: merged with bridge method [inline-methods] */
    public int N(String str, y82 y82Var) {
        str.getClass();
        y82Var.getClass();
        return y31.f(y82Var, d(), r0(str).d(), null, 4, null);
    }

    @Override // defpackage.iu2
    /* renamed from: l0, reason: merged with bridge method [inline-methods] */
    public float O(String str) {
        str.getClass();
        try {
            float fI = k31.i(r0(str));
            if (d().e().a()) {
                return fI;
            }
            if (Float.isInfinite(fI) || Float.isNaN(fI)) {
                throw r31.a(Float.valueOf(fI), str, f0().toString());
            }
            return fI;
        } catch (IllegalArgumentException unused) {
            t0("float");
            jb4.a();
            return UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
        }
    }

    @Override // defpackage.iu2
    /* renamed from: m0, reason: merged with bridge method [inline-methods] */
    public w40 P(String str, y82 y82Var) {
        str.getClass();
        y82Var.getClass();
        return gr2.a(y82Var) ? new f31(new lr2(r0(str).d()), d()) : super.P(str, y82Var);
    }

    @Override // defpackage.iu2
    /* renamed from: n0, reason: merged with bridge method [inline-methods] */
    public int Q(String str) {
        str.getClass();
        try {
            return k31.j(r0(str));
        } catch (IllegalArgumentException unused) {
            this.t0("int");
            jb4.a();
            return 0;
        }
    }

    @Override // defpackage.iu2
    /* renamed from: o0, reason: merged with bridge method [inline-methods] */
    public long R(String str) {
        str.getClass();
        try {
            return k31.m(r0(str));
        } catch (IllegalArgumentException unused) {
            this.t0("long");
            jb4.a();
            return 0L;
        }
    }

    @Override // defpackage.iu2
    /* renamed from: p0, reason: merged with bridge method [inline-methods] */
    public short S(String str) {
        str.getClass();
        try {
            int iJ = k31.j(r0(str));
            Short shValueOf = (-32768 > iJ || iJ > 32767) ? null : Short.valueOf((short) iJ);
            if (shValueOf != null) {
                return shValueOf.shortValue();
            }
            t0("short");
            throw new l71();
        } catch (IllegalArgumentException unused) {
            t0("short");
            jb4.a();
            return (short) 0;
        }
    }

    @Override // defpackage.iu2
    /* renamed from: q0, reason: merged with bridge method [inline-methods] */
    public String T(String str) {
        str.getClass();
        f41 f41VarR0 = r0(str);
        if (d().e().l() || d0(f41VarR0, "string").e()) {
            if (f41VarR0 instanceof z31) {
                throw r31.f(-1, "Unexpected 'null' value instead of string literal", f0().toString());
            }
            return f41VarR0.d();
        }
        throw r31.f(-1, "String literal for key '" + str + "' should be quoted.\nUse 'isLenient = true' in 'Json {}` builder to accept non-compliant JSON.", f0().toString());
    }

    @Override // defpackage.iu2, defpackage.w40
    public Object r(b60 b60Var) {
        b60Var.getClass();
        return xs1.d(this, b60Var);
    }

    public final f41 r0(String str) {
        str.getClass();
        i31 i31VarE0 = e0(str);
        f41 f41Var = i31VarE0 instanceof f41 ? (f41) i31VarE0 : null;
        if (f41Var != null) {
            return f41Var;
        }
        throw r31.f(-1, "Expected JsonPrimitive at " + str + ", found " + i31VarE0, f0().toString());
    }

    public abstract i31 s0();

    public final Void t0(String str) {
        throw r31.f(-1, "Failed to parse '" + str + '\'', f0().toString());
    }

    @Override // defpackage.iu2, defpackage.w40
    public boolean x() {
        return !(f0() instanceof z31);
    }

    public /* synthetic */ r(v21 v21Var, i31 i31Var, d50 d50Var) {
        this(v21Var, i31Var);
    }
}
