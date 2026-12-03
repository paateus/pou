package ads_mobile_sdk;

import android.os.SystemClock;
import com.google.android.libraries.ads.mobile.sdk.common.ResponseInfo;
import defpackage.d94;
import defpackage.ja4;
import defpackage.ng1;
import java.util.concurrent.CancellationException;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class e33 implements defpackage.hp3, defpackage.xo3 {
    public final o20 a;
    public final d94 b;
    public final ex0 c;
    public wy2 d;
    public final ng1 e;
    public b21 f;
    public defpackage.dx g;
    public defpackage.dx h;
    public boolean i;
    public boolean j;
    public boolean k;
    public long l;
    public long m;
    public long n;
    public long o;
    public long p;

    public e33(o20 o20Var, d94 d94Var, ex0 ex0Var) {
        o20Var.getClass();
        d94Var.getClass();
        ex0Var.getClass();
        this.a = o20Var;
        this.b = d94Var;
        this.c = ex0Var;
        this.e = tg1.b(false, 1, (Object) null);
        defpackage.dx dxVarB = j21.b((b21) null, 1, (Object) null);
        dxVarB.a();
        this.g = dxVarB;
        defpackage.dx dxVarB2 = j21.b((b21) null, 1, (Object) null);
        dxVarB2.a();
        this.h = dxVarB2;
        a aVar = s80.b;
        this.l = aVar.c();
        this.m = aVar.c();
        this.n = aVar.c();
        this.o = ex0Var.B();
        this.p = ex0Var.D();
    }

    /* JADX WARN: Removed duplicated region for block: B:106:0x00ab A[EXC_TOP_SPLITTER, PHI: r12 r13
      0x00ab: PHI (r12v38 ads_mobile_sdk.e33) = (r12v17 ads_mobile_sdk.e33), (r12v40 ads_mobile_sdk.e33) binds: [B:45:0x008f, B:50:0x00a7] A[DONT_GENERATE, DONT_INLINE]
      0x00ab: PHI (r13v21 ng1) = (r13v6 ng1), (r13v24 ng1) binds: [B:45:0x008f, B:50:0x00a7] A[DONT_GENERATE, DONT_INLINE], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:110:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:111:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:49:0x009b A[Catch: CancellationException -> 0x003d, dz2 -> 0x0040, PHI: r12
      0x009b: PHI (r12v40 ads_mobile_sdk.e33) = (r12v0 ads_mobile_sdk.e33), (r12v26 ads_mobile_sdk.e33), (r12v41 ads_mobile_sdk.e33) binds: [B:48:0x0098, B:86:0x015f, B:14:0x0038] A[DONT_GENERATE, DONT_INLINE], TRY_ENTER, TRY_LEAVE, TryCatch #7 {dz2 -> 0x0040, CancellationException -> 0x003d, blocks: (B:14:0x0038, B:49:0x009b, B:56:0x00bc, B:58:0x00c1, B:60:0x00c4, B:63:0x00d8, B:65:0x00dc, B:66:0x00e0, B:69:0x00f4, B:85:0x0152, B:92:0x0168, B:93:0x016b, B:38:0x007b, B:41:0x0082, B:52:0x00ab), top: B:108:0x0028, inners: #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00b9  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00bb  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00c1 A[Catch: CancellationException -> 0x003d, dz2 -> 0x0040, TryCatch #7 {dz2 -> 0x0040, CancellationException -> 0x003d, blocks: (B:14:0x0038, B:49:0x009b, B:56:0x00bc, B:58:0x00c1, B:60:0x00c4, B:63:0x00d8, B:65:0x00dc, B:66:0x00e0, B:69:0x00f4, B:85:0x0152, B:92:0x0168, B:93:0x016b, B:38:0x007b, B:41:0x0082, B:52:0x00ab), top: B:108:0x0028, inners: #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00c4 A[Catch: CancellationException -> 0x003d, dz2 -> 0x0040, TryCatch #7 {dz2 -> 0x0040, CancellationException -> 0x003d, blocks: (B:14:0x0038, B:49:0x009b, B:56:0x00bc, B:58:0x00c1, B:60:0x00c4, B:63:0x00d8, B:65:0x00dc, B:66:0x00e0, B:69:0x00f4, B:85:0x0152, B:92:0x0168, B:93:0x016b, B:38:0x007b, B:41:0x0082, B:52:0x00ab), top: B:108:0x0028, inners: #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00dc A[Catch: CancellationException -> 0x003d, dz2 -> 0x0040, TryCatch #7 {dz2 -> 0x0040, CancellationException -> 0x003d, blocks: (B:14:0x0038, B:49:0x009b, B:56:0x00bc, B:58:0x00c1, B:60:0x00c4, B:63:0x00d8, B:65:0x00dc, B:66:0x00e0, B:69:0x00f4, B:85:0x0152, B:92:0x0168, B:93:0x016b, B:38:0x007b, B:41:0x0082, B:52:0x00ab), top: B:108:0x0028, inners: #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00f2  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00f4 A[Catch: CancellationException -> 0x003d, dz2 -> 0x0040, PHI: r12 r13
      0x00f4: PHI (r12v35 ads_mobile_sdk.e33) = (r12v19 ads_mobile_sdk.e33), (r12v37 ads_mobile_sdk.e33) binds: [B:38:0x007b, B:67:0x00f0] A[DONT_GENERATE, DONT_INLINE]
      0x00f4: PHI (r13v13 java.lang.Object) = (r13v1 java.lang.Object), (r13v19 java.lang.Object) binds: [B:38:0x007b, B:67:0x00f0] A[DONT_GENERATE, DONT_INLINE], TRY_LEAVE, TryCatch #7 {dz2 -> 0x0040, CancellationException -> 0x003d, blocks: (B:14:0x0038, B:49:0x009b, B:56:0x00bc, B:58:0x00c1, B:60:0x00c4, B:63:0x00d8, B:65:0x00dc, B:66:0x00e0, B:69:0x00f4, B:85:0x0152, B:92:0x0168, B:93:0x016b, B:38:0x007b, B:41:0x0082, B:52:0x00ab), top: B:108:0x0028, inners: #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0117  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x012e  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0016  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x013b A[Catch: CancellationException -> 0x0063, dz2 -> 0x0066, TryCatch #6 {dz2 -> 0x0066, CancellationException -> 0x0063, blocks: (B:73:0x011a, B:78:0x0134, B:80:0x013b, B:81:0x013f, B:89:0x0163, B:90:0x0166, B:28:0x005e, B:35:0x0071), top: B:108:0x0028 }] */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0151  */
    /* JADX WARN: Type inference failed for: r2v0, types: [int] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:86:0x015f -> B:49:0x009b). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object a(e33 e33Var, r10 r10Var) {
        k23 k23Var;
        e33 e33Var2;
        rk1 rk1Var;
        o23 o23Var;
        rk1 rk1Var2;
        n23 n23Var;
        ng1 ng1Var;
        ResponseInfo responseInfo;
        ja4 ja4Var;
        ng1 ng1Var2;
        ja4 ja4Var2;
        wy2 wy2Var;
        ng1 ng1Var3;
        m23 m23Var;
        wy2 wy2Var2;
        e33Var.getClass();
        if (r10Var instanceof k23) {
            k23Var = (k23) r10Var;
            int i = k23Var.g;
            if ((i & Integer.MIN_VALUE) != 0) {
                k23Var.g = i - Integer.MIN_VALUE;
            } else {
                k23Var = new k23(e33Var, r10Var);
            }
        }
        Object objG = k23Var.e;
        Object objF = xz0.f();
        ?? r2 = k23Var.g;
        try {
            try {
                try {
                } catch (dz2 e) {
                    e = e;
                    e33Var2 = r2;
                    rk1Var2 = rk1.b;
                    n23Var = new n23(e33Var2, e, null);
                    k23Var.a = null;
                    k23Var.b = null;
                    k23Var.c = null;
                    k23Var.d = null;
                    k23Var.g = 8;
                    if (zn.g(rk1Var2, n23Var, k23Var) == objF) {
                        return objF;
                    }
                    return j03.a;
                } catch (CancellationException e2) {
                    e = e2;
                    e33Var2 = r2;
                    rk1Var = rk1.b;
                    o23Var = new o23(e33Var2, e, null);
                    k23Var.a = null;
                    k23Var.b = null;
                    k23Var.c = null;
                    k23Var.d = null;
                    k23Var.g = 9;
                    if (zn.g(rk1Var, o23Var, k23Var) == objF) {
                        return objF;
                    }
                    return j03.a;
                }
            } catch (dz2 e3) {
                e33Var2 = e33Var;
                e = e3;
                rk1Var2 = rk1.b;
                n23Var = new n23(e33Var2, e, null);
                k23Var.a = null;
                k23Var.b = null;
                k23Var.c = null;
                k23Var.d = null;
                k23Var.g = 8;
                if (zn.g(rk1Var2, n23Var, k23Var) == objF) {
                }
                return j03.a;
            } catch (CancellationException e4) {
                e33Var2 = e33Var;
                e = e4;
                rk1Var = rk1.b;
                o23Var = new o23(e33Var2, e, null);
                k23Var.a = null;
                k23Var.b = null;
                k23Var.c = null;
                k23Var.d = null;
                k23Var.g = 9;
                if (zn.g(rk1Var, o23Var, k23Var) == objF) {
                }
                return j03.a;
            }
        } catch (dz2 e5) {
            e = e5;
            rk1Var2 = rk1.b;
            n23Var = new n23(e33Var2, e, null);
            k23Var.a = null;
            k23Var.b = null;
            k23Var.c = null;
            k23Var.d = null;
            k23Var.g = 8;
            if (zn.g(rk1Var2, n23Var, k23Var) == objF) {
            }
            return j03.a;
        } catch (CancellationException e6) {
            e = e6;
            rk1Var = rk1.b;
            o23Var = new o23(e33Var2, e, null);
            k23Var.a = null;
            k23Var.b = null;
            k23Var.c = null;
            k23Var.d = null;
            k23Var.g = 9;
            if (zn.g(rk1Var, o23Var, k23Var) == objF) {
            }
            return j03.a;
        }
        switch (r2) {
            case 0:
                n32.b(objG);
                ng1Var = e33Var.e;
                k23Var.a = e33Var;
                k23Var.b = ng1Var;
                k23Var.g = 1;
                if (ng1Var.c(null, k23Var) != objF) {
                    try {
                        if (!(s80.o(e33Var.o, s80.b.c()) > 0)) {
                            return j03.a;
                        }
                        l23 l23Var = new l23(e33Var, null);
                        k23Var.a = e33Var;
                        k23Var.b = null;
                        k23Var.g = 2;
                        if (e33Var.a((nm0) l23Var, (r10) k23Var) != objF) {
                            wy2Var2 = e33Var.d;
                            if (wy2Var2 == null) {
                                vz0.l("adLoader");
                                wy2Var2 = null;
                            }
                            k23Var.a = e33Var;
                            k23Var.g = 3;
                            objG = zn.g(wy2Var2.p, new iy2(wy2Var2, null), k23Var);
                            if (objG == objF) {
                                defpackage.lo1 lo1Var = (defpackage.lo1) objG;
                                ja4 ja4Var3 = (ja4) lo1Var.a();
                                ResponseInfo responseInfo2 = (ResponseInfo) lo1Var.b();
                                m23Var = new m23(e33Var, null);
                                k23Var.a = e33Var;
                                k23Var.b = ja4Var3;
                                k23Var.c = responseInfo2;
                                k23Var.g = 4;
                                if (e33Var.a((nm0) m23Var, (r10) k23Var) != objF) {
                                    e33Var2 = e33Var;
                                    ja4Var = ja4Var3;
                                    responseInfo = responseInfo2;
                                    ng1Var3 = e33Var2.e;
                                    k23Var.a = e33Var2;
                                    k23Var.b = ja4Var;
                                    k23Var.c = responseInfo;
                                    k23Var.d = ng1Var3;
                                    k23Var.g = 5;
                                    if (ng1Var3.c(null, k23Var) != objF) {
                                        ja4Var2 = ja4Var;
                                        ng1Var2 = ng1Var3;
                                        try {
                                            e33Var2.k = false;
                                            j03 j03Var = j03.a;
                                            ng1Var.b(null);
                                            wy2Var = e33Var2.d;
                                            if (wy2Var == null) {
                                                vz0.l("adLoader");
                                                wy2Var = null;
                                            }
                                            k23Var.a = e33Var2;
                                            k23Var.b = ja4Var2;
                                            k23Var.c = null;
                                            k23Var.d = null;
                                            k23Var.g = 6;
                                            if (wy2Var.a(ja4Var2, responseInfo, (r10) k23Var) != objF) {
                                                e33Var = e33Var2;
                                                k23Var.a = e33Var;
                                                k23Var.b = null;
                                                k23Var.g = 7;
                                                if (e33Var.d(ja4Var2 instanceof q01, k23Var) != objF) {
                                                    ng1Var = e33Var.e;
                                                    k23Var.a = e33Var;
                                                    k23Var.b = ng1Var;
                                                    k23Var.g = 1;
                                                    if (ng1Var.c(null, k23Var) != objF) {
                                                    }
                                                }
                                            }
                                        } catch (Throwable th) {
                                            throw th;
                                        }
                                    }
                                }
                            }
                        }
                    } finally {
                        ng1Var.b(null);
                    }
                }
                return objF;
            case 1:
                ng1 ng1Var4 = (ng1) k23Var.b;
                e33 e33Var3 = k23Var.a;
                n32.b(objG);
                ng1Var = ng1Var4;
                e33Var = e33Var3;
                if (!(s80.o(e33Var.o, s80.b.c()) > 0)) {
                }
                break;
            case 2:
                e33Var = k23Var.a;
                n32.b(objG);
                wy2Var2 = e33Var.d;
                if (wy2Var2 == null) {
                }
                k23Var.a = e33Var;
                k23Var.g = 3;
                objG = zn.g(wy2Var2.p, new iy2(wy2Var2, null), k23Var);
                if (objG == objF) {
                }
                return objF;
            case 3:
                e33Var = k23Var.a;
                n32.b(objG);
                defpackage.lo1 lo1Var2 = (defpackage.lo1) objG;
                ja4 ja4Var32 = (ja4) lo1Var2.a();
                ResponseInfo responseInfo22 = (ResponseInfo) lo1Var2.b();
                m23Var = new m23(e33Var, null);
                k23Var.a = e33Var;
                k23Var.b = ja4Var32;
                k23Var.c = responseInfo22;
                k23Var.g = 4;
                if (e33Var.a((nm0) m23Var, (r10) k23Var) != objF) {
                }
                return objF;
            case 4:
                ResponseInfo responseInfo3 = k23Var.c;
                ja4 ja4Var4 = (ja4) k23Var.b;
                e33Var2 = k23Var.a;
                n32.b(objG);
                responseInfo = responseInfo3;
                ja4Var = ja4Var4;
                ng1Var3 = e33Var2.e;
                k23Var.a = e33Var2;
                k23Var.b = ja4Var;
                k23Var.c = responseInfo;
                k23Var.d = ng1Var3;
                k23Var.g = 5;
                if (ng1Var3.c(null, k23Var) != objF) {
                }
                return objF;
            case 5:
                ng1Var2 = k23Var.d;
                responseInfo = k23Var.c;
                ja4Var2 = (ja4) k23Var.b;
                e33Var2 = k23Var.a;
                n32.b(objG);
                e33Var2.k = false;
                j03 j03Var2 = j03.a;
                ng1Var.b(null);
                wy2Var = e33Var2.d;
                if (wy2Var == null) {
                }
                k23Var.a = e33Var2;
                k23Var.b = ja4Var2;
                k23Var.c = null;
                k23Var.d = null;
                k23Var.g = 6;
                if (wy2Var.a(ja4Var2, responseInfo, (r10) k23Var) != objF) {
                }
                return objF;
            case 6:
                ja4 ja4Var5 = (ja4) k23Var.b;
                e33 e33Var4 = k23Var.a;
                n32.b(objG);
                ja4Var2 = ja4Var5;
                e33Var = e33Var4;
                k23Var.a = e33Var;
                k23Var.b = null;
                k23Var.g = 7;
                if (e33Var.d(ja4Var2 instanceof q01, k23Var) != objF) {
                }
                return objF;
            case 7:
                e33Var = k23Var.a;
                n32.b(objG);
                ng1Var = e33Var.e;
                k23Var.a = e33Var;
                k23Var.b = ng1Var;
                k23Var.g = 1;
                if (ng1Var.c(null, k23Var) != objF) {
                }
                return objF;
            case 8:
            case 9:
                n32.b(objG);
                return j03.a;
            default:
                t72.a("call to 'resume' before 'invoke' with coroutine");
                return null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.xo3
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(r10 r10Var) {
        q23 q23Var;
        e33 e33Var;
        ng1 ng1Var;
        if (r10Var instanceof q23) {
            q23Var = (q23) r10Var;
            int i = q23Var.e;
            if ((i & Integer.MIN_VALUE) != 0) {
                q23Var.e = i - Integer.MIN_VALUE;
            } else {
                q23Var = new q23(this, r10Var);
            }
        }
        Object obj = q23Var.c;
        Object objF = xz0.f();
        int i2 = q23Var.e;
        if (i2 == 0) {
            n32.b(obj);
            ng1 ng1Var2 = this.e;
            q23Var.a = this;
            q23Var.b = ng1Var2;
            q23Var.e = 1;
            if (ng1Var2.c(null, q23Var) == objF) {
                return objF;
            }
            e33Var = this;
            ng1Var = ng1Var2;
        } else {
            if (i2 != 1) {
                t72.a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ng1Var = q23Var.b;
            e33Var = q23Var.a;
            n32.b(obj);
        }
        try {
            e33Var.i = false;
            e33Var.j = false;
            e33Var.k = true;
            long jG = e33Var.g();
            e33Var.m = jG;
            e33Var.n = jG;
            e33Var.g.a();
            e33Var.h.a();
            ng1Var.b(null);
            return j03.a;
        } catch (Throwable th) {
            ng1Var.b(null);
            throw th;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.xo3
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(boolean z, r10 r10Var) {
        s23 s23Var;
        ng1 ng1Var;
        if (r10Var instanceof s23) {
            s23Var = (s23) r10Var;
            int i = s23Var.f;
            if ((i & Integer.MIN_VALUE) != 0) {
                s23Var.f = i - Integer.MIN_VALUE;
            } else {
                s23Var = new s23(this, r10Var);
            }
        }
        Object obj = s23Var.d;
        Object objF = xz0.f();
        int i2 = s23Var.f;
        if (i2 == 0) {
            n32.b(obj);
            ng1Var = this.e;
            s23Var.a = this;
            s23Var.b = ng1Var;
            s23Var.c = z;
            s23Var.f = 1;
            if (ng1Var.c(null, s23Var) == objF) {
                return objF;
            }
        } else {
            if (i2 != 1) {
                t72.a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            z = s23Var.c;
            ng1 ng1Var2 = s23Var.b;
            e33 e33Var = s23Var.a;
            n32.b(obj);
            ng1Var = ng1Var2;
            this = e33Var;
        }
        try {
            if (z) {
                this.i = false;
            } else {
                this.j = false;
            }
            if (!this.i && !this.j && !this.g.b()) {
                long jN = s80.N(this.g(), this.l);
                this.n = s80.O(this.n, jN);
                this.m = s80.O(this.m, jN);
                this.g.a();
            }
            j03 j03Var = j03.a;
            ng1Var.b(null);
            return j03Var;
        } catch (Throwable th) {
            ng1Var.b(null);
            throw th;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object d(boolean z, r10 r10Var) {
        j23 j23Var;
        ng1 ng1Var;
        if (r10Var instanceof j23) {
            j23Var = (j23) r10Var;
            int i = j23Var.f;
            if ((i & Integer.MIN_VALUE) != 0) {
                j23Var.f = i - Integer.MIN_VALUE;
            } else {
                j23Var = new j23(this, r10Var);
            }
        }
        Object obj = j23Var.d;
        Object objF = xz0.f();
        int i2 = j23Var.f;
        if (i2 == 0) {
            n32.b(obj);
            ng1Var = this.e;
            j23Var.a = this;
            j23Var.b = ng1Var;
            j23Var.c = z;
            j23Var.f = 1;
            if (ng1Var.c(null, j23Var) == objF) {
                return objF;
            }
        } else {
            if (i2 != 1) {
                t72.a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            z = j23Var.c;
            ng1 ng1Var2 = j23Var.b;
            e33 e33Var = j23Var.a;
            n32.b(obj);
            ng1Var = ng1Var2;
            this = e33Var;
        }
        try {
            long jG = this.g();
            ex0 ex0Var = this.c;
            ex0Var.getClass();
            if (!((Boolean) ex0Var.a("gads:proactive_banner_refresh:enabled", Boolean.FALSE, yr.b)).booleanValue() || s80.o(this.p, s80.b.c()) <= 0) {
                long jO = s80.O(jG, this.o);
                this.n = jO;
                this.m = jO;
            } else {
                if (z) {
                    this.m = s80.O(jG, this.p);
                } else {
                    long jN = s80.N(jG, this.n);
                    if (s80.o(jN, this.p) < 0) {
                        jG = s80.N(s80.O(jG, this.p), jN);
                    }
                    this.m = jG;
                }
                this.n = s80.N(s80.O(this.m, this.o), this.p);
            }
            j03 j03Var = j03.a;
            ng1Var.b(null);
            return j03Var;
        } catch (Throwable th) {
            ng1Var.b(null);
            throw th;
        }
    }

    public final long g() {
        a aVar = s80.b;
        this.b.getClass();
        return u80.t(SystemClock.elapsedRealtime(), defpackage.w80.d);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object s(r10 r10Var) {
        i23 i23Var;
        ng1 ng1Var;
        if (r10Var instanceof i23) {
            i23Var = (i23) r10Var;
            int i = i23Var.e;
            if ((i & Integer.MIN_VALUE) != 0) {
                i23Var.e = i - Integer.MIN_VALUE;
            } else {
                i23Var = new i23(this, r10Var);
            }
        }
        Object obj = i23Var.c;
        Object objF = xz0.f();
        int i2 = i23Var.e;
        if (i2 == 0) {
            n32.b(obj);
            ng1Var = this.e;
            i23Var.a = this;
            i23Var.b = ng1Var;
            i23Var.e = 1;
            if (ng1Var.c(null, i23Var) == objF) {
                return objF;
            }
        } else {
            if (i2 != 1) {
                t72.a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ng1 ng1Var2 = i23Var.b;
            e33 e33Var = i23Var.a;
            n32.b(obj);
            ng1Var = ng1Var2;
            this = e33Var;
        }
        try {
            b21 b21Var = this.f;
            if (b21Var != null) {
                a.a(b21Var, (CancellationException) null, 1, (Object) null);
            }
            this.j = true;
            j03 j03Var = j03.a;
            ng1Var.b(null);
            return j03Var;
        } catch (Throwable th) {
            ng1Var.b(null);
            throw th;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x0077 A[Catch: all -> 0x007c, TRY_LEAVE, TryCatch #1 {all -> 0x007c, blocks: (B:29:0x0072, B:31:0x0077), top: B:56:0x0072 }] */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object t(r10 r10Var) {
        z23 z23Var;
        ng1 ng1Var;
        e33 e33Var;
        ng1 ng1Var2;
        if (r10Var instanceof z23) {
            z23Var = (z23) r10Var;
            int i = z23Var.e;
            if ((i & Integer.MIN_VALUE) != 0) {
                z23Var.e = i - Integer.MIN_VALUE;
            } else {
                z23Var = new z23(this, r10Var);
            }
        }
        Object obj = z23Var.c;
        Object objF = xz0.f();
        int i2 = z23Var.e;
        boolean z = true;
        try {
            if (i2 == 0) {
                n32.b(obj);
                ng1Var = this.e;
                z23Var.a = this;
                z23Var.b = ng1Var;
                z23Var.e = 1;
                if (ng1Var.c(null, z23Var) != objF) {
                }
            }
            if (i2 == 1) {
                ng1 ng1Var3 = z23Var.b;
                e33 e33Var2 = z23Var.a;
                n32.b(obj);
                ng1Var = ng1Var3;
                this = e33Var2;
            } else {
                if (i2 != 2) {
                    if (i2 == 3) {
                        n32.b(obj);
                        return obj;
                    }
                    t72.a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ng1Var2 = z23Var.b;
                e33Var = z23Var.a;
                n32.b(obj);
                try {
                    if (!e33Var.i) {
                        if (e33Var.j) {
                        }
                        if (!z) {
                            z = false;
                            return fn.a(z);
                        }
                        wy2 wy2Var = e33Var.d;
                        if (wy2Var == null) {
                            vz0.l("adLoader");
                            wy2Var = null;
                        }
                        z23Var.a = null;
                        z23Var.b = null;
                        z23Var.e = 3;
                        Object objE = wy2Var.e(z23Var);
                        return objE == objF ? objF : objE;
                    }
                    z = false;
                    if (!z) {
                    }
                } finally {
                }
            }
            if (!this.k) {
                ng1 ng1Var4 = this.e;
                z23Var.a = this;
                z23Var.b = ng1Var4;
                z23Var.e = 2;
                if (ng1Var4.c(null, z23Var) != objF) {
                    e33Var = this;
                    ng1Var2 = ng1Var4;
                    if (!e33Var.i) {
                    }
                    z = false;
                    if (!z) {
                    }
                }
            }
            return fn.a(z);
        } finally {
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:32:0x00c0, code lost:
    
        if (r0.h0(r4) != r5) goto L34;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x001c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object a(long j, e33 e33Var, r10 r10Var) {
        a33 a33Var;
        ng1 ng1Var;
        ng1 ng1Var2;
        ng1 ng1Var3;
        long j2 = j;
        e33 e33Var2 = e33Var;
        e33Var2.getClass();
        if (r10Var instanceof a33) {
            a33Var = (a33) r10Var;
            int i = a33Var.f;
            if ((i & Integer.MIN_VALUE) != 0) {
                a33Var.f = i - Integer.MIN_VALUE;
            } else {
                a33Var = new a33(e33Var2, r10Var);
            }
        }
        Object obj = a33Var.d;
        Object objF = xz0.f();
        int i2 = a33Var.f;
        try {
            if (i2 == 0) {
                n32.b(obj);
                if (s80.o(j2, s80.b.c()) <= 0) {
                    return j03.a;
                }
                ng1Var = e33Var2.e;
                a33Var.a = e33Var2;
                a33Var.b = ng1Var;
                a33Var.c = j2;
                a33Var.f = 1;
                if (ng1Var.c(null, a33Var) != objF) {
                }
                return objF;
            }
            if (i2 == 1) {
                j2 = a33Var.c;
                ng1 ng1Var4 = a33Var.b;
                e33 e33Var3 = a33Var.a;
                n32.b(obj);
                ng1Var = ng1Var4;
                e33Var2 = e33Var3;
            } else {
                if (i2 != 2) {
                    if (i2 == 3) {
                        n32.b(obj);
                        return j03.a;
                    }
                    t72.a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ng1Var2 = a33Var.b;
                e33 e33Var4 = a33Var.a;
                n32.b(obj);
                e33Var2 = e33Var4;
                ng1Var3 = ng1Var2;
                try {
                    defpackage.dx dxVar = e33Var2.h;
                    ng1Var3.b(null);
                    a33Var.a = null;
                    a33Var.b = null;
                    a33Var.f = 3;
                } catch (Throwable th) {
                    ng1Var3.b(null);
                    throw th;
                }
            }
            e33Var2.h.a();
            e33Var2.h = j21.b((b21) null, 1, (Object) null);
            o20 o20Var = e33Var2.a;
            b33 b33Var = new b33(j2, e33Var2, null);
            sb0 sb0Var = sb0.a;
            o20Var.getClass();
            sb0Var.getClass();
            zn.d(o20Var, sb0Var, (s20) null, new ws3(b33Var, null), 2, (Object) null);
            ng1Var.b(null);
            ng1Var2 = e33Var2.e;
            a33Var.a = e33Var2;
            a33Var.b = ng1Var2;
            a33Var.f = 2;
            if (ng1Var2.c(null, a33Var) != objF) {
                ng1Var3 = ng1Var2;
                defpackage.dx dxVar2 = e33Var2.h;
                ng1Var3.b(null);
                a33Var.a = null;
                a33Var.b = null;
                a33Var.f = 3;
            }
            return objF;
        } catch (Throwable th2) {
            ng1Var.b(null);
            throw th2;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.hp3
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(ec3 ec3Var, r10 r10Var) {
        p23 p23Var;
        ng1 ng1Var;
        if (r10Var instanceof p23) {
            p23Var = (p23) r10Var;
            int i = p23Var.f;
            if ((i & Integer.MIN_VALUE) != 0) {
                p23Var.f = i - Integer.MIN_VALUE;
            } else {
                p23Var = new p23(this, r10Var);
            }
        }
        Object obj = p23Var.d;
        Object objF = xz0.f();
        int i2 = p23Var.f;
        if (i2 == 0) {
            n32.b(obj);
            ng1Var = this.e;
            p23Var.a = this;
            p23Var.b = ec3Var;
            p23Var.c = ng1Var;
            p23Var.f = 1;
            if (ng1Var.c(null, p23Var) == objF) {
                return objF;
            }
        } else {
            if (i2 != 1) {
                t72.a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ng1 ng1Var2 = p23Var.c;
            ec3Var = p23Var.b;
            e33 e33Var = p23Var.a;
            n32.b(obj);
            ng1Var = ng1Var2;
            this = e33Var;
        }
        try {
            zy zyVar = ec3Var.b.b;
            this.p = zyVar.o;
            this.o = zyVar.n;
            return j03.a;
        } finally {
            ng1Var.b(null);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.xo3
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(boolean z, r10 r10Var) {
        r23 r23Var;
        ng1 ng1Var;
        if (r10Var instanceof r23) {
            r23Var = (r23) r10Var;
            int i = r23Var.f;
            if ((i & Integer.MIN_VALUE) != 0) {
                r23Var.f = i - Integer.MIN_VALUE;
            } else {
                r23Var = new r23(this, r10Var);
            }
        }
        Object obj = r23Var.d;
        Object objF = xz0.f();
        int i2 = r23Var.f;
        if (i2 == 0) {
            n32.b(obj);
            ng1Var = this.e;
            r23Var.a = this;
            r23Var.b = ng1Var;
            r23Var.c = z;
            r23Var.f = 1;
            if (ng1Var.c(null, r23Var) == objF) {
                return objF;
            }
        } else {
            if (i2 != 1) {
                t72.a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            z = r23Var.c;
            ng1 ng1Var2 = r23Var.b;
            e33 e33Var = r23Var.a;
            n32.b(obj);
            ng1Var = ng1Var2;
            this = e33Var;
        }
        try {
            if (!this.i && !this.j) {
                this.g = j21.b((b21) null, 1, (Object) null);
                this.l = this.g();
            }
            if (z) {
                this.i = true;
            } else {
                this.j = true;
            }
            j03 j03Var = j03.a;
            ng1Var.b(null);
            return j03Var;
        } catch (Throwable th) {
            ng1Var.b(null);
            throw th;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:39:0x00ac, code lost:
    
        if (r10.invoke(r0) == r1) goto L40;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0041 A[PHI: r9 r10
      0x0041: PHI (r9v6 ads_mobile_sdk.d33) = (r9v16 ads_mobile_sdk.d33), (r9v17 ads_mobile_sdk.d33) binds: [B:31:0x0091, B:17:0x003a] A[DONT_GENERATE, DONT_INLINE]
      0x0041: PHI (r10v5 ads_mobile_sdk.e33) = (r10v1 ads_mobile_sdk.e33), (r10v11 ads_mobile_sdk.e33) binds: [B:31:0x0091, B:17:0x003a] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:25:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0085 A[PHI: r9 r10
      0x0085: PHI (r9v1 ads_mobile_sdk.d33) = (r9v18 ads_mobile_sdk.d33), (r9v19 ads_mobile_sdk.d33) binds: [B:28:0x0082, B:19:0x0045] A[DONT_GENERATE, DONT_INLINE]
      0x0085: PHI (r10v1 ads_mobile_sdk.e33) = (r10v2 ads_mobile_sdk.e33), (r10v10 ads_mobile_sdk.e33) binds: [B:28:0x0082, B:19:0x0045] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r10v8, types: [nm0] */
    /* JADX WARN: Type inference failed for: r9v14, types: [nm0] */
    /* JADX WARN: Type inference failed for: r9v15, types: [nm0] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:31:0x0091 -> B:18:0x0041). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(d33 d33Var, r10 r10Var) {
        t23 t23Var;
        e33 e33Var;
        d33 d33Var2;
        ng1 ng1Var;
        ng1 ng1Var2;
        d33 d33Var3;
        defpackage.dx dxVar;
        d33 d33Var4;
        if (r10Var instanceof t23) {
            t23Var = (t23) r10Var;
            int i = t23Var.f;
            if ((i & Integer.MIN_VALUE) != 0) {
                t23Var.f = i - Integer.MIN_VALUE;
            } else {
                t23Var = new t23(this, r10Var);
            }
        }
        Object obj = t23Var.d;
        Object objF = xz0.f();
        int i2 = t23Var.f;
        if (i2 == 0) {
            n32.b(obj);
            ng1Var2 = this.e;
            t23Var.a = this;
            t23Var.b = d33Var;
            t23Var.c = ng1Var2;
            t23Var.f = 1;
            if (ng1Var2.c(null, t23Var) != objF) {
            }
            return objF;
        }
        if (i2 == 1) {
            ng1 ng1Var3 = t23Var.c;
            ?? r10 = t23Var.b;
            e33 e33Var2 = t23Var.a;
            n32.b(obj);
            ng1Var2 = ng1Var3;
            d33Var3 = r10;
            e33Var = e33Var2;
            dxVar = e33Var.g;
            ng1Var2.b(null);
            t23Var.a = e33Var;
            t23Var.b = d33Var3;
            t23Var.c = null;
            t23Var.f = 2;
            d33Var2 = d33Var3;
            if (dxVar.h0(t23Var) != objF) {
            }
            return objF;
        }
        if (i2 == 2) {
            ?? r9 = t23Var.b;
            e33Var = t23Var.a;
            n32.b(obj);
            d33Var2 = r9;
            ng1Var = e33Var.e;
            t23Var.a = e33Var;
            t23Var.b = d33Var2;
            t23Var.f = 3;
            d33Var4 = d33Var2;
            if (ng1.a.a(ng1Var, null, t23Var, 1, null) != objF) {
            }
            return objF;
        }
        if (i2 != 3) {
            if (i2 == 4) {
                n32.b(obj);
                return j03.a;
            }
            t72.a("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        ?? r92 = t23Var.b;
        e33Var = t23Var.a;
        n32.b(obj);
        d33Var4 = r92;
        e33 e33Var3 = e33Var;
        d33Var = d33Var4;
        this = e33Var3;
        try {
            if (!this.i || this.j) {
                ng1Var2 = this.e;
                t23Var.a = this;
                t23Var.b = d33Var;
                t23Var.c = ng1Var2;
                t23Var.f = 1;
                if (ng1Var2.c(null, t23Var) != objF) {
                    d33 d33Var5 = d33Var;
                    e33Var = this;
                    d33Var3 = d33Var5;
                    try {
                        dxVar = e33Var.g;
                        ng1Var2.b(null);
                        t23Var.a = e33Var;
                        t23Var.b = d33Var3;
                        t23Var.c = null;
                        t23Var.f = 2;
                        d33Var2 = d33Var3;
                        if (dxVar.h0(t23Var) != objF) {
                            ng1Var = e33Var.e;
                            t23Var.a = e33Var;
                            t23Var.b = d33Var2;
                            t23Var.f = 3;
                            d33Var4 = d33Var2;
                            if (ng1.a.a(ng1Var, null, t23Var, 1, null) != objF) {
                                e33 e33Var32 = e33Var;
                                d33Var = d33Var4;
                                this = e33Var32;
                                if (!this.i) {
                                }
                                ng1Var2 = this.e;
                                t23Var.a = this;
                                t23Var.b = d33Var;
                                t23Var.c = ng1Var2;
                                t23Var.f = 1;
                                if (ng1Var2.c(null, t23Var) != objF) {
                                }
                            }
                        }
                    } catch (Throwable th) {
                        ng1Var2.b(null);
                        throw th;
                    }
                }
                return objF;
            }
            ng1.a.c(this.e, null, 1, null);
            t23Var.a = null;
            t23Var.b = null;
            t23Var.f = 4;
        } finally {
            ng1.a.c(this.e, null, 1, null);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00b9  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00bc  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0015  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(wy2 wy2Var, fk2 fk2Var, r10 r10Var) {
        u23 u23Var;
        fk2 fk2Var2;
        e33 e33Var;
        ng1 ng1Var;
        ng1 ng1Var2;
        fk2 fk2Var3;
        e33 e33Var2;
        b21 b21Var;
        if (r10Var instanceof u23) {
            u23Var = (u23) r10Var;
            int i = u23Var.f;
            if ((i & Integer.MIN_VALUE) != 0) {
                u23Var.f = i - Integer.MIN_VALUE;
            } else {
                u23Var = new u23(this, r10Var);
            }
        }
        Object obj = u23Var.d;
        Object objF = xz0.f();
        int i2 = u23Var.f;
        if (i2 == 0) {
            n32.b(obj);
            this.d = wy2Var;
            u23Var.a = this;
            fk2Var2 = fk2Var;
            u23Var.b = fk2Var2;
            u23Var.f = 1;
            if (d(true, u23Var) != objF) {
            }
            return objF;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                if (i2 != 3) {
                    t72.a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ng1Var2 = u23Var.c;
                fk2Var3 = u23Var.b;
                e33Var2 = u23Var.a;
                n32.b(obj);
                try {
                    b21Var = e33Var2.f;
                    if (b21Var != null) {
                        return j03.a;
                    }
                    o20 o20Var = e33Var2.a;
                    y23 y23Var = new y23(fk2Var3, b21Var, null);
                    sb0 sb0Var = sb0.a;
                    o20Var.getClass();
                    sb0Var.getClass();
                    b21Var.a0(new w23(zn.d(o20Var, sb0Var, (s20) null, new ws3(y23Var, null), 2, (Object) null)));
                    return j03.a;
                } finally {
                }
            }
            ng1Var = u23Var.c;
            fk2 fk2Var4 = u23Var.b;
            e33Var = u23Var.a;
            n32.b(obj);
            fk2Var2 = fk2Var4;
            try {
                o20 o20Var2 = e33Var.a;
                v23 v23Var = new v23(e33Var, null);
                sb0 sb0Var2 = sb0.a;
                o20Var2.getClass();
                sb0Var2.getClass();
                e33Var.f = zn.d(o20Var2, sb0Var2, (s20) null, new ws3(v23Var, null), 2, (Object) null);
                j03 j03Var = j03.a;
                if (fk2Var2 != null) {
                    ng1Var2 = e33Var.e;
                    u23Var.a = e33Var;
                    u23Var.b = fk2Var2;
                    u23Var.c = ng1Var2;
                    u23Var.f = 3;
                    if (ng1Var2.c(null, u23Var) != objF) {
                        fk2Var3 = fk2Var2;
                        e33Var2 = e33Var;
                        b21Var = e33Var2.f;
                        if (b21Var != null) {
                        }
                    }
                    return objF;
                }
                return j03.a;
            } finally {
            }
        }
        fk2 fk2Var5 = u23Var.b;
        e33 e33Var3 = u23Var.a;
        n32.b(obj);
        fk2Var2 = fk2Var5;
        this = e33Var3;
        ng1 ng1Var3 = this.e;
        u23Var.a = this;
        u23Var.b = fk2Var2;
        u23Var.c = ng1Var3;
        u23Var.f = 2;
        if (ng1Var3.c(null, u23Var) != objF) {
            e33Var = this;
            ng1Var = ng1Var3;
            o20 o20Var22 = e33Var.a;
            v23 v23Var2 = new v23(e33Var, null);
            sb0 sb0Var22 = sb0.a;
            o20Var22.getClass();
            sb0Var22.getClass();
            e33Var.f = zn.d(o20Var22, sb0Var22, (s20) null, new ws3(v23Var2, null), 2, (Object) null);
            j03 j03Var2 = j03.a;
            if (fk2Var2 != null) {
            }
            return j03.a;
        }
        return objF;
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0051 A[PHI: r13 r14 r15
      0x0051: PHI (r13v4 nm0) = (r13v7 nm0), (r13v13 nm0) binds: [B:27:0x0081, B:18:0x004a] A[DONT_GENERATE, DONT_INLINE]
      0x0051: PHI (r14v3 ads_mobile_sdk.e33) = (r14v6 ads_mobile_sdk.e33), (r14v11 ads_mobile_sdk.e33) binds: [B:27:0x0081, B:18:0x004a] A[DONT_GENERATE, DONT_INLINE]
      0x0051: PHI (r15v6 java.lang.Object) = (r15v10 java.lang.Object), (r15v1 java.lang.Object) binds: [B:27:0x0081, B:18:0x004a] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0060 A[PHI: r13 r14
      0x0060: PHI (r13v8 'this' ads_mobile_sdk.e33) = 
      (r13v0 'this' ads_mobile_sdk.e33 A[IMMUTABLE_TYPE, THIS])
      (r13v5 'this' ads_mobile_sdk.e33)
      (r13v10 'this' ads_mobile_sdk.e33)
     binds: [B:21:0x005d, B:30:0x0092, B:51:0x00de] A[DONT_GENERATE, DONT_INLINE]
      0x0060: PHI (r14v7 nm0) = (r14v0 nm0), (r14v4 nm0), (r14v9 nm0) binds: [B:21:0x005d, B:30:0x0092, B:51:0x00de] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00ac  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00af  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:30:0x0092 -> B:22:0x0060). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:42:0x00c0 -> B:54:0x00c3). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(nm0 nm0Var, r10 r10Var) {
        c33 c33Var;
        e33 e33Var;
        nm0 nm0Var2;
        e33 e33Var2;
        nm0 nm0Var3;
        d33 d33Var;
        if (r10Var instanceof c33) {
            c33Var = (c33) r10Var;
            int i = c33Var.f;
            if ((i & Integer.MIN_VALUE) != 0) {
                c33Var.f = i - Integer.MIN_VALUE;
            } else {
                c33Var = new c33(this, r10Var);
            }
        }
        Object objT = c33Var.d;
        Object objF = xz0.f();
        int i2 = c33Var.f;
        if (i2 == 0) {
            n32.b(objT);
            d33Var = new d33(this, null, nm0Var);
            c33Var.a = this;
            c33Var.b = nm0Var;
            c33Var.c = null;
            c33Var.f = 1;
            if (this.a(d33Var, (r10) c33Var) != objF) {
            }
            return objF;
        }
        if (i2 == 1) {
            nm0Var3 = c33Var.b;
            e33Var2 = c33Var.a;
            n32.b(objT);
            c33Var.a = e33Var2;
            c33Var.b = nm0Var3;
            c33Var.f = 2;
            objT = nm0Var3.invoke(c33Var);
            if (objT != objF) {
            }
            return objF;
        }
        if (i2 == 2) {
            nm0Var3 = c33Var.b;
            e33Var2 = c33Var.a;
            n32.b(objT);
            e33 e33Var3 = e33Var2;
            nm0Var = nm0Var3;
            this = e33Var3;
            if (s80.o(((s80) objT).W(), this.g()) <= 0) {
            }
            return objF;
        }
        if (i2 != 3) {
            if (i2 != 4) {
                t72.a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ng1 ng1Var = c33Var.c;
            nm0Var = c33Var.b;
            e33 e33Var4 = c33Var.a;
            n32.b(objT);
            ng1 ng1Var2 = ng1Var;
            this = e33Var4;
            try {
                if (!this.i && !this.j) {
                    long jO = s80.O(this.g(), this.o);
                    this.m = jO;
                    this.n = jO;
                }
                j03 j03Var = j03.a;
                ng1Var2.b(null);
                d33Var = new d33(this, null, nm0Var);
                c33Var.a = this;
                c33Var.b = nm0Var;
                c33Var.c = null;
                c33Var.f = 1;
                if (this.a(d33Var, (r10) c33Var) != objF) {
                    nm0 nm0Var4 = nm0Var;
                    e33Var2 = this;
                    nm0Var3 = nm0Var4;
                    c33Var.a = e33Var2;
                    c33Var.b = nm0Var3;
                    c33Var.f = 2;
                    objT = nm0Var3.invoke(c33Var);
                    if (objT != objF) {
                        e33 e33Var32 = e33Var2;
                        nm0Var = nm0Var3;
                        this = e33Var32;
                        if (s80.o(((s80) objT).W(), this.g()) <= 0) {
                            d33Var = new d33(this, null, nm0Var);
                            c33Var.a = this;
                            c33Var.b = nm0Var;
                            c33Var.c = null;
                            c33Var.f = 1;
                            if (this.a(d33Var, (r10) c33Var) != objF) {
                            }
                        } else {
                            c33Var.a = this;
                            c33Var.b = nm0Var;
                            c33Var.f = 3;
                            objT = this.t(c33Var);
                            if (objT != objF) {
                                e33Var = this;
                                nm0Var2 = nm0Var;
                                if (!((Boolean) objT).booleanValue()) {
                                    return j03.a;
                                }
                                ng1Var2 = e33Var.e;
                                c33Var.a = e33Var;
                                c33Var.b = nm0Var2;
                                c33Var.c = ng1Var2;
                                c33Var.f = 4;
                                if (ng1Var2.c(null, c33Var) != objF) {
                                    e33 e33Var5 = e33Var;
                                    nm0Var = nm0Var2;
                                    this = e33Var5;
                                    if (!this.i) {
                                        long jO2 = s80.O(this.g(), this.o);
                                        this.m = jO2;
                                        this.n = jO2;
                                    }
                                    j03 j03Var2 = j03.a;
                                    ng1Var2.b(null);
                                    d33Var = new d33(this, null, nm0Var);
                                    c33Var.a = this;
                                    c33Var.b = nm0Var;
                                    c33Var.c = null;
                                    c33Var.f = 1;
                                    if (this.a(d33Var, (r10) c33Var) != objF) {
                                    }
                                }
                            }
                        }
                    }
                }
                return objF;
            } catch (Throwable th) {
                ng1Var2.b(null);
                throw th;
            }
        }
        nm0Var2 = c33Var.b;
        e33Var = c33Var.a;
        n32.b(objT);
        if (!((Boolean) objT).booleanValue()) {
        }
    }
}
