package ads_mobile_sdk;

import defpackage.ig4;
import java.util.Iterator;
import java.util.Timer;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class ad2 extends t71 implements lm0 {
    public final /* synthetic */ aq1 a;
    public final /* synthetic */ ig4 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ad2(aq1 aq1Var, ig4 ig4Var) {
        super(0);
        this.a = aq1Var;
        this.b = ig4Var;
    }

    public final Object invoke() {
        aq1 aq1Var = this.a;
        ig4 ig4Var = this.b;
        Iterator it = aq1Var.e.values().iterator();
        while (it.hasNext()) {
            ((defpackage.lv3) it.next()).a();
        }
        Timer timer = new Timer();
        timer.schedule(new yp1(aq1Var, ig4Var, timer), 1000L);
        return j03.a;
    }
}
