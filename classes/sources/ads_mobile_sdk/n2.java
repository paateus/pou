package ads_mobile_sdk;

import com.google.android.libraries.ads.mobile.sdk.common.BaseRequest;
import defpackage.ja4;
import defpackage.la4;
import defpackage.rb4;
import java.util.WeakHashMap;
import java.util.concurrent.CancellationException;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public abstract class n2 implements defpackage.vt3 {
    public final ks3 a;
    public final BaseRequest b;
    public final j53 c;
    public final long d;
    public final int e;
    public final i2 f;
    public final zy g;
    public final ec3 h;
    public final String i;
    public final eo2 j;
    public final t91 k;

    public n2(ks3 ks3Var, BaseRequest baseRequest, j53 j53Var, long j, int i, i2 i2Var, zy zyVar, ec3 ec3Var, String str, eo2 eo2Var, t91 t91Var) {
        ks3Var.getClass();
        baseRequest.getClass();
        j53Var.getClass();
        i2Var.getClass();
        zyVar.getClass();
        ec3Var.getClass();
        str.getClass();
        eo2Var.getClass();
        t91Var.getClass();
        this.a = ks3Var;
        this.b = baseRequest;
        this.c = j53Var;
        this.d = j;
        this.e = i;
        this.f = i2Var;
        this.g = zyVar;
        this.h = ec3Var;
        this.i = str;
        this.j = eo2Var;
        this.k = t91Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x00c9 A[Catch: all -> 0x0095, TRY_LEAVE, TryCatch #2 {all -> 0x0095, blocks: (B:26:0x0092, B:39:0x00c5, B:41:0x00c9, B:38:0x00a4), top: B:72:0x0092 }] */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00db A[Catch: all -> 0x00e7, TryCatch #4 {all -> 0x00e7, blocks: (B:45:0x00d4, B:47:0x00db, B:49:0x00df, B:51:0x00e3, B:54:0x00e9, B:56:0x00ed, B:58:0x00f1, B:60:0x00f5, B:61:0x00f6, B:62:0x00fb, B:63:0x00fc, B:64:0x0103, B:65:0x0104, B:66:0x010b, B:67:0x010c), top: B:75:0x00d4 }] */
    /* JADX WARN: Removed duplicated region for block: B:67:0x010c A[Catch: all -> 0x00e7, TRY_LEAVE, TryCatch #4 {all -> 0x00e7, blocks: (B:45:0x00d4, B:47:0x00db, B:49:0x00df, B:51:0x00e3, B:54:0x00e9, B:56:0x00ed, B:58:0x00f1, B:60:0x00f5, B:61:0x00f6, B:62:0x00fb, B:63:0x00fc, B:64:0x0103, B:65:0x0104, B:66:0x010b, B:67:0x010c), top: B:75:0x00d4 }] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0015  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static /* synthetic */ Object a(n2 n2Var, String str, int i, r10 r10Var) {
        l2 l2Var;
        rr3 rr3VarA;
        CancellationException th;
        rr3 rr3Var;
        rr3 rr3Var2;
        Throwable e;
        Object obj;
        ja4 r01Var;
        if (r10Var instanceof l2) {
            l2Var = (l2) r10Var;
            int i2 = l2Var.f;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                l2Var.f = i2 - Integer.MIN_VALUE;
            } else {
                l2Var = new l2(n2Var, r10Var);
            }
        }
        Object obj2 = l2Var.d;
        Object objF = xz0.f();
        int i3 = l2Var.f;
        if (i3 == 0) {
            n32.b(obj2);
            s11 s11Var = s11.CUI_NAME_ADREQUEST_MEDIATION_ADAPTER;
            WeakHashMap weakHashMap = hs3.a;
            rr3VarA = hs3.a(s11Var, tv.l(), true);
            try {
                hs3.a().a(n2Var.a);
                m33 m33Var = n2Var.a.c;
                m33Var.a = n2Var.i;
                m33Var.c = str;
                m33Var.b = i;
                i2 i2Var = n2Var.f;
                m33Var.d = i2Var.f;
                m33Var.g = i2Var.f();
                try {
                    long jE = n2Var.f.e();
                    m2 m2Var = new m2(n2Var, null);
                    l2Var.a = n2Var;
                    l2Var.b = rr3VarA;
                    l2Var.c = rr3VarA;
                    l2Var.f = 1;
                    Object objD = fw2.d(jE, m2Var, l2Var);
                    if (objD == objF) {
                        return objF;
                    }
                    obj = objD;
                    rr3Var2 = rr3VarA;
                    r01Var = (ja4) obj;
                } catch (dw2 e2) {
                    e = e2;
                    rr3Var2 = rr3VarA;
                    r01Var = new r01("Timed out while waiting " + s80.U(n2Var.f.e()) + " for rendering.", e);
                    if (r01Var instanceof i01) {
                    }
                    fu.a(rr3VarA, (Throwable) null);
                    return r01Var;
                }
            } catch (Throwable th2) {
                th = th2;
                rr3Var = rr3VarA;
                rr3Var2 = rr3Var;
                rr3Var2.b(th);
                if (th instanceof la4) {
                }
            }
        } else {
            if (i3 != 1) {
                t72.a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            rr3Var = l2Var.c;
            rr3Var2 = l2Var.b;
            n2 n2Var2 = l2Var.a;
            try {
                n32.b(obj2);
                rr3VarA = rr3Var;
                n2Var = n2Var2;
                obj = obj2;
                try {
                    try {
                        r01Var = (ja4) obj;
                    } catch (dw2 e3) {
                        e = e3;
                        r01Var = new r01("Timed out while waiting " + s80.U(n2Var.f.e()) + " for rendering.", e);
                        if (r01Var instanceof i01) {
                        }
                        fu.a(rr3VarA, (Throwable) null);
                        return r01Var;
                    }
                } catch (Throwable th3) {
                    th = th3;
                    rr3Var = rr3VarA;
                    try {
                        rr3Var2.b(th);
                        if (th instanceof la4) {
                            throw th;
                        }
                        if (!(th instanceof dw2) && !(th instanceof CancellationException)) {
                            rr3Var2.a(th);
                        }
                        if (th instanceof dw2) {
                            throw new i21((dw2) th);
                        }
                        if (th instanceof CancellationException) {
                            throw new wz0(th);
                        }
                        if (th instanceof w01) {
                            throw th;
                        }
                        throw new b01(th);
                    } finally {
                    }
                }
            } catch (dw2 e4) {
                rr3VarA = rr3Var;
                n2Var = n2Var2;
                e = e4;
                r01Var = new r01("Timed out while waiting " + s80.U(n2Var.f.e()) + " for rendering.", e);
                if (r01Var instanceof i01) {
                }
                fu.a(rr3VarA, (Throwable) null);
                return r01Var;
            } catch (Throwable th4) {
                th = th4;
                rr3Var2.b(th);
                if (th instanceof la4) {
                }
            }
        }
        if (r01Var instanceof i01) {
            xs3.a((i01) r01Var, false);
        }
        fu.a(rr3VarA, (Throwable) null);
        return r01Var;
    }

    public abstract Object a(boolean z, r10 r10Var);

    public final i2 c() {
        return this.f;
    }

    public final BaseRequest d() {
        return this.b;
    }

    public final j53 e() {
        return this.c;
    }

    public final ec3 f() {
        return this.h;
    }

    public /* synthetic */ n2(ks3 ks3Var, BaseRequest baseRequest, j53 j53Var, long j, int i, i2 i2Var, zy zyVar, ec3 ec3Var, String str, eo2 eo2Var) {
        this(ks3Var, baseRequest, j53Var, j, i, i2Var, zyVar, ec3Var, str, eo2Var, new t91());
    }

    public final rb4 a(rb4 rb4Var, boolean z) {
        rb4Var.getClass();
        return (rb4) ((rb4) ((rb4) ((rb4) ((rb4) ((rb4) ((rb4) ((rb4) ((rb4) ((rb4) ((rb4) ((rb4) ((rb4) ((rb4) rb4Var.a(this.f)).a(this.g)).a(this.h)).a(this.a.a)).a(this.a.b)).a(this.a.c)).a(this.a.d)).a(this.c)).a(this.b)).a(this.d)).a(z)).a(this.e)).a(this.j)).a(this.k);
    }

    /* JADX WARN: Code restructure failed: missing block: B:71:0x00d5, code lost:
    
        if (r8 == r1) goto L72;
     */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0097 A[Catch: all -> 0x00a3, TryCatch #1 {all -> 0x00a3, blocks: (B:43:0x0090, B:45:0x0097, B:47:0x009b, B:49:0x009f, B:52:0x00a5, B:54:0x00a9, B:56:0x00ad, B:58:0x00b1, B:59:0x00b2, B:60:0x00b7, B:61:0x00b8, B:62:0x00bf, B:63:0x00c0, B:64:0x00c7, B:65:0x00c8), top: B:89:0x0090, outer: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00c8 A[Catch: all -> 0x00a3, TRY_LEAVE, TryCatch #1 {all -> 0x00a3, blocks: (B:43:0x0090, B:45:0x0097, B:47:0x009b, B:49:0x009f, B:52:0x00a5, B:54:0x00a9, B:56:0x00ad, B:58:0x00b1, B:59:0x00b2, B:60:0x00b7, B:61:0x00b8, B:62:0x00bf, B:63:0x00c0, B:64:0x00c7, B:65:0x00c8), top: B:89:0x0090, outer: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(r10 r10Var) {
        k2 k2Var;
        rr3 rr3VarA;
        CancellationException cancellationException;
        rr3 rr3Var;
        rr3 rr3Var2;
        String strA;
        if (r10Var instanceof k2) {
            k2Var = (k2) r10Var;
            int i = k2Var.e;
            if ((i & Integer.MIN_VALUE) != 0) {
                k2Var.e = i - Integer.MIN_VALUE;
            } else {
                k2Var = new k2(this, r10Var);
            }
        }
        Object objG = k2Var.c;
        Object objF = xz0.f();
        int i2 = k2Var.e;
        try {
            if (i2 == 0) {
                n32.b(objG);
                vc1 vc1Var = this.f.J;
                if (vc1Var == null) {
                    return new m01("First party ad configuration has no inline ad field.", kk1.a);
                }
                o50 o50Var = vc1Var.b;
                if (o50Var != null) {
                    this.a.c.h = true;
                    if (o50Var.isActive()) {
                        s11 s11Var = s11.CUI_NAME_ADREQUEST_WAIT_FOR_RESPONSE;
                        WeakHashMap weakHashMap = hs3.a;
                        rr3VarA = hs3.a(s11Var, tv.l(), true);
                        try {
                            k2Var.a = rr3VarA;
                            k2Var.b = rr3VarA;
                            k2Var.e = 1;
                            objG = o50Var.G(k2Var);
                            if (objG != objF) {
                                rr3Var2 = rr3VarA;
                                strA = p53.a((p53) objG);
                                fu.a(rr3VarA, (Throwable) null);
                            }
                        } catch (Throwable th) {
                            cancellationException = th;
                            rr3Var = rr3VarA;
                            rr3VarA.b(cancellationException);
                            if (cancellationException instanceof la4) {
                                if (!(cancellationException instanceof dw2) && !(cancellationException instanceof CancellationException)) {
                                    rr3VarA.a(cancellationException);
                                }
                                if (!(cancellationException instanceof dw2)) {
                                    if (!(cancellationException instanceof CancellationException)) {
                                        if (cancellationException instanceof w01) {
                                            throw cancellationException;
                                        }
                                        throw new b01(cancellationException);
                                    }
                                    throw new wz0(cancellationException);
                                }
                                throw new i21((dw2) cancellationException);
                            }
                            throw cancellationException;
                        }
                    } else {
                        k2Var.e = 2;
                        objG = o50Var.G(k2Var);
                    }
                    return objF;
                }
                String str = vc1Var.a;
                if (str == null) {
                    return new m01("First party ad configuration has no body.", kk1.a);
                }
                return new q01(str);
            }
            if (i2 == 1) {
                rr3VarA = k2Var.b;
                rr3Var2 = k2Var.a;
                try {
                    n32.b(objG);
                    strA = p53.a((p53) objG);
                    fu.a(rr3VarA, (Throwable) null);
                } catch (Throwable th2) {
                    rr3Var = rr3VarA;
                    rr3VarA = rr3Var2;
                    cancellationException = th2;
                    try {
                        rr3VarA.b(cancellationException);
                        if (cancellationException instanceof la4) {
                        }
                    } finally {
                    }
                }
            } else {
                if (i2 != 2) {
                    t72.a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                n32.b(objG);
                strA = p53.a((p53) objG);
            }
            if (es2.f0(strA)) {
                return new m01("First party ad configuration has an empty body.", kk1.a);
            }
            return new q01(strA);
        } catch (Exception e) {
            return new j01(e, kk1.e, null, 4);
        }
    }

    @Override // defpackage.vt3
    public final Object a(String str, int i, r10 r10Var) {
        return a(this, str, i, r10Var);
    }
}
