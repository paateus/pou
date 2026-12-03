package defpackage;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ResolveInfo;
import android.os.Bundle;
import android.os.IBinder;
import android.os.RemoteException;
import android.text.TextUtils;
import android.util.Base64;
import com.digitalturbine.ignite.cl.aidl.IIgniteServiceAPI;
import com.google.android.gms.ads.RequestConfiguration;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.List;
import java.util.concurrent.TimeUnit;
import org.json.JSONObject;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class rm3 implements id3 {
    public Context e;
    public String f;
    public String g;
    public final String h;
    public md3 i;
    public IIgniteServiceAPI j;
    public id3 n;
    public id3 o;
    public boolean a = false;
    public boolean b = false;
    public long c = 0;
    public boolean d = false;
    public final Bundle k = new Bundle();
    public final Object l = new Object();
    public String p = null;
    public final rf3 q = new rf3(this);
    public final qc3 m = new qc3(this);

    public rm3(Context context) {
        String str = null;
        this.e = context.getApplicationContext();
        Intent intent = new Intent("com.digitalturbine.ignite.cl.IgniteRemoteService");
        Context context2 = this.e;
        if (context2 != null) {
            List<ResolveInfo> listQueryIntentServices = context2.getPackageManager().queryIntentServices(intent, 0);
            if (listQueryIntentServices.size() > 0) {
                str = listQueryIntentServices.get(0).serviceInfo.packageName;
            }
        }
        this.h = str;
        this.i = new md3(false, RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED);
    }

    @Override // defpackage.id3
    public final boolean a() {
        IIgniteServiceAPI iIgniteServiceAPI;
        return this.d && (iIgniteServiceAPI = this.j) != null && iIgniteServiceAPI.asBinder().isBinderAlive();
    }

    @Override // defpackage.id3
    public final void b() {
        if (TextUtils.isEmpty(this.h)) {
            sd3.b("%s : unable to authenticate - there is no ignite on the device", "IgniteAuthenticationComponent");
            id3 id3Var = this.n;
            if (id3Var != null) {
                id3Var.a("Ignite not installed");
                return;
            }
            return;
        }
        if (!a()) {
            oi3.a.execute(this.q);
            return;
        }
        if (!this.a || f()) {
            m();
            return;
        }
        id3 id3Var2 = this.n;
        if (id3Var2 != null) {
            id3Var2.c(this.p);
        }
        Object[] objArr = {"IgniteAuthenticationComponent"};
        px0 px0Var = sd3.b.a;
        if (px0Var != null) {
            px0Var.i("%s : already authenticated", objArr);
        }
    }

    @Override // defpackage.id3
    public final void c(String str) {
        String str2;
        sd3.a("%s: onAuthenticationSuccess", "IgniteAuthenticationComponent");
        this.b = false;
        if (TextUtils.isEmpty(str)) {
            sd3.b("%s: onAuthenticationSuccess: received empty/null token", "IgniteAuthenticationComponent");
            id3 id3Var = this.n;
            if (id3Var != null) {
                id3Var.a("empty token");
                return;
            }
            return;
        }
        this.p = str;
        this.k.putString("clientToken", str);
        this.a = true;
        boolean zIsEmpty = TextUtils.isEmpty(str);
        String str3 = RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED;
        if (zIsEmpty) {
            str2 = RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED;
        } else {
            try {
                str2 = new String(Base64.decode(str.split("\\.")[1], 8), "UTF-8");
            } catch (Exception e) {
                sd3.b("%s : decodeJwtBody : %s", "JwtUtil", e.toString());
            }
        }
        if (!str2.isEmpty()) {
            try {
                long jOptLong = new JSONObject(str2).optLong("exp");
                this.c = jOptLong;
                long millis = TimeUnit.SECONDS.toMillis(jOptLong);
                try {
                    SimpleDateFormat simpleDateFormat = new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");
                    Calendar calendar = Calendar.getInstance();
                    calendar.setTimeInMillis(millis);
                    str3 = simpleDateFormat.format(calendar.getTime());
                } catch (Exception unused) {
                }
                sd3.a("%s : Ignite session will exp in: %s", "IgniteAuthenticationComponent", str3);
            } catch (Exception e2) {
                tf3.a(zj3.ONE_DT_GENERAL_ERROR, e2);
                sd3.b("%s: resolveSessionExpiryTime : unable resolve session expiration : %s", "IgniteAuthenticationComponent", e2.toString());
            }
        }
        id3 id3Var2 = this.n;
        if (id3Var2 != null) {
            id3Var2.c(str);
        }
    }

    @Override // defpackage.id3
    public final String d() {
        return this.h;
    }

    @Override // defpackage.id3
    public final void destroy() {
        if (this.e != null && a()) {
            this.e.unbindService(this);
            this.e = null;
        }
        this.o = null;
        this.n = null;
        this.j = null;
    }

    @Override // defpackage.id3
    public final void e(ComponentName componentName, IBinder iBinder) {
        id3 id3Var = this.o;
        if (id3Var != null) {
            id3Var.e(componentName, iBinder);
        }
    }

    @Override // defpackage.id3
    public final boolean f() {
        return this.c > 0 && System.currentTimeMillis() / 1000 > this.c;
    }

    @Override // defpackage.id3
    public final Context g() {
        return this.e;
    }

    @Override // defpackage.id3
    public final boolean h() {
        return this.a;
    }

    @Override // defpackage.id3
    public final String i() {
        return this.i.a;
    }

    @Override // defpackage.id3
    public final boolean j() {
        return this.i.b;
    }

    @Override // defpackage.id3
    public final IIgniteServiceAPI k() {
        return this.j;
    }

    @Override // defpackage.id3
    public final void l() {
        b();
    }

    public final void m() {
        if (a()) {
            String str = this.f;
            String str2 = this.g;
            if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2) || this.b) {
                return;
            }
            if ((f() || !this.a) && this.j != null) {
                try {
                    this.b = true;
                    this.k.putInt("sdkFlowTypeKey", 1);
                    this.j.authenticate(this.f, this.g, this.k, this.m);
                } catch (RemoteException e) {
                    this.b = false;
                    tf3.a(zj3.ONE_DT_AUTHENTICATION_ERROR, e);
                    sd3.b("%s: startAuthenticationProcess: unable to start authentication : %s", "IgniteAuthenticationComponent", e.toString());
                }
            }
        }
    }

    @Override // defpackage.qd3
    public final void onCredentialsRequestFailed(String str) {
        sd3.b("%s: onCredentialsRequestFailed: %s", "IgniteAuthenticationComponent", str);
        b(str);
    }

    @Override // defpackage.qd3
    public final void onCredentialsRequestSuccess(String str, String str2) {
        this.f = str;
        this.g = str2;
        m();
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        sd3.a("%s : onIgniteConnected", "IgniteAuthenticationComponent");
        this.j = IIgniteServiceAPI.Stub.asInterface(iBinder);
        this.d = true;
        oi3.a.execute(new ji3(this, new mk3(this, componentName, iBinder)));
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        sd3.a("%sonServiceDisconnected", "IgniteAuthenticationComponent");
        this.d = false;
        this.a = false;
        this.c = 0L;
        b("Service : " + (componentName != null ? componentName.getClassName() : "Ignite") + " disconnected");
    }

    @Override // defpackage.id3
    public final String e() {
        return this.p;
    }

    @Override // defpackage.id3
    public final void a(String str) {
        sd3.b("%s : onAuthenticationFailed : %s", "IgniteAuthenticationComponent", str);
        this.b = false;
        id3 id3Var = this.n;
        if (id3Var != null) {
            id3Var.a(str);
        }
    }

    @Override // defpackage.id3
    public final void a(id3 id3Var) {
        this.o = id3Var;
    }

    @Override // defpackage.id3
    public final void b(id3 id3Var) {
        this.n = id3Var;
    }

    @Override // defpackage.id3
    public final void b(String str) {
        sd3.b("%s : onIgniteFailedToConnect : %s", "IgniteAuthenticationComponent", str);
        id3 id3Var = this.o;
        if (id3Var != null) {
            id3Var.b(str);
        }
    }

    @Override // defpackage.id3
    public final boolean c() {
        return f() || !a();
    }
}
