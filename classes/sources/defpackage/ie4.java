package defpackage;

import android.content.Context;
import android.content.res.Resources;
import com.google.android.libraries.ads.mobile.sdk.R;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public abstract class ie4 {
    public static String a(Context context) throws Resources.NotFoundException {
        context.getClass();
        try {
            String string = context.getResources().getString(R.string.k);
            string.getClass();
            return string;
        } catch (Resources.NotFoundException unused) {
            return "Test Ad";
        }
    }
}
