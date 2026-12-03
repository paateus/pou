package com.vungle.ads.internal;

import android.graphics.Bitmap;
import android.os.Handler;
import android.widget.ImageView;
import defpackage.j03;
import defpackage.nm0;
import defpackage.t71;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class f1 extends t71 implements nm0 {
    public final /* synthetic */ ImageView a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f1(ImageView imageView) {
        super(1);
        this.a = imageView;
    }

    @Override // defpackage.nm0
    public final Object invoke(Object obj) {
        Bitmap bitmap = (Bitmap) obj;
        bitmap.getClass();
        ImageView imageView = this.a;
        if (imageView != null) {
            Handler handler = com.vungle.ads.internal.util.y.a;
            com.vungle.ads.internal.util.y.a(new e1(imageView, bitmap));
        }
        return j03.a;
    }
}
