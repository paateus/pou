package ads_mobile_sdk;

import android.content.Context;
import com.google.android.gms.ads.RequestConfiguration;
import com.google.common.base.MoreObjects;
import com.google.common.base.Preconditions;
import defpackage.re4;
import java.lang.reflect.Method;
import java.util.Map;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class oa3 extends jj3 {
    public final fl3 f;
    public final Context g;
    public final Map h;

    public oa3(zs zsVar, re4 re4Var, fl3 fl3Var, Context context, Map map, ts3 ts3Var) {
        super("JOzC6/ZgCwSvEVJCUSvoCbmKtBo3jCGU50ZjBIYBqYyjn6f8szB9X4gQSZiZdGxW", "WNDs4S5wyhYtg4w6BjmRCnxPTCgBBdruB89hqkSRK58=", zsVar, re4Var, ts3Var.a(lq0.EVENT_ID_SCREEN_SIGNALS_TASK));
        this.f = fl3Var;
        this.g = context;
        this.h = map;
    }

    @Override // ads_mobile_sdk.jj3
    public final void a(Method method, zs zsVar) {
        Object[] objArr = (Object[]) Preconditions.r((Object[]) method.invoke(RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED, Integer.valueOf(this.f.ordinal()), this.g, MoreObjects.a(this.h.get("up"), Boolean.TRUE)));
        synchronized (zsVar) {
            try {
                if (this.f == fl3.QUERY) {
                    zsVar.t(((Long) MoreObjects.a(objArr[0], -1L)).longValue());
                    zsVar.p(((Long) MoreObjects.a(objArr[1], -1L)).longValue());
                }
                zsVar.i0(((Long) objArr[2]).longValue());
                zsVar.m0(((Long) objArr[3]).longValue());
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
