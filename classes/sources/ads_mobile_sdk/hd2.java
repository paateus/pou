package ads_mobile_sdk;

import defpackage.la4;
import java.util.List;
import java.util.concurrent.CancellationException;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class hd2 extends lt2 implements bn0 {
    public rr3 a;
    public rr3 b;
    public int c;
    public final /* synthetic */ kd2 d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hd2(kd2 kd2Var, r10 r10Var) {
        super(2, r10Var);
        this.d = kd2Var;
    }

    public final r10 create(Object obj, r10 r10Var) {
        return new hd2(this.d, r10Var);
    }

    public final Object invoke(Object obj, Object obj2) {
        return new hd2(this.d, (r10) obj2).invokeSuspend(j03.a);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:32:0x007e A[Catch: all -> 0x008a, TryCatch #6 {all -> 0x008a, blocks: (B:30:0x0077, B:32:0x007e, B:34:0x0082, B:36:0x0086, B:39:0x008c, B:41:0x0090, B:43:0x0094, B:45:0x0098, B:46:0x0099, B:47:0x009e, B:48:0x009f, B:49:0x00a6, B:50:0x00a7, B:51:0x00ae, B:52:0x00af), top: B:108:0x0077 }] */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00af A[Catch: all -> 0x008a, TRY_LEAVE, TryCatch #6 {all -> 0x008a, blocks: (B:30:0x0077, B:32:0x007e, B:34:0x0082, B:36:0x0086, B:39:0x008c, B:41:0x0090, B:43:0x0094, B:45:0x0098, B:46:0x0099, B:47:0x009e, B:48:0x009f, B:49:0x00a6, B:50:0x00a7, B:51:0x00ae, B:52:0x00af), top: B:108:0x0077 }] */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00e1 A[Catch: all -> 0x00ed, TryCatch #7 {all -> 0x00ed, blocks: (B:69:0x00da, B:71:0x00e1, B:73:0x00e5, B:75:0x00e9, B:78:0x00ef, B:80:0x00f3, B:82:0x00f7, B:84:0x00fb, B:85:0x00fc, B:86:0x0101, B:87:0x0102, B:88:0x0109, B:89:0x010a, B:90:0x0111, B:91:0x0112), top: B:109:0x00da }] */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0112 A[Catch: all -> 0x00ed, TRY_LEAVE, TryCatch #7 {all -> 0x00ed, blocks: (B:69:0x00da, B:71:0x00e1, B:73:0x00e5, B:75:0x00e9, B:78:0x00ef, B:80:0x00f3, B:82:0x00f7, B:84:0x00fb, B:85:0x00fc, B:86:0x0101, B:87:0x0102, B:88:0x0109, B:89:0x010a, B:90:0x0111, B:91:0x0112), top: B:109:0x00da }] */
    /* JADX WARN: Type inference failed for: r12v32, types: [ads_mobile_sdk.rr3] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        rr3 rr3VarA;
        CancellationException th;
        rr3 rr3Var;
        tu2 tu2VarA;
        CancellationException th2;
        rr3 rr3Var2;
        Object objF = xz0.f();
        int i = this.c;
        if (i == 0) {
            n32.b(obj);
            kd2 kd2Var = this.d;
            g83 g83Var = kd2Var.g;
            s11 s11Var = s11.CUI_NAME_SDKINIT_INIT_OMID;
            List listL = tv.l();
            ks3 ks3Var = new ks3(new n03(), new tn1(), new m33(), new zb());
            if (hs3.b().a == null) {
                tu2VarA = g83.a(g83Var, s11Var, listL, ks3Var);
                try {
                    this.a = tu2VarA;
                    this.b = tu2VarA;
                    this.c = 1;
                    if (kd2.a(kd2Var, (r10) this) != objF) {
                        rr3Var2 = tu2VarA;
                        j03 j03Var = j03.a;
                        fu.a(rr3Var2, (Throwable) null);
                    }
                } catch (Throwable th3) {
                    th2 = th3;
                    rr3Var2 = tu2VarA;
                    tu2VarA.b(th2);
                    if (!(th2 instanceof la4)) {
                        throw th2;
                    }
                    if (!(th2 instanceof dw2) && !(th2 instanceof CancellationException)) {
                        tu2VarA.a(th2);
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
                }
            } else {
                rr3VarA = hs3.a(s11Var, tv.l(), true);
                try {
                    this.a = rr3VarA;
                    this.b = rr3VarA;
                    this.c = 2;
                    if (kd2.a(kd2Var, (r10) this) != objF) {
                        rr3Var = rr3VarA;
                        j03 j03Var2 = j03.a;
                        fu.a(rr3Var, (Throwable) null);
                    }
                } catch (Throwable th4) {
                    th = th4;
                    rr3Var = rr3VarA;
                    rr3VarA.b(th);
                    if (!(th instanceof la4)) {
                        throw th;
                    }
                    if (!(th instanceof dw2) && !(th instanceof CancellationException)) {
                        rr3VarA.a(th);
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
                }
            }
            return objF;
        }
        if (i == 1) {
            rr3Var2 = this.b;
            ?? r12 = this.a;
            try {
                n32.b(obj);
                j03 j03Var3 = j03.a;
                fu.a(rr3Var2, (Throwable) null);
            } catch (Throwable th5) {
                th2 = th5;
                tu2VarA = r12;
                try {
                    tu2VarA.b(th2);
                    if (!(th2 instanceof la4)) {
                    }
                } finally {
                }
            }
        } else {
            if (i != 2) {
                t72.a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            rr3Var = this.b;
            rr3 rr3Var3 = this.a;
            try {
                n32.b(obj);
                j03 j03Var22 = j03.a;
                fu.a(rr3Var, (Throwable) null);
            } catch (Throwable th6) {
                th = th6;
                rr3VarA = rr3Var3;
                try {
                    rr3VarA.b(th);
                    if (!(th instanceof la4)) {
                    }
                } finally {
                    try {
                        throw th;
                    } finally {
                    }
                }
            }
        }
        return j03.a;
    }
}
