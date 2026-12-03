package com.vungle.ads.internal.util;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.view.View;
import android.webkit.WebView;
import defpackage.j03;
import defpackage.lm0;
import defpackage.nm0;
import defpackage.t71;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class e extends t71 implements lm0 {
    public final /* synthetic */ View a;
    public final /* synthetic */ nm0 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(WebView webView, i iVar) {
        super(0);
        this.a = webView;
        this.b = iVar;
    }

    @Override // defpackage.lm0
    public final Object invoke() {
        try {
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(this.a.getWidth(), this.a.getHeight(), Bitmap.Config.ARGB_8888);
            this.a.draw(new Canvas(bitmapCreateBitmap));
            this.b.invoke(bitmapCreateBitmap);
        } catch (Throwable th) {
            boolean z = u.a;
            t.a("BlackScreenDetector", "Bitmap capture failed", th);
            this.b.invoke(null);
        }
        return j03.a;
    }
}
