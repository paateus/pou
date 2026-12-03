package ads_mobile_sdk;

import com.google.android.play.core.hsdp.service.HsdpDeepLinkService;
import com.google.android.play.core.hsdp.service.HsdpPrewarmRequest;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class o61 extends lt2 implements bn0 {
    public int a;
    public final /* synthetic */ p61 b;
    public final /* synthetic */ HsdpPrewarmRequest c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o61(p61 p61Var, HsdpPrewarmRequest hsdpPrewarmRequest, r10 r10Var) {
        super(2, r10Var);
        this.b = p61Var;
        this.c = hsdpPrewarmRequest;
    }

    public final r10 create(Object obj, r10 r10Var) {
        return new o61(this.b, this.c, r10Var);
    }

    public final Object invoke(Object obj, Object obj2) {
        return new o61(this.b, this.c, (r10) obj2).invokeSuspend(j03.a);
    }

    public final Object invokeSuspend(Object obj) {
        Object objF = xz0.f();
        int i = this.a;
        if (i == 0) {
            n32.b(obj);
            p61 p61Var = this.b;
            HsdpPrewarmRequest hsdpPrewarmRequest = this.c;
            this.a = 1;
            zp zpVar = new zp(wz0.c(this), 1);
            zpVar.G();
            n61 n61Var = new n61(new AtomicBoolean(false), zpVar);
            synchronized (((HsdpDeepLinkService) p61Var.c.getValue())) {
                ((HsdpDeepLinkService) p61Var.c.getValue()).b(tv.p(hsdpPrewarmRequest), n61Var);
                j03 j03Var = j03.a;
            }
            Object objA = zpVar.A();
            if (objA == xz0.f()) {
                t40.c(this);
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
