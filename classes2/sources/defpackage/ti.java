package defpackage;

import android.graphics.Canvas;
import android.os.SystemClock;
import android.view.SurfaceHolder;
import me.pou.app.App;
import me.pou.app.view.AppView;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public class ti extends Thread {
    public final AppView a;
    public final SurfaceHolder b;
    public volatile boolean c;

    public ti(AppView appView, SurfaceHolder surfaceHolder) {
        try {
            setPriority(10);
        } catch (Exception unused) {
        }
        this.a = appView;
        this.b = surfaceHolder;
        this.c = true;
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public void run() {
        boolean z = App.A0;
        boolean zM4 = App.m4();
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        while (this.c) {
            long jElapsedRealtime2 = SystemClock.elapsedRealtime();
            int i = 0;
            while (jElapsedRealtime2 > jElapsedRealtime && i < 100 && this.c) {
                this.a.t(jElapsedRealtime2 / 1000.0d);
                jElapsedRealtime += 16;
                i++;
                jElapsedRealtime2 = SystemClock.elapsedRealtime();
            }
            if (!this.c) {
                return;
            }
            synchronized (this.a.c) {
                Canvas canvasLockHardwareCanvas = null;
                try {
                    if (this.c && this.a.f() && this.b.getSurface().isValid()) {
                        SurfaceHolder surfaceHolder = this.b;
                        canvasLockHardwareCanvas = zM4 ? surfaceHolder.lockHardwareCanvas() : surfaceHolder.lockCanvas();
                        if (canvasLockHardwareCanvas != null) {
                            AppView.c(canvasLockHardwareCanvas, ((jElapsedRealtime2 + 16) - jElapsedRealtime) / 16.0f);
                        }
                    }
                } catch (Exception unused) {
                    if (0 != 0) {
                    }
                } catch (Throwable th) {
                    if (0 != 0) {
                        try {
                            this.b.unlockCanvasAndPost(null);
                        } catch (Exception unused2) {
                        }
                    }
                    throw th;
                }
                if (canvasLockHardwareCanvas != null) {
                    try {
                        this.b.unlockCanvasAndPost(canvasLockHardwareCanvas);
                    } catch (Exception unused3) {
                    }
                }
            }
        }
    }
}
