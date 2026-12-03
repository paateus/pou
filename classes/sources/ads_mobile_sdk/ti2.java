package ads_mobile_sdk;

import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CancellationException;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class ti2 extends lt2 implements bn0 {
    public final /* synthetic */ vi2 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ti2(vi2 vi2Var, r10 r10Var) {
        super(2, r10Var);
        this.a = vi2Var;
    }

    public final r10 create(Object obj, r10 r10Var) {
        return new ti2(this.a, r10Var);
    }

    public final Object invoke(Object obj, Object obj2) {
        return new ti2(this.a, (r10) obj2).invokeSuspend(j03.a);
    }

    public final Object invokeSuspend(Object obj) {
        xz0.f();
        n32.b(obj);
        List list = this.a.g;
        if (list == null) {
            vz0.l("renderingJobs");
            list = null;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ((b21) it.next()).c(new CancellationException("Best possible ad config has been rendered, cancelling inflight renderers."));
        }
        return j03.a;
    }
}
