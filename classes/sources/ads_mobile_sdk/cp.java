package ads_mobile_sdk;

import defpackage.fd4;
import defpackage.ng1;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class cp implements fd4 {
    public final defpackage.xo3 a;
    public final ng1 b;
    public Boolean c;

    public cp(o20 o20Var, defpackage.xo3 xo3Var) {
        o20Var.getClass();
        xo3Var.getClass();
        this.a = xo3Var;
        this.b = tg1.b(false, 1, (Object) null);
    }

    /* JADX WARN: Code restructure failed: missing block: B:35:0x008c, code lost:
    
        if (r2.a(false, r0) == r1) goto L45;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.fd4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(boolean z, r10 r10Var) throws Throwable {
        bp bpVar;
        ng1 ng1Var;
        ng1 ng1Var2;
        cp cpVar;
        boolean z2;
        if (r10Var instanceof bp) {
            bpVar = (bp) r10Var;
            int i = bpVar.f;
            if ((i & Integer.MIN_VALUE) != 0) {
                bpVar.f = i - Integer.MIN_VALUE;
            } else {
                bpVar = new bp(this, r10Var);
            }
        }
        Object obj = bpVar.d;
        Object objF = xz0.f();
        int i2 = bpVar.f;
        try {
            if (i2 == 0) {
                n32.b(obj);
                ng1Var = this.b;
                bpVar.a = this;
                bpVar.b = ng1Var;
                bpVar.c = z;
                bpVar.f = 1;
                if (ng1Var.c(null, bpVar) != objF) {
                }
                return objF;
            }
            if (i2 != 1) {
                if (i2 != 2 && i2 != 3) {
                    t72.a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                z2 = bpVar.c;
                ng1Var2 = bpVar.b;
                cpVar = bpVar.a;
                try {
                    n32.b(obj);
                    cpVar.c = fn.a(z2);
                    j03 j03Var = j03.a;
                    ng1Var2.b(null);
                    return j03Var;
                } catch (Throwable th) {
                    th = th;
                    ng1Var2.b(null);
                    throw th;
                }
            }
            z = bpVar.c;
            ng1 ng1Var3 = bpVar.b;
            cp cpVar2 = bpVar.a;
            n32.b(obj);
            ng1Var = ng1Var3;
            this = cpVar2;
            if (this.c != null) {
                defpackage.xo3 xo3Var = this.a;
                if (z) {
                    bpVar.a = this;
                    bpVar.b = ng1Var;
                    bpVar.c = z;
                    bpVar.f = 2;
                    if (xo3Var.c(false, bpVar) == objF) {
                        return objF;
                    }
                } else {
                    bpVar.a = this;
                    bpVar.b = ng1Var;
                    bpVar.c = z;
                    bpVar.f = 3;
                }
            }
            cpVar = this;
            z2 = z;
            ng1Var2 = ng1Var;
            cpVar.c = fn.a(z2);
            j03 j03Var2 = j03.a;
            ng1Var2.b(null);
            return j03Var2;
        } catch (Throwable th2) {
            th = th2;
            ng1Var2 = ng1Var;
            ng1Var2.b(null);
            throw th;
        }
    }
}
