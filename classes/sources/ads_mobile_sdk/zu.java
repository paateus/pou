package ads_mobile_sdk;

import android.content.Intent;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class zu extends t71 implements nm0 {
    public final /* synthetic */ av a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zu(av avVar) {
        super(1);
        this.a = avVar;
    }

    public final Object invoke(Object obj) {
        String str = (String) obj;
        str.getClass();
        try {
            return Intent.parseUri(str, 0);
        } catch (Exception e) {
            ((as3) this.a.b).a("Invalid intent Uri for canOpenIntents gmsg", (Throwable) e);
            return null;
        }
    }
}
