package defpackage;

import android.graphics.Rect;
import android.os.Build;
import android.util.Log;
import android.view.View;
import android.view.WindowInsets;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Objects;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public class e83 {
    public static final e83 b;
    public final k a;

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class l {
        public static int a() {
            return 128;
        }

        public static int b(int i) {
            if (i == 1) {
                return 0;
            }
            if (i == 2) {
                return 1;
            }
            if (i == 4) {
                return 2;
            }
            if (i == 8) {
                return 3;
            }
            if (i == 16) {
                return 4;
            }
            if (i == 32) {
                return 5;
            }
            if (i == 64) {
                return 6;
            }
            if (i == 128) {
                return 7;
            }
            if (i == 256) {
                return 8;
            }
            oz3.a("type needs to be >= FIRST and <= LAST, type=", i);
            return 0;
        }

        public static int c() {
            return 2;
        }

        public static int d() {
            return 1;
        }

        public static int e() {
            return 7;
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class m {
        public static int a(int i) {
            int iStatusBars;
            int i2 = 0;
            for (int i3 = 1; i3 <= 256; i3 <<= 1) {
                if ((i & i3) != 0) {
                    if (i3 == 1) {
                        iStatusBars = WindowInsets.Type.statusBars();
                    } else if (i3 == 2) {
                        iStatusBars = WindowInsets.Type.navigationBars();
                    } else if (i3 == 4) {
                        iStatusBars = WindowInsets.Type.captionBar();
                    } else if (i3 == 8) {
                        iStatusBars = WindowInsets.Type.ime();
                    } else if (i3 == 16) {
                        iStatusBars = WindowInsets.Type.systemGestures();
                    } else if (i3 == 32) {
                        iStatusBars = WindowInsets.Type.mandatorySystemGestures();
                    } else if (i3 == 64) {
                        iStatusBars = WindowInsets.Type.tappableElement();
                    } else if (i3 == 128) {
                        iStatusBars = WindowInsets.Type.displayCutout();
                    }
                    i2 |= iStatusBars;
                }
            }
            return i2;
        }
    }

    static {
        if (Build.VERSION.SDK_INT >= 30) {
            b = j.q;
        } else {
            b = k.b;
        }
    }

    public e83(e83 e83Var) {
        if (e83Var == null) {
            this.a = new k(this);
            return;
        }
        k kVar = e83Var.a;
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 30 && (kVar instanceof j)) {
            this.a = new j(this, (j) kVar);
        } else if (i2 >= 29 && (kVar instanceof i)) {
            this.a = new i(this, (i) kVar);
        } else if (i2 >= 28 && (kVar instanceof h)) {
            this.a = new h(this, (h) kVar);
        } else if (kVar instanceof g) {
            this.a = new g(this, (g) kVar);
        } else if (kVar instanceof f) {
            this.a = new f(this, (f) kVar);
        } else {
            this.a = new k(this);
        }
        kVar.e(this);
    }

    public static hz0 n(hz0 hz0Var, int i2, int i3, int i4, int i5) {
        int iMax = Math.max(0, hz0Var.a - i2);
        int iMax2 = Math.max(0, hz0Var.b - i3);
        int iMax3 = Math.max(0, hz0Var.c - i4);
        int iMax4 = Math.max(0, hz0Var.d - i5);
        return (iMax == i2 && iMax2 == i3 && iMax3 == i4 && iMax4 == i5) ? hz0Var : hz0.b(iMax, iMax2, iMax3, iMax4);
    }

    public static e83 v(WindowInsets windowInsets) {
        return w(windowInsets, null);
    }

    public static e83 w(WindowInsets windowInsets, View view) {
        e83 e83Var = new e83((WindowInsets) ru1.f(windowInsets));
        if (view != null && view.isAttachedToWindow()) {
            e83Var.s(j33.w(view));
            e83Var.d(view.getRootView());
        }
        return e83Var;
    }

    public e83 a() {
        return this.a.a();
    }

    public e83 b() {
        return this.a.b();
    }

    public e83 c() {
        return this.a.c();
    }

    public void d(View view) {
        this.a.d(view);
    }

    public e70 e() {
        return this.a.f();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof e83) {
            return tl1.a(this.a, ((e83) obj).a);
        }
        return false;
    }

    public hz0 f(int i2) {
        return this.a.g(i2);
    }

    public hz0 g() {
        return this.a.i();
    }

    public int h() {
        return this.a.k().d;
    }

    public int hashCode() {
        k kVar = this.a;
        if (kVar == null) {
            return 0;
        }
        return kVar.hashCode();
    }

    public int i() {
        return this.a.k().a;
    }

    public int j() {
        return this.a.k().c;
    }

    public int k() {
        return this.a.k().b;
    }

    public hz0 l() {
        return this.a.k();
    }

    public e83 m(int i2, int i3, int i4, int i5) {
        return this.a.m(i2, i3, i4, i5);
    }

    public boolean o() {
        return this.a.n();
    }

    public e83 p(int i2, int i3, int i4, int i5) {
        return new a(this).c(hz0.b(i2, i3, i4, i5)).a();
    }

    public void q(hz0[] hz0VarArr) {
        this.a.p(hz0VarArr);
    }

    public void r(hz0 hz0Var) {
        this.a.q(hz0Var);
    }

    public void s(e83 e83Var) {
        this.a.r(e83Var);
    }

    public void t(hz0 hz0Var) {
        this.a.s(hz0Var);
    }

    public WindowInsets u() {
        k kVar = this.a;
        if (kVar instanceof f) {
            return ((f) kVar).c;
        }
        return null;
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static class d extends c {
        public d() {
        }

        public d(e83 e83Var) {
            super(e83Var);
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static class h extends g {
        public h(e83 e83Var, WindowInsets windowInsets) {
            super(e83Var, windowInsets);
        }

        @Override // e83.k
        public e83 a() {
            return e83.v(this.c.consumeDisplayCutout());
        }

        @Override // e83.f, e83.k
        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof h)) {
                return false;
            }
            h hVar = (h) obj;
            return Objects.equals(this.c, hVar.c) && Objects.equals(this.g, hVar.g);
        }

        @Override // e83.k
        public e70 f() {
            return e70.e(this.c.getDisplayCutout());
        }

        @Override // e83.k
        public int hashCode() {
            return this.c.hashCode();
        }

        public h(e83 e83Var, h hVar) {
            super(e83Var, hVar);
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static class j extends i {
        public static final e83 q = e83.v(WindowInsets.CONSUMED);

        public j(e83 e83Var, WindowInsets windowInsets) {
            super(e83Var, windowInsets);
        }

        @Override // e83.f, e83.k
        public hz0 g(int i) {
            return hz0.d(this.c.getInsets(m.a(i)));
        }

        public j(e83 e83Var, j jVar) {
            super(e83Var, jVar);
        }

        @Override // e83.f, e83.k
        public final void d(View view) {
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static class b extends e {
        public static Field e = null;
        public static boolean f = false;
        public static Constructor g = null;
        public static boolean h = false;
        public WindowInsets c;
        public hz0 d;

        public b() {
            this.c = h();
        }

        private static WindowInsets h() {
            if (!f) {
                try {
                    e = WindowInsets.class.getDeclaredField("CONSUMED");
                } catch (ReflectiveOperationException e2) {
                    Log.i("WindowInsetsCompat", "Could not retrieve WindowInsets.CONSUMED field", e2);
                }
                f = true;
            }
            Field field = e;
            if (field != null) {
                try {
                    WindowInsets windowInsets = (WindowInsets) field.get(null);
                    if (windowInsets != null) {
                        return new WindowInsets(windowInsets);
                    }
                } catch (ReflectiveOperationException e3) {
                    Log.i("WindowInsetsCompat", "Could not get value from WindowInsets.CONSUMED field", e3);
                }
            }
            if (!h) {
                try {
                    g = WindowInsets.class.getConstructor(Rect.class);
                } catch (ReflectiveOperationException e4) {
                    Log.i("WindowInsetsCompat", "Could not retrieve WindowInsets(Rect) constructor", e4);
                }
                h = true;
            }
            Constructor constructor = g;
            if (constructor != null) {
                try {
                    return (WindowInsets) constructor.newInstance(new Rect());
                } catch (ReflectiveOperationException e5) {
                    Log.i("WindowInsetsCompat", "Could not invoke WindowInsets(Rect) constructor", e5);
                }
            }
            return null;
        }

        @Override // e83.e
        public e83 b() {
            a();
            e83 e83VarV = e83.v(this.c);
            e83VarV.q(this.b);
            e83VarV.t(this.d);
            return e83VarV;
        }

        @Override // e83.e
        public void d(hz0 hz0Var) {
            this.d = hz0Var;
        }

        @Override // e83.e
        public void f(hz0 hz0Var) {
            WindowInsets windowInsets = this.c;
            if (windowInsets != null) {
                this.c = windowInsets.replaceSystemWindowInsets(hz0Var.a, hz0Var.b, hz0Var.c, hz0Var.d);
            }
        }

        public b(e83 e83Var) {
            super(e83Var);
            this.c = e83Var.u();
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static class e {
        public final e83 a;
        public hz0[] b;

        public e() {
            this(new e83((e83) null));
        }

        public final void a() {
            hz0[] hz0VarArr = this.b;
            if (hz0VarArr != null) {
                hz0 hz0VarF = hz0VarArr[l.b(1)];
                hz0 hz0VarF2 = this.b[l.b(2)];
                if (hz0VarF2 == null) {
                    hz0VarF2 = this.a.f(2);
                }
                if (hz0VarF == null) {
                    hz0VarF = this.a.f(1);
                }
                f(hz0.a(hz0VarF, hz0VarF2));
                hz0 hz0Var = this.b[l.b(16)];
                if (hz0Var != null) {
                    e(hz0Var);
                }
                hz0 hz0Var2 = this.b[l.b(32)];
                if (hz0Var2 != null) {
                    c(hz0Var2);
                }
                hz0 hz0Var3 = this.b[l.b(64)];
                if (hz0Var3 != null) {
                    g(hz0Var3);
                }
            }
        }

        public abstract e83 b();

        public abstract void d(hz0 hz0Var);

        public abstract void f(hz0 hz0Var);

        public e(e83 e83Var) {
            this.a = e83Var;
        }

        public void c(hz0 hz0Var) {
        }

        public void e(hz0 hz0Var) {
        }

        public void g(hz0 hz0Var) {
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static class f extends k {
        public static boolean h = false;
        public static Method i;
        public static Class j;
        public static Field k;
        public static Field l;
        public final WindowInsets c;
        public hz0[] d;
        public hz0 e;
        public e83 f;
        public hz0 g;

        public f(e83 e83Var, f fVar) {
            this(e83Var, new WindowInsets(fVar.c));
        }

        private hz0 t(int i2, boolean z) {
            hz0 hz0VarA = hz0.e;
            for (int i3 = 1; i3 <= 256; i3 <<= 1) {
                if ((i2 & i3) != 0) {
                    hz0VarA = hz0.a(hz0VarA, u(i3, z));
                }
            }
            return hz0VarA;
        }

        private hz0 v() {
            e83 e83Var = this.f;
            return e83Var != null ? e83Var.g() : hz0.e;
        }

        private hz0 w(View view) throws IllegalAccessException, ClassNotFoundException, SecurityException, IllegalArgumentException, InvocationTargetException {
            if (Build.VERSION.SDK_INT >= 30) {
                nk.a("getVisibleInsets() should not be called on API >= 30. Use WindowInsets.isVisible() instead.");
                return null;
            }
            if (!h) {
                x();
            }
            Method method = i;
            if (method != null && j != null && k != null) {
                try {
                    Object objInvoke = method.invoke(view, null);
                    if (objInvoke == null) {
                        Log.w("WindowInsetsCompat", "Failed to get visible insets. getViewRootImpl() returned null from the provided view. This means that the view is either not attached or the method has been overridden", new NullPointerException());
                        return null;
                    }
                    Rect rect = (Rect) k.get(l.get(objInvoke));
                    if (rect != null) {
                        return hz0.c(rect);
                    }
                    return null;
                } catch (ReflectiveOperationException e) {
                    Log.e("WindowInsetsCompat", "Failed to get visible insets. (Reflection error). " + e.getMessage(), e);
                }
            }
            return null;
        }

        private static void x() throws ClassNotFoundException, SecurityException {
            try {
                i = View.class.getDeclaredMethod("getViewRootImpl", null);
                Class<?> cls = Class.forName("android.view.View$AttachInfo");
                j = cls;
                k = cls.getDeclaredField("mVisibleInsets");
                l = Class.forName("android.view.ViewRootImpl").getDeclaredField("mAttachInfo");
                k.setAccessible(true);
                l.setAccessible(true);
            } catch (ReflectiveOperationException e) {
                Log.e("WindowInsetsCompat", "Failed to get visible insets. (Reflection error). " + e.getMessage(), e);
            }
            h = true;
        }

        @Override // e83.k
        public void d(View view) throws IllegalAccessException, ClassNotFoundException, SecurityException, IllegalArgumentException, InvocationTargetException {
            hz0 hz0VarW = w(view);
            if (hz0VarW == null) {
                hz0VarW = hz0.e;
            }
            q(hz0VarW);
        }

        @Override // e83.k
        public void e(e83 e83Var) {
            e83Var.s(this.f);
            e83Var.r(this.g);
        }

        @Override // e83.k
        public boolean equals(Object obj) {
            if (super.equals(obj)) {
                return Objects.equals(this.g, ((f) obj).g);
            }
            return false;
        }

        @Override // e83.k
        public hz0 g(int i2) {
            return t(i2, false);
        }

        @Override // e83.k
        public final hz0 k() {
            if (this.e == null) {
                this.e = hz0.b(this.c.getSystemWindowInsetLeft(), this.c.getSystemWindowInsetTop(), this.c.getSystemWindowInsetRight(), this.c.getSystemWindowInsetBottom());
            }
            return this.e;
        }

        @Override // e83.k
        public e83 m(int i2, int i3, int i4, int i5) {
            a aVar = new a(e83.v(this.c));
            aVar.c(e83.n(k(), i2, i3, i4, i5));
            aVar.b(e83.n(i(), i2, i3, i4, i5));
            return aVar.a();
        }

        @Override // e83.k
        public boolean o() {
            return this.c.isRound();
        }

        @Override // e83.k
        public void p(hz0[] hz0VarArr) {
            this.d = hz0VarArr;
        }

        @Override // e83.k
        public void q(hz0 hz0Var) {
            this.g = hz0Var;
        }

        @Override // e83.k
        public void r(e83 e83Var) {
            this.f = e83Var;
        }

        public hz0 u(int i2, boolean z) {
            hz0 hz0VarG;
            int i3;
            if (i2 == 1) {
                return z ? hz0.b(0, Math.max(v().b, k().b), 0, 0) : hz0.b(0, k().b, 0, 0);
            }
            if (i2 == 2) {
                if (z) {
                    hz0 hz0VarV = v();
                    hz0 hz0VarI = i();
                    return hz0.b(Math.max(hz0VarV.a, hz0VarI.a), 0, Math.max(hz0VarV.c, hz0VarI.c), Math.max(hz0VarV.d, hz0VarI.d));
                }
                hz0 hz0VarK = k();
                e83 e83Var = this.f;
                hz0VarG = e83Var != null ? e83Var.g() : null;
                int iMin = hz0VarK.d;
                if (hz0VarG != null) {
                    iMin = Math.min(iMin, hz0VarG.d);
                }
                return hz0.b(hz0VarK.a, 0, hz0VarK.c, iMin);
            }
            if (i2 != 8) {
                if (i2 == 16) {
                    return j();
                }
                if (i2 == 32) {
                    return h();
                }
                if (i2 == 64) {
                    return l();
                }
                if (i2 != 128) {
                    return hz0.e;
                }
                e83 e83Var2 = this.f;
                e70 e70VarE = e83Var2 != null ? e83Var2.e() : f();
                return e70VarE != null ? hz0.b(e70VarE.b(), e70VarE.d(), e70VarE.c(), e70VarE.a()) : hz0.e;
            }
            hz0[] hz0VarArr = this.d;
            hz0VarG = hz0VarArr != null ? hz0VarArr[l.b(8)] : null;
            if (hz0VarG != null) {
                return hz0VarG;
            }
            hz0 hz0VarK2 = k();
            hz0 hz0VarV2 = v();
            int i4 = hz0VarK2.d;
            if (i4 > hz0VarV2.d) {
                return hz0.b(0, 0, 0, i4);
            }
            hz0 hz0Var = this.g;
            return (hz0Var == null || hz0Var.equals(hz0.e) || (i3 = this.g.d) <= hz0VarV2.d) ? hz0.e : hz0.b(0, 0, 0, i3);
        }

        public f(e83 e83Var, WindowInsets windowInsets) {
            super(e83Var);
            this.e = null;
            this.c = windowInsets;
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static class g extends f {
        public hz0 m;

        public g(e83 e83Var, g gVar) {
            super(e83Var, gVar);
            this.m = null;
            this.m = gVar.m;
        }

        @Override // e83.k
        public e83 b() {
            return e83.v(this.c.consumeStableInsets());
        }

        @Override // e83.k
        public e83 c() {
            return e83.v(this.c.consumeSystemWindowInsets());
        }

        @Override // e83.k
        public final hz0 i() {
            if (this.m == null) {
                this.m = hz0.b(this.c.getStableInsetLeft(), this.c.getStableInsetTop(), this.c.getStableInsetRight(), this.c.getStableInsetBottom());
            }
            return this.m;
        }

        @Override // e83.k
        public boolean n() {
            return this.c.isConsumed();
        }

        @Override // e83.k
        public void s(hz0 hz0Var) {
            this.m = hz0Var;
        }

        public g(e83 e83Var, WindowInsets windowInsets) {
            super(e83Var, windowInsets);
            this.m = null;
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static class i extends h {
        public hz0 n;
        public hz0 o;
        public hz0 p;

        public i(e83 e83Var, WindowInsets windowInsets) {
            super(e83Var, windowInsets);
            this.n = null;
            this.o = null;
            this.p = null;
        }

        @Override // e83.k
        public hz0 h() {
            if (this.o == null) {
                this.o = hz0.d(this.c.getMandatorySystemGestureInsets());
            }
            return this.o;
        }

        @Override // e83.k
        public hz0 j() {
            if (this.n == null) {
                this.n = hz0.d(this.c.getSystemGestureInsets());
            }
            return this.n;
        }

        @Override // e83.k
        public hz0 l() {
            if (this.p == null) {
                this.p = hz0.d(this.c.getTappableElementInsets());
            }
            return this.p;
        }

        @Override // e83.f, e83.k
        public e83 m(int i, int i2, int i3, int i4) {
            return e83.v(this.c.inset(i, i2, i3, i4));
        }

        public i(e83 e83Var, i iVar) {
            super(e83Var, iVar);
            this.n = null;
            this.o = null;
            this.p = null;
        }

        @Override // e83.g, e83.k
        public void s(hz0 hz0Var) {
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static class c extends e {
        public final WindowInsets.Builder c;

        public c(e83 e83Var) {
            super(e83Var);
            WindowInsets windowInsetsU = e83Var.u();
            this.c = windowInsetsU != null ? l83.a(windowInsetsU) : m83.a();
        }

        @Override // e83.e
        public e83 b() {
            a();
            e83 e83VarV = e83.v(this.c.build());
            e83VarV.q(this.b);
            return e83VarV;
        }

        @Override // e83.e
        public void c(hz0 hz0Var) {
            this.c.setMandatorySystemGestureInsets(hz0Var.e());
        }

        @Override // e83.e
        public void d(hz0 hz0Var) {
            this.c.setStableInsets(hz0Var.e());
        }

        @Override // e83.e
        public void e(hz0 hz0Var) {
            this.c.setSystemGestureInsets(hz0Var.e());
        }

        @Override // e83.e
        public void f(hz0 hz0Var) {
            this.c.setSystemWindowInsets(hz0Var.e());
        }

        @Override // e83.e
        public void g(hz0 hz0Var) {
            this.c.setTappableElementInsets(hz0Var.e());
        }

        public c() {
            this.c = m83.a();
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static class k {
        public static final e83 b = new a().a().a().b().c();
        public final e83 a;

        public k(e83 e83Var) {
            this.a = e83Var;
        }

        public e83 a() {
            return this.a;
        }

        public e83 b() {
            return this.a;
        }

        public e83 c() {
            return this.a;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof k)) {
                return false;
            }
            k kVar = (k) obj;
            return o() == kVar.o() && n() == kVar.n() && tl1.a(k(), kVar.k()) && tl1.a(i(), kVar.i()) && tl1.a(f(), kVar.f());
        }

        public e70 f() {
            return null;
        }

        public hz0 g(int i) {
            return hz0.e;
        }

        public hz0 h() {
            return k();
        }

        public int hashCode() {
            return tl1.b(Boolean.valueOf(o()), Boolean.valueOf(n()), k(), i(), f());
        }

        public hz0 i() {
            return hz0.e;
        }

        public hz0 j() {
            return k();
        }

        public hz0 k() {
            return hz0.e;
        }

        public hz0 l() {
            return k();
        }

        public e83 m(int i, int i2, int i3, int i4) {
            return b;
        }

        public boolean n() {
            return false;
        }

        public boolean o() {
            return false;
        }

        public void d(View view) {
        }

        public void e(e83 e83Var) {
        }

        public void p(hz0[] hz0VarArr) {
        }

        public void q(hz0 hz0Var) {
        }

        public void r(e83 e83Var) {
        }

        public void s(hz0 hz0Var) {
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class a {
        public final e a;

        public a() {
            int i = Build.VERSION.SDK_INT;
            if (i >= 30) {
                this.a = new d();
            } else if (i >= 29) {
                this.a = new c();
            } else {
                this.a = new b();
            }
        }

        public e83 a() {
            return this.a.b();
        }

        public a b(hz0 hz0Var) {
            this.a.d(hz0Var);
            return this;
        }

        public a c(hz0 hz0Var) {
            this.a.f(hz0Var);
            return this;
        }

        public a(e83 e83Var) {
            int i = Build.VERSION.SDK_INT;
            if (i >= 30) {
                this.a = new d(e83Var);
            } else if (i >= 29) {
                this.a = new c(e83Var);
            } else {
                this.a = new b(e83Var);
            }
        }
    }

    public e83(WindowInsets windowInsets) {
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 30) {
            this.a = new j(this, windowInsets);
            return;
        }
        if (i2 >= 29) {
            this.a = new i(this, windowInsets);
        } else if (i2 >= 28) {
            this.a = new h(this, windowInsets);
        } else {
            this.a = new g(this, windowInsets);
        }
    }
}
