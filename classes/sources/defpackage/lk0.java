package defpackage;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.view.LayoutInflater;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import java.io.FileDescriptor;
import java.io.PrintWriter;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public abstract class lk0 extends jk0 {
    public final Activity a;
    public final Context b;
    public final Handler c;
    public final int d;
    public final FragmentManager e;

    public lk0(Activity activity, Context context, Handler handler, int i) {
        this.e = new tk0();
        this.a = activity;
        this.b = (Context) ru1.g(context, "context == null");
        this.c = (Handler) ru1.g(handler, "handler == null");
        this.d = i;
    }

    public Activity e() {
        return this.a;
    }

    public Context f() {
        return this.b;
    }

    public Handler g() {
        return this.c;
    }

    public abstract void h(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr);

    public abstract Object i();

    public abstract LayoutInflater j();

    public void k(Fragment fragment, Intent intent, int i, Bundle bundle) {
        if (i == -1) {
            m10.l(this.b, intent, bundle);
        } else {
            t72.a("Starting activity with a requestCode requires a FragmentActivity host");
        }
    }

    public abstract void l();

    public lk0(FragmentActivity fragmentActivity) {
        this(fragmentActivity, fragmentActivity, new Handler(), 0);
    }
}
