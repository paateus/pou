package ads_mobile_sdk;

import defpackage.d94;
import defpackage.z94;
import java.util.List;
import java.util.UUID;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class g83 {
    public final f0 a;
    public final z94 b;
    public final d94 c;

    public g83(f0 f0Var, z94 z94Var, d94 d94Var) {
        f0Var.getClass();
        z94Var.getClass();
        d94Var.getClass();
        this.a = f0Var;
        this.b = z94Var;
        this.c = d94Var;
    }

    public static tu2 a(g83 g83Var, s11 s11Var, List list, ks3 ks3Var) {
        g83Var.getClass();
        s11Var.getClass();
        list.getClass();
        ks3Var.getClass();
        d94 d94Var = g83Var.c;
        z94 z94Var = g83Var.b;
        s11Var.getClass();
        list.getClass();
        ks3Var.getClass();
        d94Var.getClass();
        z94Var.getClass();
        su2 su2Var = new su2();
        UUID uuidRandomUUID = UUID.randomUUID();
        uuidRandomUUID.getClass();
        tu2 tu2Var = new tu2(s11Var, list, uuidRandomUUID, ks3Var, su2Var, d94Var, z94Var, 0, null, true, 1280);
        su2Var.a.set(tu2Var);
        hs3.a(hs3.b(), null);
        hs3.a(hs3.b(), tu2Var);
        tu2Var.k.x = g83Var.a.i() ? w11.PROCESS_STATE_BACKGROUND : w11.PROCESS_STATE_FOREGROUND;
        return tu2Var;
    }
}
