package com.google.android.gms.common.images;

import android.net.Uri;
import android.os.SystemClock;
import com.google.android.gms.common.images.ImageManager;
import com.google.android.gms.common.images.ImageManager.ImageReceiver;
import com.google.android.gms.common.internal.Asserts;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
final class zab implements Runnable {
    public final zag a;
    public final /* synthetic */ ImageManager b;

    @Override // java.lang.Runnable
    public final void run() {
        Asserts.a("LoadImageRunnable must be executed on the main thread");
        ImageManager.ImageReceiver imageReceiver = (ImageManager.ImageReceiver) this.b.e.get(this.a);
        if (imageReceiver != null) {
            ImageManager imageManager = this.b;
            imageManager.e.remove(this.a);
            imageReceiver.c(this.a);
        }
        zag zagVar = this.a;
        zad zadVar = zagVar.a;
        Uri uri = zadVar.a;
        ImageManager imageManager2 = this.b;
        if (uri == null) {
            zagVar.b(imageManager2.a, imageManager2.d, true);
            return;
        }
        Long l = (Long) imageManager2.g.get(uri);
        if (l != null) {
            if (SystemClock.elapsedRealtime() - l.longValue() < 3600000) {
                zag zagVar2 = this.a;
                ImageManager imageManager3 = this.b;
                zagVar2.b(imageManager3.a, imageManager3.d, true);
                return;
            } else {
                ImageManager imageManager4 = this.b;
                imageManager4.g.remove(zadVar.a);
            }
        }
        this.a.a(null, false, true, false);
        ImageManager imageManager5 = this.b;
        ImageManager.ImageReceiver imageReceiver2 = (ImageManager.ImageReceiver) imageManager5.f.get(zadVar.a);
        if (imageReceiver2 == null) {
            ImageManager.ImageReceiver imageReceiver3 = this.b.new ImageReceiver(zadVar.a);
            ImageManager imageManager6 = this.b;
            imageManager6.f.put(zadVar.a, imageReceiver3);
            imageReceiver2 = imageReceiver3;
        }
        imageReceiver2.b(this.a);
        zag zagVar3 = this.a;
        if (!(zagVar3 instanceof zaf)) {
            this.b.e.put(zagVar3, imageReceiver2);
        }
        synchronized (ImageManager.h) {
            try {
                if (!ImageManager.i.contains(zadVar.a)) {
                    ImageManager.i.add(zadVar.a);
                    imageReceiver2.d();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
