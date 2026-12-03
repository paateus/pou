package ads_mobile_sdk;

import defpackage.ng1;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class bx3 extends lt2 implements bn0 {
    public ng1 a;
    public dx3 b;
    public String c;
    public int d;
    public final /* synthetic */ dx3 e;
    public final /* synthetic */ String f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bx3(dx3 dx3Var, String str, r10 r10Var) {
        super(2, r10Var);
        this.e = dx3Var;
        this.f = str;
    }

    public final r10 create(Object obj, r10 r10Var) {
        return new bx3(this.e, this.f, r10Var);
    }

    public final Object invoke(Object obj, Object obj2) {
        return new bx3(this.e, this.f, (r10) obj2).invokeSuspend(j03.a);
    }

    public final Object invokeSuspend(Object obj) {
        dx3 dx3Var;
        ng1 ng1Var;
        String str;
        Object objF = xz0.f();
        int i = this.d;
        if (i == 0) {
            n32.b(obj);
            jw0 jw0Var = this.e.c;
            String str2 = this.f;
            str2.getClass();
            this.d = 1;
            Object objA = ((defpackage.n40) jw0Var.a.get()).a(new ew0(str2, null), this);
            if (objA != xz0.f()) {
                objA = j03.a;
            }
            if (objA != objF) {
            }
            return objF;
        }
        if (i != 1) {
            if (i != 2) {
                t72.a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            str = this.c;
            dx3Var = this.b;
            ng1Var = this.a;
            n32.b(obj);
            try {
                str.getClass();
                int i2 = dx3.k;
                dx3Var.a(str);
                return j03.a;
            } finally {
                ng1Var.b(null);
            }
        }
        n32.b(obj);
        dx3Var = this.e;
        ng1 ng1Var2 = dx3Var.h;
        String str3 = this.f;
        this.a = ng1Var2;
        this.b = dx3Var;
        this.c = str3;
        this.d = 2;
        if (ng1Var2.c(null, this) != objF) {
            ng1Var = ng1Var2;
            str = str3;
            str.getClass();
            int i22 = dx3.k;
            dx3Var.a(str);
            return j03.a;
        }
        return objF;
    }
}
