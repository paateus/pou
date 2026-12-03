package com.google.android.gms.common.images;

import android.graphics.Bitmap;
import android.net.Uri;
import android.os.SystemClock;
import com.google.android.gms.common.images.ImageManager;
import com.google.android.gms.common.internal.Asserts;
import java.util.ArrayList;
import java.util.concurrent.CountDownLatch;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
final class zac implements Runnable {
    public final Uri a;
    public final Bitmap b;
    public final CountDownLatch c;
    public final /* synthetic */ ImageManager d;

    public zac(ImageManager imageManager, Uri uri, Bitmap bitmap, boolean z, CountDownLatch countDownLatch) {
        this.d = imageManager;
        this.a = uri;
        this.b = bitmap;
        this.c = countDownLatch;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Asserts.a("OnBitmapLoadedRunnable must be executed in the main thread");
        ImageManager.ImageReceiver imageReceiver = (ImageManager.ImageReceiver) this.d.f.remove(this.a);
        if (imageReceiver != null) {
            ArrayList arrayList = imageReceiver.b;
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                zag zagVar = (zag) arrayList.get(i);
                Bitmap bitmap = this.b;
                ImageManager imageManager = this.d;
                if (bitmap != null) {
                    zagVar.c(imageManager.a, bitmap, false);
                } else {
                    imageManager.g.put(this.a, Long.valueOf(SystemClock.elapsedRealtime()));
                    ImageManager imageManager2 = this.d;
                    zagVar.b(imageManager2.a, imageManager2.d, false);
                }
                if (!(zagVar instanceof zaf)) {
                    this.d.e.remove(zagVar);
                }
            }
        }
        this.c.countDown();
        synchronized (ImageManager.h) {
            ImageManager.i.remove(this.a);
        }
    }
}
