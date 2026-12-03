package defpackage;

import android.app.PendingIntent;
import android.content.ComponentName;
import android.net.Uri;
import android.os.Bundle;
import android.os.IBinder;
import android.os.RemoteException;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class g40 {
    public final Object a = new Object();
    public final mx0 b;
    public final lx0 c;
    public final ComponentName d;
    public final PendingIntent e;

    public g40(mx0 mx0Var, lx0 lx0Var, ComponentName componentName, PendingIntent pendingIntent) {
        this.b = mx0Var;
        this.c = lx0Var;
        this.d = componentName;
        this.e = pendingIntent;
    }

    public final void a(Bundle bundle) {
        PendingIntent pendingIntent = this.e;
        if (pendingIntent != null) {
            bundle.putParcelable("android.support.customtabs.extra.SESSION_ID", pendingIntent);
        }
    }

    public final Bundle b(Bundle bundle) {
        Bundle bundle2 = new Bundle();
        if (bundle != null) {
            bundle2.putAll(bundle);
        }
        a(bundle2);
        return bundle2;
    }

    public final Bundle c(Uri uri) {
        Bundle bundle = new Bundle();
        if (uri != null) {
            bundle.putParcelable("target_origin", uri);
        }
        if (this.e != null) {
            a(bundle);
        }
        if (bundle.isEmpty()) {
            return null;
        }
        return bundle;
    }

    public IBinder d() {
        return this.c.asBinder();
    }

    public ComponentName e() {
        return this.d;
    }

    public PendingIntent f() {
        return this.e;
    }

    public int g(String str, Bundle bundle) {
        int iA;
        Bundle bundleB = b(bundle);
        synchronized (this.a) {
            try {
                try {
                    iA = this.b.A(this.c, str, bundleB);
                } catch (RemoteException unused) {
                    return -2;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return iA;
    }

    public boolean h(Uri uri) {
        return i(uri, null, new Bundle());
    }

    public boolean i(Uri uri, Uri uri2, Bundle bundle) {
        try {
            Bundle bundleC = c(uri2);
            if (bundleC == null) {
                return this.b.Q0(this.c, uri);
            }
            bundle.putAll(bundleC);
            return this.b.e(this.c, uri, bundle);
        } catch (RemoteException unused) {
            return false;
        }
    }
}
