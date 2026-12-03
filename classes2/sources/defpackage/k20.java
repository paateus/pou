package defpackage;

import java.util.Iterator;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public abstract class k20 {
    public static final void a(a20 a20Var, Throwable th) {
        Iterator it = j20.a().iterator();
        while (it.hasNext()) {
            try {
                ((i20) it.next()).handleException(a20Var, th);
            } catch (Throwable th2) {
                j20.b(l20.b(th, th2));
            }
        }
        try {
            xc0.a(th, new i60(a20Var));
        } catch (Throwable unused) {
        }
        j20.b(th);
    }
}
