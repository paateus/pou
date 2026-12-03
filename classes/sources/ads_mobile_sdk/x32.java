package ads_mobile_sdk;

import android.widget.FrameLayout;
import android.widget.ImageView;
import defpackage.fd4;
import java.util.Map;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class x32 implements fd4 {
    public final j12 a;
    public final js1 b;

    public x32(j12 j12Var) {
        j12Var.getClass();
        this.a = j12Var;
        this.b = new js1();
    }

    @Override // defpackage.fd4
    public final Object b(boolean z, r10 r10Var) {
        FrameLayout frameLayoutC;
        if (z && this.b.b() && (frameLayoutC = ((p32) ((defpackage.m14) this.b.a("The backing field has not yet been initialized."))).c()) != null) {
            Map mapB = ((p32) ((defpackage.m14) this.b.a("The backing field has not yet been initialized."))).b();
            ImageView.ScaleType scaleTypeE = ((p32) ((defpackage.m14) this.b.a("The backing field has not yet been initialized."))).e();
            if (scaleTypeE == null) {
                scaleTypeE = t32.i;
            }
            j12 j12Var = this.a;
            j12Var.getClass();
            mapB.getClass();
            scaleTypeE.getClass();
            if (!j12Var.a.getAndSet(true)) {
                j12Var.a(frameLayoutC, scaleTypeE, mapB);
            }
        }
        return j03.a;
    }
}
