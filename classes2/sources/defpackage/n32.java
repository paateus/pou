package defpackage;

import defpackage.l32;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public abstract class n32 {
    public static final Object a(Throwable th) {
        th.getClass();
        return new l32.b(th);
    }

    public static final void b(Object obj) throws Throwable {
        if (obj instanceof l32.b) {
            throw ((l32.b) obj).a;
        }
    }
}
