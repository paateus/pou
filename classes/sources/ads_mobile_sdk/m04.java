package ads_mobile_sdk;

import defpackage.pu3;
import java.util.Optional;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class m04 implements pu3 {
    public final defpackage.vl3 a;
    public final defpackage.vl3 b;
    public final defpackage.vl3 c;

    public m04(sh0 sh0Var, defpackage.vl3 vl3Var, defpackage.vl3 vl3Var2) {
        this.a = sh0Var;
        this.b = vl3Var;
        this.c = vl3Var2;
    }

    @Override // defpackage.kj3
    public final Object get() {
        return new l04((Optional) this.a.get(), (o20) this.b.get(), (ex0) this.c.get());
    }
}
