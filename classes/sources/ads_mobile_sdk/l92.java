package ads_mobile_sdk;

import com.google.android.gms.ads.RequestConfiguration;
import com.google.common.base.Preconditions;
import defpackage.re4;
import java.lang.reflect.Method;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class l92 extends jj3 {
    public final Map f;

    public l92(zs zsVar, re4 re4Var, Map map, ts3 ts3Var) {
        super("0NIT52uMLryaCDSaYUNTuLrzAq4mHtZo+PB3KlcFFwbeXateEvxa704CMxtRHbLJ", "s+ypGKrTCojCsgwPi6TAeYKzOJO0imQtS3SqSWBWtUM=", zsVar, re4Var, ts3Var.a(lq0.EVENT_ID_NAVIGATION_SIGNALS_TASK));
        this.f = map;
    }

    @Override // ads_mobile_sdk.jj3
    public final void a(Method method, zs zsVar) {
        List list = (List) this.f.get("vst");
        if (list == null) {
            return;
        }
        Long l = (Long) Preconditions.r(method.invoke(RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED, list));
        synchronized (zsVar) {
            zsVar.A((rg) Preconditions.r(rg.a(l.intValue())));
        }
    }
}
