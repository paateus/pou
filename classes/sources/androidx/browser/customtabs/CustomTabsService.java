package androidx.browser.customtabs;

import android.app.PendingIntent;
import android.app.Service;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.IBinder;
import android.os.RemoteException;
import androidx.browser.customtabs.CustomTabsService;
import defpackage.dc0;
import defpackage.ec0;
import defpackage.gm2;
import defpackage.h40;
import defpackage.kd;
import defpackage.lx0;
import defpackage.mx0;
import java.util.List;
import java.util.NoSuchElementException;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public abstract class CustomTabsService extends Service {
    public final gm2 a = new gm2();
    public mx0.a b = new a();

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public class a extends mx0.a {
        public a() {
        }

        @Override // defpackage.mx0
        public int A(lx0 lx0Var, String str, Bundle bundle) {
            return CustomTabsService.this.f(new h40(lx0Var, K1(bundle)), str, bundle);
        }

        @Override // defpackage.mx0
        public boolean F1(lx0 lx0Var, Bundle bundle) {
            return CustomTabsService.this.k(new h40(lx0Var, K1(bundle)), bundle);
        }

        @Override // defpackage.mx0
        public boolean G0(lx0 lx0Var, Uri uri, int i, Bundle bundle) {
            return CustomTabsService.this.g(new h40(lx0Var, K1(bundle)), uri, i, bundle);
        }

        public final PendingIntent K1(Bundle bundle) {
            if (bundle == null) {
                return null;
            }
            PendingIntent pendingIntent = (PendingIntent) bundle.getParcelable("android.support.customtabs.extra.SESSION_ID");
            bundle.remove("android.support.customtabs.extra.SESSION_ID");
            return pendingIntent;
        }

        public final Uri L1(Bundle bundle) {
            if (bundle == null) {
                return null;
            }
            return Build.VERSION.SDK_INT >= 33 ? (Uri) kd.a(bundle, "target_origin", Uri.class) : (Uri) bundle.getParcelable("target_origin");
        }

        public final boolean M1(lx0 lx0Var, PendingIntent pendingIntent) {
            final h40 h40Var = new h40(lx0Var, pendingIntent);
            try {
                IBinder.DeathRecipient deathRecipient = new IBinder.DeathRecipient() { // from class: e40
                    @Override // android.os.IBinder.DeathRecipient
                    public final void binderDied() {
                        CustomTabsService.this.a(h40Var);
                    }
                };
                synchronized (CustomTabsService.this.a) {
                    lx0Var.asBinder().linkToDeath(deathRecipient, 0);
                    CustomTabsService.this.a.put(lx0Var.asBinder(), deathRecipient);
                }
                return CustomTabsService.this.e(h40Var);
            } catch (RemoteException unused) {
                return false;
            }
        }

        @Override // defpackage.mx0
        public boolean Q0(lx0 lx0Var, Uri uri) {
            return CustomTabsService.this.i(new h40(lx0Var, null), uri, null, new Bundle());
        }

        @Override // defpackage.mx0
        public boolean U0(lx0 lx0Var, Uri uri, Bundle bundle, List list) {
            return CustomTabsService.this.d(new h40(lx0Var, K1(bundle)), uri, bundle, list);
        }

        @Override // defpackage.mx0
        public boolean a0(lx0 lx0Var) {
            return M1(lx0Var, null);
        }

        @Override // defpackage.mx0
        public boolean b1(lx0 lx0Var, Bundle bundle) {
            return CustomTabsService.this.c(new h40(lx0Var, K1(bundle)), bundle);
        }

        @Override // defpackage.mx0
        public Bundle c0(String str, Bundle bundle) {
            return CustomTabsService.this.b(str, bundle);
        }

        @Override // defpackage.mx0
        public boolean e(lx0 lx0Var, Uri uri, Bundle bundle) {
            return CustomTabsService.this.i(new h40(lx0Var, K1(bundle)), uri, L1(bundle), bundle);
        }

        @Override // defpackage.mx0
        public boolean o1(lx0 lx0Var, int i, Uri uri, Bundle bundle) {
            return CustomTabsService.this.l(new h40(lx0Var, K1(bundle)), i, uri, bundle);
        }

        @Override // defpackage.mx0
        public boolean p0(long j) {
            return CustomTabsService.this.m(j);
        }

        @Override // defpackage.mx0
        public boolean q0(lx0 lx0Var, Bundle bundle) {
            return M1(lx0Var, K1(bundle));
        }

        @Override // defpackage.mx0
        public boolean y0(lx0 lx0Var, IBinder iBinder, Bundle bundle) {
            return CustomTabsService.this.j(new h40(lx0Var, K1(bundle)), ec0.a(iBinder), bundle);
        }
    }

    public boolean a(h40 h40Var) {
        try {
            synchronized (this.a) {
                try {
                    IBinder iBinderA = h40Var.a();
                    if (iBinderA == null) {
                        return false;
                    }
                    iBinderA.unlinkToDeath((IBinder.DeathRecipient) this.a.get(iBinderA), 0);
                    this.a.remove(iBinderA);
                    return true;
                } catch (Throwable th) {
                    throw th;
                }
            }
        } catch (NoSuchElementException unused) {
            return false;
        }
    }

    public abstract Bundle b(String str, Bundle bundle);

    public boolean c(h40 h40Var, Bundle bundle) {
        return false;
    }

    public abstract boolean d(h40 h40Var, Uri uri, Bundle bundle, List list);

    public abstract boolean e(h40 h40Var);

    public abstract int f(h40 h40Var, String str, Bundle bundle);

    public abstract boolean g(h40 h40Var, Uri uri, int i, Bundle bundle);

    public abstract boolean h(h40 h40Var, Uri uri);

    public boolean i(h40 h40Var, Uri uri, Uri uri2, Bundle bundle) {
        return h(h40Var, uri);
    }

    public boolean j(h40 h40Var, dc0 dc0Var, Bundle bundle) {
        return false;
    }

    public abstract boolean k(h40 h40Var, Bundle bundle);

    public abstract boolean l(h40 h40Var, int i, Uri uri, Bundle bundle);

    public abstract boolean m(long j);

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        return this.b;
    }
}
