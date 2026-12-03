package androidx.browser.trusted;

import android.app.Notification;
import android.app.NotificationManager;
import android.app.Service;
import android.content.ComponentName;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.graphics.BitmapFactory;
import android.os.Binder;
import android.os.Build;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcelable;
import androidx.browser.trusted.a;
import defpackage.el1;
import defpackage.jl1;
import defpackage.lw2;
import defpackage.ox2;
import defpackage.sx0;
import defpackage.yk1;
import java.util.Locale;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public abstract class TrustedWebActivityService extends Service {
    public NotificationManager a;
    public int b = -1;
    public final sx0.a c = new a();

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public class a extends sx0.a {
        public a() {
        }

        @Override // defpackage.sx0
        public Bundle E() {
            x0();
            return new a.C0009a(TrustedWebActivityService.this.g()).a();
        }

        @Override // defpackage.sx0
        public int J0() {
            x0();
            return TrustedWebActivityService.this.i();
        }

        @Override // defpackage.sx0
        public Bundle M0() {
            x0();
            return TrustedWebActivityService.this.h();
        }

        @Override // defpackage.sx0
        public Bundle O0(Bundle bundle) {
            x0();
            return new a.e(TrustedWebActivityService.this.d(a.c.a(bundle).a)).a();
        }

        @Override // defpackage.sx0
        public void X0(Bundle bundle) {
            x0();
            a.b bVarA = a.b.a(bundle);
            TrustedWebActivityService.this.e(bVarA.a, bVarA.b);
        }

        @Override // defpackage.sx0
        public Bundle Y0(Bundle bundle) {
            x0();
            a.d dVarA = a.d.a(bundle);
            return new a.e(TrustedWebActivityService.this.j(dVarA.a, dVarA.b, dVarA.c, dVarA.d)).a();
        }

        @Override // defpackage.sx0
        public Bundle g0(String str, Bundle bundle, IBinder iBinder) {
            x0();
            return TrustedWebActivityService.this.f(str, bundle, ox2.a(iBinder));
        }

        public final void x0() {
            TrustedWebActivityService trustedWebActivityService = TrustedWebActivityService.this;
            int i = trustedWebActivityService.b;
            if (i != -1) {
                if (i != Binder.getCallingUid()) {
                    throw new SecurityException("Caller is not verified as Trusted Web Activity provider.");
                }
            } else {
                trustedWebActivityService.getPackageManager().getPackagesForUid(Binder.getCallingUid());
                TrustedWebActivityService.this.c();
                throw null;
            }
        }
    }

    public static String a(String str) {
        return str.toLowerCase(Locale.ROOT).replace(' ', '_') + "_channel_id";
    }

    public final void b() {
        if (this.a != null) {
            return;
        }
        t72.a("TrustedWebActivityService has not been properly initialized. Did onCreate() call super.onCreate()?");
    }

    public abstract lw2 c();

    public boolean d(String str) {
        b();
        if (!jl1.b(this).a()) {
            return false;
        }
        if (Build.VERSION.SDK_INT < 26) {
            return true;
        }
        return el1.b(this.a, a(str));
    }

    public void e(String str, int i) {
        b();
        this.a.cancel(str, i);
    }

    public Bundle f(String str, Bundle bundle, ox2 ox2Var) {
        return null;
    }

    public Parcelable[] g() {
        b();
        return yk1.a(this.a);
    }

    public Bundle h() {
        int i = i();
        Bundle bundle = new Bundle();
        if (i == -1) {
            return bundle;
        }
        bundle.putParcelable("android.support.customtabs.trusted.SMALL_ICON_BITMAP", BitmapFactory.decodeResource(getResources(), i));
        return bundle;
    }

    public int i() {
        try {
            Bundle bundle = getPackageManager().getServiceInfo(new ComponentName(this, getClass()), 128).metaData;
            if (bundle == null) {
                return -1;
            }
            return bundle.getInt("android.support.customtabs.trusted.SMALL_ICON", -1);
        } catch (PackageManager.NameNotFoundException unused) {
            return -1;
        }
    }

    public boolean j(String str, int i, Notification notification, String str2) {
        b();
        if (!jl1.b(this).a()) {
            return false;
        }
        if (Build.VERSION.SDK_INT >= 26) {
            String strA = a(str2);
            notification = el1.a(this, this.a, notification, strA, str2);
            if (!el1.b(this.a, strA)) {
                return false;
            }
        }
        this.a.notify(str, i, notification);
        return true;
    }

    @Override // android.app.Service
    public final IBinder onBind(Intent intent) {
        return this.c;
    }

    @Override // android.app.Service
    public void onCreate() {
        super.onCreate();
        this.a = (NotificationManager) getSystemService("notification");
    }

    @Override // android.app.Service
    public final boolean onUnbind(Intent intent) {
        this.b = -1;
        return super.onUnbind(intent);
    }
}
