package defpackage;

import org.chromium.net.CronetException;
import org.chromium.net.InlineExecutionProhibitedException;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes3.dex */
public abstract class s30 {

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public interface a {
        Object run();
    }

    public static Object a(a aVar, Class cls) throws Exception {
        try {
            return aVar.run();
        } catch (Exception e) {
            if (c(e)) {
                throw e(e);
            }
            if (b(e)) {
                throw d(e);
            }
            if (cls.isInstance(e)) {
                throw e;
            }
            throw e;
        }
    }

    public static boolean b(Exception exc) {
        return q30.a(exc);
    }

    public static boolean c(Exception exc) {
        return k30.a(exc);
    }

    public static CronetException d(Exception exc) {
        if (!b(exc)) {
            throw new IllegalArgumentException("Not an Android Cronet exception", exc);
        }
        if (nb.a(exc)) {
            return new rb(l30.a(exc));
        }
        if (m30.a(exc)) {
            return new ob(n30.a(exc));
        }
        if (o30.a(exc)) {
            return new s7(p30.a(exc));
        }
        if (q30.a(exc)) {
            return new eb(r30.a(exc));
        }
        throw new UnsupportedOperationException("Checked exception translation discrepancy", exc);
    }

    public static RuntimeException e(Exception exc) {
        if (!c(exc)) {
            throw new IllegalArgumentException("Not an Android Cronet exception", exc);
        }
        if (!k30.a(exc)) {
            throw new UnsupportedOperationException("Unchecked exception translation discrepancy", exc);
        }
        InlineExecutionProhibitedException inlineExecutionProhibitedException = new InlineExecutionProhibitedException();
        inlineExecutionProhibitedException.initCause(exc);
        return inlineExecutionProhibitedException;
    }
}
