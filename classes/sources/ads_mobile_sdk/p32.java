package ads_mobile_sdk;

import ads_mobile_sdk.p32;
import android.content.Context;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.google.android.libraries.ads.mobile.sdk.internal.nativead.InternalNativeAd;
import defpackage.v04;
import defpackage.z74;
import java.lang.ref.WeakReference;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class p32 implements defpackage.m14 {
    public FrameLayout b;
    public FrameLayout c;
    public final AtomicBoolean d;
    public View e;
    public ImageView.ScaleType f;
    public GestureDetector g;
    public final LinkedHashMap h;
    public InternalNativeAd i;

    public p32(FrameLayout frameLayout, FrameLayout frameLayout2) {
        this.b = frameLayout;
        this.c = frameLayout2;
        if (frameLayout != null) {
            frameLayout.setOnClickListener(this);
        }
        FrameLayout frameLayout3 = this.b;
        if (frameLayout3 != null) {
            frameLayout3.setOnTouchListener(this);
        }
        this.d = new AtomicBoolean(false);
        this.h = new LinkedHashMap();
    }

    public final void a(InternalNativeAd internalNativeAd) {
        Context context;
        internalNativeAd.getClass();
        synchronized (this) {
            try {
                if (this.d.get()) {
                    return;
                }
                InternalNativeAd internalNativeAd2 = this.i;
                if (internalNativeAd2 != null) {
                    c(internalNativeAd2);
                }
                a();
                b(internalNativeAd);
                String str = internalNativeAd.k().v;
                if (str != null) {
                    if (str.length() <= 0) {
                        str = null;
                    }
                    if (str != null) {
                        a(str);
                    }
                }
                FrameLayout frameLayout = this.b;
                if (frameLayout != null && (context = frameLayout.getContext()) != null) {
                    this.g = internalNativeAd.p().e() != 0 ? new GestureDetector(context, new i52(internalNativeAd.p(), new WeakReference(this.b))) : null;
                }
                this.i = internalNativeAd;
                j03 j03Var = j03.a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void b(InternalNativeAd internalNativeAd) throws Throwable {
        View.OnTouchListener onTouchListener;
        synchronized (this) {
            try {
                if (!this.d.get()) {
                    internalNativeAd.r().a(this);
                    t32 t32VarQ = internalNativeAd.q();
                    t32VarQ.getClass();
                    zn.d(t32VarQ.a, (a20) null, (s20) null, new s32(t32VarQ, this, null), 3, (Object) null);
                    onTouchListener = this;
                    try {
                        internalNativeAd.p().a(new WeakReference(this), this.b, this.h, onTouchListener, this);
                        j03 j03Var = j03.a;
                    } catch (Throwable th) {
                        th = th;
                        Throwable th2 = th;
                        throw th2;
                    }
                }
            } catch (Throwable th3) {
                th = th3;
                onTouchListener = this;
            }
        }
    }

    public final void c(InternalNativeAd internalNativeAd) {
        synchronized (this) {
            try {
                FrameLayout frameLayout = this.c;
                if (frameLayout != null) {
                    frameLayout.setClickable(false);
                }
                FrameLayout frameLayout2 = this.c;
                if (frameLayout2 != null) {
                    frameLayout2.removeAllViews();
                }
                internalNativeAd.r().a.a();
                internalNativeAd.p().a(this.b, this.h);
                j03 j03Var = j03.a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final FrameLayout d() {
        synchronized (this) {
            if (this.d.get()) {
                return null;
            }
            return this.c;
        }
    }

    public final ImageView.ScaleType e() {
        synchronized (this) {
            if (this.d.get()) {
                return null;
            }
            return this.f;
        }
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        j12 j12VarP;
        view.getClass();
        synchronized (this) {
            try {
                if (!this.d.get() && this.g == null) {
                    InternalNativeAd internalNativeAd = this.i;
                    if (internalNativeAd != null && (j12VarP = internalNativeAd.p()) != null) {
                        FrameLayout frameLayout = this.b;
                        LinkedHashMap linkedHashMap = this.h;
                        ImageView.ScaleType scaleType = this.f;
                        if (scaleType == null) {
                            scaleType = t32.i;
                        }
                        j12VarP.a(view, frameLayout, linkedHashMap, scaleType);
                        j03 j03Var = j03.a;
                    }
                }
            } finally {
            }
        }
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        j12 j12VarP;
        v04 v04VarH;
        motionEvent.getClass();
        synchronized (this) {
            try {
                if (this.d.get()) {
                    return false;
                }
                InternalNativeAd internalNativeAd = this.i;
                if (internalNativeAd != null && (j12VarP = internalNativeAd.p()) != null) {
                    InternalNativeAd internalNativeAd2 = this.i;
                    if (internalNativeAd2 != null && !internalNativeAd2.u()) {
                        j12VarP.a(this.b, motionEvent);
                    }
                    InternalNativeAd internalNativeAd3 = this.i;
                    if (internalNativeAd3 != null && !internalNativeAd3.t()) {
                        InternalNativeAd internalNativeAd4 = this.i;
                        if (internalNativeAd4 != null && (v04VarH = internalNativeAd4.h()) != null) {
                            ((tk0) v04VarH).a(motionEvent);
                        }
                        if (j12VarP.e() != 0) {
                            j12VarP.f = new WeakReference(view);
                            GestureDetector gestureDetector = this.g;
                            if (gestureDetector != null) {
                                gestureDetector.onTouchEvent(motionEvent);
                            }
                        }
                    }
                    return false;
                }
                return false;
            } finally {
            }
        }
    }

    public final FrameLayout c() {
        synchronized (this) {
            if (this.d.get()) {
                return null;
            }
            return this.b;
        }
    }

    public final Map b() {
        synchronized (this) {
            if (this.d.get()) {
                return dc1.i();
            }
            return dc1.v(this.h);
        }
    }

    public final View b(String str) {
        str.getClass();
        synchronized (this) {
            if (this.d.get()) {
                return null;
            }
            WeakReference weakReference = (WeakReference) this.h.get(str);
            return weakReference != null ? (View) weakReference.get() : null;
        }
    }

    public static final void a(p32 p32Var) {
        Context context;
        FrameLayout frameLayout;
        p32Var.getClass();
        synchronized (p32Var) {
            try {
                if (p32Var.d.get()) {
                    return;
                }
                FrameLayout frameLayout2 = p32Var.b;
                if (frameLayout2 != null && (context = frameLayout2.getContext()) != null) {
                    if (p32Var.e == null) {
                        View view = new View(context);
                        view.setLayoutParams(new FrameLayout.LayoutParams(-1, 0));
                        p32Var.e = view;
                    }
                    FrameLayout frameLayout3 = p32Var.b;
                    View view2 = p32Var.e;
                    if (!vz0.a(frameLayout3, view2 != null ? view2.getParent() : null) && (frameLayout = p32Var.b) != null) {
                        frameLayout.addView(p32Var.e);
                    }
                }
                j03 j03Var = j03.a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static final void a(p32 p32Var, String str) {
        Context context;
        p32Var.getClass();
        str.getClass();
        synchronized (p32Var) {
            try {
                if (p32Var.d.get()) {
                    return;
                }
                FrameLayout frameLayout = p32Var.c;
                if (frameLayout != null && (context = frameLayout.getContext()) != null) {
                    FrameLayout frameLayout2 = new FrameLayout(context);
                    frameLayout2.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
                    z74.a(context, frameLayout2, str);
                    frameLayout.addView(frameLayout2);
                }
                j03 j03Var = j03.a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void a(View view, String str) {
        str.getClass();
        synchronized (this) {
            try {
                if (this.d.get()) {
                    return;
                }
                LinkedHashMap linkedHashMap = this.h;
                if (view != null) {
                    linkedHashMap.put(str, new WeakReference(view));
                } else {
                    linkedHashMap.remove(str);
                }
                if (vz0.a("3011", str)) {
                    return;
                }
                if (view != null) {
                    view.setOnTouchListener(this);
                }
                if (view != null) {
                    view.setClickable(true);
                }
                if (view != null) {
                    view.setOnClickListener(this);
                    j03 j03Var = j03.a;
                }
            } finally {
            }
        }
    }

    public final void a() {
        defpackage.m14.Uo.getClass();
        n32.b.post(new Runnable() { // from class: g34
            @Override // java.lang.Runnable
            public final void run() {
                p32.a(this.a);
            }
        });
    }

    public final void a(final String str) {
        defpackage.m14.Uo.getClass();
        n32.b.post(new Runnable() { // from class: f34
            @Override // java.lang.Runnable
            public final void run() {
                p32.a(this.a, str);
            }
        });
    }
}
