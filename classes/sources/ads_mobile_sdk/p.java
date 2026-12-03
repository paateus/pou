package ads_mobile_sdk;

import android.app.Activity;
import android.view.View;
import com.google.android.gms.ads.RequestConfiguration;
import com.google.common.base.Preconditions;
import defpackage.re4;
import java.lang.reflect.Method;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class p extends jj3 {
    public final Activity f;
    public final View g;

    public p(zs zsVar, re4 re4Var, View view, Activity activity, ts3 ts3Var) {
        super("tXC+6Jm/Fr9MMTTWrGVRmjCRxQXB1wBBIW7URdo6dTIjKw/6PPrbFGVPystgMCjX", "IcAhweG2HC3QGfD4kIQwOT6WrAtTmjwAp/4H7506MIM=", zsVar, re4Var, ts3Var.a(lq0.EVENT_ID_ACTIVITY_SIGNALS_TASK));
        this.g = view;
        this.f = activity;
    }

    @Override // ads_mobile_sdk.jj3
    public final void a(Method method, zs zsVar) {
        Object[] objArr = (Object[]) Preconditions.r((Object[]) method.invoke(RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED, this.g, this.f));
        synchronized (zsVar) {
            zsVar.v(((Long) objArr[0]).longValue());
            zsVar.E(((Long) objArr[1]).longValue());
            zsVar.D((String) objArr[2]);
        }
    }
}
