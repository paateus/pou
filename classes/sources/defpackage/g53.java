package defpackage;

import androidx.webkit.WebViewFeature;
import java.lang.reflect.InvocationHandler;
import java.util.Objects;
import org.chromium.support_lib_boundary.WebMessageBoundaryInterface;
import org.chromium.support_lib_boundary.WebMessagePayloadBoundaryInterface;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public class g53 implements WebMessageBoundaryInterface {
    public static final String[] b = {WebViewFeature.WEB_MESSAGE_ARRAY_BUFFER};
    public final i53 a;

    public g53(i53 i53Var) {
        this.a = i53Var;
    }

    public static boolean a(int i) {
        return i == 0 || (i == 1 && i63.C.c());
    }

    public static l53[] b(InvocationHandler[] invocationHandlerArr) {
        l53[] l53VarArr = new l53[invocationHandlerArr.length];
        for (int i = 0; i < invocationHandlerArr.length; i++) {
            l53VarArr[i] = new m53(invocationHandlerArr[i]);
        }
        return l53VarArr;
    }

    public static i53 c(WebMessageBoundaryInterface webMessageBoundaryInterface) {
        l53[] l53VarArrB = b(webMessageBoundaryInterface.getPorts());
        if (!i63.C.c()) {
            return new i53(webMessageBoundaryInterface.getData(), l53VarArrB);
        }
        WebMessagePayloadBoundaryInterface webMessagePayloadBoundaryInterface = (WebMessagePayloadBoundaryInterface) dn.a(WebMessagePayloadBoundaryInterface.class, webMessageBoundaryInterface.getMessagePayload());
        int type = webMessagePayloadBoundaryInterface.getType();
        if (type == 0) {
            return new i53(webMessagePayloadBoundaryInterface.getAsString(), l53VarArrB);
        }
        if (type != 1) {
            return null;
        }
        return new i53(webMessagePayloadBoundaryInterface.getAsArrayBuffer(), l53VarArrB);
    }

    @Override // org.chromium.support_lib_boundary.WebMessageBoundaryInterface
    public String getData() {
        return this.a.c();
    }

    @Override // org.chromium.support_lib_boundary.WebMessageBoundaryInterface
    public InvocationHandler getMessagePayload() {
        k53 k53Var;
        int iE = this.a.e();
        if (iE != 0) {
            i53 i53Var = this.a;
            if (iE != 1) {
                zk0.a("Unknown web message payload type: ", i53Var.e());
                return null;
            }
            byte[] bArrB = i53Var.b();
            Objects.requireNonNull(bArrB);
            k53Var = new k53(bArrB);
        } else {
            k53Var = new k53(this.a.c());
        }
        return dn.c(k53Var);
    }

    @Override // org.chromium.support_lib_boundary.WebMessageBoundaryInterface
    public InvocationHandler[] getPorts() {
        l53[] l53VarArrD = this.a.d();
        if (l53VarArrD == null) {
            return null;
        }
        InvocationHandler[] invocationHandlerArr = new InvocationHandler[l53VarArrD.length];
        for (int i = 0; i < l53VarArrD.length; i++) {
            invocationHandlerArr[i] = l53VarArrD[i].b();
        }
        return invocationHandlerArr;
    }

    public String[] getSupportedFeatures() {
        return b;
    }
}
