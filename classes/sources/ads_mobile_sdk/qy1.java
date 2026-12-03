package ads_mobile_sdk;

import defpackage.ja4;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class qy1 extends lt2 implements bn0 {
    public int a;
    public final /* synthetic */ ry1 b;
    public final /* synthetic */ f81 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qy1(ry1 ry1Var, f81 f81Var, r10 r10Var) {
        super(2, r10Var);
        this.b = ry1Var;
        this.c = f81Var;
    }

    public final r10 create(Object obj, r10 r10Var) {
        return new qy1(this.b, this.c, r10Var);
    }

    public final Object invoke(Object obj, Object obj2) {
        return new qy1(this.b, this.c, (r10) obj2).invokeSuspend(j03.a);
    }

    public final Object invokeSuspend(Object obj) throws ok1 {
        Object objF = xz0.f();
        int i = this.a;
        if (i == 0) {
            n32.b(obj);
            defpackage.dm3 dm3Var = this.b.c;
            f81 f81Var = this.c;
            this.a = 1;
            obj = defpackage.dm3.b(dm3Var, f81Var, null, false, this, 30);
            if (obj == objF) {
                return objF;
            }
        } else {
            if (i != 1) {
                t72.a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            n32.b(obj);
        }
        ja4 ja4Var = (ja4) obj;
        if (ja4Var instanceof q01) {
            p53 p53Var = ((h81) ((q01) ja4Var).b).d;
            if (p53Var != null) {
                return p53.a(p53Var);
            }
        } else if (!(ja4Var instanceof i01)) {
            defpackage.iq3.a();
            return null;
        }
        return null;
    }
}
