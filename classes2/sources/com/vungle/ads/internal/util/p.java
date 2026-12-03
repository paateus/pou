package com.vungle.ads.internal.util;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import com.vungle.ads.internal.f1;
import com.vungle.ads.internal.j1;
import com.vungle.ads.internal.util.p;
import defpackage.as2;
import defpackage.nm0;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class p {
    public static final p b = new p();
    public Executor a;

    public static void a(String str, j1 j1Var) {
        j1Var.getClass();
        if (str.length() == 0 || !as2.L(str, "file://", false, 2, null)) {
            boolean z = u.a;
            t.c("p", "the valid uri is required.");
            return;
        }
        String strSubstring = str.substring(7);
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inJustDecodeBounds = true;
        BitmapFactory.decodeFile(strSubstring, options);
        j1Var.invoke(Integer.valueOf(options.outWidth), Integer.valueOf(options.outHeight));
    }

    public final void a(final String str, final f1 f1Var) {
        f1Var.getClass();
        if (this.a == null) {
            boolean z = u.a;
            t.c("p", "ImageLoader not initialized.");
        } else if (str.length() == 0) {
            boolean z2 = u.a;
            t.c("p", "the uri is required.");
        } else {
            Executor executor = this.a;
            if (executor != null) {
                executor.execute(new Runnable() { // from class: a34
                    @Override // java.lang.Runnable
                    public final void run() {
                        p.a(str, f1Var);
                    }
                });
            }
        }
    }

    public static final void a(String str, nm0 nm0Var) {
        nm0Var.getClass();
        if (as2.L(str, "file://", false, 2, null)) {
            Bitmap bitmapDecodeFile = BitmapFactory.decodeFile(str.substring(7));
            if (bitmapDecodeFile != null) {
                nm0Var.invoke(bitmapDecodeFile);
            } else {
                boolean z = u.a;
                t.c("p", "decode bitmap failed.");
            }
        }
    }

    public final void a(com.vungle.ads.internal.executor.j jVar) {
        jVar.getClass();
        this.a = jVar;
    }
}
