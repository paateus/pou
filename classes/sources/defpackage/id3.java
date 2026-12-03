package defpackage;

import android.content.ComponentName;
import android.content.Context;
import android.content.ServiceConnection;
import android.os.IBinder;
import com.digitalturbine.ignite.cl.aidl.IIgniteServiceAPI;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public interface id3 extends ServiceConnection, qd3 {
    void a(id3 id3Var);

    void a(String str);

    boolean a();

    void b();

    void b(id3 id3Var);

    void b(String str);

    void c(String str);

    boolean c();

    String d();

    void destroy();

    String e();

    void e(ComponentName componentName, IBinder iBinder);

    boolean f();

    Context g();

    boolean h();

    String i();

    boolean j();

    IIgniteServiceAPI k();

    void l();
}
