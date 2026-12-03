package defpackage;

import android.app.PendingIntent;
import android.net.Uri;
import android.os.Bundle;
import android.os.IBinder;
import android.os.RemoteException;
import android.util.Log;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public class h40 {
    public final lx0 a;
    public final PendingIntent b;
    public final b40 c;

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public class a extends b40 {
        public a() {
        }

        @Override // defpackage.b40
        public void extraCallback(String str, Bundle bundle) {
            try {
                h40.this.a.W0(str, bundle);
            } catch (RemoteException unused) {
                Log.e("CustomTabsSessionToken", "RemoteException during ICustomTabsCallback transaction");
            }
        }

        @Override // defpackage.b40
        public Bundle extraCallbackWithResult(String str, Bundle bundle) {
            try {
                return h40.this.a.Z(str, bundle);
            } catch (RemoteException unused) {
                Log.e("CustomTabsSessionToken", "RemoteException during ICustomTabsCallback transaction");
                return null;
            }
        }

        @Override // defpackage.b40
        public void onActivityLayout(int i, int i2, int i3, int i4, int i5, Bundle bundle) {
            try {
                h40.this.a.F(i, i2, i3, i4, i5, bundle);
            } catch (RemoteException unused) {
                Log.e("CustomTabsSessionToken", "RemoteException during ICustomTabsCallback transaction");
            }
        }

        @Override // defpackage.b40
        public void onActivityResized(int i, int i2, Bundle bundle) {
            try {
                h40.this.a.H0(i, i2, bundle);
            } catch (RemoteException unused) {
                Log.e("CustomTabsSessionToken", "RemoteException during ICustomTabsCallback transaction");
            }
        }

        @Override // defpackage.b40
        public void onMessageChannelReady(Bundle bundle) {
            try {
                h40.this.a.x1(bundle);
            } catch (RemoteException unused) {
                Log.e("CustomTabsSessionToken", "RemoteException during ICustomTabsCallback transaction");
            }
        }

        @Override // defpackage.b40
        public void onMinimized(Bundle bundle) {
            try {
                h40.this.a.r0(bundle);
            } catch (RemoteException unused) {
                Log.e("CustomTabsSessionToken", "RemoteException during ICustomTabsCallback transaction");
            }
        }

        @Override // defpackage.b40
        public void onNavigationEvent(int i, Bundle bundle) {
            try {
                h40.this.a.e1(i, bundle);
            } catch (RemoteException unused) {
                Log.e("CustomTabsSessionToken", "RemoteException during ICustomTabsCallback transaction");
            }
        }

        @Override // defpackage.b40
        public void onPostMessage(String str, Bundle bundle) {
            try {
                h40.this.a.s1(str, bundle);
            } catch (RemoteException unused) {
                Log.e("CustomTabsSessionToken", "RemoteException during ICustomTabsCallback transaction");
            }
        }

        @Override // defpackage.b40
        public void onRelationshipValidationResult(int i, Uri uri, boolean z, Bundle bundle) {
            try {
                h40.this.a.z1(i, uri, z, bundle);
            } catch (RemoteException unused) {
                Log.e("CustomTabsSessionToken", "RemoteException during ICustomTabsCallback transaction");
            }
        }

        @Override // defpackage.b40
        public void onUnminimized(Bundle bundle) {
            try {
                h40.this.a.A0(bundle);
            } catch (RemoteException unused) {
                Log.e("CustomTabsSessionToken", "RemoteException during ICustomTabsCallback transaction");
            }
        }

        @Override // defpackage.b40
        public void onWarmupCompleted(Bundle bundle) {
            try {
                h40.this.a.Z0(bundle);
            } catch (RemoteException unused) {
                Log.e("CustomTabsSessionToken", "RemoteException during ICustomTabsCallback transaction");
            }
        }
    }

    public h40(lx0 lx0Var, PendingIntent pendingIntent) {
        if (lx0Var == null && pendingIntent == null) {
            t72.a("CustomTabsSessionToken must have either a session id or a callback (or both).");
            throw null;
        }
        this.a = lx0Var;
        this.b = pendingIntent;
        this.c = lx0Var == null ? null : new a();
    }

    public IBinder a() {
        lx0 lx0Var = this.a;
        if (lx0Var == null) {
            return null;
        }
        return lx0Var.asBinder();
    }

    public final IBinder b() {
        lx0 lx0Var = this.a;
        if (lx0Var != null) {
            return lx0Var.asBinder();
        }
        t72.a("CustomTabSessionToken must have valid binder or pending session");
        return null;
    }

    public PendingIntent c() {
        return this.b;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof h40)) {
            return false;
        }
        h40 h40Var = (h40) obj;
        PendingIntent pendingIntentC = h40Var.c();
        PendingIntent pendingIntent = this.b;
        if ((pendingIntent == null) != (pendingIntentC == null)) {
            return false;
        }
        return pendingIntent != null ? pendingIntent.equals(pendingIntentC) : b().equals(h40Var.b());
    }

    public int hashCode() {
        PendingIntent pendingIntent = this.b;
        return pendingIntent != null ? pendingIntent.hashCode() : b().hashCode();
    }
}
