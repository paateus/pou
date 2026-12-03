package ads_mobile_sdk;

import android.graphics.drawable.Drawable;
import android.net.Uri;
import com.google.android.gms.ads.nativead.NativeAd;
import defpackage.k74;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class r12 implements k74 {
    public final Drawable a;
    public final Uri b;
    public final double c;
    public final int d;
    public final int e;

    public r12(NativeAd.Image image) {
        this.a = image.getDrawable();
        this.b = image.getUri();
        this.c = image.getScale();
        this.d = image.getWidth();
        this.e = image.getHeight();
    }

    @Override // defpackage.k74
    public final double a() {
        return this.c;
    }

    @Override // defpackage.k74
    public final int b() {
        return this.d;
    }

    @Override // defpackage.k74
    public final int c() {
        return this.e;
    }

    @Override // defpackage.k74
    public final Uri d() {
        return this.b;
    }

    @Override // defpackage.k74
    public final Drawable e() {
        return this.a;
    }
}
