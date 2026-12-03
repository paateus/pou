package androidx.fragment.app;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.Intent;
import android.content.res.Configuration;
import android.os.Bundle;
import android.os.Looper;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import androidx.activity.OnBackPressedDispatcher;
import androidx.activity.result.ActivityResult;
import androidx.activity.result.ActivityResultRegistry;
import androidx.activity.result.IntentSenderRequest;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.g;
import androidx.lifecycle.d;
import androidx.savedstate.a;
import com.google.android.gms.ads.RequestConfiguration;
import defpackage.a3;
import defpackage.ae3;
import defpackage.c3;
import defpackage.e3;
import defpackage.e91;
import defpackage.ga1;
import defpackage.gp2;
import defpackage.hm1;
import defpackage.jk0;
import defpackage.k00;
import defpackage.km1;
import defpackage.lk0;
import defpackage.lm1;
import defpackage.mk0;
import defpackage.n62;
import defpackage.nk0;
import defpackage.nm1;
import defpackage.nz1;
import defpackage.om1;
import defpackage.or1;
import defpackage.oz3;
import defpackage.rd1;
import defpackage.s33;
import defpackage.t33;
import defpackage.uk0;
import defpackage.um1;
import defpackage.va1;
import defpackage.vk0;
import defpackage.x2;
import defpackage.y2;
import defpackage.yk0;
import defpackage.z2;
import defpackage.zd1;
import defpackage.ze1;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public abstract class FragmentManager {
    public static boolean S = false;
    public c3 D;
    public c3 E;
    public c3 F;
    public boolean H;
    public boolean I;
    public boolean J;
    public boolean K;
    public boolean L;
    public ArrayList M;
    public ArrayList N;
    public ArrayList O;
    public uk0 P;
    public yk0.c Q;
    public boolean b;
    public ArrayList d;
    public ArrayList e;
    public OnBackPressedDispatcher g;
    public ArrayList m;
    public lk0 v;
    public jk0 w;
    public Fragment x;
    public Fragment y;
    public final ArrayList a = new ArrayList();
    public final androidx.fragment.app.f c = new androidx.fragment.app.f();
    public final mk0 f = new mk0(this);
    public final hm1 h = new b(false);
    public final AtomicInteger i = new AtomicInteger();
    public final Map j = Collections.synchronizedMap(new HashMap());
    public final Map k = Collections.synchronizedMap(new HashMap());
    public final Map l = Collections.synchronizedMap(new HashMap());
    public final nk0 n = new nk0(this);
    public final CopyOnWriteArrayList o = new CopyOnWriteArrayList();
    public final k00 p = new k00() { // from class: ok0
        @Override // defpackage.k00
        public final void accept(Object obj) {
            FragmentManager.e(this.a, (Configuration) obj);
        }
    };
    public final k00 q = new k00() { // from class: pk0
        @Override // defpackage.k00
        public final void accept(Object obj) {
            FragmentManager.a(this.a, (Integer) obj);
        }
    };
    public final k00 r = new k00() { // from class: qk0
        @Override // defpackage.k00
        public final void accept(Object obj) {
            FragmentManager.d(this.a, (ze1) obj);
        }
    };
    public final k00 s = new k00() { // from class: rk0
        @Override // defpackage.k00
        public final void accept(Object obj) {
            FragmentManager.c(this.a, (or1) obj);
        }
    };
    public final zd1 t = new c();
    public int u = -1;
    public androidx.fragment.app.d z = null;
    public androidx.fragment.app.d A = new d();
    public gp2 B = null;
    public gp2 C = new e();
    public ArrayDeque G = new ArrayDeque();
    public Runnable R = new f();

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    /* renamed from: androidx.fragment.app.FragmentManager$6, reason: invalid class name */
    class AnonymousClass6 implements androidx.lifecycle.f {
        public final /* synthetic */ String a;
        public final /* synthetic */ androidx.lifecycle.d b;
        public final /* synthetic */ FragmentManager c;

        @Override // androidx.lifecycle.f
        public void onStateChanged(e91 e91Var, d.a aVar) {
            if (aVar == d.a.ON_START && ((Bundle) this.c.k.get(this.a)) != null) {
                throw null;
            }
            if (aVar == d.a.ON_DESTROY) {
                this.b.d(this);
                this.c.l.remove(this.a);
            }
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public class a implements x2 {
        public a() {
        }

        @Override // defpackage.x2
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onActivityResult(Map map) {
            String[] strArr = (String[]) map.keySet().toArray(new String[0]);
            ArrayList arrayList = new ArrayList(map.values());
            int[] iArr = new int[arrayList.size()];
            for (int i = 0; i < arrayList.size(); i++) {
                iArr[i] = ((Boolean) arrayList.get(i)).booleanValue() ? 0 : -1;
            }
            LaunchedFragmentInfo launchedFragmentInfo = (LaunchedFragmentInfo) FragmentManager.this.G.pollFirst();
            if (launchedFragmentInfo == null) {
                Log.w("FragmentManager", "No permissions were requested for " + this);
                return;
            }
            String str = launchedFragmentInfo.a;
            int i2 = launchedFragmentInfo.b;
            Fragment fragmentI = FragmentManager.this.c.i(str);
            if (fragmentI != null) {
                fragmentI.L0(i2, strArr, iArr);
                return;
            }
            Log.w("FragmentManager", "Permission request result delivered for unknown Fragment " + str);
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public class b extends hm1 {
        public b(boolean z) {
            super(z);
        }

        @Override // defpackage.hm1
        public void handleOnBackPressed() {
            FragmentManager.this.E0();
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public class c implements zd1 {
        public c() {
        }

        @Override // defpackage.zd1
        public boolean a(MenuItem menuItem) {
            return FragmentManager.this.K(menuItem);
        }

        @Override // defpackage.zd1
        public void b(Menu menu) {
            FragmentManager.this.L(menu);
        }

        @Override // defpackage.zd1
        public void c(Menu menu, MenuInflater menuInflater) {
            FragmentManager.this.D(menu, menuInflater);
        }

        @Override // defpackage.zd1
        public void d(Menu menu) {
            FragmentManager.this.P(menu);
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public class d extends androidx.fragment.app.d {
        public d() {
        }

        @Override // androidx.fragment.app.d
        public Fragment a(ClassLoader classLoader, String str) {
            return FragmentManager.this.v0().b(FragmentManager.this.v0().f(), str, null);
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public class e implements gp2 {
        public e() {
        }

        @Override // defpackage.gp2
        public androidx.fragment.app.h a(ViewGroup viewGroup) {
            return new androidx.fragment.app.b(viewGroup);
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public class f implements Runnable {
        public f() {
        }

        @Override // java.lang.Runnable
        public void run() {
            FragmentManager.this.b0(true);
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public class g implements vk0 {
        public final /* synthetic */ Fragment a;

        public g(Fragment fragment) {
            this.a = fragment;
        }

        @Override // defpackage.vk0
        public void a(FragmentManager fragmentManager, Fragment fragment) {
            this.a.p0(fragment);
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public class h implements x2 {
        public h() {
        }

        @Override // defpackage.x2
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onActivityResult(ActivityResult activityResult) {
            LaunchedFragmentInfo launchedFragmentInfo = (LaunchedFragmentInfo) FragmentManager.this.G.pollFirst();
            if (launchedFragmentInfo == null) {
                Log.w("FragmentManager", "No Activities were started for result for " + this);
                return;
            }
            String str = launchedFragmentInfo.a;
            int i = launchedFragmentInfo.b;
            Fragment fragmentI = FragmentManager.this.c.i(str);
            if (fragmentI != null) {
                fragmentI.m0(i, activityResult.b(), activityResult.a());
                return;
            }
            Log.w("FragmentManager", "Activity result delivered for unknown Fragment " + str);
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public class i implements x2 {
        public i() {
        }

        @Override // defpackage.x2
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onActivityResult(ActivityResult activityResult) {
            LaunchedFragmentInfo launchedFragmentInfo = (LaunchedFragmentInfo) FragmentManager.this.G.pollFirst();
            if (launchedFragmentInfo == null) {
                Log.w("FragmentManager", "No IntentSenders were started for " + this);
                return;
            }
            String str = launchedFragmentInfo.a;
            int i = launchedFragmentInfo.b;
            Fragment fragmentI = FragmentManager.this.c.i(str);
            if (fragmentI != null) {
                fragmentI.m0(i, activityResult.b(), activityResult.a());
                return;
            }
            Log.w("FragmentManager", "Intent Sender result delivered for unknown Fragment " + str);
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static class j extends y2 {
        @Override // defpackage.y2
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public Intent a(Context context, IntentSenderRequest intentSenderRequest) {
            Bundle bundleExtra;
            Intent intent = new Intent("androidx.activity.result.contract.action.INTENT_SENDER_REQUEST");
            Intent intentA = intentSenderRequest.a();
            if (intentA != null && (bundleExtra = intentA.getBundleExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE")) != null) {
                intent.putExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE", bundleExtra);
                intentA.removeExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE");
                if (intentA.getBooleanExtra("androidx.fragment.extra.ACTIVITY_OPTIONS_BUNDLE", false)) {
                    intentSenderRequest = new IntentSenderRequest.a(intentSenderRequest.d()).b(null).c(intentSenderRequest.c(), intentSenderRequest.b()).a();
                }
            }
            intent.putExtra("androidx.activity.result.contract.extra.INTENT_SENDER_REQUEST", intentSenderRequest);
            if (FragmentManager.I0(2)) {
                Log.v("FragmentManager", "CreateIntent created the following intent: " + intent);
            }
            return intent;
        }

        @Override // defpackage.y2
        /* renamed from: e, reason: merged with bridge method [inline-methods] */
        public ActivityResult c(int i, Intent intent) {
            return new ActivityResult(i, intent);
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public interface k {
        boolean a(ArrayList arrayList, ArrayList arrayList2);
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public class l implements k {
        public final String a;
        public final int b;
        public final int c;

        public l(String str, int i, int i2) {
            this.a = str;
            this.b = i;
            this.c = i2;
        }

        @Override // androidx.fragment.app.FragmentManager.k
        public boolean a(ArrayList arrayList, ArrayList arrayList2) {
            Fragment fragment = FragmentManager.this.y;
            if (fragment == null || this.b >= 0 || this.a != null || !fragment.n().W0()) {
                return FragmentManager.this.Z0(arrayList, arrayList2, this.a, this.b, this.c);
            }
            return false;
        }
    }

    public static Fragment C0(View view) {
        Object tag = view.getTag(nz1.a);
        if (tag instanceof Fragment) {
            return (Fragment) tag;
        }
        return null;
    }

    public static boolean I0(int i2) {
        return S || Log.isLoggable("FragmentManager", i2);
    }

    public static /* synthetic */ void a(FragmentManager fragmentManager, Integer num) {
        if (fragmentManager.K0() && num.intValue() == 80) {
            fragmentManager.G(false);
        }
    }

    public static /* synthetic */ void c(FragmentManager fragmentManager, or1 or1Var) {
        if (fragmentManager.K0()) {
            fragmentManager.O(or1Var.a(), false);
        }
    }

    public static /* synthetic */ void d(FragmentManager fragmentManager, ze1 ze1Var) {
        if (fragmentManager.K0()) {
            fragmentManager.H(ze1Var.a(), false);
        }
    }

    public static void d0(ArrayList arrayList, ArrayList arrayList2, int i2, int i3) {
        while (i2 < i3) {
            androidx.fragment.app.a aVar = (androidx.fragment.app.a) arrayList.get(i2);
            if (((Boolean) arrayList2.get(i2)).booleanValue()) {
                aVar.n(-1);
                aVar.s();
            } else {
                aVar.n(1);
                aVar.r();
            }
            i2++;
        }
    }

    public static /* synthetic */ void e(FragmentManager fragmentManager, Configuration configuration) {
        if (fragmentManager.K0()) {
            fragmentManager.A(configuration, false);
        }
    }

    public static int f1(int i2) {
        if (i2 == 4097) {
            return 8194;
        }
        if (i2 == 8194) {
            return 4097;
        }
        if (i2 == 8197) {
            return 4100;
        }
        if (i2 != 4099) {
            return i2 != 4100 ? 0 : 8197;
        }
        return 4099;
    }

    public static FragmentManager l0(View view) {
        FragmentActivity fragmentActivity;
        Fragment fragmentM0 = m0(view);
        if (fragmentM0 != null) {
            if (fragmentM0.Z()) {
                return fragmentM0.n();
            }
            throw new IllegalStateException("The Fragment " + fragmentM0 + " that owns View " + view + " has already been destroyed. Nested fragments should always use the child FragmentManager.");
        }
        Context context = view.getContext();
        while (true) {
            if (!(context instanceof ContextWrapper)) {
                fragmentActivity = null;
                break;
            }
            if (context instanceof FragmentActivity) {
                fragmentActivity = (FragmentActivity) context;
                break;
            }
            context = ((ContextWrapper) context).getBaseContext();
        }
        if (fragmentActivity != null) {
            return fragmentActivity.p();
        }
        ga1.a("View ", view, " is not within a subclass of FragmentActivity.");
        return null;
    }

    public static Fragment m0(View view) {
        while (view != null) {
            Fragment fragmentC0 = C0(view);
            if (fragmentC0 != null) {
                return fragmentC0;
            }
            Object parent = view.getParent();
            view = parent instanceof View ? (View) parent : null;
        }
        return null;
    }

    public void A(Configuration configuration, boolean z) {
        if (z && (this.v instanceof lm1)) {
            o1(new IllegalStateException("Do not call dispatchConfigurationChanged() on host. Host implements OnConfigurationChangedProvider and automatically dispatches configuration changes to fragments."));
        }
        for (Fragment fragment : this.c.o()) {
            if (fragment != null) {
                fragment.U0(configuration);
                if (z) {
                    fragment.v.A(configuration, true);
                }
            }
        }
    }

    public gp2 A0() {
        gp2 gp2Var = this.B;
        if (gp2Var != null) {
            return gp2Var;
        }
        Fragment fragment = this.x;
        return fragment != null ? fragment.t.A0() : this.C;
    }

    public boolean B(MenuItem menuItem) {
        if (this.u < 1) {
            return false;
        }
        for (Fragment fragment : this.c.o()) {
            if (fragment != null && fragment.V0(menuItem)) {
                return true;
            }
        }
        return false;
    }

    public yk0.c B0() {
        return this.Q;
    }

    public void C() {
        this.I = false;
        this.J = false;
        this.P.q(false);
        T(1);
    }

    public boolean D(Menu menu, MenuInflater menuInflater) {
        if (this.u < 1) {
            return false;
        }
        ArrayList arrayList = null;
        boolean z = false;
        for (Fragment fragment : this.c.o()) {
            if (fragment != null && M0(fragment) && fragment.X0(menu, menuInflater)) {
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                arrayList.add(fragment);
                z = true;
            }
        }
        if (this.e != null) {
            for (int i2 = 0; i2 < this.e.size(); i2++) {
                Fragment fragment2 = (Fragment) this.e.get(i2);
                if (arrayList == null || !arrayList.contains(fragment2)) {
                    fragment2.x0();
                }
            }
        }
        this.e = arrayList;
        return z;
    }

    public s33 D0(Fragment fragment) {
        return this.P.n(fragment);
    }

    public void E() {
        this.K = true;
        b0(true);
        Y();
        t();
        T(-1);
        Object obj = this.v;
        if (obj instanceof um1) {
            ((um1) obj).removeOnTrimMemoryListener(this.q);
        }
        Object obj2 = this.v;
        if (obj2 instanceof lm1) {
            ((lm1) obj2).removeOnConfigurationChangedListener(this.p);
        }
        Object obj3 = this.v;
        if (obj3 instanceof nm1) {
            ((nm1) obj3).removeOnMultiWindowModeChangedListener(this.r);
        }
        Object obj4 = this.v;
        if (obj4 instanceof om1) {
            ((om1) obj4).removeOnPictureInPictureModeChangedListener(this.s);
        }
        Object obj5 = this.v;
        if (obj5 instanceof rd1) {
            ((rd1) obj5).removeMenuProvider(this.t);
        }
        this.v = null;
        this.w = null;
        this.x = null;
        if (this.g != null) {
            this.h.remove();
            this.g = null;
        }
        c3 c3Var = this.D;
        if (c3Var != null) {
            c3Var.c();
            this.E.c();
            this.F.c();
        }
    }

    public void E0() {
        b0(true);
        if (this.h.isEnabled()) {
            W0();
        } else {
            this.g.l();
        }
    }

    public void F() {
        T(1);
    }

    public void F0(Fragment fragment) {
        if (I0(2)) {
            Log.v("FragmentManager", "hide: " + fragment);
        }
        if (fragment.A) {
            return;
        }
        fragment.A = true;
        fragment.N = true ^ fragment.N;
        l1(fragment);
    }

    public void G(boolean z) {
        if (z && (this.v instanceof um1)) {
            o1(new IllegalStateException("Do not call dispatchLowMemory() on host. Host implements OnTrimMemoryProvider and automatically dispatches low memory callbacks to fragments."));
        }
        for (Fragment fragment : this.c.o()) {
            if (fragment != null) {
                fragment.d1();
                if (z) {
                    fragment.v.G(true);
                }
            }
        }
    }

    public void G0(Fragment fragment) {
        if (fragment.l && J0(fragment)) {
            this.H = true;
        }
    }

    public void H(boolean z, boolean z2) {
        if (z2 && (this.v instanceof nm1)) {
            o1(new IllegalStateException("Do not call dispatchMultiWindowModeChanged() on host. Host implements OnMultiWindowModeChangedProvider and automatically dispatches multi-window mode changes to fragments."));
        }
        for (Fragment fragment : this.c.o()) {
            if (fragment != null) {
                fragment.e1(z);
                if (z2) {
                    fragment.v.H(z, true);
                }
            }
        }
    }

    public boolean H0() {
        return this.K;
    }

    public void I(Fragment fragment) {
        Iterator it = this.o.iterator();
        while (it.hasNext()) {
            ((vk0) it.next()).a(this, fragment);
        }
    }

    public void J() {
        for (Fragment fragment : this.c.l()) {
            if (fragment != null) {
                fragment.B0(fragment.b0());
                fragment.v.J();
            }
        }
    }

    public final boolean J0(Fragment fragment) {
        return (fragment.E && fragment.F) || fragment.v.q();
    }

    public boolean K(MenuItem menuItem) {
        if (this.u < 1) {
            return false;
        }
        for (Fragment fragment : this.c.o()) {
            if (fragment != null && fragment.f1(menuItem)) {
                return true;
            }
        }
        return false;
    }

    public final boolean K0() {
        Fragment fragment = this.x;
        if (fragment == null) {
            return true;
        }
        return fragment.Z() && this.x.C().K0();
    }

    public void L(Menu menu) {
        if (this.u < 1) {
            return;
        }
        for (Fragment fragment : this.c.o()) {
            if (fragment != null) {
                fragment.g1(menu);
            }
        }
    }

    public boolean L0(Fragment fragment) {
        if (fragment == null) {
            return false;
        }
        return fragment.b0();
    }

    public final void M(Fragment fragment) {
        if (fragment == null || !fragment.equals(g0(fragment.f))) {
            return;
        }
        fragment.k1();
    }

    public boolean M0(Fragment fragment) {
        if (fragment == null) {
            return true;
        }
        return fragment.e0();
    }

    public void N() {
        T(5);
    }

    public boolean N0(Fragment fragment) {
        if (fragment == null) {
            return true;
        }
        FragmentManager fragmentManager = fragment.t;
        return fragment.equals(fragmentManager.z0()) && N0(fragmentManager.x);
    }

    public void O(boolean z, boolean z2) {
        if (z2 && (this.v instanceof om1)) {
            o1(new IllegalStateException("Do not call dispatchPictureInPictureModeChanged() on host. Host implements OnPictureInPictureModeChangedProvider and automatically dispatches picture-in-picture mode changes to fragments."));
        }
        for (Fragment fragment : this.c.o()) {
            if (fragment != null) {
                fragment.i1(z);
                if (z2) {
                    fragment.v.O(z, true);
                }
            }
        }
    }

    public boolean O0(int i2) {
        return this.u >= i2;
    }

    public boolean P(Menu menu) {
        boolean z = false;
        if (this.u < 1) {
            return false;
        }
        for (Fragment fragment : this.c.o()) {
            if (fragment != null && M0(fragment) && fragment.j1(menu)) {
                z = true;
            }
        }
        return z;
    }

    public boolean P0() {
        return this.I || this.J;
    }

    public void Q() {
        p1();
        M(this.y);
    }

    public void Q0(Fragment fragment, Intent intent, int i2, Bundle bundle) {
        if (this.D == null) {
            this.v.k(fragment, intent, i2, bundle);
            return;
        }
        this.G.addLast(new LaunchedFragmentInfo(fragment.f, i2));
        if (intent != null && bundle != null) {
            intent.putExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE", bundle);
        }
        this.D.a(intent);
    }

    public void R() {
        this.I = false;
        this.J = false;
        this.P.q(false);
        T(7);
    }

    public void R0(int i2, boolean z) {
        lk0 lk0Var;
        if (this.v == null && i2 != -1) {
            t72.a("No activity");
            return;
        }
        if (z || i2 != this.u) {
            this.u = i2;
            this.c.t();
            n1();
            if (this.H && (lk0Var = this.v) != null && this.u == 7) {
                lk0Var.l();
                this.H = false;
            }
        }
    }

    public void S() {
        this.I = false;
        this.J = false;
        this.P.q(false);
        T(5);
    }

    public void S0() {
        if (this.v == null) {
            return;
        }
        this.I = false;
        this.J = false;
        this.P.q(false);
        for (Fragment fragment : this.c.o()) {
            if (fragment != null) {
                fragment.k0();
            }
        }
    }

    public final void T(int i2) {
        try {
            this.b = true;
            this.c.d(i2);
            R0(i2, false);
            Iterator it = u().iterator();
            while (it.hasNext()) {
                ((androidx.fragment.app.h) it.next()).j();
            }
            this.b = false;
            b0(true);
        } catch (Throwable th) {
            this.b = false;
            throw th;
        }
    }

    public void T0(FragmentContainerView fragmentContainerView) {
        View view;
        for (androidx.fragment.app.e eVar : this.c.k()) {
            Fragment fragmentK = eVar.k();
            if (fragmentK.y == fragmentContainerView.getId() && (view = fragmentK.I) != null && view.getParent() == null) {
                fragmentK.H = fragmentContainerView;
                eVar.b();
            }
        }
    }

    public void U() {
        this.J = true;
        this.P.q(true);
        T(4);
    }

    public void U0(androidx.fragment.app.e eVar) {
        Fragment fragmentK = eVar.k();
        if (fragmentK.J) {
            if (this.b) {
                this.L = true;
            } else {
                fragmentK.J = false;
                eVar.m();
            }
        }
    }

    public void V() {
        T(2);
    }

    public void V0(int i2, int i3, boolean z) {
        if (i2 >= 0) {
            Z(new l(null, i2, i3), z);
        } else {
            oz3.a("Bad id: ", i2);
        }
    }

    public final void W() {
        if (this.L) {
            this.L = false;
            n1();
        }
    }

    public boolean W0() {
        return Y0(null, -1, 0);
    }

    public void X(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        int size;
        int size2;
        String str2 = str + "    ";
        this.c.e(str, fileDescriptor, printWriter, strArr);
        ArrayList arrayList = this.e;
        if (arrayList != null && (size2 = arrayList.size()) > 0) {
            printWriter.print(str);
            printWriter.println("Fragments Created Menus:");
            for (int i2 = 0; i2 < size2; i2++) {
                Fragment fragment = (Fragment) this.e.get(i2);
                printWriter.print(str);
                printWriter.print("  #");
                printWriter.print(i2);
                printWriter.print(": ");
                printWriter.println(fragment.toString());
            }
        }
        ArrayList arrayList2 = this.d;
        if (arrayList2 != null && (size = arrayList2.size()) > 0) {
            printWriter.print(str);
            printWriter.println("Back Stack:");
            for (int i3 = 0; i3 < size; i3++) {
                androidx.fragment.app.a aVar = (androidx.fragment.app.a) this.d.get(i3);
                printWriter.print(str);
                printWriter.print("  #");
                printWriter.print(i3);
                printWriter.print(": ");
                printWriter.println(aVar.toString());
                aVar.p(str2, printWriter);
            }
        }
        printWriter.print(str);
        printWriter.println("Back Stack Index: " + this.i.get());
        synchronized (this.a) {
            try {
                int size3 = this.a.size();
                if (size3 > 0) {
                    printWriter.print(str);
                    printWriter.println("Pending Actions:");
                    for (int i4 = 0; i4 < size3; i4++) {
                        k kVar = (k) this.a.get(i4);
                        printWriter.print(str);
                        printWriter.print("  #");
                        printWriter.print(i4);
                        printWriter.print(": ");
                        printWriter.println(kVar);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        printWriter.print(str);
        printWriter.println("FragmentManager misc state:");
        printWriter.print(str);
        printWriter.print("  mHost=");
        printWriter.println(this.v);
        printWriter.print(str);
        printWriter.print("  mContainer=");
        printWriter.println(this.w);
        if (this.x != null) {
            printWriter.print(str);
            printWriter.print("  mParent=");
            printWriter.println(this.x);
        }
        printWriter.print(str);
        printWriter.print("  mCurState=");
        printWriter.print(this.u);
        printWriter.print(" mStateSaved=");
        printWriter.print(this.I);
        printWriter.print(" mStopped=");
        printWriter.print(this.J);
        printWriter.print(" mDestroyed=");
        printWriter.println(this.K);
        if (this.H) {
            printWriter.print(str);
            printWriter.print("  mNeedMenuInvalidate=");
            printWriter.println(this.H);
        }
    }

    public boolean X0(int i2, int i3) {
        if (i2 >= 0) {
            return Y0(null, i2, i3);
        }
        oz3.a("Bad id: ", i2);
        return false;
    }

    public final void Y() {
        Iterator it = u().iterator();
        while (it.hasNext()) {
            ((androidx.fragment.app.h) it.next()).j();
        }
    }

    public final boolean Y0(String str, int i2, int i3) {
        b0(false);
        a0(true);
        Fragment fragment = this.y;
        if (fragment != null && i2 < 0 && str == null && fragment.n().W0()) {
            return true;
        }
        boolean zZ0 = Z0(this.M, this.N, str, i2, i3);
        if (zZ0) {
            this.b = true;
            try {
                b1(this.M, this.N);
            } finally {
                s();
            }
        }
        p1();
        W();
        this.c.b();
        return zZ0;
    }

    public void Z(k kVar, boolean z) {
        if (!z) {
            if (this.v == null) {
                if (this.K) {
                    t72.a("FragmentManager has been destroyed");
                    return;
                } else {
                    t72.a("FragmentManager has not been attached to a host.");
                    return;
                }
            }
            r();
        }
        synchronized (this.a) {
            try {
                if (this.v == null) {
                    if (!z) {
                        throw new IllegalStateException("Activity has been destroyed");
                    }
                } else {
                    this.a.add(kVar);
                    h1();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public boolean Z0(ArrayList arrayList, ArrayList arrayList2, String str, int i2, int i3) {
        int iH0 = h0(str, i2, (i3 & 1) != 0);
        if (iH0 < 0) {
            return false;
        }
        for (int size = this.d.size() - 1; size >= iH0; size--) {
            arrayList.add((androidx.fragment.app.a) this.d.remove(size));
            arrayList2.add(Boolean.TRUE);
        }
        return true;
    }

    public final void a0(boolean z) {
        if (this.b) {
            t72.a("FragmentManager is already executing transactions");
            return;
        }
        if (this.v == null) {
            if (this.K) {
                t72.a("FragmentManager has been destroyed");
                return;
            } else {
                t72.a("FragmentManager has not been attached to a host.");
                return;
            }
        }
        if (Looper.myLooper() != this.v.g().getLooper()) {
            t72.a("Must be called from main thread of fragment host");
            return;
        }
        if (!z) {
            r();
        }
        if (this.M == null) {
            this.M = new ArrayList();
            this.N = new ArrayList();
        }
    }

    public void a1(Fragment fragment) {
        if (I0(2)) {
            Log.v("FragmentManager", "remove: " + fragment + " nesting=" + fragment.s);
        }
        boolean zC0 = fragment.c0();
        if (fragment.B && zC0) {
            return;
        }
        this.c.u(fragment);
        if (J0(fragment)) {
            this.H = true;
        }
        fragment.m = true;
        l1(fragment);
    }

    public boolean b0(boolean z) {
        a0(z);
        boolean z2 = false;
        while (o0(this.M, this.N)) {
            z2 = true;
            this.b = true;
            try {
                b1(this.M, this.N);
            } finally {
                s();
            }
        }
        p1();
        W();
        this.c.b();
        return z2;
    }

    public final void b1(ArrayList arrayList, ArrayList arrayList2) {
        if (arrayList.isEmpty()) {
            return;
        }
        if (arrayList.size() != arrayList2.size()) {
            t72.a("Internal error with the back stack records");
            return;
        }
        int size = arrayList.size();
        int i2 = 0;
        int i3 = 0;
        while (i2 < size) {
            if (!((androidx.fragment.app.a) arrayList.get(i2)).r) {
                if (i3 != i2) {
                    e0(arrayList, arrayList2, i3, i2);
                }
                i3 = i2 + 1;
                if (((Boolean) arrayList2.get(i2)).booleanValue()) {
                    while (i3 < size && ((Boolean) arrayList2.get(i3)).booleanValue() && !((androidx.fragment.app.a) arrayList.get(i3)).r) {
                        i3++;
                    }
                }
                e0(arrayList, arrayList2, i2, i3);
                i2 = i3 - 1;
            }
            i2++;
        }
        if (i3 != size) {
            e0(arrayList, arrayList2, i3, size);
        }
    }

    public void c0(k kVar, boolean z) {
        if (z && (this.v == null || this.K)) {
            return;
        }
        a0(z);
        if (kVar.a(this.M, this.N)) {
            this.b = true;
            try {
                b1(this.M, this.N);
            } finally {
                s();
            }
        }
        p1();
        W();
        this.c.b();
    }

    public void c1(Fragment fragment) {
        this.P.p(fragment);
    }

    public final void d1() {
        ArrayList arrayList = this.m;
        if (arrayList == null || arrayList.size() <= 0) {
            return;
        }
        ae3.a(this.m.get(0));
        throw null;
    }

    public final void e0(ArrayList arrayList, ArrayList arrayList2, int i2, int i3) {
        boolean z = ((androidx.fragment.app.a) arrayList.get(i2)).r;
        ArrayList arrayList3 = this.O;
        if (arrayList3 == null) {
            this.O = new ArrayList();
        } else {
            arrayList3.clear();
        }
        this.O.addAll(this.c.o());
        Fragment fragmentZ0 = z0();
        boolean z2 = false;
        for (int i4 = i2; i4 < i3; i4++) {
            androidx.fragment.app.a aVar = (androidx.fragment.app.a) arrayList.get(i4);
            boolean zBooleanValue = ((Boolean) arrayList2.get(i4)).booleanValue();
            ArrayList arrayList4 = this.O;
            fragmentZ0 = !zBooleanValue ? aVar.t(arrayList4, fragmentZ0) : aVar.w(arrayList4, fragmentZ0);
            z2 = z2 || aVar.i;
        }
        this.O.clear();
        if (!z && this.u >= 1) {
            for (int i5 = i2; i5 < i3; i5++) {
                ArrayList arrayList5 = ((androidx.fragment.app.a) arrayList.get(i5)).c;
                int size = arrayList5.size();
                int i6 = 0;
                while (i6 < size) {
                    Object obj = arrayList5.get(i6);
                    i6++;
                    Fragment fragment = ((g.a) obj).b;
                    if (fragment != null && fragment.t != null) {
                        this.c.r(w(fragment));
                    }
                }
            }
        }
        d0(arrayList, arrayList2, i2, i3);
        boolean zBooleanValue2 = ((Boolean) arrayList2.get(i3 - 1)).booleanValue();
        for (int i7 = i2; i7 < i3; i7++) {
            androidx.fragment.app.a aVar2 = (androidx.fragment.app.a) arrayList.get(i7);
            if (zBooleanValue2) {
                for (int size2 = aVar2.c.size() - 1; size2 >= 0; size2--) {
                    Fragment fragment2 = ((g.a) aVar2.c.get(size2)).b;
                    if (fragment2 != null) {
                        w(fragment2).m();
                    }
                }
            } else {
                ArrayList arrayList6 = aVar2.c;
                int size3 = arrayList6.size();
                int i8 = 0;
                while (i8 < size3) {
                    Object obj2 = arrayList6.get(i8);
                    i8++;
                    Fragment fragment3 = ((g.a) obj2).b;
                    if (fragment3 != null) {
                        w(fragment3).m();
                    }
                }
            }
        }
        R0(this.u, true);
        for (androidx.fragment.app.h hVar : v(arrayList, i2, i3)) {
            hVar.r(zBooleanValue2);
            hVar.p();
            hVar.g();
        }
        while (i2 < i3) {
            androidx.fragment.app.a aVar3 = (androidx.fragment.app.a) arrayList.get(i2);
            if (((Boolean) arrayList2.get(i2)).booleanValue() && aVar3.v >= 0) {
                aVar3.v = -1;
            }
            aVar3.v();
            i2++;
        }
        if (z2) {
            d1();
        }
    }

    public void e1(Parcelable parcelable) {
        androidx.fragment.app.e eVar;
        Bundle bundle;
        Bundle bundle2;
        if (parcelable == null) {
            return;
        }
        Bundle bundle3 = (Bundle) parcelable;
        for (String str : bundle3.keySet()) {
            if (str.startsWith("result_") && (bundle2 = bundle3.getBundle(str)) != null) {
                bundle2.setClassLoader(this.v.f().getClassLoader());
                this.k.put(str.substring(7), bundle2);
            }
        }
        ArrayList arrayList = new ArrayList();
        for (String str2 : bundle3.keySet()) {
            if (str2.startsWith("fragment_") && (bundle = bundle3.getBundle(str2)) != null) {
                bundle.setClassLoader(this.v.f().getClassLoader());
                arrayList.add((FragmentState) bundle.getParcelable("state"));
            }
        }
        this.c.x(arrayList);
        FragmentManagerState fragmentManagerState = (FragmentManagerState) bundle3.getParcelable("state");
        if (fragmentManagerState == null) {
            return;
        }
        this.c.v();
        ArrayList arrayList2 = fragmentManagerState.a;
        int size = arrayList2.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList2.get(i2);
            i2++;
            FragmentState fragmentStateB = this.c.B((String) obj, null);
            if (fragmentStateB != null) {
                Fragment fragmentJ = this.P.j(fragmentStateB.b);
                if (fragmentJ != null) {
                    if (I0(2)) {
                        Log.v("FragmentManager", "restoreSaveState: re-attaching retained " + fragmentJ);
                    }
                    eVar = new androidx.fragment.app.e(this.n, this.c, fragmentJ, fragmentStateB);
                } else {
                    eVar = new androidx.fragment.app.e(this.n, this.c, this.v.f().getClassLoader(), t0(), fragmentStateB);
                }
                Fragment fragmentK = eVar.k();
                fragmentK.t = this;
                if (I0(2)) {
                    Log.v("FragmentManager", "restoreSaveState: active (" + fragmentK.f + "): " + fragmentK);
                }
                eVar.o(this.v.f().getClassLoader());
                this.c.r(eVar);
                eVar.t(this.u);
            }
        }
        for (Fragment fragment : this.P.m()) {
            if (!this.c.c(fragment.f)) {
                if (I0(2)) {
                    Log.v("FragmentManager", "Discarding retained Fragment " + fragment + " that was not found in the set of active Fragments " + fragmentManagerState.a);
                }
                this.P.p(fragment);
                fragment.t = this;
                androidx.fragment.app.e eVar2 = new androidx.fragment.app.e(this.n, this.c, fragment);
                eVar2.t(1);
                eVar2.m();
                fragment.m = true;
                eVar2.m();
            }
        }
        this.c.w(fragmentManagerState.b);
        if (fragmentManagerState.c != null) {
            this.d = new ArrayList(fragmentManagerState.c.length);
            int i3 = 0;
            while (true) {
                BackStackRecordState[] backStackRecordStateArr = fragmentManagerState.c;
                if (i3 >= backStackRecordStateArr.length) {
                    break;
                }
                androidx.fragment.app.a aVarB = backStackRecordStateArr[i3].b(this);
                if (I0(2)) {
                    Log.v("FragmentManager", "restoreAllState: back stack #" + i3 + " (index " + aVarB.v + "): " + aVarB);
                    PrintWriter printWriter = new PrintWriter(new va1("FragmentManager"));
                    aVarB.q("  ", printWriter, false);
                    printWriter.close();
                }
                this.d.add(aVarB);
                i3++;
            }
        } else {
            this.d = null;
        }
        this.i.set(fragmentManagerState.d);
        String str3 = fragmentManagerState.e;
        if (str3 != null) {
            Fragment fragmentG0 = g0(str3);
            this.y = fragmentG0;
            M(fragmentG0);
        }
        ArrayList arrayList3 = fragmentManagerState.f;
        if (arrayList3 != null) {
            for (int i4 = 0; i4 < arrayList3.size(); i4++) {
                this.j.put((String) arrayList3.get(i4), (BackStackState) fragmentManagerState.g.get(i4));
            }
        }
        this.G = new ArrayDeque(fragmentManagerState.h);
    }

    public boolean f0() {
        boolean zB0 = b0(true);
        n0();
        return zB0;
    }

    public Fragment g0(String str) {
        return this.c.f(str);
    }

    public Bundle g1() {
        BackStackRecordState[] backStackRecordStateArr;
        int size;
        Bundle bundle = new Bundle();
        n0();
        Y();
        b0(true);
        this.I = true;
        this.P.q(true);
        ArrayList arrayListY = this.c.y();
        ArrayList arrayListM = this.c.m();
        if (!arrayListM.isEmpty()) {
            ArrayList arrayListZ = this.c.z();
            ArrayList arrayList = this.d;
            int i2 = 0;
            if (arrayList == null || (size = arrayList.size()) <= 0) {
                backStackRecordStateArr = null;
            } else {
                backStackRecordStateArr = new BackStackRecordState[size];
                for (int i3 = 0; i3 < size; i3++) {
                    backStackRecordStateArr[i3] = new BackStackRecordState((androidx.fragment.app.a) this.d.get(i3));
                    if (I0(2)) {
                        Log.v("FragmentManager", "saveAllState: adding back stack #" + i3 + ": " + this.d.get(i3));
                    }
                }
            }
            FragmentManagerState fragmentManagerState = new FragmentManagerState();
            fragmentManagerState.a = arrayListY;
            fragmentManagerState.b = arrayListZ;
            fragmentManagerState.c = backStackRecordStateArr;
            fragmentManagerState.d = this.i.get();
            Fragment fragment = this.y;
            if (fragment != null) {
                fragmentManagerState.e = fragment.f;
            }
            fragmentManagerState.f.addAll(this.j.keySet());
            fragmentManagerState.g.addAll(this.j.values());
            fragmentManagerState.h = new ArrayList(this.G);
            bundle.putParcelable("state", fragmentManagerState);
            for (String str : this.k.keySet()) {
                bundle.putBundle("result_" + str, (Bundle) this.k.get(str));
            }
            int size2 = arrayListM.size();
            while (i2 < size2) {
                Object obj = arrayListM.get(i2);
                i2++;
                FragmentState fragmentState = (FragmentState) obj;
                Bundle bundle2 = new Bundle();
                bundle2.putParcelable("state", fragmentState);
                bundle.putBundle("fragment_" + fragmentState.b, bundle2);
            }
        } else if (I0(2)) {
            Log.v("FragmentManager", "saveAllState: no fragments!");
            return bundle;
        }
        return bundle;
    }

    public final int h0(String str, int i2, boolean z) {
        ArrayList arrayList = this.d;
        if (arrayList == null || arrayList.isEmpty()) {
            return -1;
        }
        if (str == null && i2 < 0) {
            if (z) {
                return 0;
            }
            return this.d.size() - 1;
        }
        int size = this.d.size() - 1;
        while (size >= 0) {
            androidx.fragment.app.a aVar = (androidx.fragment.app.a) this.d.get(size);
            if ((str != null && str.equals(aVar.u())) || (i2 >= 0 && i2 == aVar.v)) {
                break;
            }
            size--;
        }
        if (size < 0) {
            return size;
        }
        if (!z) {
            if (size == this.d.size() - 1) {
                return -1;
            }
            return size + 1;
        }
        while (size > 0) {
            androidx.fragment.app.a aVar2 = (androidx.fragment.app.a) this.d.get(size - 1);
            if ((str == null || !str.equals(aVar2.u())) && (i2 < 0 || i2 != aVar2.v)) {
                break;
            }
            size--;
        }
        return size;
    }

    public void h1() {
        synchronized (this.a) {
            try {
                if (this.a.size() == 1) {
                    this.v.g().removeCallbacks(this.R);
                    this.v.g().post(this.R);
                    p1();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void i(androidx.fragment.app.a aVar) {
        if (this.d == null) {
            this.d = new ArrayList();
        }
        this.d.add(aVar);
    }

    public Fragment i0(int i2) {
        return this.c.g(i2);
    }

    public void i1(Fragment fragment, boolean z) {
        ViewGroup viewGroupS0 = s0(fragment);
        if (viewGroupS0 == null || !(viewGroupS0 instanceof FragmentContainerView)) {
            return;
        }
        ((FragmentContainerView) viewGroupS0).setDrawDisappearingViewsLast(!z);
    }

    public androidx.fragment.app.e j(Fragment fragment) {
        String str = fragment.Q;
        if (str != null) {
            yk0.f(fragment, str);
        }
        if (I0(2)) {
            Log.v("FragmentManager", "add: " + fragment);
        }
        androidx.fragment.app.e eVarW = w(fragment);
        fragment.t = this;
        this.c.r(eVarW);
        if (!fragment.B) {
            this.c.a(fragment);
            fragment.m = false;
            if (fragment.I == null) {
                fragment.N = false;
            }
            if (J0(fragment)) {
                this.H = true;
            }
        }
        return eVarW;
    }

    public Fragment j0(String str) {
        return this.c.h(str);
    }

    public void j1(Fragment fragment, d.b bVar) {
        if (fragment.equals(g0(fragment.f)) && (fragment.u == null || fragment.t == this)) {
            fragment.R = bVar;
        } else {
            u41.a("Fragment ", fragment, " is not an active fragment of FragmentManager ", this);
        }
    }

    public void k(vk0 vk0Var) {
        this.o.add(vk0Var);
    }

    public Fragment k0(String str) {
        return this.c.i(str);
    }

    public void k1(Fragment fragment) {
        if (fragment != null && (!fragment.equals(g0(fragment.f)) || (fragment.u != null && fragment.t != this))) {
            u41.a("Fragment ", fragment, " is not an active fragment of FragmentManager ", this);
            return;
        }
        Fragment fragment2 = this.y;
        this.y = fragment;
        M(fragment2);
        M(this.y);
    }

    public void l(Fragment fragment) {
        this.P.f(fragment);
    }

    public final void l1(Fragment fragment) {
        ViewGroup viewGroupS0 = s0(fragment);
        if (viewGroupS0 == null || fragment.p() + fragment.s() + fragment.E() + fragment.F() <= 0) {
            return;
        }
        if (viewGroupS0.getTag(nz1.c) == null) {
            viewGroupS0.setTag(nz1.c, fragment);
        }
        ((Fragment) viewGroupS0.getTag(nz1.c)).E1(fragment.D());
    }

    public int m() {
        return this.i.getAndIncrement();
    }

    public void m1(Fragment fragment) {
        if (I0(2)) {
            Log.v("FragmentManager", "show: " + fragment);
        }
        if (fragment.A) {
            fragment.A = false;
            fragment.N = !fragment.N;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void n(lk0 lk0Var, jk0 jk0Var, Fragment fragment) {
        String str;
        if (this.v != null) {
            t72.a("Already attached");
            return;
        }
        this.v = lk0Var;
        this.w = jk0Var;
        this.x = fragment;
        if (fragment != null) {
            k(new g(fragment));
        } else if (lk0Var instanceof vk0) {
            k((vk0) lk0Var);
        }
        if (this.x != null) {
            p1();
        }
        if (lk0Var instanceof km1) {
            km1 km1Var = (km1) lk0Var;
            OnBackPressedDispatcher onBackPressedDispatcher = km1Var.getOnBackPressedDispatcher();
            this.g = onBackPressedDispatcher;
            e91 e91Var = km1Var;
            if (fragment != null) {
                e91Var = fragment;
            }
            onBackPressedDispatcher.h(e91Var, this.h);
        }
        if (fragment != null) {
            this.P = fragment.t.q0(fragment);
        } else if (lk0Var instanceof t33) {
            this.P = uk0.l(((t33) lk0Var).getViewModelStore());
        } else {
            this.P = new uk0(false);
        }
        this.P.q(P0());
        this.c.A(this.P);
        Object obj = this.v;
        if ((obj instanceof n62) && fragment == null) {
            androidx.savedstate.a savedStateRegistry = ((n62) obj).getSavedStateRegistry();
            savedStateRegistry.g("android:support:fragments", new a.c() { // from class: sk0
                @Override // androidx.savedstate.a.c
                public final Bundle a() {
                    return this.a.g1();
                }
            });
            Bundle bundleB = savedStateRegistry.b("android:support:fragments");
            if (bundleB != null) {
                e1(bundleB);
            }
        }
        Object obj2 = this.v;
        if (obj2 instanceof e3) {
            ActivityResultRegistry activityResultRegistry = ((e3) obj2).getActivityResultRegistry();
            if (fragment != null) {
                str = fragment.f + ":";
            } else {
                str = RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED;
            }
            String strConcat = "FragmentManager:".concat(str);
            this.D = activityResultRegistry.i(strConcat.concat("StartActivityForResult"), new a3(), new h());
            this.E = activityResultRegistry.i(strConcat.concat("StartIntentSenderForResult"), new j(), new i());
            this.F = activityResultRegistry.i(strConcat.concat("RequestPermissions"), new z2(), new a());
        }
        Object obj3 = this.v;
        if (obj3 instanceof lm1) {
            ((lm1) obj3).addOnConfigurationChangedListener(this.p);
        }
        Object obj4 = this.v;
        if (obj4 instanceof um1) {
            ((um1) obj4).addOnTrimMemoryListener(this.q);
        }
        Object obj5 = this.v;
        if (obj5 instanceof nm1) {
            ((nm1) obj5).addOnMultiWindowModeChangedListener(this.r);
        }
        Object obj6 = this.v;
        if (obj6 instanceof om1) {
            ((om1) obj6).addOnPictureInPictureModeChangedListener(this.s);
        }
        Object obj7 = this.v;
        if ((obj7 instanceof rd1) && fragment == null) {
            ((rd1) obj7).addMenuProvider(this.t);
        }
    }

    public final void n0() {
        Iterator it = u().iterator();
        while (it.hasNext()) {
            ((androidx.fragment.app.h) it.next()).k();
        }
    }

    public final void n1() {
        Iterator it = this.c.k().iterator();
        while (it.hasNext()) {
            U0((androidx.fragment.app.e) it.next());
        }
    }

    public void o(Fragment fragment) {
        if (I0(2)) {
            Log.v("FragmentManager", "attach: " + fragment);
        }
        if (fragment.B) {
            fragment.B = false;
            if (fragment.l) {
                return;
            }
            this.c.a(fragment);
            if (I0(2)) {
                Log.v("FragmentManager", "add from attach: " + fragment);
            }
            if (J0(fragment)) {
                this.H = true;
            }
        }
    }

    public final boolean o0(ArrayList arrayList, ArrayList arrayList2) {
        synchronized (this.a) {
            int i2 = 0;
            if (this.a.isEmpty()) {
                return false;
            }
            try {
                int size = this.a.size();
                boolean zA = false;
                while (true) {
                    ArrayList arrayList3 = this.a;
                    if (i2 >= size) {
                        arrayList3.clear();
                        this.v.g().removeCallbacks(this.R);
                        return zA;
                    }
                    zA |= ((k) arrayList3.get(i2)).a(arrayList, arrayList2);
                    i2++;
                }
            } catch (Throwable th) {
                this.a.clear();
                this.v.g().removeCallbacks(this.R);
                throw th;
            }
        }
    }

    public final void o1(RuntimeException runtimeException) {
        Log.e("FragmentManager", runtimeException.getMessage());
        Log.e("FragmentManager", "Activity state:");
        PrintWriter printWriter = new PrintWriter(new va1("FragmentManager"));
        lk0 lk0Var = this.v;
        if (lk0Var != null) {
            try {
                lk0Var.h("  ", null, printWriter, new String[0]);
                throw runtimeException;
            } catch (Exception e2) {
                Log.e("FragmentManager", "Failed dumping state", e2);
                throw runtimeException;
            }
        }
        try {
            X("  ", null, printWriter, new String[0]);
            throw runtimeException;
        } catch (Exception e3) {
            Log.e("FragmentManager", "Failed dumping state", e3);
            throw runtimeException;
        }
    }

    public androidx.fragment.app.g p() {
        return new androidx.fragment.app.a(this);
    }

    public int p0() {
        ArrayList arrayList = this.d;
        if (arrayList != null) {
            return arrayList.size();
        }
        return 0;
    }

    public final void p1() {
        synchronized (this.a) {
            try {
                if (this.a.isEmpty()) {
                    this.h.setEnabled(p0() > 0 && N0(this.x));
                } else {
                    this.h.setEnabled(true);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public boolean q() {
        boolean zJ0 = false;
        for (Fragment fragment : this.c.l()) {
            if (fragment != null) {
                zJ0 = J0(fragment);
            }
            if (zJ0) {
                return true;
            }
        }
        return false;
    }

    public final uk0 q0(Fragment fragment) {
        return this.P.k(fragment);
    }

    public final void r() {
        if (P0()) {
            t72.a("Can not perform this action after onSaveInstanceState");
        }
    }

    public jk0 r0() {
        return this.w;
    }

    public final void s() {
        this.b = false;
        this.N.clear();
        this.M.clear();
    }

    public final ViewGroup s0(Fragment fragment) {
        ViewGroup viewGroup = fragment.H;
        if (viewGroup != null) {
            return viewGroup;
        }
        if (fragment.y > 0 && this.w.d()) {
            View viewC = this.w.c(fragment.y);
            if (viewC instanceof ViewGroup) {
                return (ViewGroup) viewC;
            }
        }
        return null;
    }

    public final void t() {
        lk0 lk0Var = this.v;
        if (lk0Var instanceof t33 ? this.c.p().o() : lk0Var.f() instanceof Activity ? !((Activity) this.v.f()).isChangingConfigurations() : true) {
            Iterator it = this.j.values().iterator();
            while (it.hasNext()) {
                Iterator it2 = ((BackStackState) it.next()).a.iterator();
                while (it2.hasNext()) {
                    this.c.p().h((String) it2.next());
                }
            }
        }
    }

    public androidx.fragment.app.d t0() {
        androidx.fragment.app.d dVar = this.z;
        if (dVar != null) {
            return dVar;
        }
        Fragment fragment = this.x;
        return fragment != null ? fragment.t.t0() : this.A;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder(128);
        sb.append("FragmentManager{");
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        sb.append(" in ");
        Fragment fragment = this.x;
        if (fragment != null) {
            sb.append(fragment.getClass().getSimpleName());
            sb.append("{");
            sb.append(Integer.toHexString(System.identityHashCode(this.x)));
            sb.append("}");
        } else {
            lk0 lk0Var = this.v;
            if (lk0Var != null) {
                sb.append(lk0Var.getClass().getSimpleName());
                sb.append("{");
                sb.append(Integer.toHexString(System.identityHashCode(this.v)));
                sb.append("}");
            } else {
                sb.append("null");
            }
        }
        sb.append("}}");
        return sb.toString();
    }

    public final Set u() {
        HashSet hashSet = new HashSet();
        Iterator it = this.c.k().iterator();
        while (it.hasNext()) {
            ViewGroup viewGroup = ((androidx.fragment.app.e) it.next()).k().H;
            if (viewGroup != null) {
                hashSet.add(androidx.fragment.app.h.n(viewGroup, A0()));
            }
        }
        return hashSet;
    }

    public List u0() {
        return this.c.o();
    }

    public final Set v(ArrayList arrayList, int i2, int i3) {
        ViewGroup viewGroup;
        HashSet hashSet = new HashSet();
        while (i2 < i3) {
            ArrayList arrayList2 = ((androidx.fragment.app.a) arrayList.get(i2)).c;
            int size = arrayList2.size();
            int i4 = 0;
            while (i4 < size) {
                Object obj = arrayList2.get(i4);
                i4++;
                Fragment fragment = ((g.a) obj).b;
                if (fragment != null && (viewGroup = fragment.H) != null) {
                    hashSet.add(androidx.fragment.app.h.o(viewGroup, this));
                }
            }
            i2++;
        }
        return hashSet;
    }

    public lk0 v0() {
        return this.v;
    }

    public androidx.fragment.app.e w(Fragment fragment) {
        androidx.fragment.app.e eVarN = this.c.n(fragment.f);
        if (eVarN != null) {
            return eVarN;
        }
        androidx.fragment.app.e eVar = new androidx.fragment.app.e(this.n, this.c, fragment);
        eVar.o(this.v.f().getClassLoader());
        eVar.t(this.u);
        return eVar;
    }

    public LayoutInflater.Factory2 w0() {
        return this.f;
    }

    public void x(Fragment fragment) {
        if (I0(2)) {
            Log.v("FragmentManager", "detach: " + fragment);
        }
        if (fragment.B) {
            return;
        }
        fragment.B = true;
        if (fragment.l) {
            if (I0(2)) {
                Log.v("FragmentManager", "remove from detach: " + fragment);
            }
            this.c.u(fragment);
            if (J0(fragment)) {
                this.H = true;
            }
            l1(fragment);
        }
    }

    public nk0 x0() {
        return this.n;
    }

    public void y() {
        this.I = false;
        this.J = false;
        this.P.q(false);
        T(4);
    }

    public Fragment y0() {
        return this.x;
    }

    public void z() {
        this.I = false;
        this.J = false;
        this.P.q(false);
        T(0);
    }

    public Fragment z0() {
        return this.y;
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static class LaunchedFragmentInfo implements Parcelable {
        public static final Parcelable.Creator<LaunchedFragmentInfo> CREATOR = new a();
        public String a;
        public int b;

        /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
        public class a implements Parcelable.Creator {
            @Override // android.os.Parcelable.Creator
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public LaunchedFragmentInfo createFromParcel(Parcel parcel) {
                return new LaunchedFragmentInfo(parcel);
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: b, reason: merged with bridge method [inline-methods] */
            public LaunchedFragmentInfo[] newArray(int i) {
                return new LaunchedFragmentInfo[i];
            }
        }

        public LaunchedFragmentInfo(Parcel parcel) {
            this.a = parcel.readString();
            this.b = parcel.readInt();
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            parcel.writeString(this.a);
            parcel.writeInt(this.b);
        }

        public LaunchedFragmentInfo(String str, int i) {
            this.a = str;
            this.b = i;
        }
    }
}
