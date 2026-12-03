package ads_mobile_sdk;

import com.google.android.play.core.hsdp.service.HsdpDeepLinkService;
import com.google.android.play.core.hsdp.service.HsdpDeepLinkServiceFactory;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class k61 extends t71 implements lm0 {
    public final /* synthetic */ p61 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k61(p61 p61Var) {
        super(0);
        this.a = p61Var;
    }

    public final Object invoke() {
        HsdpDeepLinkService hsdpDeepLinkServiceCreate = HsdpDeepLinkServiceFactory.create(this.a.a);
        hsdpDeepLinkServiceCreate.getClass();
        return hsdpDeepLinkServiceCreate;
    }
}
