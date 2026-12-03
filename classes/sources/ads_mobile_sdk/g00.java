package ads_mobile_sdk;

import android.os.SystemClock;
import defpackage.la4;
import defpackage.ng1;
import java.io.Closeable;
import java.util.List;
import java.util.concurrent.CancellationException;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class g00 extends lt2 implements bn0 {
    public Object a;
    public Object b;
    public int c;
    public final /* synthetic */ o00 d;
    public final /* synthetic */ boolean e;
    public final /* synthetic */ String f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g00(o00 o00Var, boolean z, String str, r10 r10Var) {
        super(2, r10Var);
        this.d = o00Var;
        this.e = z;
        this.f = str;
    }

    public final r10 create(Object obj, r10 r10Var) {
        return new g00(this.d, this.e, this.f, r10Var);
    }

    public final Object invoke(Object obj, Object obj2) {
        return create((o20) obj, (r10) obj2).invokeSuspend(j03.a);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:111:0x01a0 A[Catch: all -> 0x017b, TRY_LEAVE, TryCatch #9 {all -> 0x017b, blocks: (B:89:0x0168, B:91:0x016f, B:93:0x0173, B:95:0x0177, B:98:0x017d, B:100:0x0181, B:102:0x0185, B:104:0x0189, B:105:0x018a, B:106:0x018f, B:107:0x0190, B:108:0x0197, B:109:0x0198, B:110:0x019f, B:111:0x01a0), top: B:136:0x0168 }] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0085 A[Catch: all -> 0x0048, TRY_LEAVE, TryCatch #5 {all -> 0x0048, blocks: (B:21:0x0044, B:34:0x007d, B:36:0x0085, B:39:0x008d), top: B:129:0x0044 }] */
    /* JADX WARN: Removed duplicated region for block: B:39:0x008d A[Catch: all -> 0x0048, TRY_ENTER, TRY_LEAVE, TryCatch #5 {all -> 0x0048, blocks: (B:21:0x0044, B:34:0x007d, B:36:0x0085, B:39:0x008d), top: B:129:0x0044 }] */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0106 A[Catch: all -> 0x0112, TryCatch #0 {all -> 0x0112, blocks: (B:52:0x00ff, B:54:0x0106, B:56:0x010a, B:58:0x010e, B:61:0x0114, B:63:0x0118, B:65:0x011c, B:67:0x0120, B:68:0x0121, B:69:0x0126, B:70:0x0127, B:71:0x012e, B:72:0x012f, B:73:0x0136, B:74:0x0137), top: B:120:0x00ff }] */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0137 A[Catch: all -> 0x0112, TRY_LEAVE, TryCatch #0 {all -> 0x0112, blocks: (B:52:0x00ff, B:54:0x0106, B:56:0x010a, B:58:0x010e, B:61:0x0114, B:63:0x0118, B:65:0x011c, B:67:0x0120, B:68:0x0121, B:69:0x0126, B:70:0x0127, B:71:0x012e, B:72:0x012f, B:73:0x0136, B:74:0x0137), top: B:120:0x00ff }] */
    /* JADX WARN: Removed duplicated region for block: B:91:0x016f A[Catch: all -> 0x017b, TryCatch #9 {all -> 0x017b, blocks: (B:89:0x0168, B:91:0x016f, B:93:0x0173, B:95:0x0177, B:98:0x017d, B:100:0x0181, B:102:0x0185, B:104:0x0189, B:105:0x018a, B:106:0x018f, B:107:0x0190, B:108:0x0197, B:109:0x0198, B:110:0x019f, B:111:0x01a0), top: B:136:0x0168 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) throws Throwable {
        ng1 ng1Var;
        o00 o00Var;
        ng1 ng1Var2;
        Closeable closeable;
        CancellationException th;
        rr3 rr3Var;
        Closeable closeable2;
        CancellationException th2;
        rr3 rr3Var2;
        Object objF = xz0.f();
        int i = this.c;
        try {
            if (i == 0) {
                n32.b(obj);
                o00 o00Var2 = this.d;
                ng1 ng1Var3 = o00Var2.s;
                this.a = ng1Var3;
                this.b = o00Var2;
                this.c = 1;
                if (ng1Var3.c(null, this) != objF) {
                    ng1Var = ng1Var3;
                    o00Var = o00Var2;
                }
                return objF;
            }
            if (i == 1) {
                o00Var = (o00) this.b;
                ng1Var = (ng1) this.a;
                n32.b(obj);
            } else {
                if (i == 2) {
                    o00Var = (o00) this.b;
                    ng1Var2 = (ng1) this.a;
                    try {
                        n32.b(obj);
                        if (((Boolean) obj).booleanValue()) {
                            Boolean boolA = fn.a(false);
                            ng1Var2.b(null);
                            return boolA;
                        }
                        a aVar = s80.b;
                        o00Var.l.getClass();
                        o00Var.u = u80.t(SystemClock.elapsedRealtime(), defpackage.w80.d);
                        o00Var.t = true;
                        j03 j03Var = j03.a;
                        ng1Var2.b(null);
                        g83 g83Var = this.d.n;
                        s11 s11Var = s11.CUI_NAME_SDKINIT_CLD;
                        List listL = tv.l();
                        ks3 ks3Var = new ks3(new n03(), new tn1(), new m33(), new zb());
                        o00 o00Var3 = this.d;
                        boolean z = this.e;
                        String str = this.f;
                        if (hs3.b().a == null) {
                            tu2 tu2VarA = g83.a(g83Var, s11Var, listL, ks3Var);
                            try {
                                this.a = tu2VarA;
                                this.b = tu2VarA;
                                this.c = 3;
                                Object objA = o00.a(o00Var3, z, str, this);
                                if (objA != objF) {
                                    closeable2 = tu2VarA;
                                    obj = objA;
                                    Boolean boolA2 = fn.a(((Boolean) obj).booleanValue());
                                    fu.a(closeable2, (Throwable) null);
                                    return boolA2;
                                }
                            } catch (Throwable th3) {
                                closeable2 = tu2VarA;
                                th2 = th3;
                                rr3Var2 = closeable2;
                                rr3Var2.b(th2);
                                if (!(th2 instanceof la4)) {
                                }
                            }
                        } else {
                            rr3 rr3VarA = hs3.a(s11Var, tv.l(), true);
                            try {
                                this.a = rr3VarA;
                                this.b = rr3VarA;
                                this.c = 4;
                                Object objA2 = o00.a(o00Var3, z, str, this);
                                if (objA2 != objF) {
                                    closeable = rr3VarA;
                                    obj = objA2;
                                    Boolean boolA3 = fn.a(((Boolean) obj).booleanValue());
                                    fu.a(closeable, (Throwable) null);
                                    return boolA3;
                                }
                            } catch (Throwable th4) {
                                closeable = rr3VarA;
                                th = th4;
                                rr3Var = closeable;
                                rr3Var.b(th);
                                if (!(th instanceof la4)) {
                                }
                            }
                        }
                        return objF;
                    } catch (Throwable th5) {
                        th = th5;
                        ng1Var2.b(null);
                        throw th;
                    }
                }
                if (i != 3) {
                    if (i != 4) {
                        t72.a("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    closeable = (Closeable) this.b;
                    rr3Var = (rr3) this.a;
                    try {
                        n32.b(obj);
                        Boolean boolA32 = fn.a(((Boolean) obj).booleanValue());
                        fu.a(closeable, (Throwable) null);
                        return boolA32;
                    } catch (Throwable th6) {
                        th = th6;
                        try {
                            rr3Var.b(th);
                            if (!(th instanceof la4)) {
                                throw th;
                            }
                            if (!(th instanceof dw2) && !(th instanceof CancellationException)) {
                                rr3Var.a(th);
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
                            try {
                                throw th;
                            } finally {
                            }
                        }
                    }
                }
                closeable2 = (Closeable) this.b;
                rr3Var2 = (rr3) this.a;
                try {
                    n32.b(obj);
                    Boolean boolA22 = fn.a(((Boolean) obj).booleanValue());
                    fu.a(closeable2, (Throwable) null);
                    return boolA22;
                } catch (Throwable th7) {
                    th2 = th7;
                    try {
                        rr3Var2.b(th2);
                        if (!(th2 instanceof la4)) {
                            throw th2;
                        }
                        if (!(th2 instanceof dw2) && !(th2 instanceof CancellationException)) {
                            rr3Var2.a(th2);
                        }
                        if (th2 instanceof dw2) {
                            throw new i21((dw2) th2);
                        }
                        if (th2 instanceof CancellationException) {
                            throw new wz0(th2);
                        }
                        if (th2 instanceof w01) {
                            throw th2;
                        }
                        throw new b01(th2);
                    } finally {
                    }
                }
            }
            this.a = ng1Var;
            this.b = o00Var;
            this.c = 2;
            obj = o00.a(o00Var, (r10) this);
            if (obj != objF) {
                ng1Var2 = ng1Var;
                if (((Boolean) obj).booleanValue()) {
                }
            }
            return objF;
        } catch (Throwable th8) {
            th = th8;
            ng1Var2 = ng1Var;
            ng1Var2.b(null);
            throw th;
        }
    }
}
