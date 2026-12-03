package ads_mobile_sdk;

import android.content.Context;
import android.os.SystemClock;
import defpackage.la4;
import defpackage.ng1;
import java.util.List;
import java.util.concurrent.CancellationException;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class qo2 extends lt2 implements bn0 {
    public ro2 a;
    public String b;
    public rr3 c;
    public rr3 d;
    public ng1 e;
    public int f;
    public final /* synthetic */ ro2 g;
    public final /* synthetic */ String h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qo2(ro2 ro2Var, String str, r10 r10Var) {
        super(2, r10Var);
        this.g = ro2Var;
        this.h = str;
    }

    public final r10 create(Object obj, r10 r10Var) {
        return new qo2(this.g, this.h, r10Var);
    }

    public final Object invoke(Object obj, Object obj2) {
        return new qo2(this.g, this.h, (r10) obj2).invokeSuspend(j03.a);
    }

    /* JADX WARN: Removed duplicated region for block: B:107:0x01d8 A[Catch: all -> 0x01e4, TryCatch #3 {all -> 0x01e4, blocks: (B:105:0x01d1, B:107:0x01d8, B:109:0x01dc, B:111:0x01e0, B:114:0x01e7, B:116:0x01eb, B:118:0x01ef, B:120:0x01f3, B:121:0x01f4, B:122:0x01f9, B:123:0x01fa, B:124:0x0201, B:125:0x0202, B:126:0x0209, B:127:0x020a), top: B:135:0x01d1 }] */
    /* JADX WARN: Removed duplicated region for block: B:127:0x020a A[Catch: all -> 0x01e4, TRY_LEAVE, TryCatch #3 {all -> 0x01e4, blocks: (B:105:0x01d1, B:107:0x01d8, B:109:0x01dc, B:111:0x01e0, B:114:0x01e7, B:116:0x01eb, B:118:0x01ef, B:120:0x01f3, B:121:0x01f4, B:122:0x01f9, B:123:0x01fa, B:124:0x0201, B:125:0x0202, B:126:0x0209, B:127:0x020a), top: B:135:0x01d1 }] */
    /* JADX WARN: Removed duplicated region for block: B:27:0x008f A[Catch: all -> 0x00a8, TryCatch #4 {all -> 0x00a8, blocks: (B:25:0x008b, B:27:0x008f, B:30:0x009e, B:33:0x00ab, B:35:0x00c1, B:36:0x00c6, B:38:0x00d4, B:39:0x00d7), top: B:133:0x008b, outer: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00c1 A[Catch: all -> 0x00a8, TryCatch #4 {all -> 0x00a8, blocks: (B:25:0x008b, B:27:0x008f, B:30:0x009e, B:33:0x00ab, B:35:0x00c1, B:36:0x00c6, B:38:0x00d4, B:39:0x00d7), top: B:133:0x008b, outer: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00d4 A[Catch: all -> 0x00a8, TryCatch #4 {all -> 0x00a8, blocks: (B:25:0x008b, B:27:0x008f, B:30:0x009e, B:33:0x00ab, B:35:0x00c1, B:36:0x00c6, B:38:0x00d4, B:39:0x00d7), top: B:133:0x008b, outer: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0107 A[Catch: all -> 0x0113, TryCatch #2 {all -> 0x0113, blocks: (B:49:0x0100, B:51:0x0107, B:53:0x010b, B:55:0x010f, B:58:0x0116, B:60:0x011a, B:62:0x011e, B:64:0x0122, B:65:0x0123, B:66:0x0128, B:67:0x0129, B:68:0x0130, B:69:0x0131, B:70:0x0138, B:71:0x0139), top: B:134:0x0100 }] */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0139 A[Catch: all -> 0x0113, TRY_LEAVE, TryCatch #2 {all -> 0x0113, blocks: (B:49:0x0100, B:51:0x0107, B:53:0x010b, B:55:0x010f, B:58:0x0116, B:60:0x011a, B:62:0x011e, B:64:0x0122, B:65:0x0123, B:66:0x0128, B:67:0x0129, B:68:0x0130, B:69:0x0131, B:70:0x0138, B:71:0x0139), top: B:134:0x0100 }] */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0163 A[Catch: all -> 0x017c, TryCatch #8 {all -> 0x017c, blocks: (B:81:0x015f, B:83:0x0163, B:86:0x0172, B:89:0x017f, B:91:0x0195, B:92:0x019a, B:94:0x01a8, B:95:0x01ab), top: B:143:0x015f, outer: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0195 A[Catch: all -> 0x017c, TryCatch #8 {all -> 0x017c, blocks: (B:81:0x015f, B:83:0x0163, B:86:0x0172, B:89:0x017f, B:91:0x0195, B:92:0x019a, B:94:0x01a8, B:95:0x01ab), top: B:143:0x015f, outer: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:94:0x01a8 A[Catch: all -> 0x017c, TryCatch #8 {all -> 0x017c, blocks: (B:81:0x015f, B:83:0x0163, B:86:0x0172, B:89:0x017f, B:91:0x0195, B:92:0x019a, B:94:0x01a8, B:95:0x01ab), top: B:143:0x015f, outer: #0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        String str;
        rr3 rr3VarA;
        CancellationException cancellationException;
        rr3 rr3Var;
        ng1 ng1Var;
        ro2 ro2Var;
        rr3 rr3Var2;
        rr3 rr3VarA2;
        CancellationException cancellationException2;
        rr3 rr3Var3;
        ng1 ng1Var2;
        ro2 ro2Var2;
        rr3 rr3Var4;
        String str2;
        defpackage.hj3 hj3Var;
        b21 b21Var;
        defpackage.hj3 hj3Var2;
        b21 b21Var2;
        Object objF = xz0.f();
        int i = this.f;
        if (i == 0) {
            n32.b(obj);
            ro2 ro2Var3 = this.g;
            g83 g83Var = ro2Var3.e;
            s11 s11Var = s11.CUI_NAME_PLAY_PREWARM;
            str = this.h;
            List listL = tv.l();
            ks3 ks3Var = new ks3(new n03(), new tn1(), new m33(), new zb());
            if (hs3.b().a == null) {
                rr3VarA2 = g83.a(g83Var, s11Var, listL, ks3Var);
                try {
                    ng1Var2 = ro2Var3.f;
                    this.a = ro2Var3;
                    this.b = str;
                    this.c = rr3VarA2;
                    this.d = rr3VarA2;
                    this.e = ng1Var2;
                    this.f = 1;
                    if (ng1Var2.c(null, this) != objF) {
                        ro2Var2 = ro2Var3;
                        rr3Var4 = rr3VarA2;
                        str2 = str;
                        hj3Var = ro2Var2.h;
                        if (hj3Var == null) {
                        }
                        ro2Var2.b.getClass();
                        ro2Var2.g = SystemClock.elapsedRealtime();
                        lq2 lq2Var = new lq2();
                        if (str2.length() > 0) {
                        }
                        ((du2) hj3Var).a(new mq2(lq2Var));
                        b21Var = ro2Var2.i;
                        if (b21Var != null) {
                        }
                        ro2Var2.i = zn.d(ro2Var2.a, (a20) null, (s20) null, new po2(ro2Var2, null), 3, (Object) null);
                        j03 j03Var = j03.a;
                        ng1Var2.b(null);
                        fu.a(rr3VarA2, (Throwable) null);
                        return j03.a;
                    }
                } catch (Throwable th) {
                    cancellationException2 = th;
                    rr3Var3 = rr3VarA2;
                }
            } else {
                rr3VarA = hs3.a(s11Var, tv.l(), true);
                try {
                    ng1Var = ro2Var3.f;
                    this.a = ro2Var3;
                    this.b = str;
                    this.c = rr3VarA;
                    this.d = rr3VarA;
                    this.e = ng1Var;
                    this.f = 2;
                    if (ng1Var.c(null, this) != objF) {
                        ro2Var = ro2Var3;
                        rr3Var2 = rr3VarA;
                        hj3Var2 = ro2Var.h;
                        if (hj3Var2 == null) {
                        }
                        ro2Var.b.getClass();
                        ro2Var.g = SystemClock.elapsedRealtime();
                        lq2 lq2Var2 = new lq2();
                        if (str.length() > 0) {
                        }
                        ((du2) hj3Var2).a(new mq2(lq2Var2));
                        b21Var2 = ro2Var.i;
                        if (b21Var2 != null) {
                        }
                        ro2Var.i = zn.d(ro2Var.a, (a20) null, (s20) null, new po2(ro2Var, null), 3, (Object) null);
                        j03 j03Var2 = j03.a;
                        ng1Var2.b(null);
                        fu.a(rr3VarA, (Throwable) null);
                        return j03.a;
                    }
                } catch (Throwable th2) {
                    cancellationException = th2;
                    rr3Var = rr3VarA;
                    rr3VarA.b(cancellationException);
                    if (!(cancellationException instanceof la4)) {
                    }
                }
            }
            return objF;
        }
        if (i != 1) {
            if (i != 2) {
                t72.a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ng1 ng1Var3 = this.e;
            rr3VarA = this.d;
            rr3Var2 = this.c;
            String str3 = this.b;
            ro2Var = this.a;
            try {
                n32.b(obj);
                str = str3;
                ng1Var = ng1Var3;
                try {
                    hj3Var2 = ro2Var.h;
                    if (hj3Var2 == null) {
                        Context context = ro2Var.d.a;
                        Context applicationContext = context.getApplicationContext();
                        if (applicationContext != null) {
                            context = applicationContext;
                        }
                        du2 du2Var = new du2(new iu2(context));
                        ro2Var.h = du2Var;
                        hj3Var2 = du2Var;
                    }
                    ro2Var.b.getClass();
                    ro2Var.g = SystemClock.elapsedRealtime();
                    lq2 lq2Var22 = new lq2();
                    if (str.length() > 0) {
                        lq2Var22.a.add(str);
                    }
                    ((du2) hj3Var2).a(new mq2(lq2Var22));
                    b21Var2 = ro2Var.i;
                    if (b21Var2 != null) {
                        a.a(b21Var2, (CancellationException) null, 1, (Object) null);
                    }
                    ro2Var.i = zn.d(ro2Var.a, (a20) null, (s20) null, new po2(ro2Var, null), 3, (Object) null);
                    j03 j03Var22 = j03.a;
                    ng1Var2.b(null);
                    fu.a(rr3VarA, (Throwable) null);
                    return j03.a;
                } finally {
                }
            } catch (Throwable th3) {
                cancellationException = th3;
                rr3Var = rr3VarA;
                rr3VarA = rr3Var2;
                try {
                    rr3VarA.b(cancellationException);
                    if (!(cancellationException instanceof la4)) {
                        throw cancellationException;
                    }
                    if (!(cancellationException instanceof dw2) && !(cancellationException instanceof CancellationException)) {
                        rr3VarA.a(cancellationException);
                    }
                    if (cancellationException instanceof dw2) {
                        throw new i21((dw2) cancellationException);
                    }
                    if (cancellationException instanceof CancellationException) {
                        throw new wz0(cancellationException);
                    }
                    if (cancellationException instanceof w01) {
                        throw cancellationException;
                    }
                    throw new b01(cancellationException);
                } finally {
                    try {
                        throw th;
                    } finally {
                    }
                }
            }
        }
        ng1 ng1Var4 = this.e;
        rr3VarA2 = this.d;
        rr3 rr3Var5 = this.c;
        str2 = this.b;
        ro2Var2 = this.a;
        try {
            n32.b(obj);
            rr3Var4 = rr3Var5;
            ng1Var2 = ng1Var4;
            try {
                try {
                    hj3Var = ro2Var2.h;
                    if (hj3Var == null) {
                        Context context2 = ro2Var2.d.a;
                        Context applicationContext2 = context2.getApplicationContext();
                        if (applicationContext2 != null) {
                            context2 = applicationContext2;
                        }
                        du2 du2Var2 = new du2(new iu2(context2));
                        ro2Var2.h = du2Var2;
                        hj3Var = du2Var2;
                    }
                    ro2Var2.b.getClass();
                    ro2Var2.g = SystemClock.elapsedRealtime();
                    lq2 lq2Var3 = new lq2();
                    if (str2.length() > 0) {
                        lq2Var3.a.add(str2);
                    }
                    ((du2) hj3Var).a(new mq2(lq2Var3));
                    b21Var = ro2Var2.i;
                    if (b21Var != null) {
                        a.a(b21Var, (CancellationException) null, 1, (Object) null);
                    }
                    ro2Var2.i = zn.d(ro2Var2.a, (a20) null, (s20) null, new po2(ro2Var2, null), 3, (Object) null);
                    j03 j03Var3 = j03.a;
                    ng1Var2.b(null);
                    fu.a(rr3VarA2, (Throwable) null);
                    return j03.a;
                } catch (Throwable th4) {
                    cancellationException2 = th4;
                    rr3Var5 = rr3Var4;
                    rr3Var3 = rr3VarA2;
                    rr3VarA2 = rr3Var5;
                    rr3VarA2.b(cancellationException2);
                    if (cancellationException2 instanceof la4) {
                    }
                }
            } finally {
            }
        } catch (Throwable th5) {
            cancellationException2 = th5;
            rr3Var3 = rr3VarA2;
            rr3VarA2 = rr3Var5;
            rr3VarA2.b(cancellationException2);
            if (cancellationException2 instanceof la4) {
            }
        }
        try {
            rr3VarA2.b(cancellationException2);
            if (cancellationException2 instanceof la4) {
                throw cancellationException2;
            }
            if (!(cancellationException2 instanceof dw2) && !(cancellationException2 instanceof CancellationException)) {
                rr3VarA2.a(cancellationException2);
            }
            if (cancellationException2 instanceof dw2) {
                throw new i21((dw2) cancellationException2);
            }
            if (cancellationException2 instanceof CancellationException) {
                throw new wz0(cancellationException2);
            }
            if (cancellationException2 instanceof w01) {
                throw cancellationException2;
            }
            throw new b01(cancellationException2);
        } finally {
        }
    }
}
