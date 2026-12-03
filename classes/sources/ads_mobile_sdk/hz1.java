package ads_mobile_sdk;

import android.net.Uri;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class hz1 extends t71 implements lm0 {
    public final /* synthetic */ String a;
    public final /* synthetic */ Uri b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hz1(String str, Uri uri) {
        super(0);
        this.a = str;
        this.b = uri;
    }

    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final String invoke() {
        return "Saved " + this.a + " to " + this.b;
    }
}
