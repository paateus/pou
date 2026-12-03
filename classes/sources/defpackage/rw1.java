package defpackage;

import java.lang.reflect.InvocationHandler;
import org.chromium.support_lib_boundary.PrefetchOperationCallbackBoundaryInterface;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public abstract class rw1 {

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public class a implements PrefetchOperationCallbackBoundaryInterface {
        public final /* synthetic */ in1 a;

        public a(in1 in1Var) {
            this.a = in1Var;
        }

        @Override // org.chromium.support_lib_boundary.PrefetchOperationCallbackBoundaryInterface
        public void onFailure(int i, String str, int i2) {
            in1 in1Var = this.a;
            if (i == 1) {
                in1Var.onError(new qw1(str, i2));
            } else {
                in1Var.onError(new pw1(str));
            }
        }

        @Override // org.chromium.support_lib_boundary.PrefetchOperationCallbackBoundaryInterface
        public void onSuccess() {
            this.a.onResult(null);
        }
    }

    public static InvocationHandler a(in1 in1Var) {
        return dn.c(new a(in1Var));
    }
}
