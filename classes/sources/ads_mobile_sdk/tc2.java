package ads_mobile_sdk;

import android.view.View;
import java.util.Iterator;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class tc2 extends t71 implements lm0 {
    public final /* synthetic */ aq1 a;
    public final /* synthetic */ View b;
    public final /* synthetic */ tx0 c;
    public final /* synthetic */ String d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tc2(aq1 aq1Var, View view, tx0 tx0Var, String str) {
        super(0);
        this.a = aq1Var;
        this.b = view;
        this.c = tx0Var;
        this.d = str;
    }

    public final Object invoke() {
        aq1 aq1Var = this.a;
        View view = this.b;
        tx0 tx0Var = this.c;
        String str = this.d;
        Iterator it = aq1Var.e.values().iterator();
        while (it.hasNext()) {
            p9 p9Var = (p9) ((defpackage.lv3) it.next());
            if (!p9Var.f) {
                p9Var.b.a(view, tx0Var, str);
            }
        }
        aq1Var.f.a(view, tx0Var, str);
        return j03.a;
    }
}
