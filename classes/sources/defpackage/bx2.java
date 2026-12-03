package defpackage;

import android.content.Context;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public class bx2 {
    public static bx2 e;
    public yk a;
    public al b;
    public dk1 c;
    public zq2 d;

    public bx2(Context context, ou2 ou2Var) {
        Context applicationContext = context.getApplicationContext();
        this.a = new yk(applicationContext, ou2Var);
        this.b = new al(applicationContext, ou2Var);
        this.c = new dk1(applicationContext, ou2Var);
        this.d = new zq2(applicationContext, ou2Var);
    }

    public static synchronized bx2 c(Context context, ou2 ou2Var) {
        try {
            if (e == null) {
                e = new bx2(context, ou2Var);
            }
        } catch (Throwable th) {
            throw th;
        }
        return e;
    }

    public yk a() {
        return this.a;
    }

    public al b() {
        return this.b;
    }

    public dk1 d() {
        return this.c;
    }

    public zq2 e() {
        return this.d;
    }
}
