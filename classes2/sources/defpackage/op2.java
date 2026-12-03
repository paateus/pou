package defpackage;

import defpackage.l32;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public abstract class op2 {
    public static final StackTraceElement a = new qj().a();
    public static final String b;
    public static final String c;

    static {
        Object objB;
        Object objB2;
        try {
            l32.a aVar = l32.b;
            objB = l32.b(ok.class.getCanonicalName());
        } catch (Throwable th) {
            l32.a aVar2 = l32.b;
            objB = l32.b(n32.a(th));
        }
        if (l32.e(objB) != null) {
            objB = "kotlin.coroutines.jvm.internal.BaseContinuationImpl";
        }
        b = (String) objB;
        try {
            objB2 = l32.b(op2.class.getCanonicalName());
        } catch (Throwable th2) {
            l32.a aVar3 = l32.b;
            objB2 = l32.b(n32.a(th2));
        }
        if (l32.e(objB2) != null) {
            objB2 = "kotlinx.coroutines.internal.StackTraceRecoveryKt";
        }
        c = (String) objB2;
    }

    public static final Throwable a(Throwable th) {
        return th;
    }
}
