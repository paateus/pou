package ads_mobile_sdk;

import defpackage.aw3;
import defpackage.la4;
import java.util.WeakHashMap;
import java.util.concurrent.CancellationException;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class r1 {
    public final aw3 a;

    public r1(aw3 aw3Var) {
        aw3Var.getClass();
        this.a = aw3Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0075 A[Catch: all -> 0x0081, TryCatch #0 {all -> 0x0081, blocks: (B:28:0x006e, B:30:0x0075, B:32:0x0079, B:34:0x007d, B:37:0x0083, B:39:0x0087, B:41:0x008b, B:43:0x008f, B:44:0x0090, B:45:0x0095, B:46:0x0096, B:47:0x009d, B:48:0x009e, B:49:0x00a5, B:50:0x00a6), top: B:55:0x006e }] */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00a6 A[Catch: all -> 0x0081, TRY_LEAVE, TryCatch #0 {all -> 0x0081, blocks: (B:28:0x006e, B:30:0x0075, B:32:0x0079, B:34:0x007d, B:37:0x0083, B:39:0x0087, B:41:0x008b, B:43:0x008f, B:44:0x0090, B:45:0x0095, B:46:0x0096, B:47:0x009d, B:48:0x009e, B:49:0x00a5, B:50:0x00a6), top: B:55:0x006e }] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(nm0 nm0Var, r10 r10Var) {
        p1 p1Var;
        rr3 rr3Var;
        CancellationException th;
        rr3 rr3Var2;
        if (r10Var instanceof p1) {
            p1Var = (p1) r10Var;
            int i = p1Var.e;
            if ((i & Integer.MIN_VALUE) != 0) {
                p1Var.e = i - Integer.MIN_VALUE;
            } else {
                p1Var = new p1(this, r10Var);
            }
        }
        Object obj = p1Var.c;
        Object objF = xz0.f();
        int i2 = p1Var.e;
        if (i2 == 0) {
            n32.b(obj);
            s11 s11Var = s11.CUI_NAME_PERSISTENT_CACHE_METADATA_WRITE;
            WeakHashMap weakHashMap = hs3.a;
            rr3 rr3VarA = hs3.a(s11Var, tv.l(), true);
            try {
                defpackage.n40 n40Var = (defpackage.n40) this.a.get();
                q1 q1Var = new q1(nm0Var, null);
                p1Var.a = rr3VarA;
                p1Var.b = rr3VarA;
                p1Var.e = 1;
                Object objA = n40Var.a(q1Var, p1Var);
                if (objA == objF) {
                    return objF;
                }
                rr3Var = rr3VarA;
                obj = objA;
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
            rr3Var2 = p1Var.b;
            rr3Var = p1Var.a;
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
        fu.a(rr3Var2, (Throwable) null);
        return j03.a;
    }
}
