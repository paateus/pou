package defpackage;

import com.fyber.inneractive.sdk.network.t;
import com.fyber.inneractive.sdk.network.w;
import com.fyber.inneractive.sdk.util.IAlog;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class tf3 {
    public static final tf3 b = new tf3();
    public nd3 a;

    public static void a(zj3 zj3Var, Exception exc) {
        b(zj3Var, ic3.a(exc, null));
    }

    public static void b(zj3 zj3Var, Object... objArr) {
        sd3.a("%s : dispatching event", "IgniteEventDispatcher");
        if (b.a != null) {
            t tVarA = t.a(zj3Var);
            if (tVarA == null) {
                IAlog.f("%s : One DT Error: %s is missing in IAReportError map", "IgniteEventDispatcherWrapper", zj3Var);
            } else {
                new w(tVarA).a(objArr).a((String) null);
            }
        }
    }
}
