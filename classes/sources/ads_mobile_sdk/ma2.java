package ads_mobile_sdk;

import android.net.NetworkCapabilities;
import com.google.android.gms.ads.RequestConfiguration;
import com.google.common.base.Preconditions;
import defpackage.re4;
import java.lang.reflect.Method;
import java.util.Map;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class ma2 extends jj3 {
    public final Map f;

    public ma2(zs zsVar, re4 re4Var, Map map, ts3 ts3Var) {
        super("6rtGdXQ0NfJtjALp1SU3EV8a8C+xU3leWzJkhweDj7Qc7b2AmiMUFfEFTlWg/y94", "2IeAOqgxQ9MuURMRwplUp+eIWsDyl3j/iScS6NWDc6A=", zsVar, re4Var, ts3Var.a(lq0.EVENT_ID_NETWORK_SIGNALS_TASK));
        this.f = map;
    }

    @Override // ads_mobile_sdk.jj3
    public final void a(Method method, zs zsVar) {
        Object obj;
        Object[] objArr = (Object[]) Preconditions.r((Object[]) method.invoke(RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED, (NetworkCapabilities) this.f.get("ntc"), (Long) this.f.get("vs"), (Long) this.f.get("vf")));
        synchronized (zsVar) {
            try {
                zsVar.h0(((Long) objArr[0]).longValue());
                long jLongValue = ((Long) objArr[1]).longValue();
                if (jLongValue >= 0) {
                    zsVar.n(jLongValue);
                }
                long jLongValue2 = ((Long) objArr[2]).longValue();
                if (jLongValue2 >= 0) {
                    zsVar.H(jLongValue2);
                }
                if (objArr.length > 3 && (obj = objArr[3]) != null) {
                    zsVar.N((rh) Preconditions.r(rh.a(((Long) obj).intValue())));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
