package ads_mobile_sdk;

import com.google.android.gms.ads.RequestConfiguration;
import com.google.common.base.Preconditions;
import defpackage.re4;
import java.lang.reflect.Method;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class vp1 extends jj3 {
    public static volatile Long f;
    public static final Object g = new Object();

    public vp1(zs zsVar, re4 re4Var, ts3 ts3Var) {
        super("qsS4E7Zdzd5AMeFVR3NmaIqyoOh0n8fm8kgGnCIs4S9k7Bur9Ss8oj7wBe2HDBDL", "6E0zJrZ9xYjWqzqR24K6dPoQ/SmEVXdR/xTduZwLWwQ=", zsVar, re4Var, ts3Var.a(lq0.EVENT_ID_JAILBREAK_SIGNALS_TASK));
    }

    @Override // ads_mobile_sdk.jj3
    public final void a(Method method, zs zsVar) {
        if (f == null) {
            synchronized (g) {
                try {
                    if (f == null) {
                        f = (Long) Preconditions.r((Long) method.invoke(RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED, null));
                    }
                } finally {
                }
            }
        }
        synchronized (zsVar) {
            try {
                if (f != null) {
                    zsVar.g0(f.longValue());
                }
            } finally {
            }
        }
    }
}
