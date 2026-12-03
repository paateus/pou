package ads_mobile_sdk;

import android.os.IInterface;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class vt3 extends lt2 implements bn0 {
    public final /* synthetic */ wt3 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vt3(wt3 wt3Var, r10 r10Var) {
        super(2, r10Var);
        this.a = wt3Var;
    }

    public final r10 create(Object obj, r10 r10Var) {
        return new vt3(this.a, r10Var);
    }

    public final Object invoke(Object obj, Object obj2) {
        return new vt3(this.a, (r10) obj2).invokeSuspend(j03.a);
    }

    public final Object invokeSuspend(Object obj) {
        xz0.f();
        n32.b(obj);
        try {
            IInterface service = this.a.d.getService();
            service.getClass();
            String packageName = this.a.b.getPackageName();
            packageName.getClass();
            ((defpackage.by3) ((defpackage.o14) service)).x0(new dl0(packageName), this.a);
        } catch (Throwable th) {
            wt3 wt3Var = this.a;
            j01 j01Var = new j01(th, null, null, 6);
            int i = wt3.i;
            if (!wt3Var.f.getAndSet(true)) {
                wt3Var.h.L(j01Var);
            }
            ((as3) this.a.c).a("Throwable caught getting trustless token", th);
        }
        return j03.a;
    }
}
