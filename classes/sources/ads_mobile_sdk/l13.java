package ads_mobile_sdk;

import android.net.Uri;
import android.os.Bundle;
import com.google.android.gms.ads.RequestConfiguration;
import com.google.android.gms.ads.mediation.admob.AdMobAdapter;
import com.google.android.libraries.ads.mobile.sdk.common.AdRequest;
import com.google.android.libraries.ads.mobile.sdk.common.BaseRequest;
import com.google.android.libraries.ads.mobile.sdk.internal.common.ParentAdConfig;
import com.google.android.libraries.ads.mobile.sdk.internal.common.ParentCommonConfig;
import com.google.android.libraries.ads.mobile.sdk.rewarded.RewardItem;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public abstract class l13 extends n2 {
    public String l;
    public final m13 m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l13(ks3 ks3Var, BaseRequest baseRequest, j53 j53Var, long j, int i, i2 i2Var, zy zyVar, ec3 ec3Var, String str, eo2 eo2Var) {
        super(ks3Var, baseRequest, j53Var, j, i, i2Var, zyVar, ec3Var, str, eo2Var);
        ks3Var.getClass();
        baseRequest.getClass();
        j53Var.getClass();
        i2Var.getClass();
        zyVar.getClass();
        ec3Var.getClass();
        str.getClass();
        eo2Var.getClass();
        this.m = new m13();
    }

    public final AdRequest a(Bundle bundle, Map map) {
        bundle.getClass();
        map.getClass();
        String str = this.l;
        if (str == null) {
            vz0.l("innerAdUnitId");
            str = null;
        }
        return new com.google.android.libraries.ads.mobile.sdk.common.b(str, bundle, map, this.b).a();
    }

    @Override // defpackage.vt3
    public final boolean b() {
        ds1 ds1Var = ds1.a;
        return ds1.a(this.f.c, "pubid", RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED).length() > 0;
    }

    public final Bundle g() {
        AdMobAdapter adMobAdapter = new AdMobAdapter();
        Bundle bundleQ = this.b.q(AdMobAdapter.class);
        ds1 ds1Var = ds1.a;
        return adMobAdapter.buildExtrasBundle(bundleQ, ds1.b(this.f.c));
    }

    public final void h() {
        m13 m13Var = this.m;
        String str = this.l;
        if (str == null) {
            vz0.l("innerAdUnitId");
            str = null;
        }
        String str2 = str;
        i2 i2Var = this.f;
        String str3 = i2Var.h;
        List list = i2Var.v;
        ArrayList arrayList = new ArrayList(uv.w(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            String string = ((Uri) it.next()).toString();
            string.getClass();
            arrayList.add(string);
        }
        List list2 = this.f.I;
        ArrayList arrayList2 = new ArrayList(uv.w(list2, 10));
        Iterator it2 = list2.iterator();
        while (it2.hasNext()) {
            String string2 = ((Uri) it2.next()).toString();
            string2.getClass();
            arrayList2.add(string2);
        }
        List list3 = this.f.R;
        ArrayList arrayList3 = new ArrayList(uv.w(list3, 10));
        Iterator it3 = list3.iterator();
        while (it3.hasNext()) {
            String string3 = ((Uri) it3.next()).toString();
            string3.getClass();
            arrayList3.add(string3);
        }
        List list4 = this.f.D;
        ArrayList arrayList4 = new ArrayList(uv.w(list4, 10));
        Iterator it4 = list4.iterator();
        while (it4.hasNext()) {
            String string4 = ((Uri) it4.next()).toString();
            string4.getClass();
            arrayList4.add(string4);
        }
        List list5 = this.f.k0;
        ArrayList arrayList5 = new ArrayList(uv.w(list5, 10));
        Iterator it5 = list5.iterator();
        while (it5.hasNext()) {
            String string5 = ((Uri) it5.next()).toString();
            string5.getClass();
            arrayList5.add(string5);
        }
        List list6 = this.f.g0;
        ArrayList arrayList6 = new ArrayList(uv.w(list6, 10));
        Iterator it6 = list6.iterator();
        while (it6.hasNext()) {
            String string6 = ((Uri) it6.next()).toString();
            string6.getClass();
            arrayList6.add(string6);
        }
        List list7 = this.f.j0;
        ArrayList arrayList7 = new ArrayList(uv.w(list7, 10));
        Iterator it7 = list7.iterator();
        while (it7.hasNext()) {
            String string7 = ((Uri) it7.next()).toString();
            string7.getClass();
            arrayList7.add(string7);
        }
        i2 i2Var2 = this.f;
        ParentAdConfig parentAdConfig = new ParentAdConfig(str2, str3, arrayList, arrayList2, arrayList3, arrayList4, arrayList5, arrayList6, arrayList7, i2Var2.M, i2Var2.Z, i2Var2.p0, tv.l(), i2Var2.a0);
        RewardItem rewardItem = this.f.l0;
        if (rewardItem != null) {
            parentAdConfig.m = sv.e(defpackage.go.a(xx2.a("rb_amount", Integer.valueOf(rewardItem.getAmount())), xx2.a("rb_type", rewardItem.getType())));
        }
        m13Var.a = parentAdConfig;
        m13 m13Var2 = this.m;
        List list8 = this.g.m;
        ArrayList arrayList8 = new ArrayList(uv.w(list8, 10));
        Iterator it8 = list8.iterator();
        while (it8.hasNext()) {
            String string8 = ((Uri) it8.next()).toString();
            string8.getClass();
            arrayList8.add(string8);
        }
        long jA = s80.A(this.g.n);
        zy zyVar = this.g;
        m13Var2.b = new ParentCommonConfig(arrayList8, jA, zyVar.h, zyVar.q);
    }
}
