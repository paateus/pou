package defpackage;

import android.content.ComponentName;
import android.content.Context;
import android.os.IBinder;
import com.digitalturbine.ignite.cl.aidl.IIgniteServiceAPI;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public abstract class sn3 implements id3 {
    public final id3 a;
    public tj b;

    public sn3(id3 id3Var, tj tjVar) {
        this.a = id3Var;
        this.b = tjVar;
        id3Var.a(this);
        id3Var.b(this);
    }

    @Override // defpackage.id3
    public void a(String str) {
        tj tjVar = this.b;
        if (tjVar != null) {
            tjVar.onIgniteServiceAuthenticationFailed(str);
        }
    }

    @Override // defpackage.id3
    public void b(String str) {
        tj tjVar = this.b;
        if (tjVar != null) {
            tjVar.onIgniteServiceConnectionFailed(str);
        }
    }

    @Override // defpackage.id3
    public void c(String str) {
        tj tjVar = this.b;
        if (tjVar != null) {
            tjVar.onIgniteServiceAuthenticated(str);
        }
    }

    @Override // defpackage.id3
    public String d() {
        return null;
    }

    @Override // defpackage.id3
    public void destroy() {
        this.b = null;
        this.a.destroy();
    }

    @Override // defpackage.id3
    public void e(ComponentName componentName, IBinder iBinder) {
        tj tjVar = this.b;
        if (tjVar != null) {
            tjVar.onIgniteServiceConnected(componentName, iBinder);
        }
    }

    @Override // defpackage.id3
    public boolean f() {
        return this.a.f();
    }

    @Override // defpackage.id3
    public Context g() {
        return this.a.g();
    }

    @Override // defpackage.id3
    public boolean h() {
        return this.a.h();
    }

    @Override // defpackage.id3
    public String i() {
        return null;
    }

    @Override // defpackage.id3
    public boolean j() {
        return false;
    }

    @Override // defpackage.id3
    public IIgniteServiceAPI k() {
        return this.a.k();
    }

    @Override // defpackage.id3
    public void l() {
        this.a.l();
    }

    public void onCredentialsRequestFailed(String str) {
        this.a.onCredentialsRequestFailed(str);
    }

    public void onCredentialsRequestSuccess(String str, String str2) {
        this.a.onCredentialsRequestSuccess(str, str2);
    }

    @Override // android.content.ServiceConnection
    public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        this.a.onServiceConnected(componentName, iBinder);
    }

    @Override // android.content.ServiceConnection
    public void onServiceDisconnected(ComponentName componentName) {
        this.a.onServiceDisconnected(componentName);
    }

    @Override // defpackage.id3
    public boolean a() {
        return this.a.a();
    }

    @Override // defpackage.id3
    public void b() {
        this.a.b();
    }

    @Override // defpackage.id3
    public boolean c() {
        return this.a.c();
    }

    @Override // defpackage.id3
    public final String e() {
        return this.a.e();
    }

    @Override // defpackage.id3
    public final void a(id3 id3Var) {
        this.a.a(id3Var);
    }

    @Override // defpackage.id3
    public final void b(id3 id3Var) {
        this.a.b(id3Var);
    }
}
