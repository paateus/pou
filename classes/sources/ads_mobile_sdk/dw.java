package ads_mobile_sdk;

import android.net.Uri;
import android.os.Bundle;
import defpackage.o54;
import java.net.URL;
import java.util.Map;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class dw implements o54 {
    public final rb a;
    public final v3 b;
    public final d63 c;
    public final qs0 d;
    public final i2 e;

    public dw(rb rbVar, v3 v3Var, d63 d63Var, qs0 qs0Var, i2 i2Var) {
        rbVar.getClass();
        v3Var.getClass();
        d63Var.getClass();
        qs0Var.getClass();
        i2Var.getClass();
        this.a = rbVar;
        this.b = v3Var;
        this.c = d63Var;
        this.d = qs0Var;
        this.e = i2Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.o54
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(r31 r31Var, Map map, r10 r10Var) {
        cw cwVar;
        String str;
        dw dwVar;
        r31 r31Var2;
        if (r10Var instanceof cw) {
            cwVar = (cw) r10Var;
            int i = cwVar.f;
            if ((i & Integer.MIN_VALUE) != 0) {
                cwVar.f = i - Integer.MIN_VALUE;
            } else {
                cwVar = new cw(this, r10Var);
            }
        }
        Object objA = cwVar.d;
        Object objF = xz0.f();
        int i2 = cwVar.f;
        if (i2 == 0) {
            n32.b(objA);
            str = (String) map.get("u");
            if (str == null) {
                xs3.a("URL is missing from a click GMSG: " + map, null, 6);
                return j03.a;
            }
            if (as2.A((String) map.get("sc"), "1", false, 2, (Object) null)) {
                v3 v3Var = this.b;
                cwVar.a = this;
                cwVar.b = r31Var;
                cwVar.c = str;
                cwVar.f = 1;
                if (v3Var.o(cwVar) != objF) {
                }
                return objF;
            }
        } else {
            if (i2 != 1) {
                if (i2 != 2) {
                    t72.a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                r31Var2 = cwVar.b;
                dwVar = cwVar.a;
                n32.b(objA);
                try {
                    Uri uriA = dwVar.a.a((Uri) objA, r31Var2);
                    d63 d63Var = dwVar.c;
                    String string = uriA.toString();
                    string.getClass();
                    Uri uri = Uri.parse(new URL(string).toString());
                    uri.getClass();
                    d63.a(d63Var, uri);
                } catch (Exception e) {
                    xs3.a(xs3.a, e);
                }
                return j03.a;
            }
            String str2 = cwVar.c;
            r31Var = cwVar.b;
            dw dwVar2 = cwVar.a;
            n32.b(objA);
            str = str2;
            this = dwVar2;
        }
        qs0 qs0Var = this.d;
        Uri uri2 = Uri.parse(str);
        uri2.getClass();
        is0 is0Var = is0.b;
        Bundle bundle = this.e.q;
        cwVar.a = this;
        cwVar.b = r31Var;
        cwVar.c = null;
        cwVar.f = 2;
        objA = qs0Var.a(uri2, is0Var, bundle, cwVar);
        if (objA != objF) {
            r31 r31Var3 = r31Var;
            dwVar = this;
            r31Var2 = r31Var3;
            Uri uriA2 = dwVar.a.a((Uri) objA, r31Var2);
            d63 d63Var2 = dwVar.c;
            String string2 = uriA2.toString();
            string2.getClass();
            Uri uri3 = Uri.parse(new URL(string2).toString());
            uri3.getClass();
            d63.a(d63Var2, uri3);
            return j03.a;
        }
        return objF;
    }

    @Override // defpackage.o54
    public final u11 g() {
        return u11.GMSG_NAME_CLICK;
    }
}
