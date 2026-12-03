package ads_mobile_sdk;

import android.content.Intent;
import android.net.Uri;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class uu extends t71 implements nm0 {
    public final /* synthetic */ Intent a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public uu(Intent intent) {
        super(1);
        this.a = intent;
    }

    public final Object invoke(Object obj) {
        String str = (String) obj;
        str.getClass();
        return this.a.setData(Uri.parse(str));
    }
}
