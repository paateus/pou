package defpackage;

import ads_mobile_sdk.fh;
import ads_mobile_sdk.fz0;
import android.content.Context;
import java.util.concurrent.TimeUnit;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public abstract class pp3 {
    public static fh a(Context context, String str, String str2) {
        fh fhVar;
        try {
            fhVar = (fh) new fz0(context, str, str2).d.poll(5000L, TimeUnit.MILLISECONDS);
        } catch (InterruptedException unused) {
            fhVar = null;
        }
        return fhVar == null ? (fh) fh.D().k0(32768L).b() : fhVar;
    }
}
