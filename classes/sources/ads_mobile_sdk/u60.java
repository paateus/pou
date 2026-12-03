package ads_mobile_sdk;

import java.util.concurrent.atomic.AtomicReference;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class u60 extends lt2 implements bn0 {
    public int a;
    public final /* synthetic */ k70 b;
    public final /* synthetic */ long c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u60(k70 k70Var, long j, r10 r10Var) {
        super(2, r10Var);
        this.b = k70Var;
        this.c = j;
    }

    public final r10 create(Object obj, r10 r10Var) {
        return new u60(this.b, this.c, r10Var);
    }

    public final Object invoke(Object obj, Object obj2) {
        return new u60(this.b, this.c, (r10) obj2).invokeSuspend(j03.a);
    }

    public final Object invokeSuspend(Object obj) {
        Object objF = xz0.f();
        int i = this.a;
        if (i == 0) {
            n32.b(obj);
            k70 k70Var = this.b;
            AtomicReference atomicReference = k70Var.m;
            defpackage.dx dxVar = k70Var.o;
            Long lD = fn.d(this.c);
            this.a = 1;
            if (k70Var.a(atomicReference, dxVar, lD, (r10) this) == objF) {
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
