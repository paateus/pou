package me.pou.app.view;

import android.graphics.Canvas;
import android.os.SystemClock;
import android.util.DisplayMetrics;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.SurfaceHolder;
import android.view.SurfaceView;
import android.view.inputmethod.BaseInputConnection;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import defpackage.ed1;
import defpackage.g33;
import defpackage.h33;
import defpackage.m42;
import defpackage.mp2;
import defpackage.ti;
import defpackage.tl0;
import defpackage.ul0;
import defpackage.zn1;
import java.util.concurrent.Executors;
import me.pou.app.App;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public class AppView extends SurfaceView implements SurfaceHolder.Callback, GestureDetector.OnGestureListener {
    public static boolean A;
    public static long B;
    public static boolean C;
    public static boolean D;
    public static boolean E;
    public static boolean F;
    public static boolean G;
    public static boolean H;
    public static float I;
    public static float J;
    public static float K;
    public static float L;
    public static float M;
    public static float N;
    public static boolean O;
    public static boolean P;
    public static boolean Q;
    public static boolean R;
    public static boolean S;
    public static boolean T;
    public static float U;
    public static float V;
    public static float W;
    public static float a0;
    public static float b0;
    public static float c0;
    public static long d0;
    public static long e0;
    public static boolean f0;
    public static boolean g0;
    public static int h;
    public static boolean h0;
    public static int i;
    public static float i0;
    public static float j;
    public static float j0;
    public static float k;
    public static float l;
    public static float m;
    public static float n;
    public static float o;
    public static float p;
    public static float q;
    public static AppView r;
    public static g33 s;
    public static g33 t;
    public static h33 u;
    public static Class w;
    public static mp2 x;
    public static boolean y;
    public static boolean z;
    public App a;
    public SurfaceHolder b;
    public final Object c;
    public boolean d;
    public ti e;
    public GestureDetector f;
    public static final String g = "Pou".concat(AppView.class.getSimpleName());
    public static final Object v = new Object();

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public class a implements Runnable {
        public final /* synthetic */ g33 a;
        public final /* synthetic */ AppView b;

        public a(AppView appView, g33 g33Var) {
            this.a = g33Var;
            this.b = appView;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.a.m();
        }
    }

    public AppView(App app) {
        super(app);
        this.c = new Object();
        this.a = app;
        SurfaceHolder holder = getHolder();
        this.b = holder;
        holder.addCallback(this);
        GestureDetector gestureDetector = new GestureDetector(app, this);
        this.f = gestureDetector;
        gestureDetector.setIsLongpressEnabled(false);
        setFocusable(true);
        i0 = 11.25f;
        j0 = 45.0f;
        x = new mp2(app);
        q(true, true);
        r = this;
    }

    public static void a() {
        App appN2 = App.n2();
        DisplayMetrics displayMetrics = appN2.getResources().getDisplayMetrics();
        if (displayMetrics.widthPixels == 0 || displayMetrics.heightPixels == 0) {
            appN2.getWindowManager().getDefaultDisplay().getMetrics(displayMetrics);
        }
        int i2 = displayMetrics.widthPixels;
        int i3 = displayMetrics.heightPixels;
        if (i2 == 0) {
            i2 = 1080;
        }
        if (i3 == 0) {
            i3 = 1920;
        }
        b(i2, i3);
    }

    public static void b(int i2, int i3) {
        h = i2;
        i = i3;
        float f = i3;
        float f2 = i2;
        float f3 = f / f2;
        m = f3;
        float f4 = f2 / f;
        o = f4;
        if (i2 <= i3) {
            n = f3;
            p = 1.0f;
            j = 1080.0f;
            k = f3 * 1080.0f;
            l = f2 / 1080.0f;
            q = (f3 * 2.25f) / 1.6666666f;
            return;
        }
        n = 1.0f;
        p = f4;
        k = 1080.0f;
        j = f4 * 1080.0f;
        l = f / 1080.0f;
        q = (f4 * 2.25f) / 1.6666666f;
    }

    public static void c(Canvas canvas, float f) {
        float f2 = l;
        canvas.scale(f2, f2);
        s.c(canvas, f);
    }

    public static boolean d() {
        return m <= 1.0f;
    }

    public static boolean e() {
        return m > 1.0f;
    }

    public static void l(int i2, int i3, zp2 zp2Var) {
        r.r(new tl0(r.a, zp2Var, i2, i3), null);
    }

    public static void m(int i2, zp2 zp2Var) {
        r.r(new ul0(r.a, zp2Var, i2), null);
    }

    public static void n(do0 do0Var, zp2 zp2Var) {
        r.r(do0Var.v().A(r.a, zp2Var, do0Var), null);
    }

    public static void o(int i2, int i3, zp2 zp2Var, h33 h33Var) {
        r.r(new zn1(r.a, zp2Var, i2, i3), h33Var);
    }

    public static void p(int i2, zp2 zp2Var, h33 h33Var) {
        r.r(new m42(r.a, zp2Var, i2), h33Var);
    }

    public static void q(boolean z2, boolean z3) {
        if (z2) {
            x.m();
        } else {
            x.S(z3);
        }
        x.F();
        s = x;
        A = true;
    }

    public boolean f() {
        if (t != null) {
            return A && x.R();
        }
        return true;
    }

    public void g() {
        s();
        s.q();
    }

    public void h(boolean z2) {
        if (!z2 && !this.d) {
            ti tiVar = this.e;
            if (tiVar != null) {
                tiVar.c = false;
            }
            ti tiVar2 = new ti(this, this.b);
            this.e = tiVar2;
            try {
                tiVar2.start();
            } catch (IllegalThreadStateException unused) {
            }
        }
        s.r();
    }

    public final void i(MotionEvent motionEvent) {
        d0 = SystemClock.elapsedRealtime();
        float x2 = motionEvent.getX() / l;
        I = x2;
        K = x2;
        float y2 = motionEvent.getY() / l;
        J = y2;
        L = y2;
        H = false;
        g0 = false;
        C = true;
    }

    public final void j() {
        if (SystemClock.elapsedRealtime() - d0 < 500) {
            if (ed1.a(K, L, I, J) < j0) {
                G = true;
            } else {
                E = true;
            }
        }
        H = true;
    }

    public final void k() {
        if (SystemClock.elapsedRealtime() - e0 < 500) {
            if (ed1.a(W, a0, U, V) < j0) {
                S = true;
            } else {
                Q = true;
            }
        }
        T = true;
        f0 = false;
    }

    @Override // android.view.View
    public InputConnection onCreateInputConnection(EditorInfo editorInfo) {
        BaseInputConnection baseInputConnection = new BaseInputConnection(this, false);
        editorInfo.actionLabel = null;
        editorInfo.inputType = 0;
        editorInfo.imeOptions = 5;
        return baseInputConnection;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public boolean onDown(MotionEvent motionEvent) {
        return true;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        return true;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        return true;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public boolean onSingleTapUp(MotionEvent motionEvent) {
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:42:0x00c0  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (this.a.f) {
            return true;
        }
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            i(motionEvent);
            f0 = false;
        } else if (actionMasked != 1) {
            if (actionMasked == 2) {
                for (int i2 = 0; i2 < motionEvent.getPointerCount(); i2++) {
                    int pointerId = motionEvent.getPointerId(i2);
                    float x2 = motionEvent.getX(i2) / l;
                    float y2 = motionEvent.getY(i2) / l;
                    if (pointerId == 0) {
                        float f = I;
                        if (x2 != f || y2 != J) {
                            M = x2 - f;
                            N = y2 - J;
                            I = x2;
                            J = y2;
                            if (g0 || ed1.a(K, L, x2, y2) > i0) {
                                g0 = true;
                                F = true;
                            }
                        } else if (pointerId == 1) {
                            float f2 = U;
                            if (x2 != f2 || y2 != V) {
                                b0 = x2 - f2;
                                c0 = y2 - V;
                                U = x2;
                                V = y2;
                                if (h0 || ed1.a(W, a0, x2, y2) > i0) {
                                    h0 = true;
                                    R = true;
                                }
                            }
                        }
                    }
                }
            } else if (actionMasked == 3) {
                T = false;
                H = false;
                O = false;
                C = false;
            } else if (actionMasked != 5) {
                if (actionMasked == 6) {
                    int pointerId2 = motionEvent.getPointerId(motionEvent.getActionIndex());
                    if (pointerId2 == 1) {
                        k();
                    } else if (pointerId2 == 0) {
                        j();
                    }
                }
            } else if (motionEvent.getPointerCount() == 2) {
                if (f0) {
                    i(motionEvent);
                } else {
                    f0 = true;
                    e0 = SystemClock.elapsedRealtime();
                    float x3 = motionEvent.getX(1) / l;
                    U = x3;
                    W = x3;
                    float y3 = motionEvent.getY(1) / l;
                    V = y3;
                    a0 = y3;
                    T = false;
                    h0 = false;
                    O = true;
                }
            }
        } else if (f0) {
            k();
        } else {
            j();
        }
        return true;
    }

    public void r(g33 g33Var, h33 h33Var) {
        if (t != null) {
            return;
        }
        t = g33Var;
        u = h33Var;
        w = s.getClass();
        g33 g33Var2 = s;
        if (g33Var2.i && !g33Var2.h0) {
            g33Var2.D();
        }
        this.a.f = true;
        O = false;
        C = false;
        boolean zN = g33Var.n();
        boolean z2 = zN != d();
        z = z2;
        if (z2) {
            this.a.setRequestedOrientation(!zN ? 1 : 0);
            this.a.i2();
            if (!A) {
                q(false, true);
            }
        }
        if (App.N0 < 26) {
            if (!A) {
                q(false, z);
            }
            System.gc();
        }
    }

    public void s() {
        ti tiVar = this.e;
        if (tiVar != null) {
            tiVar.c = false;
            boolean z2 = true;
            while (z2) {
                try {
                    this.e.join();
                    z2 = false;
                } catch (InterruptedException unused) {
                }
            }
            this.e = null;
        }
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceChanged(SurfaceHolder surfaceHolder, int i2, int i3, int i4) {
        int i5 = h;
        int i6 = i;
        if (i5 >= i6) {
            i6 = i5;
            i5 = i6;
        }
        b(i3, i4);
        if (i3 >= i4) {
            i4 = i3;
            i3 = i4;
        }
        if (i3 != i5 || i4 != i6) {
            this.a.z3();
        }
        x.F();
        synchronized (v) {
            try {
                if (t == null) {
                    boolean zF = s.f();
                    App.w wVarE = s.e(zF);
                    if (wVarE == App.w.a || !this.a.s1()) {
                        this.a.i2();
                    } else {
                        this.a.I3(zF, wVarE, null);
                    }
                }
                s.F();
            } catch (Throwable th) {
                throw th;
            }
        }
        this.a.H1();
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceCreated(SurfaceHolder surfaceHolder) {
        s();
        ti tiVar = new ti(this, this.b);
        this.e = tiVar;
        try {
            tiVar.start();
        } catch (IllegalThreadStateException unused) {
        }
        this.d = false;
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceDestroyed(SurfaceHolder surfaceHolder) {
        s();
        this.d = true;
    }

    public void t(double d) {
        this.a.j.N(1.0d, s);
        g33 g33Var = t;
        if (g33Var != null) {
            if (g33Var.i) {
                synchronized (v) {
                    try {
                        s = g33Var;
                        A = false;
                        g33Var.F();
                        g33Var.z(!y);
                        y = true;
                        h33 h33Var = u;
                        if (h33Var != null) {
                            h33Var.a(g33Var);
                            u = null;
                        }
                        App app = this.a;
                        if (!app.X) {
                            app.i2();
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                this.a.f = false;
                t = null;
            } else {
                if (!g33Var.h) {
                    g33Var.h = true;
                    B = System.currentTimeMillis();
                    this.a.X = false;
                    Executors.newSingleThreadExecutor().execute(new a(this, g33Var));
                }
                if (!A && System.currentTimeMillis() - B > 500) {
                    q(false, z);
                }
            }
        }
        if (!this.a.f) {
            if (C) {
                if (!D) {
                    s.s(1, K, L);
                    D = true;
                }
                s.B(1, I, J);
                if (F) {
                    F = false;
                    s.x(1, K, L, I, J, M, N);
                }
                if (E) {
                    E = false;
                    s.t(1, K, L, I, J);
                }
                if (G) {
                    G = false;
                    s.A(1, I, J);
                }
                if (H) {
                    H = false;
                    s.C(1, I, J);
                    D = false;
                    C = false;
                }
            }
            if (O) {
                if (!P) {
                    s.s(2, W, a0);
                    P = true;
                }
                s.B(2, U, V);
                if (R) {
                    R = false;
                    s.x(2, W, a0, U, V, b0, c0);
                }
                if (Q) {
                    Q = false;
                    s.t(2, W, a0, U, V);
                }
                if (S) {
                    S = false;
                    s.A(2, U, V);
                }
                if (T) {
                    T = false;
                    s.C(2, U, V);
                    P = false;
                    O = false;
                }
            }
        }
        if (t == null) {
            s.K(d);
        }
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public void onLongPress(MotionEvent motionEvent) {
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public void onShowPress(MotionEvent motionEvent) {
    }
}
