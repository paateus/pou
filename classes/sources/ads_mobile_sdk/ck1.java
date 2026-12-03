package ads_mobile_sdk;

import android.view.View;
import com.google.android.libraries.ads.mobile.sdk.banner.AdSize;
import com.google.android.libraries.ads.mobile.sdk.common.BaseRequest;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Optional;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class ck1 extends ci1 {
    public final View n;
    public final defpackage.xo3 o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ck1(View view, String str, i2 i2Var, zy zyVar, ks3 ks3Var, Optional optional, v3 v3Var, fm0 fm0Var, bn2 bn2Var, s93 s93Var, eo2 eo2Var, defpackage.xo3 xo3Var, BaseRequest baseRequest) {
        super(str, i2Var, zyVar, ks3Var, optional, v3Var, fm0Var, bn2Var, s93Var, eo2Var, baseRequest);
        view.getClass();
        str.getClass();
        i2Var.getClass();
        zyVar.getClass();
        ks3Var.getClass();
        optional.getClass();
        v3Var.getClass();
        fm0Var.getClass();
        bn2Var.getClass();
        s93Var.getClass();
        eo2Var.getClass();
        xo3Var.getClass();
        baseRequest.getClass();
        this.n = view;
        this.o = xo3Var;
    }

    public final AdSize m() {
        if (b().s0) {
            List list = b().b0;
            if (!(list instanceof Collection) || !list.isEmpty()) {
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    if (es2.R((String) it.next(), "FirstParty", false, 2, (Object) null)) {
                    }
                }
            }
            return new AdSize(this.n.getWidth(), this.n.getHeight());
        }
        p2 p2Var = !b().y.isEmpty() ? (p2) b().y.get(0) : (p2) b().g.get(0);
        return p2Var.c ? AdSize.m : new AdSize(p2Var.a, p2Var.b);
    }

    public final defpackage.xo3 n() {
        return this.o;
    }

    public final View o() {
        return this.n;
    }
}
