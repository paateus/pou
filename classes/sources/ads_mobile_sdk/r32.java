package ads_mobile_sdk;

import android.view.ViewGroup;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class r32 extends lt2 implements bn0 {
    public int a;
    public final /* synthetic */ t32 b;
    public final /* synthetic */ ViewGroup c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r32(t32 t32Var, ViewGroup viewGroup, r10 r10Var) {
        super(2, r10Var);
        this.b = t32Var;
        this.c = viewGroup;
    }

    public final r10 create(Object obj, r10 r10Var) {
        return new r32(this.b, this.c, r10Var);
    }

    public final Object invoke(Object obj, Object obj2) {
        return new r32(this.b, this.c, (r10) obj2).invokeSuspend(j03.a);
    }

    public final Object invokeSuspend(Object obj) {
        Object objA;
        String strS;
        Object objF = xz0.f();
        int i = this.a;
        if (i == 0) {
            n32.b(obj);
            t32 t32Var = this.b;
            boolean z = this.c != null;
            this.a = 1;
            s02 s02Var = t32Var.c;
            if (s02Var.j == null || s02Var.a != 6 || (strS = t32Var.g.s()) == null || (objA = t32Var.f.a(strS, this, z)) != xz0.f()) {
                objA = j03.a;
            }
            if (objA == objF) {
                return objF;
            }
        } else {
            if (i != 1) {
                t72.a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            n32.b(obj);
        }
        return j03.a;
    }
}
