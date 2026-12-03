package ads_mobile_sdk;

import android.content.Context;
import defpackage.pu3;
import java.io.File;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class ga implements pu3 {
    public final defpackage.vl3 a;

    public ga(vh1 vh1Var) {
        this.a = vh1Var;
    }

    @Override // defpackage.kj3
    public final Object get() {
        return (File) defpackage.xv3.c(((Context) this.a.get()).getDir("yqzdkcache", 0));
    }
}
