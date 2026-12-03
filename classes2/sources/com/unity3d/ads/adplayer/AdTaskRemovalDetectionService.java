package com.unity3d.ads.adplayer;

import android.app.Service;
import android.content.Context;
import android.content.Intent;
import android.os.IBinder;
import defpackage.d50;
import defpackage.l32;
import defpackage.n32;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class AdTaskRemovalDetectionService extends Service {
    public static final Companion Companion = new Companion(null);
    private static final AtomicBoolean taskRemovedDuringShow = new AtomicBoolean(false);

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        return null;
    }

    @Override // android.app.Service
    public int onStartCommand(Intent intent, int i, int i2) {
        Companion.arm();
        return 2;
    }

    @Override // android.app.Service
    public void onTaskRemoved(Intent intent) {
        super.onTaskRemoved(intent);
        Companion.markTaskRemoved();
        stopSelf();
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class Companion {
        public /* synthetic */ Companion(d50 d50Var) {
            this();
        }

        public final void arm() {
            AdTaskRemovalDetectionService.taskRemovedDuringShow.set(false);
        }

        public final boolean consumeTaskRemoved() {
            return AdTaskRemovalDetectionService.taskRemovedDuringShow.getAndSet(false);
        }

        public final void markTaskRemoved() {
            AdTaskRemovalDetectionService.taskRemovedDuringShow.set(true);
        }

        public final void start(Context context) {
            context.getClass();
            try {
                l32.a aVar = l32.b;
                l32.b(context.startService(new Intent(context, (Class<?>) AdTaskRemovalDetectionService.class)));
            } catch (Throwable th) {
                l32.a aVar2 = l32.b;
                l32.b(n32.a(th));
            }
        }

        public final void stop(Context context) {
            context.getClass();
            try {
                l32.a aVar = l32.b;
                l32.b(Boolean.valueOf(context.stopService(new Intent(context, (Class<?>) AdTaskRemovalDetectionService.class))));
            } catch (Throwable th) {
                l32.a aVar2 = l32.b;
                l32.b(n32.a(th));
            }
        }

        private Companion() {
        }
    }
}
