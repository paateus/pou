package ads_mobile_sdk;

import com.google.android.play.core.hsdp.service.HsdpDeepLinkService;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class m61 extends lt2 implements bn0 {
    public int a;
    public final /* synthetic */ p61 b;
    public final /* synthetic */ String c;
    public final /* synthetic */ String d;
    public final /* synthetic */ Map e;
    public final /* synthetic */ boolean f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m61(p61 p61Var, String str, String str2, Map map, boolean z, r10 r10Var) {
        super(2, r10Var);
        this.b = p61Var;
        this.c = str;
        this.d = str2;
        this.e = map;
        this.f = z;
    }

    public final r10 create(Object obj, r10 r10Var) {
        return new m61(this.b, this.c, this.d, this.e, this.f, r10Var);
    }

    public final Object invoke(Object obj, Object obj2) {
        return create((o20) obj, (r10) obj2).invokeSuspend(j03.a);
    }

    public final Object invokeSuspend(Object obj) {
        Object objF = xz0.f();
        int i = this.a;
        if (i == 0) {
            n32.b(obj);
            p61 p61Var = this.b;
            String str = this.c;
            String str2 = this.d;
            Map map = this.e;
            boolean z = this.f;
            this.a = 1;
            zp zpVar = new zp(wz0.c(this), 1);
            zpVar.G();
            l61 l61Var = new l61(new AtomicBoolean(false), zpVar);
            synchronized (((HsdpDeepLinkService) p61Var.c.getValue())) {
                ((HsdpDeepLinkService) p61Var.c.getValue()).a(str, str2, l61Var, map, z);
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
