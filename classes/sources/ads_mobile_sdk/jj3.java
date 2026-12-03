package ads_mobile_sdk;

import defpackage.re4;
import java.lang.reflect.Method;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public abstract class jj3 implements defpackage.zi3 {
    public final String a;
    public final String b;
    public final re4 c;
    public final zs d;
    public final qr3 e;

    public jj3(String str, String str2, zs zsVar, re4 re4Var, qr3 qr3Var) {
        this.a = str;
        this.b = str2;
        this.d = zsVar;
        this.c = re4Var;
        this.e = qr3Var;
    }

    public abstract void a(Method method, zs zsVar);

    @Override // java.util.concurrent.Callable
    public final Object call() {
        try {
            this.e.b();
            Method methodA = ((zw1) this.c).a(this.a, this.b);
            if (methodA != null) {
                a(methodA, this.d);
            }
            this.e.a();
            return null;
        } catch (Throwable th) {
            try {
                this.e.a(th);
                throw th;
            } catch (Throwable th2) {
                this.e.a();
                throw th2;
            }
        }
    }
}
