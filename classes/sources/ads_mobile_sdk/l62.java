package ads_mobile_sdk;

import android.widget.FrameLayout;
import android.widget.ImageView;
import defpackage.og4;
import java.util.Map;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class l62 implements og4 {
    public final ex0 a;
    public final j12 b;
    public final j53 c;
    public final js1 d;

    public l62(ex0 ex0Var, j12 j12Var, j53 j53Var) {
        ex0Var.getClass();
        j12Var.getClass();
        j53Var.getClass();
        this.a = ex0Var;
        this.b = j12Var;
        this.c = j53Var;
        this.d = new js1();
    }

    public final j03 f() {
        FrameLayout frameLayoutC;
        if (this.c != j53.g && this.d.b() && (frameLayoutC = ((p32) ((defpackage.m14) this.d.a("The backing field has not yet been initialized."))).c()) != null) {
            ex0 ex0Var = this.a;
            ex0Var.getClass();
            if (((Boolean) ex0Var.a("gads:nas_interaction_ping_enabled_decagon", Boolean.FALSE, yr.b)).booleanValue()) {
                Map mapB = ((p32) ((defpackage.m14) this.d.a("The backing field has not yet been initialized."))).b();
                ImageView.ScaleType scaleTypeE = ((p32) ((defpackage.m14) this.d.a("The backing field has not yet been initialized."))).e();
                if (scaleTypeE == null) {
                    scaleTypeE = t32.i;
                }
                j12 j12Var = this.b;
                j12Var.getClass();
                mapB.getClass();
                scaleTypeE.getClass();
                if (!j12Var.b.getAndSet(true)) {
                    j12Var.b(frameLayoutC, scaleTypeE, mapB);
                }
            }
        }
        return j03.a;
    }
}
