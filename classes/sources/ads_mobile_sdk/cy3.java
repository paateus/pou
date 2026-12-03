package ads_mobile_sdk;

import android.util.DisplayMetrics;
import android.view.View;
import com.google.android.gms.ads.RequestConfiguration;
import com.google.common.base.Preconditions;
import defpackage.re4;
import java.lang.reflect.Method;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class cy3 extends jj3 {
    public final DisplayMetrics f;
    public final View g;

    public cy3(zs zsVar, re4 re4Var, DisplayMetrics displayMetrics, View view, ts3 ts3Var) {
        super("rnGK6fjcvZLEOpdyLZda1N+5o7k92nVwmQp/BzksnH2L5MS/d3D+Bg7WICL9NYP9", "qS7kpckjPqgFXXeQ8FROfwS9LPleZI2llG98EziVyuA=", zsVar, re4Var, ts3Var.a(lq0.EVENT_ID_VIEW_SIGNALS_TASK));
        this.f = displayMetrics;
        this.g = view;
    }

    @Override // ads_mobile_sdk.jj3
    public final void a(Method method, zs zsVar) {
        View view = this.g;
        if (view == null) {
            return;
        }
        Long[] lArr = (Long[]) Preconditions.r(method.invoke(RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED, this.f, view));
        a5 a5VarV = eh.v();
        a5VarV.i(lArr[2].longValue()).l(lArr[1].longValue()).m(lArr[0].longValue()).j(lArr[3].longValue()).h(lArr[4].longValue());
        synchronized (zsVar) {
            zsVar.y((eh) a5VarV.b());
        }
    }
}
