package ads_mobile_sdk;

import com.google.android.gms.ads.RequestConfiguration;
import com.google.common.base.Preconditions;
import defpackage.re4;
import java.lang.reflect.Method;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class sp0 extends jj3 {
    public final na f;

    public sp0(zs zsVar, re4 re4Var, na naVar, ts3 ts3Var) {
        super("WW47yStxc+Kn23SzlVFAtkW406rAiVNF7FaBmX6o9CgxQkQFUdWEOMSkrqtI78H7", "kf+iEov9hqWWX6mGICnxIdxLkafhWxGKH7t1rvtl8FM=", zsVar, re4Var, ts3Var.a(lq0.EVENT_ID_ENV_VERSION_SIGNALS_TASK));
        this.f = naVar;
    }

    @Override // ads_mobile_sdk.jj3
    public final void a(Method method, zs zsVar) {
        Object[] objArr = (Object[]) Preconditions.r((Object[]) method.invoke(RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED, this.f.M()));
        synchronized (zsVar) {
            zsVar.J((String) objArr[0]);
            zsVar.G((String) objArr[1]);
        }
    }
}
