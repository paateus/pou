package defpackage;

import java.lang.reflect.InvocationHandler;
import org.chromium.support_lib_boundary.ScriptHandlerBoundaryInterface;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public class h72 implements g72 {
    public final ScriptHandlerBoundaryInterface a;

    public h72(ScriptHandlerBoundaryInterface scriptHandlerBoundaryInterface) {
        this.a = scriptHandlerBoundaryInterface;
    }

    public static h72 a(InvocationHandler invocationHandler) {
        return new h72((ScriptHandlerBoundaryInterface) dn.a(ScriptHandlerBoundaryInterface.class, invocationHandler));
    }
}
