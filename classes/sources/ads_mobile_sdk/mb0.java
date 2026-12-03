package ads_mobile_sdk;

import android.content.Context;
import android.net.Uri;
import android.os.Build;
import android.os.SystemClock;
import defpackage.d94;
import defpackage.ng1;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class mb0 {
    public final o20 a;
    public final ex0 b;
    public final d94 c;
    public final d63 d;
    public final ng1 e;
    public final Map f;
    public final ArrayList g;
    public final LinkedHashMap h;

    public mb0(o20 o20Var, Context context, ex0 ex0Var, d94 d94Var, d63 d63Var, j53 j53Var, an0 an0Var, zy zyVar) {
        o20Var.getClass();
        context.getClass();
        ex0Var.getClass();
        d94Var.getClass();
        d63Var.getClass();
        j53Var.getClass();
        an0Var.getClass();
        zyVar.getClass();
        this.a = o20Var;
        this.b = ex0Var;
        this.c = d94Var;
        this.d = d63Var;
        this.e = tg1.b(false, 1, (Object) null);
        this.f = dc1.n(new defpackage.lo1[]{xx2.a("ad_format", j53Var.d()), xx2.a("api_v", String.valueOf(Build.VERSION.SDK_INT)), xx2.a("app", context.getPackageName()), xx2.a("s", "gmob_sdk"), xx2.a("v", "3"), xx2.a("device", defpackage.tn3.b()), xx2.a("is_bstar", an0Var.g() ? "1" : "0"), xx2.a("is_lite_sdk", "0"), xx2.a("gqi", zyVar.h), xx2.a("os", Build.VERSION.RELEASE)});
        this.g = new ArrayList();
        this.h = new LinkedHashMap();
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(r10 r10Var) {
        ib0 ib0Var;
        ng1 ng1Var;
        mb0 mb0Var = this;
        if (r10Var instanceof ib0) {
            ib0Var = (ib0) r10Var;
            int i = ib0Var.e;
            if ((i & Integer.MIN_VALUE) != 0) {
                ib0Var.e = i - Integer.MIN_VALUE;
            } else {
                ib0Var = new ib0(mb0Var, r10Var);
            }
        }
        Object obj = ib0Var.c;
        Object objF = xz0.f();
        int i2 = ib0Var.e;
        if (i2 == 0) {
            n32.b(obj);
            ng1Var = mb0Var.e;
            ib0Var.a = mb0Var;
            ib0Var.b = ng1Var;
            ib0Var.e = 1;
            if (ng1Var.c(null, ib0Var) == objF) {
                return objF;
            }
        } else {
            if (i2 != 1) {
                t72.a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ng1 ng1Var2 = ib0Var.b;
            mb0 mb0Var2 = ib0Var.a;
            n32.b(obj);
            ng1Var = ng1Var2;
            mb0Var = mb0Var2;
        }
        try {
            defpackage.lo1 lo1Var = new defpackage.lo1(bw.v0(mb0Var.g), dc1.v(mb0Var.f));
            ng1Var.b(null);
            List<eb0> list = (List) lo1Var.a();
            Map map = (Map) lo1Var.b();
            String strC0 = bw.c0(list, ",", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, jb0.a, 30, (Object) null);
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (eb0 eb0Var : list) {
                Long lD = fn.d(s80.y(eb0Var.b.a()));
                Object arrayList = linkedHashMap.get(lD);
                if (arrayList == null) {
                    arrayList = new ArrayList();
                    linkedHashMap.put(lD, arrayList);
                }
                ((List) arrayList).add(eb0Var.a);
            }
            ArrayList arrayList2 = new ArrayList(linkedHashMap.size());
            for (Map.Entry entry : linkedHashMap.entrySet()) {
                String strC02 = bw.c0((Iterable) entry.getValue(), "+", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (nm0) null, 62, (Object) null);
                defpackage.wx3 wx3Var = o21.f;
                arrayList2.add(strC02 + "." + s80.y(defpackage.wx3.a(mb0Var.c, ((Number) entry.getKey()).longValue())));
            }
            d63.a(mb0Var.d, mb0Var.a(strC0, bw.c0(arrayList2, ",", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (nm0) null, 62, (Object) null), map));
            return j03.a;
        } catch (Throwable th) {
            ng1Var.b(null);
            throw th;
        }
    }

    public final Uri a(String str, String str2, Map map) {
        Uri.Builder builderBuildUpon = Uri.parse(this.b.z()).buildUpon();
        for (Map.Entry entry : map.entrySet()) {
            builderBuildUpon.appendQueryParameter((String) entry.getKey(), (String) entry.getValue());
        }
        return Uri.parse(builderBuildUpon.build().toString() + "&it=" + str + "&blat=" + str2);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Object a(mb0 mb0Var, String str, r10 r10Var) {
        gb0 gb0Var;
        ir3 ir3Var;
        mb0 mb0Var2;
        ir3 ir3Var2;
        ng1 ng1Var;
        if (r10Var instanceof gb0) {
            gb0Var = (gb0) r10Var;
            int i = gb0Var.h;
            if ((i & Integer.MIN_VALUE) != 0) {
                gb0Var.h = i - Integer.MIN_VALUE;
            } else {
                gb0Var = new gb0(mb0Var, r10Var);
            }
        }
        Object obj = gb0Var.f;
        Object objF = xz0.f();
        int i2 = gb0Var.h;
        if (i2 == 0) {
            n32.b(obj);
            a aVar = s80.b;
            mb0Var.c.getClass();
            ir3Var = new ir3(u80.t(SystemClock.elapsedRealtime(), defpackage.w80.d), str);
            ng1 ng1Var2 = mb0Var.e;
            gb0Var.a = mb0Var;
            gb0Var.b = str;
            gb0Var.c = ir3Var;
            gb0Var.d = ir3Var;
            gb0Var.e = ng1Var2;
            gb0Var.h = 1;
            if (ng1Var2.c(null, gb0Var) == objF) {
                return objF;
            }
            mb0Var2 = mb0Var;
            ir3Var2 = ir3Var;
            ng1Var = ng1Var2;
        } else {
            if (i2 != 1) {
                t72.a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ng1Var = gb0Var.e;
            ir3 ir3Var3 = gb0Var.d;
            ir3Var2 = gb0Var.c;
            String str2 = gb0Var.b;
            mb0Var2 = gb0Var.a;
            n32.b(obj);
            ir3Var = ir3Var3;
            str = str2;
        }
        try {
            mb0Var2.h.put(str, ir3Var);
            j03 j03Var = j03.a;
            return ir3Var2;
        } finally {
            ng1Var.b(null);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(String str, String str2, boolean z, r10 r10Var) {
        kb0 kb0Var;
        ng1 ng1Var;
        if (r10Var instanceof kb0) {
            kb0Var = (kb0) r10Var;
            int i = kb0Var.h;
            if ((i & Integer.MIN_VALUE) != 0) {
                kb0Var.h = i - Integer.MIN_VALUE;
            } else {
                kb0Var = new kb0(this, r10Var);
            }
        }
        Object obj = kb0Var.f;
        Object objF = xz0.f();
        int i2 = kb0Var.h;
        if (i2 == 0) {
            n32.b(obj);
            ng1Var = this.e;
            kb0Var.a = this;
            kb0Var.b = str;
            kb0Var.c = str2;
            kb0Var.d = ng1Var;
            kb0Var.e = z;
            kb0Var.h = 1;
            if (ng1Var.c(null, kb0Var) == objF) {
                return objF;
            }
        } else {
            if (i2 != 1) {
                t72.a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            z = kb0Var.e;
            ng1 ng1Var2 = kb0Var.d;
            str2 = kb0Var.c;
            str = kb0Var.b;
            mb0 mb0Var = kb0Var.a;
            n32.b(obj);
            ng1Var = ng1Var2;
            this = mb0Var;
        }
        try {
            if (z) {
                this.f.put(str, str2);
                j03 j03Var = j03.a;
            } else {
                this.f.putIfAbsent(str, str2);
            }
            ng1Var.b(null);
            return j03.a;
        } catch (Throwable th) {
            ng1Var.b(null);
            throw th;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(String str, String str2, long j, r10 r10Var) {
        lb0 lb0Var;
        ng1 ng1Var;
        if (r10Var instanceof lb0) {
            lb0Var = (lb0) r10Var;
            int i = lb0Var.h;
            if ((i & Integer.MIN_VALUE) != 0) {
                lb0Var.h = i - Integer.MIN_VALUE;
            } else {
                lb0Var = new lb0(this, r10Var);
            }
        }
        Object obj = lb0Var.f;
        Object objF = xz0.f();
        int i2 = lb0Var.h;
        if (i2 == 0) {
            n32.b(obj);
            ng1Var = this.e;
            lb0Var.a = this;
            lb0Var.b = str;
            lb0Var.c = str2;
            lb0Var.d = ng1Var;
            lb0Var.e = j;
            lb0Var.h = 1;
            if (ng1Var.c(null, lb0Var) == objF) {
                return objF;
            }
        } else {
            if (i2 != 1) {
                t72.a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            j = lb0Var.e;
            ng1 ng1Var2 = lb0Var.d;
            str2 = lb0Var.c;
            str = lb0Var.b;
            mb0 mb0Var = lb0Var.a;
            n32.b(obj);
            ng1Var = ng1Var2;
            this = mb0Var;
        }
        try {
            ir3 ir3Var = (ir3) this.h.get(str2);
            if (ir3Var != null) {
                fn.a(this.g.add(new eb0(str, ir3Var, j)));
            }
            ng1Var.b(null);
            return j03.a;
        } catch (Throwable th) {
            ng1Var.b(null);
            throw th;
        }
    }
}
