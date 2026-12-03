package ads_mobile_sdk;

import android.app.Activity;
import android.os.Bundle;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class b0 extends t71 implements nm0 {
    public final /* synthetic */ Activity a;
    public final /* synthetic */ Bundle b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b0(Activity activity, Bundle bundle) {
        super(1);
        this.a = activity;
        this.b = bundle;
    }

    public final Object invoke(Object obj) {
        defpackage.f04 f04Var = (defpackage.f04) obj;
        f04Var.getClass();
        f04Var.onActivitySaveInstanceState(this.a, this.b);
        return j03.a;
    }
}
