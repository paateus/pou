package ads_mobile_sdk;

import android.content.Intent;
import android.net.Uri;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class wm0 extends t71 implements lm0 {
    public final /* synthetic */ an0 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wm0(an0 an0Var) {
        super(0);
        this.a = an0Var;
    }

    public final Object invoke() {
        Intent intent = new Intent("android.intent.action.VIEW", Uri.parse("https://play.google.com/d"));
        intent.setPackage("com.android.vending");
        return Boolean.valueOf(intent.resolveActivity(this.a.e) != null);
    }
}
