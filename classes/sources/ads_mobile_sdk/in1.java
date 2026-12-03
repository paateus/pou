package ads_mobile_sdk;

import android.os.SystemClock;
import com.google.android.libraries.ads.mobile.sdk.internal.signals.AppStats;
import defpackage.pu3;
import java.util.Map;
import java.util.SortedMap;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class in1 implements pu3 {
    public final defpackage.vl3 a;
    public final defpackage.vl3 b;

    public in1(defpackage.vl3 vl3Var, pu3 pu3Var) {
        this.a = vl3Var;
        this.b = pu3Var;
    }

    @Override // defpackage.kj3
    public final Object get() {
        long jElapsedRealtime;
        AppStats appStats;
        vn vnVar = (vn) this.a.get();
        j53 j53Var = (j53) this.b.get();
        vnVar.getClass();
        j53Var.getClass();
        vnVar.getClass();
        j53Var.getClass();
        synchronized (vnVar.c) {
            try {
                if (vnVar.h == null) {
                    vnVar.a.getClass();
                    vnVar.h = Long.valueOf(SystemClock.elapsedRealtime());
                }
                vnVar.d++;
                vnVar.f++;
                String strName = j53Var.name();
                SortedMap sortedMap = vnVar.g;
                Object obj = sortedMap.get(strName);
                if (obj == null) {
                    obj = 0;
                    sortedMap.put(strName, obj);
                }
                Integer num = (Integer) obj;
                ex0 ex0Var = vnVar.b;
                ex0Var.getClass();
                Map mapV = ((Boolean) ex0Var.a("gads:enable_per_format_prior_requests_signal", Boolean.FALSE, yr.b)).booleanValue() ? dc1.v(vnVar.g) : dc1.i();
                vnVar.g.put(strName, Integer.valueOf(num.intValue() + 1));
                Long l = vnVar.h;
                if (l != null) {
                    long jLongValue = l.longValue();
                    vnVar.a.getClass();
                    jElapsedRealtime = SystemClock.elapsedRealtime() - jLongValue;
                } else {
                    jElapsedRealtime = 0;
                }
                appStats = new AppStats(String.valueOf(vnVar.d), vnVar.d, vnVar.f, jElapsedRealtime, mapV, vnVar.e);
            } catch (Throwable th) {
                throw th;
            }
        }
        return appStats;
    }
}
