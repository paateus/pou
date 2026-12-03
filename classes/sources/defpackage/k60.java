package defpackage;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.g;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public class k60 extends Fragment implements DialogInterface.OnCancelListener, DialogInterface.OnDismissListener {
    public Handler c0;
    public boolean l0;
    public Dialog n0;
    public boolean o0;
    public boolean p0;
    public boolean q0;
    public Runnable d0 = new a();
    public DialogInterface.OnCancelListener e0 = new b();
    public DialogInterface.OnDismissListener f0 = new c();
    public int g0 = 0;
    public int h0 = 0;
    public boolean i0 = true;
    public boolean j0 = true;
    public int k0 = -1;
    public ul1 m0 = new d();
    public boolean r0 = false;

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            k60.this.f0.onDismiss(k60.this.n0);
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public class b implements DialogInterface.OnCancelListener {
        public b() {
        }

        @Override // android.content.DialogInterface.OnCancelListener
        public void onCancel(DialogInterface dialogInterface) {
            if (k60.this.n0 != null) {
                k60 k60Var = k60.this;
                k60Var.onCancel(k60Var.n0);
            }
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public class c implements DialogInterface.OnDismissListener {
        public c() {
        }

        @Override // android.content.DialogInterface.OnDismissListener
        public void onDismiss(DialogInterface dialogInterface) {
            if (k60.this.n0 != null) {
                k60 k60Var = k60.this;
                k60Var.onDismiss(k60Var.n0);
            }
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public class d implements ul1 {
        public d() {
        }

        @Override // defpackage.ul1
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(e91 e91Var) {
            if (e91Var == null || !k60.this.j0) {
                return;
            }
            View viewU1 = k60.this.u1();
            if (viewU1.getParent() != null) {
                t72.a("DialogFragment can not be attached to a container view");
                return;
            }
            if (k60.this.n0 != null) {
                if (FragmentManager.I0(3)) {
                    Log.d("FragmentManager", "DialogFragment " + this + " setting the content view on " + k60.this.n0);
                }
                k60.this.n0.setContentView(viewU1);
            }
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public class e extends jk0 {
        public final /* synthetic */ jk0 a;

        public e(jk0 jk0Var) {
            this.a = jk0Var;
        }

        @Override // defpackage.jk0
        public View c(int i) {
            return this.a.d() ? this.a.c(i) : k60.this.U1(i);
        }

        @Override // defpackage.jk0
        public boolean d() {
            return this.a.d() || k60.this.V1();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public LayoutInflater A0(Bundle bundle) {
        LayoutInflater layoutInflaterA0 = super.A0(bundle);
        if (this.j0 && !this.l0) {
            W1(bundle);
            if (FragmentManager.I0(2)) {
                Log.d("FragmentManager", "get layout inflater for DialogFragment " + this + " from dialog context");
            }
            Dialog dialog = this.n0;
            if (dialog != null) {
                return layoutInflaterA0.cloneInContext(dialog.getContext());
            }
        } else if (FragmentManager.I0(2)) {
            String str = "getting layout inflater for DialogFragment " + this;
            if (!this.j0) {
                Log.d("FragmentManager", "mShowsDialog = false: ".concat(str));
                return layoutInflaterA0;
            }
            Log.d("FragmentManager", "mCreatingDialog = true: ".concat(str));
        }
        return layoutInflaterA0;
    }

    @Override // androidx.fragment.app.Fragment
    public void N0(Bundle bundle) {
        super.N0(bundle);
        Dialog dialog = this.n0;
        if (dialog != null) {
            Bundle bundleOnSaveInstanceState = dialog.onSaveInstanceState();
            bundleOnSaveInstanceState.putBoolean("android:dialogShowing", false);
            bundle.putBundle("android:savedDialogState", bundleOnSaveInstanceState);
        }
        int i = this.g0;
        if (i != 0) {
            bundle.putInt("android:style", i);
        }
        int i2 = this.h0;
        if (i2 != 0) {
            bundle.putInt("android:theme", i2);
        }
        boolean z = this.i0;
        if (!z) {
            bundle.putBoolean("android:cancelable", z);
        }
        boolean z2 = this.j0;
        if (!z2) {
            bundle.putBoolean("android:showsDialog", z2);
        }
        int i3 = this.k0;
        if (i3 != -1) {
            bundle.putInt("android:backStackId", i3);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void O0() {
        super.O0();
        Dialog dialog = this.n0;
        if (dialog != null) {
            this.o0 = false;
            dialog.show();
            View decorView = this.n0.getWindow().getDecorView();
            d43.a(decorView, this);
            g43.a(decorView, this);
            f43.a(decorView, this);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void P0() {
        super.P0();
        Dialog dialog = this.n0;
        if (dialog != null) {
            dialog.hide();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void R0(Bundle bundle) {
        Bundle bundle2;
        super.R0(bundle);
        if (this.n0 == null || bundle == null || (bundle2 = bundle.getBundle("android:savedDialogState")) == null) {
            return;
        }
        this.n0.onRestoreInstanceState(bundle2);
    }

    public final void R1(boolean z, boolean z2, boolean z3) {
        if (this.p0) {
            return;
        }
        this.p0 = true;
        this.q0 = false;
        Dialog dialog = this.n0;
        if (dialog != null) {
            dialog.setOnDismissListener(null);
            this.n0.dismiss();
            if (!z2) {
                if (Looper.myLooper() == this.c0.getLooper()) {
                    onDismiss(this.n0);
                } else {
                    this.c0.post(this.d0);
                }
            }
        }
        this.o0 = true;
        if (this.k0 >= 0) {
            if (z3) {
                C().X0(this.k0, 1);
            } else {
                C().V0(this.k0, 1, z);
            }
            this.k0 = -1;
            return;
        }
        g gVarP = C().p();
        gVarP.m(true);
        gVarP.l(this);
        if (z3) {
            gVarP.h();
        } else if (z) {
            gVarP.g();
        } else {
            gVarP.f();
        }
    }

    public int S1() {
        return this.h0;
    }

    public Dialog T1(Bundle bundle) {
        if (FragmentManager.I0(3)) {
            Log.d("FragmentManager", "onCreateDialog called for DialogFragment " + this);
        }
        return new qx(t1(), S1());
    }

    public View U1(int i) {
        Dialog dialog = this.n0;
        if (dialog != null) {
            return dialog.findViewById(i);
        }
        return null;
    }

    public boolean V1() {
        return this.r0;
    }

    public final void W1(Bundle bundle) {
        if (this.j0 && !this.r0) {
            try {
                this.l0 = true;
                Dialog dialogT1 = T1(bundle);
                this.n0 = dialogT1;
                if (this.j0) {
                    Y1(dialogT1, this.g0);
                    Context contextO = o();
                    if (contextO instanceof Activity) {
                        this.n0.setOwnerActivity((Activity) contextO);
                    }
                    this.n0.setCancelable(this.i0);
                    this.n0.setOnCancelListener(this.e0);
                    this.n0.setOnDismissListener(this.f0);
                    this.r0 = true;
                } else {
                    this.n0 = null;
                }
                this.l0 = false;
            } catch (Throwable th) {
                this.l0 = false;
                throw th;
            }
        }
    }

    public void X1(boolean z) {
        this.j0 = z;
    }

    @Override // androidx.fragment.app.Fragment
    public void Y0(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        Bundle bundle2;
        super.Y0(layoutInflater, viewGroup, bundle);
        if (this.I != null || this.n0 == null || bundle == null || (bundle2 = bundle.getBundle("android:savedDialogState")) == null) {
            return;
        }
        this.n0.onRestoreInstanceState(bundle2);
    }

    public void Y1(Dialog dialog, int i) {
        if (i != 1 && i != 2) {
            if (i != 3) {
                return;
            }
            Window window = dialog.getWindow();
            if (window != null) {
                window.addFlags(24);
            }
        }
        dialog.requestWindowFeature(1);
    }

    public void Z1(FragmentManager fragmentManager, String str) {
        this.p0 = false;
        this.q0 = true;
        g gVarP = fragmentManager.p();
        gVarP.m(true);
        gVarP.d(this, str);
        gVarP.f();
    }

    @Override // androidx.fragment.app.Fragment
    public jk0 e() {
        return new e(super.e());
    }

    @Override // androidx.fragment.app.Fragment
    public void l0(Bundle bundle) {
        super.l0(bundle);
    }

    @Override // androidx.fragment.app.Fragment
    public void o0(Context context) {
        super.o0(context);
        V().e(this.m0);
        if (this.q0) {
            return;
        }
        this.p0 = false;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialogInterface) {
        if (this.o0) {
            return;
        }
        if (FragmentManager.I0(3)) {
            Log.d("FragmentManager", "onDismiss called for DialogFragment " + this);
        }
        R1(true, true, false);
    }

    @Override // androidx.fragment.app.Fragment
    public void r0(Bundle bundle) {
        super.r0(bundle);
        this.c0 = new Handler();
        this.j0 = this.y == 0;
        if (bundle != null) {
            this.g0 = bundle.getInt("android:style", 0);
            this.h0 = bundle.getInt("android:theme", 0);
            this.i0 = bundle.getBoolean("android:cancelable", true);
            this.j0 = bundle.getBoolean("android:showsDialog", this.j0);
            this.k0 = bundle.getInt("android:backStackId", -1);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void y0() {
        super.y0();
        Dialog dialog = this.n0;
        if (dialog != null) {
            this.o0 = true;
            dialog.setOnDismissListener(null);
            this.n0.dismiss();
            if (!this.p0) {
                onDismiss(this.n0);
            }
            this.n0 = null;
            this.r0 = false;
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void z0() {
        super.z0();
        if (!this.q0 && !this.p0) {
            this.p0 = true;
        }
        V().i(this.m0);
    }

    public void onCancel(DialogInterface dialogInterface) {
    }
}
