package androidx.fragment.app;

import android.animation.Animator;
import android.app.Activity;
import android.app.Application;
import android.content.ComponentCallbacks;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.Intent;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.os.Bundle;
import android.os.Looper;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseArray;
import android.view.ContextMenu;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.d;
import androidx.lifecycle.m;
import androidx.lifecycle.p;
import defpackage.ag1;
import defpackage.b30;
import defpackage.cg1;
import defpackage.d43;
import defpackage.dk0;
import defpackage.e91;
import defpackage.ek0;
import defpackage.ek2;
import defpackage.el0;
import defpackage.f43;
import defpackage.f81;
import defpackage.g43;
import defpackage.ga1;
import defpackage.jk0;
import defpackage.ka1;
import defpackage.lk0;
import defpackage.m62;
import defpackage.n62;
import defpackage.s33;
import defpackage.t33;
import defpackage.tk0;
import defpackage.yk0;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public abstract class Fragment implements ComponentCallbacks, View.OnCreateContextMenuListener, e91, t33, androidx.lifecycle.c, n62 {
    public static final Object b0 = new Object();
    public boolean A;
    public boolean B;
    public boolean C;
    public boolean D;
    public boolean E;
    public boolean G;
    public ViewGroup H;
    public View I;
    public boolean J;
    public f L;
    public boolean N;
    public LayoutInflater O;
    public boolean P;
    public String Q;
    public androidx.lifecycle.g S;
    public el0 T;
    public p.b V;
    public m62 W;
    public int X;
    public Bundle b;
    public SparseArray c;
    public Bundle d;
    public Boolean e;
    public Bundle g;
    public Fragment h;
    public int j;
    public boolean l;
    public boolean m;
    public boolean n;
    public boolean o;
    public boolean p;
    public boolean q;
    public boolean r;
    public int s;
    public FragmentManager t;
    public lk0 u;
    public Fragment w;
    public int x;
    public int y;
    public String z;
    public int a = -1;
    public String f = UUID.randomUUID().toString();
    public String i = null;
    public Boolean k = null;
    public FragmentManager v = new tk0();
    public boolean F = true;
    public boolean K = true;
    public Runnable M = new a();
    public d.b R = d.b.RESUMED;
    public cg1 U = new cg1();
    public final AtomicInteger Y = new AtomicInteger();
    public final ArrayList Z = new ArrayList();
    public final i a0 = new b();

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            Fragment.this.M1();
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public class b extends i {
        public b() {
            super(null);
        }

        @Override // androidx.fragment.app.Fragment.i
        public void a() {
            Fragment.this.W.c();
            m.c(Fragment.this);
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public class c implements Runnable {
        public c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            Fragment.this.d(false);
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public class d implements Runnable {
        public final /* synthetic */ androidx.fragment.app.h a;

        public d(androidx.fragment.app.h hVar) {
            this.a = hVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.a.g();
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public class e extends jk0 {
        public e() {
        }

        @Override // defpackage.jk0
        public View c(int i) {
            View view = Fragment.this.I;
            if (view != null) {
                return view.findViewById(i);
            }
            throw new IllegalStateException("Fragment " + Fragment.this + " does not have a view");
        }

        @Override // defpackage.jk0
        public boolean d() {
            return Fragment.this.I != null;
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static class f {
        public View a;
        public boolean b;
        public int c;
        public int d;
        public int e;
        public int f;
        public int g;
        public ArrayList h;
        public ArrayList i;
        public Object j = null;
        public Object k;
        public Object l;
        public Object m;
        public Object n;
        public Object o;
        public Boolean p;
        public Boolean q;
        public float r;
        public View s;
        public boolean t;

        public f() {
            Object obj = Fragment.b0;
            this.k = obj;
            this.l = null;
            this.m = obj;
            this.n = null;
            this.o = obj;
            this.r = 1.0f;
            this.s = null;
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static class g {
        public static void a(View view) {
            view.cancelPendingInputEvents();
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static class h extends RuntimeException {
        public h(String str, Exception exc) {
            super(str, exc);
        }
    }

    public Fragment() {
        W();
    }

    public static Fragment Y(Context context, String str, Bundle bundle) {
        try {
            Fragment fragment = (Fragment) androidx.fragment.app.d.d(context.getClassLoader(), str).getConstructor(null).newInstance(null);
            if (bundle == null) {
                return fragment;
            }
            bundle.setClassLoader(fragment.getClass().getClassLoader());
            fragment.z1(bundle);
            return fragment;
        } catch (IllegalAccessException e2) {
            ek0.a(str, ": make sure class name exists, is public, and has an empty constructor that is public", e2);
            return null;
        } catch (InstantiationException e3) {
            ek0.a(str, ": make sure class name exists, is public, and has an empty constructor that is public", e3);
            return null;
        } catch (NoSuchMethodException e4) {
            ek0.a(str, ": could not find Fragment constructor", e4);
            return null;
        } catch (InvocationTargetException e5) {
            ek0.a(str, ": calling Fragment constructor caused an exception", e5);
            return null;
        }
    }

    public int A() {
        f fVar = this.L;
        if (fVar == null) {
            return 0;
        }
        return fVar.g;
    }

    public LayoutInflater A0(Bundle bundle) {
        return y(bundle);
    }

    public void A1(View view) {
        g().s = view;
    }

    public final Fragment B() {
        return this.w;
    }

    public void B1(boolean z) {
        if (this.E != z) {
            this.E = z;
            if (!Z() || b0()) {
                return;
            }
            this.u.l();
        }
    }

    public final FragmentManager C() {
        FragmentManager fragmentManager = this.t;
        if (fragmentManager != null) {
            return fragmentManager;
        }
        ga1.a("Fragment ", this, " not associated with a fragment manager.");
        return null;
    }

    public void C0(Activity activity, AttributeSet attributeSet, Bundle bundle) {
        this.G = true;
    }

    public void C1(boolean z) {
        if (this.F != z) {
            this.F = z;
            if (this.E && Z() && !b0()) {
                this.u.l();
            }
        }
    }

    public boolean D() {
        f fVar = this.L;
        if (fVar == null) {
            return false;
        }
        return fVar.b;
    }

    public void D0(Context context, AttributeSet attributeSet, Bundle bundle) {
        this.G = true;
        lk0 lk0Var = this.u;
        Activity activityE = lk0Var == null ? null : lk0Var.e();
        if (activityE != null) {
            this.G = false;
            C0(activityE, attributeSet, bundle);
        }
    }

    public void D1(int i2) {
        if (this.L == null && i2 == 0) {
            return;
        }
        g();
        this.L.g = i2;
    }

    public int E() {
        f fVar = this.L;
        if (fVar == null) {
            return 0;
        }
        return fVar.e;
    }

    public void E1(boolean z) {
        if (this.L == null) {
            return;
        }
        g().b = z;
    }

    public int F() {
        f fVar = this.L;
        if (fVar == null) {
            return 0;
        }
        return fVar.f;
    }

    public boolean F0(MenuItem menuItem) {
        return false;
    }

    public void F1(float f2) {
        g().r = f2;
    }

    public float G() {
        f fVar = this.L;
        if (fVar == null) {
            return 1.0f;
        }
        return fVar.r;
    }

    public void G1(boolean z) {
        yk0.k(this);
        this.C = z;
        FragmentManager fragmentManager = this.t;
        if (fragmentManager == null) {
            this.D = true;
        } else if (z) {
            fragmentManager.l(this);
        } else {
            fragmentManager.c1(this);
        }
    }

    public Object H() {
        f fVar = this.L;
        if (fVar == null) {
            return null;
        }
        Object obj = fVar.m;
        return obj == b0 ? t() : obj;
    }

    public void H0() {
        this.G = true;
    }

    public void H1(ArrayList arrayList, ArrayList arrayList2) {
        g();
        f fVar = this.L;
        fVar.h = arrayList;
        fVar.i = arrayList2;
    }

    public final Resources I() {
        return t1().getResources();
    }

    public void I1(boolean z) {
        yk0.l(this, z);
        if (!this.K && z && this.a < 5 && this.t != null && Z() && this.P) {
            FragmentManager fragmentManager = this.t;
            fragmentManager.U0(fragmentManager.w(this));
        }
        this.K = z;
        this.J = this.a < 5 && !z;
        if (this.b != null) {
            this.e = Boolean.valueOf(z);
        }
    }

    public final boolean J() {
        yk0.h(this);
        return this.C;
    }

    public void J1(Intent intent) {
        K1(intent, null);
    }

    public Object K() {
        f fVar = this.L;
        if (fVar == null) {
            return null;
        }
        Object obj = fVar.k;
        return obj == b0 ? q() : obj;
    }

    public void K1(Intent intent, Bundle bundle) {
        lk0 lk0Var = this.u;
        if (lk0Var != null) {
            lk0Var.k(this, intent, -1, bundle);
        } else {
            ga1.a("Fragment ", this, " not attached to Activity");
        }
    }

    public Object L() {
        f fVar = this.L;
        if (fVar == null) {
            return null;
        }
        return fVar.n;
    }

    public void L1(Intent intent, int i2, Bundle bundle) {
        if (this.u != null) {
            C().Q0(this, intent, i2, bundle);
        } else {
            ga1.a("Fragment ", this, " not attached to Activity");
        }
    }

    public Object M() {
        f fVar = this.L;
        if (fVar == null) {
            return null;
        }
        Object obj = fVar.o;
        return obj == b0 ? L() : obj;
    }

    public void M0() {
        this.G = true;
    }

    public void M1() {
        if (this.L == null || !g().t) {
            return;
        }
        if (this.u == null) {
            g().t = false;
        } else if (Looper.myLooper() != this.u.g().getLooper()) {
            this.u.g().postAtFrontOfQueue(new c());
        } else {
            d(true);
        }
    }

    public ArrayList N() {
        ArrayList arrayList;
        f fVar = this.L;
        return (fVar == null || (arrayList = fVar.h) == null) ? new ArrayList() : arrayList;
    }

    public void N1(View view) {
        view.setOnCreateContextMenuListener(null);
    }

    public ArrayList O() {
        ArrayList arrayList;
        f fVar = this.L;
        return (fVar == null || (arrayList = fVar.i) == null) ? new ArrayList() : arrayList;
    }

    public void O0() {
        this.G = true;
    }

    public final String P() {
        return this.z;
    }

    public void P0() {
        this.G = true;
    }

    public final Fragment Q() {
        return R(true);
    }

    public final Fragment R(boolean z) {
        String str;
        if (z) {
            yk0.j(this);
        }
        Fragment fragment = this.h;
        if (fragment != null) {
            return fragment;
        }
        FragmentManager fragmentManager = this.t;
        if (fragmentManager == null || (str = this.i) == null) {
            return null;
        }
        return fragmentManager.g0(str);
    }

    public void R0(Bundle bundle) {
        this.G = true;
    }

    public final int S() {
        yk0.i(this);
        return this.j;
    }

    public void S0(Bundle bundle) {
        this.v.S0();
        this.a = 3;
        this.G = false;
        l0(bundle);
        if (!this.G) {
            dk0.a(this, " did not call through to super.onActivityCreated()");
        } else {
            w1();
            this.v.y();
        }
    }

    public boolean T() {
        return this.K;
    }

    public void T0() {
        ArrayList arrayList = this.Z;
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            ((i) obj).a();
        }
        this.Z.clear();
        this.v.n(this.u, e(), this);
        this.a = 0;
        this.G = false;
        o0(this.u.f());
        if (!this.G) {
            dk0.a(this, " did not call through to super.onAttach()");
        } else {
            this.t.I(this);
            this.v.z();
        }
    }

    public View U() {
        return this.I;
    }

    public void U0(Configuration configuration) {
        onConfigurationChanged(configuration);
    }

    public LiveData V() {
        return this.U;
    }

    public boolean V0(MenuItem menuItem) {
        if (this.A) {
            return false;
        }
        if (q0(menuItem)) {
            return true;
        }
        return this.v.B(menuItem);
    }

    public final void W() {
        this.S = new androidx.lifecycle.g(this);
        this.W = m62.a(this);
        this.V = null;
        if (this.Z.contains(this.a0)) {
            return;
        }
        r1(this.a0);
    }

    public void W0(Bundle bundle) {
        this.v.S0();
        this.a = 1;
        this.G = false;
        this.S.a(new androidx.lifecycle.f() { // from class: androidx.fragment.app.Fragment.6
            @Override // androidx.lifecycle.f
            public void onStateChanged(e91 e91Var, d.a aVar) {
                View view;
                if (aVar != d.a.ON_STOP || (view = Fragment.this.I) == null) {
                    return;
                }
                g.a(view);
            }
        });
        this.W.d(bundle);
        r0(bundle);
        this.P = true;
        if (this.G) {
            this.S.i(d.a.ON_CREATE);
        } else {
            dk0.a(this, " did not call through to super.onCreate()");
        }
    }

    public void X() {
        W();
        this.Q = this.f;
        this.f = UUID.randomUUID().toString();
        this.l = false;
        this.m = false;
        this.o = false;
        this.p = false;
        this.q = false;
        this.s = 0;
        this.t = null;
        this.v = new tk0();
        this.u = null;
        this.x = 0;
        this.y = 0;
        this.z = null;
        this.A = false;
        this.B = false;
    }

    public boolean X0(Menu menu, MenuInflater menuInflater) {
        boolean z = false;
        if (this.A) {
            return false;
        }
        if (this.E && this.F) {
            u0(menu, menuInflater);
            z = true;
        }
        return this.v.D(menu, menuInflater) | z;
    }

    public void Y0(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        this.v.S0();
        this.r = true;
        this.T = new el0(this, getViewModelStore());
        View viewV0 = v0(layoutInflater, viewGroup, bundle);
        this.I = viewV0;
        el0 el0Var = this.T;
        if (viewV0 == null) {
            if (el0Var.c()) {
                t72.a("Called getViewLifecycleOwner() but onCreateView() returned null");
                return;
            } else {
                this.T = null;
                return;
            }
        }
        el0Var.b();
        d43.a(this.I, this.T);
        g43.a(this.I, this.T);
        f43.a(this.I, this.T);
        this.U.j(this.T);
    }

    public final boolean Z() {
        return this.u != null && this.l;
    }

    public void Z0() {
        this.v.E();
        this.S.i(d.a.ON_DESTROY);
        this.a = 0;
        this.G = false;
        this.P = false;
        w0();
        if (this.G) {
            return;
        }
        dk0.a(this, " did not call through to super.onDestroy()");
    }

    public final boolean a0() {
        return this.B;
    }

    public void a1() {
        this.v.F();
        if (this.I != null && this.T.getLifecycle().b().e(d.b.CREATED)) {
            this.T.a(d.a.ON_DESTROY);
        }
        this.a = 1;
        this.G = false;
        y0();
        if (!this.G) {
            dk0.a(this, " did not call through to super.onDestroyView()");
        } else {
            ka1.b(this).c();
            this.r = false;
        }
    }

    public final boolean b0() {
        if (this.A) {
            return true;
        }
        FragmentManager fragmentManager = this.t;
        return fragmentManager != null && fragmentManager.L0(this.w);
    }

    public void b1() {
        this.a = -1;
        this.G = false;
        z0();
        this.O = null;
        if (!this.G) {
            dk0.a(this, " did not call through to super.onDetach()");
        } else {
            if (this.v.H0()) {
                return;
            }
            this.v.E();
            this.v = new tk0();
        }
    }

    public final boolean c0() {
        return this.s > 0;
    }

    public LayoutInflater c1(Bundle bundle) {
        LayoutInflater layoutInflaterA0 = A0(bundle);
        this.O = layoutInflaterA0;
        return layoutInflaterA0;
    }

    public void d(boolean z) {
        ViewGroup viewGroup;
        FragmentManager fragmentManager;
        f fVar = this.L;
        if (fVar != null) {
            fVar.t = false;
        }
        if (this.I == null || (viewGroup = this.H) == null || (fragmentManager = this.t) == null) {
            return;
        }
        androidx.fragment.app.h hVarO = androidx.fragment.app.h.o(viewGroup, fragmentManager);
        hVarO.p();
        if (z) {
            this.u.g().post(new d(hVarO));
        } else {
            hVarO.g();
        }
    }

    public final boolean d0() {
        return this.p;
    }

    public void d1() {
        onLowMemory();
    }

    public jk0 e() {
        return new e();
    }

    public final boolean e0() {
        if (!this.F) {
            return false;
        }
        FragmentManager fragmentManager = this.t;
        return fragmentManager == null || fragmentManager.M0(this.w);
    }

    public void e1(boolean z) {
        E0(z);
    }

    public final boolean equals(Object obj) {
        return this == obj;
    }

    public void f(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        printWriter.print(str);
        printWriter.print("mFragmentId=#");
        printWriter.print(Integer.toHexString(this.x));
        printWriter.print(" mContainerId=#");
        printWriter.print(Integer.toHexString(this.y));
        printWriter.print(" mTag=");
        printWriter.println(this.z);
        printWriter.print(str);
        printWriter.print("mState=");
        printWriter.print(this.a);
        printWriter.print(" mWho=");
        printWriter.print(this.f);
        printWriter.print(" mBackStackNesting=");
        printWriter.println(this.s);
        printWriter.print(str);
        printWriter.print("mAdded=");
        printWriter.print(this.l);
        printWriter.print(" mRemoving=");
        printWriter.print(this.m);
        printWriter.print(" mFromLayout=");
        printWriter.print(this.o);
        printWriter.print(" mInLayout=");
        printWriter.println(this.p);
        printWriter.print(str);
        printWriter.print("mHidden=");
        printWriter.print(this.A);
        printWriter.print(" mDetached=");
        printWriter.print(this.B);
        printWriter.print(" mMenuVisible=");
        printWriter.print(this.F);
        printWriter.print(" mHasMenu=");
        printWriter.println(this.E);
        printWriter.print(str);
        printWriter.print("mRetainInstance=");
        printWriter.print(this.C);
        printWriter.print(" mUserVisibleHint=");
        printWriter.println(this.K);
        if (this.t != null) {
            printWriter.print(str);
            printWriter.print("mFragmentManager=");
            printWriter.println(this.t);
        }
        if (this.u != null) {
            printWriter.print(str);
            printWriter.print("mHost=");
            printWriter.println(this.u);
        }
        if (this.w != null) {
            printWriter.print(str);
            printWriter.print("mParentFragment=");
            printWriter.println(this.w);
        }
        if (this.g != null) {
            printWriter.print(str);
            printWriter.print("mArguments=");
            printWriter.println(this.g);
        }
        if (this.b != null) {
            printWriter.print(str);
            printWriter.print("mSavedFragmentState=");
            printWriter.println(this.b);
        }
        if (this.c != null) {
            printWriter.print(str);
            printWriter.print("mSavedViewState=");
            printWriter.println(this.c);
        }
        if (this.d != null) {
            printWriter.print(str);
            printWriter.print("mSavedViewRegistryState=");
            printWriter.println(this.d);
        }
        Fragment fragmentR = R(false);
        if (fragmentR != null) {
            printWriter.print(str);
            printWriter.print("mTarget=");
            printWriter.print(fragmentR);
            printWriter.print(" mTargetRequestCode=");
            printWriter.println(this.j);
        }
        printWriter.print(str);
        printWriter.print("mPopDirection=");
        printWriter.println(D());
        if (p() != 0) {
            printWriter.print(str);
            printWriter.print("getEnterAnim=");
            printWriter.println(p());
        }
        if (s() != 0) {
            printWriter.print(str);
            printWriter.print("getExitAnim=");
            printWriter.println(s());
        }
        if (E() != 0) {
            printWriter.print(str);
            printWriter.print("getPopEnterAnim=");
            printWriter.println(E());
        }
        if (F() != 0) {
            printWriter.print(str);
            printWriter.print("getPopExitAnim=");
            printWriter.println(F());
        }
        if (this.H != null) {
            printWriter.print(str);
            printWriter.print("mContainer=");
            printWriter.println(this.H);
        }
        if (this.I != null) {
            printWriter.print(str);
            printWriter.print("mView=");
            printWriter.println(this.I);
        }
        if (l() != null) {
            printWriter.print(str);
            printWriter.print("mAnimatingAway=");
            printWriter.println(l());
        }
        if (o() != null) {
            ka1.b(this).a(str, fileDescriptor, printWriter, strArr);
        }
        printWriter.print(str);
        printWriter.println("Child " + this.v + ":");
        this.v.X(str + "  ", fileDescriptor, printWriter, strArr);
    }

    public boolean f0() {
        f fVar = this.L;
        if (fVar == null) {
            return false;
        }
        return fVar.t;
    }

    public boolean f1(MenuItem menuItem) {
        if (this.A) {
            return false;
        }
        if (this.E && this.F && F0(menuItem)) {
            return true;
        }
        return this.v.K(menuItem);
    }

    public final f g() {
        if (this.L == null) {
            this.L = new f();
        }
        return this.L;
    }

    public final boolean g0() {
        return this.m;
    }

    public void g1(Menu menu) {
        if (this.A) {
            return;
        }
        if (this.E && this.F) {
            G0(menu);
        }
        this.v.L(menu);
    }

    @Override // androidx.lifecycle.c
    public b30 getDefaultViewModelCreationExtras() {
        Application application;
        Context applicationContext = t1().getApplicationContext();
        while (true) {
            if (!(applicationContext instanceof ContextWrapper)) {
                application = null;
                break;
            }
            if (applicationContext instanceof Application) {
                application = (Application) applicationContext;
                break;
            }
            applicationContext = ((ContextWrapper) applicationContext).getBaseContext();
        }
        if (application == null && FragmentManager.I0(3)) {
            Log.d("FragmentManager", "Could not find Application instance from Context " + t1().getApplicationContext() + ", you will not be able to use AndroidViewModel with the default ViewModelProvider.Factory");
        }
        ag1 ag1Var = new ag1();
        if (application != null) {
            ag1Var.c(p.a.h, application);
        }
        ag1Var.c(m.a, this);
        ag1Var.c(m.b, this);
        if (m() != null) {
            ag1Var.c(m.c, m());
        }
        return ag1Var;
    }

    @Override // defpackage.e91
    public androidx.lifecycle.d getLifecycle() {
        return this.S;
    }

    @Override // defpackage.n62
    public final androidx.savedstate.a getSavedStateRegistry() {
        return this.W.b();
    }

    @Override // defpackage.t33
    public s33 getViewModelStore() {
        if (this.t == null) {
            t72.a("Can't access ViewModels from detached fragment");
            return null;
        }
        if (z() != d.b.INITIALIZED.ordinal()) {
            return this.t.D0(this);
        }
        t72.a("Calling getViewModelStore() before a Fragment reaches onCreate() when using setMaxLifecycle(INITIALIZED) is not supported");
        return null;
    }

    public Fragment h(String str) {
        return str.equals(this.f) ? this : this.v.k0(str);
    }

    public final boolean h0() {
        return this.a >= 7;
    }

    public void h1() {
        this.v.N();
        if (this.I != null) {
            this.T.a(d.a.ON_PAUSE);
        }
        this.S.i(d.a.ON_PAUSE);
        this.a = 6;
        this.G = false;
        H0();
        if (this.G) {
            return;
        }
        dk0.a(this, " did not call through to super.onPause()");
    }

    public final int hashCode() {
        return super.hashCode();
    }

    public final FragmentActivity i() {
        lk0 lk0Var = this.u;
        if (lk0Var == null) {
            return null;
        }
        return (FragmentActivity) lk0Var.e();
    }

    public final boolean i0() {
        FragmentManager fragmentManager = this.t;
        if (fragmentManager == null) {
            return false;
        }
        return fragmentManager.P0();
    }

    public void i1(boolean z) {
        I0(z);
    }

    public boolean j() {
        Boolean bool;
        f fVar = this.L;
        if (fVar == null || (bool = fVar.q) == null) {
            return true;
        }
        return bool.booleanValue();
    }

    public final boolean j0() {
        View view;
        return (!Z() || b0() || (view = this.I) == null || view.getWindowToken() == null || this.I.getVisibility() != 0) ? false : true;
    }

    public boolean j1(Menu menu) {
        boolean z = false;
        if (this.A) {
            return false;
        }
        if (this.E && this.F) {
            J0(menu);
            z = true;
        }
        return this.v.P(menu) | z;
    }

    public boolean k() {
        Boolean bool;
        f fVar = this.L;
        if (fVar == null || (bool = fVar.p) == null) {
            return true;
        }
        return bool.booleanValue();
    }

    public void k0() {
        this.v.S0();
    }

    public void k1() {
        boolean zN0 = this.t.N0(this);
        Boolean bool = this.k;
        if (bool == null || bool.booleanValue() != zN0) {
            this.k = Boolean.valueOf(zN0);
            K0(zN0);
            this.v.Q();
        }
    }

    public View l() {
        f fVar = this.L;
        if (fVar == null) {
            return null;
        }
        return fVar.a;
    }

    public void l0(Bundle bundle) {
        this.G = true;
    }

    public void l1() {
        this.v.S0();
        this.v.b0(true);
        this.a = 7;
        this.G = false;
        M0();
        if (!this.G) {
            dk0.a(this, " did not call through to super.onResume()");
            return;
        }
        androidx.lifecycle.g gVar = this.S;
        d.a aVar = d.a.ON_RESUME;
        gVar.i(aVar);
        if (this.I != null) {
            this.T.a(aVar);
        }
        this.v.R();
    }

    public final Bundle m() {
        return this.g;
    }

    public void m0(int i2, int i3, Intent intent) {
        if (FragmentManager.I0(2)) {
            Log.v("FragmentManager", "Fragment " + this + " received the following in onActivityResult(): requestCode: " + i2 + " resultCode: " + i3 + " data: " + intent);
        }
    }

    public void m1(Bundle bundle) {
        N0(bundle);
        this.W.e(bundle);
        Bundle bundleG1 = this.v.g1();
        if (bundleG1 != null) {
            bundle.putParcelable("android:support:fragments", bundleG1);
        }
    }

    public final FragmentManager n() {
        if (this.u != null) {
            return this.v;
        }
        ga1.a("Fragment ", this, " has not been attached yet.");
        return null;
    }

    public void n0(Activity activity) {
        this.G = true;
    }

    public void n1() {
        this.v.S0();
        this.v.b0(true);
        this.a = 5;
        this.G = false;
        O0();
        if (!this.G) {
            dk0.a(this, " did not call through to super.onStart()");
            return;
        }
        androidx.lifecycle.g gVar = this.S;
        d.a aVar = d.a.ON_START;
        gVar.i(aVar);
        if (this.I != null) {
            this.T.a(aVar);
        }
        this.v.S();
    }

    public Context o() {
        lk0 lk0Var = this.u;
        if (lk0Var == null) {
            return null;
        }
        return lk0Var.f();
    }

    public void o0(Context context) {
        this.G = true;
        lk0 lk0Var = this.u;
        Activity activityE = lk0Var == null ? null : lk0Var.e();
        if (activityE != null) {
            this.G = false;
            n0(activityE);
        }
    }

    public void o1() {
        this.v.U();
        if (this.I != null) {
            this.T.a(d.a.ON_STOP);
        }
        this.S.i(d.a.ON_STOP);
        this.a = 4;
        this.G = false;
        P0();
        if (this.G) {
            return;
        }
        dk0.a(this, " did not call through to super.onStop()");
    }

    @Override // android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        this.G = true;
    }

    @Override // android.view.View.OnCreateContextMenuListener
    public void onCreateContextMenu(ContextMenu contextMenu, View view, ContextMenu.ContextMenuInfo contextMenuInfo) {
        s1().onCreateContextMenu(contextMenu, view, contextMenuInfo);
    }

    @Override // android.content.ComponentCallbacks
    public void onLowMemory() {
        this.G = true;
    }

    public int p() {
        f fVar = this.L;
        if (fVar == null) {
            return 0;
        }
        return fVar.c;
    }

    public void p1() {
        Q0(this.I, this.b);
        this.v.V();
    }

    public Object q() {
        f fVar = this.L;
        if (fVar == null) {
            return null;
        }
        return fVar.j;
    }

    public boolean q0(MenuItem menuItem) {
        return false;
    }

    public void q1(View view) {
        view.setOnCreateContextMenuListener(this);
    }

    public ek2 r() {
        f fVar = this.L;
        if (fVar == null) {
            return null;
        }
        fVar.getClass();
        return null;
    }

    public void r0(Bundle bundle) {
        this.G = true;
        v1(bundle);
        if (this.v.O0(1)) {
            return;
        }
        this.v.C();
    }

    public final void r1(i iVar) {
        if (this.a >= 0) {
            iVar.a();
        } else {
            this.Z.add(iVar);
        }
    }

    public int s() {
        f fVar = this.L;
        if (fVar == null) {
            return 0;
        }
        return fVar.d;
    }

    public Animation s0(int i2, boolean z, int i3) {
        return null;
    }

    public final FragmentActivity s1() {
        FragmentActivity fragmentActivityI = i();
        if (fragmentActivityI != null) {
            return fragmentActivityI;
        }
        ga1.a("Fragment ", this, " not attached to an activity.");
        return null;
    }

    public void startActivityForResult(Intent intent, int i2) {
        L1(intent, i2, null);
    }

    public Object t() {
        f fVar = this.L;
        if (fVar == null) {
            return null;
        }
        return fVar.l;
    }

    public Animator t0(int i2, boolean z, int i3) {
        return null;
    }

    public final Context t1() {
        Context contextO = o();
        if (contextO != null) {
            return contextO;
        }
        ga1.a("Fragment ", this, " not attached to a context.");
        return null;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder(128);
        sb.append(getClass().getSimpleName());
        sb.append("{");
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        sb.append("} (");
        sb.append(this.f);
        if (this.x != 0) {
            sb.append(" id=0x");
            sb.append(Integer.toHexString(this.x));
        }
        if (this.z != null) {
            sb.append(" tag=");
            sb.append(this.z);
        }
        sb.append(")");
        return sb.toString();
    }

    public ek2 u() {
        f fVar = this.L;
        if (fVar == null) {
            return null;
        }
        fVar.getClass();
        return null;
    }

    public final View u1() {
        View viewU = U();
        if (viewU != null) {
            return viewU;
        }
        ga1.a("Fragment ", this, " did not return a View from onCreateView() or this was called before onCreateView().");
        return null;
    }

    public View v() {
        f fVar = this.L;
        if (fVar == null) {
            return null;
        }
        return fVar.s;
    }

    public View v0(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int i2 = this.X;
        if (i2 != 0) {
            return layoutInflater.inflate(i2, viewGroup, false);
        }
        return null;
    }

    public void v1(Bundle bundle) {
        Parcelable parcelable;
        if (bundle == null || (parcelable = bundle.getParcelable("android:support:fragments")) == null) {
            return;
        }
        this.v.e1(parcelable);
        this.v.C();
    }

    public final Object w() {
        lk0 lk0Var = this.u;
        if (lk0Var == null) {
            return null;
        }
        return lk0Var.i();
    }

    public void w0() {
        this.G = true;
    }

    public final void w1() {
        if (FragmentManager.I0(3)) {
            Log.d("FragmentManager", "moveto RESTORE_VIEW_STATE: " + this);
        }
        if (this.I != null) {
            x1(this.b);
        }
        this.b = null;
    }

    public final int x() {
        return this.x;
    }

    public final void x1(Bundle bundle) {
        SparseArray<Parcelable> sparseArray = this.c;
        if (sparseArray != null) {
            this.I.restoreHierarchyState(sparseArray);
            this.c = null;
        }
        if (this.I != null) {
            this.T.d(this.d);
            this.d = null;
        }
        this.G = false;
        R0(bundle);
        if (!this.G) {
            dk0.a(this, " did not call through to super.onViewStateRestored()");
        } else if (this.I != null) {
            this.T.a(d.a.ON_CREATE);
        }
    }

    public LayoutInflater y(Bundle bundle) {
        lk0 lk0Var = this.u;
        if (lk0Var == null) {
            t72.a("onGetLayoutInflater() cannot be executed until the Fragment is attached to the FragmentManager.");
            return null;
        }
        LayoutInflater layoutInflaterJ = lk0Var.j();
        f81.a(layoutInflaterJ, this.v.w0());
        return layoutInflaterJ;
    }

    public void y0() {
        this.G = true;
    }

    public void y1(int i2, int i3, int i4, int i5) {
        if (this.L == null && i2 == 0 && i3 == 0 && i4 == 0 && i5 == 0) {
            return;
        }
        g().c = i2;
        g().d = i3;
        g().e = i4;
        g().f = i5;
    }

    public final int z() {
        d.b bVar = this.R;
        return (bVar == d.b.INITIALIZED || this.w == null) ? bVar.ordinal() : Math.min(bVar.ordinal(), this.w.z());
    }

    public void z0() {
        this.G = true;
    }

    public void z1(Bundle bundle) {
        if (this.t == null || !i0()) {
            this.g = bundle;
        } else {
            t72.a("Fragment already added and state has been saved");
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static abstract class i {
        public i() {
        }

        public abstract void a();

        public /* synthetic */ i(a aVar) {
            this();
        }
    }

    public void x0() {
    }

    public void B0(boolean z) {
    }

    public void E0(boolean z) {
    }

    public void G0(Menu menu) {
    }

    public void I0(boolean z) {
    }

    public void J0(Menu menu) {
    }

    public void K0(boolean z) {
    }

    public void N0(Bundle bundle) {
    }

    public void p0(Fragment fragment) {
    }

    public void Q0(View view, Bundle bundle) {
    }

    public void u0(Menu menu, MenuInflater menuInflater) {
    }

    public void L0(int i2, String[] strArr, int[] iArr) {
    }
}
