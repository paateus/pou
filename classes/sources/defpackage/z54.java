package defpackage;

import ads_mobile_sdk.b01;
import ads_mobile_sdk.gh3;
import ads_mobile_sdk.hs3;
import ads_mobile_sdk.i01;
import ads_mobile_sdk.i21;
import ads_mobile_sdk.q11;
import ads_mobile_sdk.qh3;
import ads_mobile_sdk.rr3;
import ads_mobile_sdk.s11;
import ads_mobile_sdk.w01;
import ads_mobile_sdk.wz0;
import ads_mobile_sdk.xs3;
import ads_mobile_sdk.y11;
import java.util.WeakHashMap;
import java.util.concurrent.CancellationException;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public interface z54 {
    /* JADX WARN: Removed duplicated region for block: B:32:0x0085 A[Catch: all -> 0x0091, TryCatch #0 {all -> 0x0091, blocks: (B:30:0x007e, B:32:0x0085, B:34:0x0089, B:36:0x008d, B:39:0x0093, B:41:0x0097, B:43:0x009b, B:45:0x009f, B:46:0x00a0, B:47:0x00a5, B:48:0x00a6, B:49:0x00ad, B:50:0x00ae, B:51:0x00b5, B:52:0x00b6), top: B:57:0x007e }] */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00b6 A[Catch: all -> 0x0091, TRY_LEAVE, TryCatch #0 {all -> 0x0091, blocks: (B:30:0x007e, B:32:0x0085, B:34:0x0089, B:36:0x008d, B:39:0x0093, B:41:0x0097, B:43:0x009b, B:45:0x009f, B:46:0x00a0, B:47:0x00a5, B:48:0x00a6, B:49:0x00ad, B:50:0x00ae, B:51:0x00b5, B:52:0x00b6), top: B:57:0x007e }] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    static /* synthetic */ Object a(z54 z54Var, r10 r10Var) {
        qh3 qh3Var;
        rr3 rr3Var;
        CancellationException th;
        rr3 rr3Var2;
        if (r10Var instanceof qh3) {
            qh3Var = (qh3) r10Var;
            int i = qh3Var.e;
            if ((i & Integer.MIN_VALUE) != 0) {
                qh3Var.e = i - Integer.MIN_VALUE;
            } else {
                qh3Var = new qh3(z54Var, r10Var);
            }
        }
        Object obj = qh3Var.c;
        Object objF = xz0.f();
        int i2 = qh3Var.e;
        q11 q11Var = null;
        if (i2 == 0) {
            n32.b(obj);
            s11 s11Var = s11.CUI_NAME_SIGNAL;
            WeakHashMap weakHashMap = hs3.a;
            rr3 rr3VarA = hs3.a(s11Var, tv.l(), true);
            try {
                hs3.a().e().t = new gh3(z54Var.f(), q11Var, 6);
                qh3Var.a = rr3VarA;
                qh3Var.b = rr3VarA;
                qh3Var.e = 1;
                Object objS = z54Var.s(qh3Var);
                if (objS == objF) {
                    return objF;
                }
                rr3Var = rr3VarA;
                obj = objS;
                rr3Var2 = rr3Var;
            } catch (Throwable th2) {
                rr3Var = rr3VarA;
                th = th2;
                rr3Var2 = rr3Var;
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
            }
        } else {
            if (i2 != 1) {
                t72.a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            rr3Var2 = qh3Var.b;
            rr3Var = qh3Var.a;
            try {
                n32.b(obj);
            } catch (Throwable th3) {
                th = th3;
                try {
                    rr3Var.b(th);
                    if (!(th instanceof la4)) {
                    }
                } finally {
                }
            }
        }
        ja4 ja4Var = (ja4) obj;
        if (ja4Var instanceof i01) {
            xs3.a((i01) ja4Var, false);
        }
        fu.a(rr3Var2, (Throwable) null);
        return ja4Var;
    }

    default Object b(r10 r10Var) {
        return a(this, r10Var);
    }

    y11 f();

    Object s(r10 r10Var);
}
