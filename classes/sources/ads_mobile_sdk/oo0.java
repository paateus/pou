package ads_mobile_sdk;

import android.content.Context;
import com.google.android.gms.ads.RequestConfiguration;
import com.google.common.base.Preconditions;
import defpackage.re4;
import java.lang.reflect.Method;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class oo0 extends jj3 {
    public final Context f;

    public oo0(zs zsVar, re4 re4Var, Context context, ts3 ts3Var) {
        super("CzCPmDNIzbko9j27W4Y+FnVoo4mioliPgu3lHZfH7X37ZS9shhTEINdeW6qNrIwK", "kLU+LRtEwqUYExhIA2ie2CRIFLizPvlVLrV8UdO5R3c=", zsVar, re4Var, ts3Var.a(lq0.EVENT_ID_DYNAMIC_DEVICE_SIGNALS_TASK));
        this.f = context;
    }

    @Override // ads_mobile_sdk.jj3
    public final void a(Method method, zs zsVar) {
        Object[] objArr = (Object[]) Preconditions.r((Object[]) method.invoke(RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED, this.f));
        synchronized (zsVar) {
            try {
                zsVar.P(((Integer) objArr[0]).intValue());
                zsVar.V(((Integer) objArr[1]).intValue());
                zsVar.U(((Integer) objArr[2]).intValue());
                zsVar.R(((Integer) objArr[3]).intValue());
                Boolean bool = (Boolean) objArr[4];
                if (bool == null) {
                    zsVar.B(rh.ENUM_FAILURE);
                } else {
                    zsVar.B(bool.booleanValue() ? rh.ENUM_TRUE : rh.ENUM_FALSE);
                }
                Boolean bool2 = (Boolean) objArr[5];
                if (bool2 == null) {
                    zsVar.Q(rh.ENUM_FAILURE);
                } else {
                    zsVar.Q(bool2.booleanValue() ? rh.ENUM_TRUE : rh.ENUM_FALSE);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
