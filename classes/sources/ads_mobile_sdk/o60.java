package ads_mobile_sdk;

import org.chromium.net.UrlRequest;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class o60 extends t71 implements nm0 {
    public final /* synthetic */ UrlRequest a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o60(UrlRequest urlRequest) {
        super(1);
        this.a = urlRequest;
    }

    public final Object invoke(Object obj) {
        this.a.cancel();
        return j03.a;
    }
}
