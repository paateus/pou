package ads_mobile_sdk;

import defpackage.ng1;
import java.util.concurrent.CancellationException;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class if2 extends lt2 implements bn0 {
    public Object a;
    public Object b;
    public ng1 c;
    public vf2 d;
    public int e;
    public final /* synthetic */ e12 f;
    public final /* synthetic */ vf2 g;
    public final /* synthetic */ String h;
    public final /* synthetic */ e12 i;
    public final /* synthetic */ x91 j;
    public final /* synthetic */ e12 k;
    public final /* synthetic */ boolean l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public if2(e12 e12Var, vf2 vf2Var, String str, e12 e12Var2, x91 x91Var, e12 e12Var3, boolean z, r10 r10Var) {
        super(2, r10Var);
        this.f = e12Var;
        this.g = vf2Var;
        this.h = str;
        this.i = e12Var2;
        this.j = x91Var;
        this.k = e12Var3;
        this.l = z;
    }

    public final r10 create(Object obj, r10 r10Var) {
        return new if2(this.f, this.g, this.h, this.i, this.j, this.k, this.l, r10Var);
    }

    public final Object invoke(Object obj, Object obj2) {
        return create((o20) obj, (r10) obj2).invokeSuspend(j03.a);
    }

    /* JADX WARN: Removed duplicated region for block: B:47:0x00c1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        o50 o50Var;
        Object objG;
        r31 r31Var;
        Object objG2;
        ng1 ng1Var;
        vf2 vf2Var;
        ng1 ng1Var2;
        defpackage.lv3 lv3Var;
        vf2 vf2Var2;
        ng1 ng1Var3;
        r31 r31Var2;
        Object objF = xz0.f();
        int i = this.e;
        try {
        } catch (CancellationException unused) {
            f01.c("omid session creation was cancelled in onAdWillBeReturned", null);
        }
        if (i == 0) {
            n32.b(obj);
            Object obj2 = this.f.a;
            if (obj2 == null) {
                vz0.l("deferredWebView");
                o50Var = null;
            } else {
                o50Var = (o50) obj2;
            }
            this.e = 1;
            objG = o50Var.G(this);
            if (objG == objF) {
            }
            return objF;
        }
        if (i != 1) {
            if (i == 2) {
                vf2Var = (vf2) this.b;
                ng1 ng1Var4 = (ng1) this.a;
                n32.b(obj);
                ng1Var = ng1Var4;
                try {
                    vf2Var.j = null;
                    return j03.a;
                } finally {
                }
            }
            if (i != 3) {
                if (i != 4) {
                    t72.a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                vf2Var2 = this.d;
                ng1Var3 = this.c;
                lv3Var = (defpackage.lv3) this.b;
                r31Var2 = (r31) this.a;
                n32.b(obj);
                try {
                    vf2Var2.l = lv3Var;
                    vf2Var2.k = r31Var2;
                    j03 j03Var = j03.a;
                    ng1Var.b(null);
                    return j03.a;
                } finally {
                }
            }
            r31 r31Var3 = (r31) this.a;
            n32.b(obj);
            r31Var = r31Var3;
            objG2 = obj;
            defpackage.lv3 lv3Var2 = (defpackage.lv3) objG2;
            vf2 vf2Var3 = this.g;
            ng1Var2 = vf2Var3.i;
            this.a = r31Var;
            this.b = lv3Var2;
            this.c = ng1Var2;
            this.d = vf2Var3;
            this.e = 4;
            if (ng1Var2.c(null, this) != objF) {
                lv3Var = lv3Var2;
                vf2Var2 = vf2Var3;
                ng1Var3 = ng1Var2;
                r31Var2 = r31Var;
                vf2Var2.l = lv3Var;
                vf2Var2.k = r31Var2;
                j03 j03Var2 = j03.a;
                ng1Var.b(null);
                return j03.a;
            }
            return objF;
        }
        n32.b(obj);
        objG = obj;
        r31Var = (r31) objG;
        vf2 vf2Var4 = this.g;
        if (r31Var == null) {
            ng1Var = vf2Var4.i;
            this.a = ng1Var;
            this.b = vf2Var4;
            this.e = 2;
            if (ng1Var.c(null, this) != objF) {
                vf2Var = vf2Var4;
                vf2Var.j = null;
                return j03.a;
            }
        } else {
            a20 a20Var = vf2Var4.b;
            hf2 hf2Var = new hf2(vf2Var4, r31Var, this.h, this.i, this.j, this.k, this.l, null);
            this.a = r31Var;
            this.e = 3;
            objG2 = zn.g(a20Var, hf2Var, this);
            if (objG2 != objF) {
                defpackage.lv3 lv3Var22 = (defpackage.lv3) objG2;
                vf2 vf2Var32 = this.g;
                ng1Var2 = vf2Var32.i;
                this.a = r31Var;
                this.b = lv3Var22;
                this.c = ng1Var2;
                this.d = vf2Var32;
                this.e = 4;
                if (ng1Var2.c(null, this) != objF) {
                }
            }
        }
        return objF;
    }
}
