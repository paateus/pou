package ads_mobile_sdk;

import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.net.Uri;
import defpackage.ja4;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class p42 extends t71 implements lm0 {
    public final /* synthetic */ ja4 a;
    public final /* synthetic */ String b;
    public final /* synthetic */ double c;
    public final /* synthetic */ int d;
    public final /* synthetic */ int e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p42(ja4 ja4Var, String str, double d, int i, int i2) {
        super(0);
        this.a = ja4Var;
        this.b = str;
        this.c = d;
        this.d = i;
        this.e = i2;
    }

    public final Object invoke() {
        BitmapDrawable bitmapDrawable = new BitmapDrawable(Resources.getSystem(), (Bitmap) ((q01) this.a).b);
        Uri uri = Uri.parse(this.b);
        uri.getClass();
        return new km1(bitmapDrawable, uri, this.c, this.d, this.e);
    }
}
