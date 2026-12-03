package ads_mobile_sdk;

import java.lang.Thread;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class vr3 implements Thread.UncaughtExceptionHandler {
    public final /* synthetic */ as3 a;
    public final /* synthetic */ Thread.UncaughtExceptionHandler b;

    public vr3(as3 as3Var, Thread.UncaughtExceptionHandler uncaughtExceptionHandler) {
        this.a = as3Var;
        this.b = uncaughtExceptionHandler;
    }

    @Override // java.lang.Thread.UncaughtExceptionHandler
    public final void uncaughtException(Thread thread, Throwable th) {
        Thread.UncaughtExceptionHandler uncaughtExceptionHandler;
        thread.getClass();
        th.getClass();
        try {
            this.a.a(th);
            uncaughtExceptionHandler = this.b;
            if (uncaughtExceptionHandler == null) {
                return;
            }
        } catch (Throwable unused) {
            uncaughtExceptionHandler = this.b;
            if (uncaughtExceptionHandler == null) {
                return;
            }
        }
        uncaughtExceptionHandler.uncaughtException(thread, th);
    }
}
