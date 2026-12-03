package ads_mobile_sdk;

import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import com.google.android.libraries.ads.mobile.sdk.nativead.NativeAd;
import java.lang.ref.WeakReference;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class i52 implements GestureDetector.OnGestureListener, GestureDetector.OnDoubleTapListener {
    public final j12 a;
    public final WeakReference b;

    public i52(j12 j12Var, WeakReference weakReference) {
        j12Var.getClass();
        weakReference.getClass();
        this.a = j12Var;
        this.b = weakReference;
    }

    @Override // android.view.GestureDetector.OnDoubleTapListener
    public final boolean onDoubleTap(MotionEvent motionEvent) {
        motionEvent.getClass();
        return false;
    }

    @Override // android.view.GestureDetector.OnDoubleTapListener
    public final boolean onDoubleTapEvent(MotionEvent motionEvent) {
        motionEvent.getClass();
        return false;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public final boolean onDown(MotionEvent motionEvent) {
        motionEvent.getClass();
        return false;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public final boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        int iD;
        float x;
        int i;
        motionEvent2.getClass();
        if (motionEvent == null) {
            return false;
        }
        if (Math.abs(f) > Math.abs(f2)) {
            iD = f > 0.0f ? NativeAd.SwipeGestureDirection.b.d() : NativeAd.SwipeGestureDirection.c.d();
        } else {
            if (f2 <= 0.0f) {
                if (f2 < 0.0f) {
                    iD = NativeAd.SwipeGestureDirection.d.d();
                }
                return false;
            }
            iD = NativeAd.SwipeGestureDirection.e.d();
        }
        if (iD != this.a.e()) {
            return false;
        }
        if (iD == NativeAd.SwipeGestureDirection.b.d() || iD == NativeAd.SwipeGestureDirection.c.d()) {
            x = (motionEvent2.getX() - motionEvent.getX()) / f;
        } else {
            if (iD != NativeAd.SwipeGestureDirection.d.d() && iD != NativeAd.SwipeGestureDirection.e.d()) {
                i = 0;
                this.a.a((View) this.b.get(), i);
                return false;
            }
            x = (motionEvent2.getY() - motionEvent.getY()) / f2;
        }
        i = (int) (x * 1000.0f);
        this.a.a((View) this.b.get(), i);
        return false;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public final void onLongPress(MotionEvent motionEvent) {
        motionEvent.getClass();
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public final boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        motionEvent2.getClass();
        return false;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public final void onShowPress(MotionEvent motionEvent) {
        motionEvent.getClass();
    }

    @Override // android.view.GestureDetector.OnDoubleTapListener
    public final boolean onSingleTapConfirmed(MotionEvent motionEvent) {
        motionEvent.getClass();
        if (!this.a.d()) {
            return false;
        }
        this.a.c();
        return false;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public final boolean onSingleTapUp(MotionEvent motionEvent) {
        motionEvent.getClass();
        return false;
    }
}
