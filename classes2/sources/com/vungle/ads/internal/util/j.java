package com.vungle.ads.internal.util;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.view.PixelCopy;
import android.view.Window;
import android.webkit.WebView;
import com.vungle.ads.internal.util.j;
import defpackage.bn0;
import defpackage.gy1;
import defpackage.i81;
import defpackage.k81;
import defpackage.nm0;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class j {
    public volatile bn0 a;

    public static int a(Bitmap bitmap, double d, int i, double d2) {
        int i2;
        int i3;
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        int i4 = (int) (width * d);
        int i5 = (int) (height * d);
        int i6 = width - (i4 * 2);
        int i7 = height - (i5 * 2);
        if (i6 <= 0 || i7 <= 0) {
            return -1;
        }
        long j = i6 * i7;
        if (j > 2147483647L) {
            if (d >= d2) {
                return -1;
            }
            return a(bitmap, d * 2.0d, i, d2);
        }
        int i8 = (int) j;
        int[] iArr = new int[i8];
        bitmap.getPixels(iArr, 0, i6, i4, i5, i6, i7);
        int i9 = i8 - 1;
        if (i <= 0) {
            throw new IllegalArgumentException("Step must be positive, was: " + i + '.');
        }
        int iC = gy1.c(0, i9, i);
        if (iC >= 0) {
            int i10 = 0;
            i2 = 0;
            i3 = 0;
            while (true) {
                i2++;
                int i11 = iArr[i10];
                int i12 = (i11 >> 24) & 255;
                int i13 = (i11 >> 16) & 255;
                int i14 = (i11 >> 8) & 255;
                int i15 = i11 & 255;
                if (i12 > 0 && i13 < 10 && i14 < 10 && i15 < 10) {
                    i3++;
                }
                if (i10 == iC) {
                    break;
                }
                i10 += i;
            }
        } else {
            i2 = 0;
            i3 = 0;
        }
        if (i2 > 0) {
            return (int) ((i3 * 100) / i2);
        }
        return 0;
    }

    public final void a(WebView webView, int i, com.vungle.ads.internal.ui.q qVar) {
        Activity activity;
        qVar.getClass();
        this.a = qVar;
        if (webView == null) {
            boolean z = u.a;
            t.c("BlackScreenDetector", "Black screen detection failed: View not available");
            bn0 bn0Var = this.a;
            if (bn0Var != null) {
                bn0Var.invoke(-1, "View not available");
            }
            this.a = null;
            return;
        }
        i iVar = new i(webView, this, i);
        if (this.a == null) {
            return;
        }
        if (Build.VERSION.SDK_INT >= 26) {
            Context context = webView.getContext();
            while (true) {
                if (!(context instanceof ContextWrapper)) {
                    activity = null;
                    break;
                } else {
                    if (context instanceof Activity) {
                        activity = (Activity) context;
                        break;
                    }
                    context = ((ContextWrapper) context).getBaseContext();
                }
            }
            Window window = activity != null ? activity.getWindow() : null;
            if (window == null) {
                boolean z2 = u.a;
                t.c("BlackScreenDetector", "Activity/Window not found for PixelCopy");
                iVar.invoke(null);
                return;
            } else {
                Context context2 = webView.getContext();
                context2.getClass();
                g81 g81VarB = i81.b(k81.a, new f(context2));
                Handler handler = y.a;
                y.a(new g(webView, g81VarB, this, window, iVar));
                return;
            }
        }
        Handler handler2 = y.a;
        y.a(new e(webView, iVar));
    }

    public static final com.vungle.ads.internal.executor.a a(g81 g81Var) {
        return (com.vungle.ads.internal.executor.a) g81Var.getValue();
    }

    public static void a(Window window, Rect rect, final Bitmap bitmap, final nm0 nm0Var) {
        try {
            PixelCopy.request(window, rect, bitmap, new PixelCopy.OnPixelCopyFinishedListener() { // from class: nt3
                @Override // android.view.PixelCopy.OnPixelCopyFinishedListener
                public final void onPixelCopyFinished(int i) {
                    j.a(nm0Var, bitmap, i);
                }
            }, new Handler(Looper.getMainLooper()));
        } catch (Throwable th) {
            boolean z = u.a;
            t.a("BlackScreenDetector", "PixelCopy request failed", th);
            bitmap.recycle();
            nm0Var.invoke(null);
        }
    }

    public static final void a(nm0 nm0Var, Bitmap bitmap, int i) {
        nm0Var.getClass();
        bitmap.getClass();
        if (i == 0) {
            nm0Var.invoke(bitmap);
            return;
        }
        boolean z = u.a;
        t.c("BlackScreenDetector", "PixelCopy failed: " + i);
        bitmap.recycle();
        nm0Var.invoke(null);
    }

    public static lo1 a(Bitmap bitmap, int i) {
        if (bitmap != null) {
            int iA = a(bitmap, 0.1d, i, 0.5d);
            return new lo1(Integer.valueOf(iA), iA == -1 ? "Internal calculation error" : "");
        }
        boolean z = u.a;
        t.c("BlackScreenDetector", "Black screen detection failed: Snapshot capture failure");
        return new lo1(-1, "Snapshot capture failure");
    }

    public static final /* synthetic */ void a(j jVar, Window window, Rect rect, Bitmap bitmap, nm0 nm0Var) {
        jVar.getClass();
        a(window, rect, bitmap, nm0Var);
    }
}
