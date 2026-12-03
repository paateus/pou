package ads_mobile_sdk;

import defpackage.xm3;
import java.util.Map;
import org.chromium.net.UrlResponseInfo;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class q60 extends lt2 implements bn0 {
    public int a;
    public final /* synthetic */ f81 b;
    public final /* synthetic */ UrlResponseInfo c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q60(f81 f81Var, UrlResponseInfo urlResponseInfo, r10 r10Var) {
        super(2, r10Var);
        this.b = f81Var;
        this.c = urlResponseInfo;
    }

    public final r10 create(Object obj, r10 r10Var) {
        return new q60(this.b, this.c, r10Var);
    }

    public final Object invoke(Object obj, Object obj2) {
        return new q60(this.b, this.c, (r10) obj2).invokeSuspend(j03.a);
    }

    public final Object invokeSuspend(Object obj) {
        Object objF = xz0.f();
        int i = this.a;
        if (i == 0) {
            n32.b(obj);
            defpackage.ep3 ep3Var = this.b.f;
            if (ep3Var != null) {
                Map allHeaders = this.c.getAllHeaders();
                allHeaders.getClass();
                this.a = 1;
                if (((xm3) ep3Var).a(allHeaders, (r10) this) == objF) {
                    return objF;
                }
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
