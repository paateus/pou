package com.vungle.ads.internal.util;

import android.graphics.Bitmap;
import android.graphics.Rect;
import android.view.View;
import android.view.Window;
import android.webkit.WebView;
import com.vungle.ads.internal.util.g;
import defpackage.j03;
import defpackage.lm0;
import defpackage.nm0;
import defpackage.t71;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class g extends t71 implements lm0 {
    public final /* synthetic */ View a;
    public final /* synthetic */ g81 b;
    public final /* synthetic */ j c;
    public final /* synthetic */ Window d;
    public final /* synthetic */ nm0 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(WebView webView, g81 g81Var, j jVar, Window window, i iVar) {
        super(0);
        this.a = webView;
        this.b = g81Var;
        this.c = jVar;
        this.d = window;
        this.e = iVar;
    }

    public final void a() {
        final int width = this.a.getWidth();
        final int height = this.a.getHeight();
        int[] iArr = new int[2];
        this.a.getLocationInWindow(iArr);
        int i = iArr[0];
        int i2 = iArr[1];
        final Rect rect = new Rect(i, i2, i + width, i2 + height);
        com.vungle.ads.internal.executor.j jVar = ((com.vungle.ads.internal.executor.d) j.a(this.b)).c;
        final j jVar2 = this.c;
        final Window window = this.d;
        final nm0 nm0Var = this.e;
        jVar.execute(new Runnable() { // from class: qo3
            @Override // java.lang.Runnable
            public final void run() {
                g.a(width, height, jVar2, window, rect, nm0Var);
            }
        });
    }

    @Override // defpackage.lm0
    public final /* bridge */ /* synthetic */ Object invoke() {
        a();
        return j03.a;
    }

    public static final void a(int i, int i2, j jVar, Window window, Rect rect, nm0 nm0Var) {
        Bitmap bitmapCreateBitmap;
        jVar.getClass();
        rect.getClass();
        nm0Var.getClass();
        try {
            bitmapCreateBitmap = Bitmap.createBitmap(i, i2, Bitmap.Config.ARGB_8888);
            try {
                j.a(jVar, window, rect, bitmapCreateBitmap, nm0Var);
            } catch (Throwable th) {
                th = th;
                boolean z = u.a;
                t.a("BlackScreenDetector", "Bitmap creation failed", th);
                if (bitmapCreateBitmap != null) {
                    bitmapCreateBitmap.recycle();
                }
                nm0Var.invoke(null);
            }
        } catch (Throwable th2) {
            th = th2;
            bitmapCreateBitmap = null;
        }
    }
}
