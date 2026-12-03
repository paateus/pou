package androidx.fragment.app;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.Window;
import androidx.activity.ComponentActivity;
import androidx.activity.OnBackPressedDispatcher;
import androidx.activity.result.ActivityResultRegistry;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.d;
import androidx.savedstate.a;
import defpackage.e3;
import defpackage.el0;
import defpackage.k00;
import defpackage.ka1;
import defpackage.kk0;
import defpackage.km1;
import defpackage.lk0;
import defpackage.lm1;
import defpackage.mm1;
import defpackage.n62;
import defpackage.nm1;
import defpackage.om1;
import defpackage.rd1;
import defpackage.s33;
import defpackage.t33;
import defpackage.u2;
import defpackage.um1;
import defpackage.vk0;
import defpackage.zd1;
import java.io.FileDescriptor;
import java.io.PrintWriter;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public class FragmentActivity extends ComponentActivity implements u2.b {
    public boolean c;
    public boolean d;
    public final kk0 a = kk0.b(new a());
    public final androidx.lifecycle.g b = new androidx.lifecycle.g(this);
    public boolean e = true;

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public class a extends lk0 implements lm1, um1, nm1, om1, t33, km1, e3, n62, vk0, rd1 {
        public a() {
            super(FragmentActivity.this);
        }

        @Override // defpackage.vk0
        public void a(FragmentManager fragmentManager, Fragment fragment) {
            FragmentActivity.this.t(fragment);
        }

        @Override // defpackage.rd1
        public void addMenuProvider(zd1 zd1Var) {
            FragmentActivity.this.addMenuProvider(zd1Var);
        }

        @Override // defpackage.lm1
        public void addOnConfigurationChangedListener(k00 k00Var) {
            FragmentActivity.this.addOnConfigurationChangedListener(k00Var);
        }

        @Override // defpackage.nm1
        public void addOnMultiWindowModeChangedListener(k00 k00Var) {
            FragmentActivity.this.addOnMultiWindowModeChangedListener(k00Var);
        }

        @Override // defpackage.om1
        public void addOnPictureInPictureModeChangedListener(k00 k00Var) {
            FragmentActivity.this.addOnPictureInPictureModeChangedListener(k00Var);
        }

        @Override // defpackage.um1
        public void addOnTrimMemoryListener(k00 k00Var) {
            FragmentActivity.this.addOnTrimMemoryListener(k00Var);
        }

        @Override // defpackage.jk0
        public View c(int i) {
            return FragmentActivity.this.findViewById(i);
        }

        @Override // defpackage.jk0
        public boolean d() {
            Window window = FragmentActivity.this.getWindow();
            return (window == null || window.peekDecorView() == null) ? false : true;
        }

        @Override // defpackage.e3
        public ActivityResultRegistry getActivityResultRegistry() {
            return FragmentActivity.this.getActivityResultRegistry();
        }

        @Override // defpackage.e91
        public androidx.lifecycle.d getLifecycle() {
            return FragmentActivity.this.b;
        }

        @Override // defpackage.km1
        public OnBackPressedDispatcher getOnBackPressedDispatcher() {
            return FragmentActivity.this.getOnBackPressedDispatcher();
        }

        @Override // defpackage.n62
        public androidx.savedstate.a getSavedStateRegistry() {
            return FragmentActivity.this.getSavedStateRegistry();
        }

        @Override // defpackage.t33
        public s33 getViewModelStore() {
            return FragmentActivity.this.getViewModelStore();
        }

        @Override // defpackage.lk0
        public void h(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
            FragmentActivity.this.dump(str, fileDescriptor, printWriter, strArr);
        }

        @Override // defpackage.lk0
        public LayoutInflater j() {
            return FragmentActivity.this.getLayoutInflater().cloneInContext(FragmentActivity.this);
        }

        @Override // defpackage.lk0
        public void l() {
            m();
        }

        public void m() {
            FragmentActivity.this.invalidateOptionsMenu();
        }

        @Override // defpackage.lk0
        /* renamed from: n, reason: merged with bridge method [inline-methods] */
        public FragmentActivity i() {
            return FragmentActivity.this;
        }

        @Override // defpackage.rd1
        public void removeMenuProvider(zd1 zd1Var) {
            FragmentActivity.this.removeMenuProvider(zd1Var);
        }

        @Override // defpackage.lm1
        public void removeOnConfigurationChangedListener(k00 k00Var) {
            FragmentActivity.this.removeOnConfigurationChangedListener(k00Var);
        }

        @Override // defpackage.nm1
        public void removeOnMultiWindowModeChangedListener(k00 k00Var) {
            FragmentActivity.this.removeOnMultiWindowModeChangedListener(k00Var);
        }

        @Override // defpackage.om1
        public void removeOnPictureInPictureModeChangedListener(k00 k00Var) {
            FragmentActivity.this.removeOnPictureInPictureModeChangedListener(k00Var);
        }

        @Override // defpackage.um1
        public void removeOnTrimMemoryListener(k00 k00Var) {
            FragmentActivity.this.removeOnTrimMemoryListener(k00Var);
        }
    }

    public FragmentActivity() {
        q();
    }

    public static /* synthetic */ Bundle m(FragmentActivity fragmentActivity) {
        fragmentActivity.r();
        fragmentActivity.b.i(d.a.ON_STOP);
        return new Bundle();
    }

    public static boolean s(FragmentManager fragmentManager, d.b bVar) {
        boolean zS = false;
        for (Fragment fragment : fragmentManager.u0()) {
            if (fragment != null) {
                if (fragment.w() != null) {
                    zS |= s(fragment.n(), bVar);
                }
                el0 el0Var = fragment.T;
                if (el0Var != null && el0Var.getLifecycle().b().e(d.b.STARTED)) {
                    fragment.T.f(bVar);
                    zS = true;
                }
                if (fragment.S.b().e(d.b.STARTED)) {
                    fragment.S.n(bVar);
                    zS = true;
                }
            }
        }
        return zS;
    }

    @Override // android.app.Activity
    public void dump(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        super.dump(str, fileDescriptor, printWriter, strArr);
        if (shouldDumpInternalState(strArr)) {
            printWriter.print(str);
            printWriter.print("Local FragmentActivity ");
            printWriter.print(Integer.toHexString(System.identityHashCode(this)));
            printWriter.println(" State:");
            String str2 = str + "  ";
            printWriter.print(str2);
            printWriter.print("mCreated=");
            printWriter.print(this.c);
            printWriter.print(" mResumed=");
            printWriter.print(this.d);
            printWriter.print(" mStopped=");
            printWriter.print(this.e);
            if (getApplication() != null) {
                ka1.b(this).a(str2, fileDescriptor, printWriter, strArr);
            }
            this.a.l().X(str, fileDescriptor, printWriter, strArr);
        }
    }

    public final View o(View view, String str, Context context, AttributeSet attributeSet) {
        return this.a.n(view, str, context, attributeSet);
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i, int i2, Intent intent) {
        this.a.m();
        super.onActivityResult(i, i2, intent);
    }

    @Override // androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.b.i(d.a.ON_CREATE);
        this.a.e();
    }

    @Override // android.app.Activity, android.view.LayoutInflater.Factory
    public View onCreateView(String str, Context context, AttributeSet attributeSet) {
        View viewO = o(null, str, context, attributeSet);
        return viewO == null ? super.onCreateView(str, context, attributeSet) : viewO;
    }

    @Override // android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        this.a.f();
        this.b.i(d.a.ON_DESTROY);
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity, android.view.Window.Callback
    public boolean onMenuItemSelected(int i, MenuItem menuItem) {
        if (super.onMenuItemSelected(i, menuItem)) {
            return true;
        }
        if (i == 6) {
            return this.a.d(menuItem);
        }
        return false;
    }

    @Override // android.app.Activity
    public void onPause() {
        super.onPause();
        this.d = false;
        this.a.g();
        this.b.i(d.a.ON_PAUSE);
    }

    @Override // android.app.Activity
    public void onPostResume() {
        super.onPostResume();
        u();
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onRequestPermissionsResult(int i, String[] strArr, int[] iArr) {
        this.a.m();
        super.onRequestPermissionsResult(i, strArr, iArr);
    }

    @Override // android.app.Activity
    public void onResume() {
        this.a.m();
        super.onResume();
        this.d = true;
        this.a.k();
    }

    @Override // android.app.Activity
    public void onStart() {
        this.a.m();
        super.onStart();
        this.e = false;
        if (!this.c) {
            this.c = true;
            this.a.c();
        }
        this.a.k();
        this.b.i(d.a.ON_START);
        this.a.i();
    }

    @Override // android.app.Activity
    public void onStateNotSaved() {
        this.a.m();
    }

    @Override // android.app.Activity
    public void onStop() {
        super.onStop();
        this.e = true;
        r();
        this.a.j();
        this.b.i(d.a.ON_STOP);
    }

    public FragmentManager p() {
        return this.a.l();
    }

    public final void q() {
        getSavedStateRegistry().g("android:support:lifecycle", new a.c() { // from class: fk0
            @Override // androidx.savedstate.a.c
            public final Bundle a() {
                return FragmentActivity.m(this.a);
            }
        });
        addOnConfigurationChangedListener(new k00() { // from class: gk0
            @Override // defpackage.k00
            public final void accept(Object obj) {
                this.a.a.m();
            }
        });
        addOnNewIntentListener(new k00() { // from class: hk0
            @Override // defpackage.k00
            public final void accept(Object obj) {
                this.a.a.m();
            }
        });
        addOnContextAvailableListener(new mm1() { // from class: ik0
            @Override // defpackage.mm1
            public final void a(Context context) {
                this.a.a.a(null);
            }
        });
    }

    public void r() {
        while (s(p(), d.b.CREATED)) {
        }
    }

    public void u() {
        this.b.i(d.a.ON_RESUME);
        this.a.h();
    }

    @Override // android.app.Activity, android.view.LayoutInflater.Factory2
    public View onCreateView(View view, String str, Context context, AttributeSet attributeSet) {
        View viewO = o(view, str, context, attributeSet);
        return viewO == null ? super.onCreateView(view, str, context, attributeSet) : viewO;
    }

    @Override // u2.b
    public final void a(int i) {
    }

    public void t(Fragment fragment) {
    }
}
