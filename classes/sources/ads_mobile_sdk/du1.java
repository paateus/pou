package ads_mobile_sdk;

import android.content.Context;
import android.net.Uri;
import com.google.android.gms.ads.RequestConfiguration;
import defpackage.l74;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class du1 {
    public final Context a;
    public final String b;
    public final g30 c;
    public final o21 d;
    public final ex0 e;

    public du1(Context context, String str, g30 g30Var, o21 o21Var, ex0 ex0Var) {
        context.getClass();
        str.getClass();
        g30Var.getClass();
        o21Var.getClass();
        ex0Var.getClass();
        this.a = context;
        this.b = str;
        this.c = g30Var;
        this.d = o21Var;
        this.e = ex0Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x001d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(Uri uri, ec3 ec3Var, i2 i2Var, Integer num, String str, s80 s80Var, String str2, eo2 eo2Var, w91 w91Var, t91 t91Var, String str3, String str4, r10 r10Var) {
        cu1 cu1Var;
        ir irVar;
        String str5;
        String str6;
        String string;
        Uri uri2;
        Object obj;
        s80 s80Var2;
        du1 du1Var;
        i2 i2Var2;
        String str7;
        String str8;
        String str9;
        String string2;
        String string3;
        String string4;
        String str10;
        String string5;
        if (r10Var instanceof cu1) {
            cu1Var = (cu1) r10Var;
            int i = cu1Var.j;
            if ((i & Integer.MIN_VALUE) != 0) {
                cu1Var.j = i - Integer.MIN_VALUE;
            } else {
                cu1Var = new cu1(this, r10Var);
            }
        }
        Object obj2 = cu1Var.h;
        Object objF = xz0.f();
        int i2 = cu1Var.j;
        String str11 = RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED;
        if (i2 == 0) {
            n32.b(obj2);
            String string6 = uri.toString();
            string6.getClass();
            ex0 ex0Var = this.e;
            ex0Var.getClass();
            Boolean bool = Boolean.TRUE;
            ir irVar2 = yr.b;
            if (((Boolean) ex0Var.a("gads:app_status_logging_for_presentation:enabled", bool, irVar2)).booleanValue()) {
                irVar = irVar2;
                string6 = as2.H(string6, "@gw_aps@", l74.a(this.a) ? "1" : "0", false, 4, (Object) null);
            } else {
                irVar = irVar2;
            }
            String strH = string6;
            ex0 ex0Var2 = this.e;
            ex0Var2.getClass();
            if (((Boolean) ex0Var2.a("gads:enable_placement_id:enabled", bool, irVar)).booleanValue()) {
                strH = (eo2Var == null || eo2Var.a.get() <= 0) ? as2.H(strH, "@gw_placement_id@", RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED, false, 4, (Object) null) : as2.H(strH, "@gw_placement_id@", String.valueOf(eo2Var.a.get()), false, 4, (Object) null);
            }
            String strH2 = strH;
            ex0 ex0Var3 = this.e;
            ex0Var3.getClass();
            if (((Boolean) ex0Var3.a("gads:enable_impression_sequence:enabled", Boolean.FALSE, irVar)).booleanValue() && w91Var != null) {
                Integer num2 = w91Var.a;
                String strH3 = as2.H(strH2, "@gw_is@", (num2 == null || (string4 = num2.toString()) == null) ? RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED : string4, false, 4, (Object) null);
                Integer num3 = w91Var.b;
                String strH4 = as2.H(strH3, "@gw_fis@", (num3 == null || (string3 = num3.toString()) == null) ? RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED : string3, false, 4, (Object) null);
                Integer num4 = w91Var.c;
                strH2 = as2.H(strH4, "@gw_sfis@", (num4 == null || (string2 = num4.toString()) == null) ? RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED : string2, false, 4, (Object) null);
            }
            String strH5 = strH2;
            ex0 ex0Var4 = this.e;
            ex0Var4.getClass();
            if (((Boolean) ex0Var4.a("gads:enable_impression_data:enabled", bool, irVar)).booleanValue()) {
                String strA = t91Var != null ? t91Var.a() : null;
                strH5 = as2.H(strH5, "@gw_subpn@", strA == null ? RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED : strA, false, 4, (Object) null);
            }
            String strH6 = as2.H(as2.H(strH5, "@pclmd@", str3 == null ? RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED : str3, false, 4, (Object) null), "@label@", str4 == null ? RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED : str4, false, 4, (Object) null);
            String strS = ec3Var.a.a.s();
            if (strS == null) {
                strS = RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED;
            }
            String strH7 = as2.H(strH6, "@gw_adlocid@", strS, false, 4, (Object) null);
            if (i2Var == null || (str5 = i2Var.G) == null) {
                str5 = RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED;
            }
            String strH8 = as2.H(as2.H(as2.H(strH7, "@gw_adnetid@", str5, false, 4, (Object) null), "@gw_adnetrefresh@", "0", false, 4, (Object) null), "@gw_adnetstatus@", String.valueOf(str), false, 4, (Object) null);
            if (i2Var == null || (str6 = i2Var.n) == null) {
                str6 = RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED;
            }
            String strH9 = as2.H(as2.H(strH8, "@gw_allocid@", str6, false, 4, (Object) null), "@gw_sdkver@", this.b, false, 4, (Object) null);
            if (num == null || (string = num.toString()) == null) {
                string = RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED;
            }
            String strH10 = as2.H(strH9, "@gw_seqnum@", string, false, 4, (Object) null);
            g30 g30Var = this.c;
            cu1Var.a = this;
            uri2 = uri;
            cu1Var.b = uri2;
            cu1Var.c = i2Var;
            cu1Var.d = s80Var;
            cu1Var.e = str2;
            cu1Var.f = strH10;
            cu1Var.g = "@gw_sessid@";
            cu1Var.j = 1;
            g30Var.getClass();
            Object objI = g30.i(g30Var, cu1Var);
            if (objI == objF) {
                return objF;
            }
            obj = objI;
            s80Var2 = s80Var;
            du1Var = this;
            i2Var2 = i2Var;
            str7 = strH10;
            str8 = str2;
            str9 = "@gw_sessid@";
        } else {
            if (i2 != 1) {
                t72.a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            str9 = cu1Var.g;
            str7 = cu1Var.f;
            str8 = cu1Var.e;
            s80Var2 = cu1Var.d;
            i2Var2 = cu1Var.c;
            Uri uri3 = cu1Var.b;
            du1Var = cu1Var.a;
            n32.b(obj2);
            obj = obj2;
            uri2 = uri3;
        }
        String str12 = (String) obj;
        if (str12 == null) {
            str12 = RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED;
        }
        String strEncode = Uri.encode(str12);
        strEncode.getClass();
        String strH11 = as2.H(str7, str9, strEncode, false, 4, (Object) null);
        if (i2Var2 == null || (str10 = i2Var2.Y) == null) {
            str10 = RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED;
        }
        String strEncode2 = Uri.encode(str10);
        strEncode2.getClass();
        String strH12 = as2.H(strH11, "@gw_qdata@", strEncode2, false, 4, (Object) null);
        if (s80Var2 != null && (string5 = fn.d(s80.y(s80Var2.W())).toString()) != null) {
            str11 = string5;
        }
        Uri uri4 = Uri.parse(as2.H(strH12, "@gw_ttr@", str11, false, 4, (Object) null));
        if (es2.f0(str8) || !du1Var.d.b(uri2)) {
            return uri4;
        }
        defpackage.wx3 wx3Var = o21.f;
        return defpackage.wx3.b(uri4, str8);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:17:0x00a4  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0102  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /* JADX WARN: Type inference failed for: r2v8, types: [java.util.Collection] */
    /* JADX WARN: Type inference failed for: r6v8, types: [java.util.Collection] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:20:0x00df -> B:21:0x00ef). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(List list, ec3 ec3Var, i2 i2Var, Integer num, String str, s80 s80Var, String str2, eo2 eo2Var, w91 w91Var, t91 t91Var, String str3, String str4, r10 r10Var) {
        bu1 bu1Var;
        du1 du1Var;
        ec3 ec3Var2;
        i2 i2Var2;
        Integer num2;
        String str5;
        s80 s80Var2;
        String str6;
        eo2 eo2Var2;
        w91 w91Var2;
        t91 t91Var2;
        du1 du1Var2;
        Iterator it;
        ArrayList arrayList;
        bu1 bu1Var2;
        String str7;
        String str8;
        if (r10Var instanceof bu1) {
            bu1Var = (bu1) r10Var;
            int i = bu1Var.r;
            if ((i & Integer.MIN_VALUE) != 0) {
                bu1Var.r = i - Integer.MIN_VALUE;
                du1Var = this;
            } else {
                du1Var = this;
                bu1Var = new bu1(du1Var, r10Var);
            }
        }
        Object obj = bu1Var.p;
        Object objF = xz0.f();
        int i2 = bu1Var.r;
        if (i2 == 0) {
            n32.b(obj);
            ArrayList arrayList2 = new ArrayList(uv.w(list, 10));
            ec3Var2 = ec3Var;
            i2Var2 = i2Var;
            num2 = num;
            str5 = str;
            s80Var2 = s80Var;
            str6 = str2;
            eo2Var2 = eo2Var;
            w91Var2 = w91Var;
            t91Var2 = t91Var;
            du1Var2 = du1Var;
            it = list.iterator();
            arrayList = arrayList2;
            bu1Var2 = bu1Var;
            str7 = str3;
            str8 = str4;
            if (it.hasNext()) {
            }
        } else {
            if (i2 != 1) {
                t72.a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ?? r2 = bu1Var.o;
            Iterator it2 = bu1Var.n;
            ?? r6 = bu1Var.m;
            String str9 = bu1Var.l;
            String str10 = bu1Var.k;
            t91 t91Var3 = bu1Var.j;
            w91 w91Var3 = bu1Var.i;
            eo2 eo2Var3 = bu1Var.h;
            str6 = bu1Var.g;
            s80 s80Var3 = bu1Var.f;
            String str11 = bu1Var.e;
            Integer num3 = bu1Var.d;
            i2 i2Var3 = bu1Var.c;
            ec3 ec3Var3 = bu1Var.b;
            du1 du1Var3 = bu1Var.a;
            n32.b(obj);
            eo2Var2 = eo2Var3;
            s80Var2 = s80Var3;
            bu1 bu1Var3 = bu1Var;
            str8 = str9;
            t91 t91Var4 = t91Var3;
            ec3 ec3Var4 = ec3Var3;
            Iterator it3 = it2;
            arrayList = r2;
            Object objA = obj;
            w91 w91Var4 = w91Var3;
            i2 i2Var4 = i2Var3;
            du1Var2 = du1Var3;
            ArrayList arrayList3 = r6;
            arrayList.add((Uri) objA);
            arrayList = arrayList3;
            it = it3;
            str7 = str10;
            ec3Var2 = ec3Var4;
            i2Var2 = i2Var4;
            str5 = str11;
            num2 = num3;
            w91Var2 = w91Var4;
            t91Var2 = t91Var4;
            bu1Var2 = bu1Var3;
            if (it.hasNext()) {
                Uri uri = (Uri) it.next();
                bu1Var2.a = du1Var2;
                bu1Var2.b = ec3Var2;
                bu1Var2.c = i2Var2;
                bu1Var2.d = num2;
                bu1Var2.e = str5;
                bu1Var2.f = s80Var2;
                bu1Var2.g = str6;
                bu1Var2.h = eo2Var2;
                bu1Var2.i = w91Var2;
                bu1Var2.j = t91Var2;
                bu1Var2.k = str7;
                bu1Var2.l = str8;
                bu1Var2.m = arrayList;
                bu1Var2.n = it;
                bu1Var2.o = arrayList;
                String str12 = str7;
                bu1Var2.r = 1;
                String str13 = str8;
                Iterator it4 = it;
                bu1Var3 = bu1Var2;
                objA = du1Var2.a(uri, ec3Var2, i2Var2, num2, str5, s80Var2, str6, eo2Var2, w91Var2, t91Var2, str12, str13, (r10) bu1Var3);
                if (objA == objF) {
                    return objF;
                }
                ec3 ec3Var5 = ec3Var2;
                it3 = it4;
                str8 = str13;
                t91Var4 = t91Var2;
                num3 = num2;
                ec3Var4 = ec3Var5;
                String str14 = str5;
                i2Var4 = i2Var2;
                str10 = str12;
                w91Var4 = w91Var2;
                str11 = str14;
                arrayList3 = arrayList;
                arrayList.add((Uri) objA);
                arrayList = arrayList3;
                it = it3;
                str7 = str10;
                ec3Var2 = ec3Var4;
                i2Var2 = i2Var4;
                str5 = str11;
                num2 = num3;
                w91Var2 = w91Var4;
                t91Var2 = t91Var4;
                bu1Var2 = bu1Var3;
                if (it.hasNext()) {
                    return arrayList;
                }
            }
        }
    }
}
