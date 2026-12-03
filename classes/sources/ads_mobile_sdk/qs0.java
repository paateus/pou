package ads_mobile_sdk;

import android.net.Uri;
import android.os.Bundle;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class qs0 {
    public final ls0 a;
    public final o20 b;
    public final ex0 c;

    public qs0(ls0 ls0Var, o20 o20Var, ex0 ex0Var) {
        ls0Var.getClass();
        o20Var.getClass();
        ex0Var.getClass();
        this.a = ls0Var;
        this.b = o20Var;
        this.c = ex0Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(Uri uri, is0 is0Var, Bundle bundle, r10 r10Var) {
        ps0 ps0Var;
        is0 is0Var2;
        qs0 qs0Var;
        Uri.Builder builder;
        Bundle bundle2;
        if (r10Var instanceof ps0) {
            ps0Var = (ps0) r10Var;
            int i = ps0Var.g;
            if ((i & Integer.MIN_VALUE) != 0) {
                ps0Var.g = i - Integer.MIN_VALUE;
            } else {
                ps0Var = new ps0(this, r10Var);
            }
        }
        Object obj = ps0Var.e;
        Object objF = xz0.f();
        int i2 = ps0Var.g;
        if (i2 == 0) {
            n32.b(obj);
            ex0 ex0Var = this.c;
            ex0Var.getClass();
            if (!((Boolean) ex0Var.a("gads:firebase_analytics_integration:enabled", Boolean.TRUE, yr.b)).booleanValue()) {
                return uri;
            }
            Uri.Builder builderBuildUpon = uri.buildUpon();
            builderBuildUpon.getClass();
            String string = builderBuildUpon.build().toString();
            string.getClass();
            if (!es2.R(string, this.c.R(), false, 2, (Object) null)) {
                Uri uriBuild = builderBuildUpon.build();
                uriBuild.getClass();
                return uriBuild;
            }
            ps0Var.a = this;
            is0Var2 = is0Var;
            ps0Var.b = is0Var2;
            ps0Var.c = bundle;
            ps0Var.d = builderBuildUpon;
            ps0Var.g = 1;
            if (a(builderBuildUpon, ps0Var) == objF) {
                return objF;
            }
            qs0Var = this;
            builder = builderBuildUpon;
            bundle2 = bundle;
        } else {
            if (i2 != 1) {
                t72.a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            builder = ps0Var.d;
            Bundle bundle3 = ps0Var.c;
            is0Var2 = ps0Var.b;
            qs0 qs0Var2 = ps0Var.a;
            n32.b(obj);
            qs0Var = qs0Var2;
            bundle2 = bundle3;
        }
        is0 is0Var3 = is0Var2;
        builder.getClass();
        Object objA = qs0Var.a.a("generateEventId");
        String string2 = objA != null ? objA.toString() : null;
        if (string2 == null) {
            Uri uriBuild2 = builder.build();
            uriBuild2.getClass();
            return uriBuild2;
        }
        o20 o20Var = qs0Var.b;
        os0 os0Var = new os0(qs0Var, is0Var3, bundle2, string2, null);
        sb0 sb0Var = sb0.a;
        o20Var.getClass();
        sb0Var.getClass();
        zn.d(o20Var, sb0Var, (s20) null, new ws3(os0Var, null), 2, (Object) null);
        String string3 = builder.build().toString();
        string3.getClass();
        Uri uri2 = Uri.parse(as2.H(string3, qs0Var.c.R(), string2, false, 4, (Object) null));
        uri2.getClass();
        return uri2;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(Uri.Builder builder, r10 r10Var) {
        ns0 ns0Var;
        qs0 qs0Var;
        Uri uri;
        Uri.Builder builder2;
        if (r10Var instanceof ns0) {
            ns0Var = (ns0) r10Var;
            int i = ns0Var.g;
            if ((i & Integer.MIN_VALUE) != 0) {
                ns0Var.g = i - Integer.MIN_VALUE;
            } else {
                ns0Var = new ns0(this, r10Var);
            }
        }
        Object obj = ns0Var.e;
        Object objF = xz0.f();
        int i2 = ns0Var.g;
        if (i2 == 0) {
            n32.b(obj);
            Uri uriBuild = builder.build();
            ls0 ls0Var = this.a;
            ns0Var.a = this;
            ns0Var.b = builder;
            ns0Var.c = builder;
            ns0Var.d = uriBuild;
            ns0Var.g = 1;
            ls0Var.getClass();
            Object objA = ls0.a(ls0Var, ns0Var);
            if (objA == objF) {
                return objF;
            }
            qs0Var = this;
            uri = uriBuild;
            obj = objA;
            builder2 = builder;
        } else {
            if (i2 != 1) {
                t72.a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            uri = ns0Var.d;
            builder = ns0Var.c;
            builder2 = ns0Var.b;
            qs0Var = ns0Var.a;
            n32.b(obj);
        }
        String str = (String) obj;
        if (str != null && uri.getQueryParameter("gmp_app_id") == null) {
            builder.appendQueryParameter("gmp_app_id", str);
        }
        Object objA2 = qs0Var.a.a("getAppInstanceId");
        String string = objA2 != null ? objA2.toString() : null;
        if (string != null && uri.getQueryParameter("fbs_aiid") == null) {
            builder.appendQueryParameter("fbs_aiid", string);
        }
        return builder2;
    }
}
