package ads_mobile_sdk;

import android.graphics.Color;
import android.net.Uri;
import com.google.android.gms.ads.RequestConfiguration;
import com.google.android.libraries.ads.mobile.sdk.nativead.NativeRequest;
import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import com.unity3d.services.core.device.MimeTypes;
import defpackage.hc4;
import defpackage.ja4;
import defpackage.yx3;
import defpackage.z94;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class v42 {
    public static final int h;
    public static final int i;
    public final NativeRequest a;
    public final xs b;
    public final z94 c;
    public final j62 d;
    public final iz3 e;
    public final o20 f;
    public final g83 g;

    static {
        int iRgb = Color.rgb(12, 174, 206);
        h = Color.rgb(204, 204, 204);
        i = iRgb;
    }

    public v42(NativeRequest nativeRequest, xs xsVar, z94 z94Var, j62 j62Var, iz3 iz3Var, a20 a20Var, o20 o20Var, g83 g83Var) {
        nativeRequest.getClass();
        xsVar.getClass();
        z94Var.getClass();
        j62Var.getClass();
        iz3Var.getClass();
        a20Var.getClass();
        o20Var.getClass();
        g83Var.getClass();
        this.a = nativeRequest;
        this.b = xsVar;
        this.c = z94Var;
        this.d = j62Var;
        this.e = iz3Var;
        this.f = o20Var;
        this.g = g83Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:49:0x00da  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00f0  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0102  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0107  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(JsonObject jsonObject, boolean z, r10 r10Var) throws ok1 {
        o42 o42Var;
        int i2;
        int i3;
        String str;
        double d;
        xs xsVar;
        ja4 j01Var;
        v42 v42Var = this;
        JsonObject jsonObject2 = jsonObject;
        if (r10Var instanceof o42) {
            o42Var = (o42) r10Var;
            int i4 = o42Var.i;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                o42Var.i = i4 - Integer.MIN_VALUE;
            } else {
                o42Var = new o42(v42Var, r10Var);
            }
        }
        o42 o42Var2 = o42Var;
        Object objA = o42Var2.g;
        Object objF = xz0.f();
        int i5 = o42Var2.i;
        if (i5 == 0) {
            n32.b(objA);
            if (jsonObject2 == null) {
                return null;
            }
            String strA = ds1.a(jsonObject2, "url", RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED);
            if (strA.length() == 0) {
                return null;
            }
            double dA = ds1.a(jsonObject2, "scale", 1.0d);
            boolean zA = ds1.a(jsonObject2, "is_transparent", true);
            int iA = ds1.a(jsonObject2, "width", -1);
            int iA2 = ds1.a(jsonObject2, "height", -1);
            if (z) {
                Uri uri = Uri.parse(strA);
                uri.getClass();
                return new km1(null, uri, dA, iA, iA2);
            }
            i2 = iA;
            i3 = iA2;
            try {
                xsVar = v42Var.b;
                o42Var2.a = v42Var;
                o42Var2.b = jsonObject2;
                o42Var2.c = strA;
                o42Var2.d = dA;
                o42Var2.e = i2;
                o42Var2.f = i3;
                o42Var2.i = 1;
                xsVar.getClass();
                str = strA;
            } catch (Exception e) {
                e = e;
                str = strA;
            }
            try {
                objA = xs.a(xsVar, str, dA, zA, o42Var2);
                if (objA == objF) {
                    return objF;
                }
                d = dA;
                j01Var = (ja4) objA;
            } catch (Exception e2) {
                e = e2;
                d = dA;
                ((as3) v42Var.c).a("Error loading bitmap.", (Throwable) e);
                j01Var = new j01(e, null, null, 6);
                double d2 = d;
                String str2 = str;
                int i6 = i3;
                int i7 = i2;
                if (!(j01Var instanceof q01)) {
                }
                boolean zA2 = ds1.a(jsonObject2, "require", false);
                v42Var.getClass();
                if (!(j01Var instanceof q01)) {
                }
            }
        } else {
            if (i5 != 1) {
                t72.a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            int i8 = o42Var2.f;
            int i9 = o42Var2.e;
            d = o42Var2.d;
            str = o42Var2.c;
            JsonObject jsonObject3 = o42Var2.b;
            v42 v42Var2 = o42Var2.a;
            try {
                n32.b(objA);
                i3 = i8;
                i2 = i9;
                jsonObject2 = jsonObject3;
                v42Var = v42Var2;
                try {
                    j01Var = (ja4) objA;
                } catch (Exception e3) {
                    e = e3;
                    ((as3) v42Var.c).a("Error loading bitmap.", (Throwable) e);
                    j01Var = new j01(e, null, null, 6);
                    double d22 = d;
                    String str22 = str;
                    int i62 = i3;
                    int i72 = i2;
                    if (!(j01Var instanceof q01)) {
                    }
                    boolean zA22 = ds1.a(jsonObject2, "require", false);
                    v42Var.getClass();
                    if (!(j01Var instanceof q01)) {
                    }
                }
            } catch (Exception e4) {
                e = e4;
                i3 = i8;
                i2 = i9;
                jsonObject2 = jsonObject3;
                v42Var = v42Var2;
                ((as3) v42Var.c).a("Error loading bitmap.", (Throwable) e);
                j01Var = new j01(e, null, null, 6);
                double d222 = d;
                String str222 = str;
                int i622 = i3;
                int i722 = i2;
                if (!(j01Var instanceof q01)) {
                }
                boolean zA222 = ds1.a(jsonObject2, "require", false);
                v42Var.getClass();
                if (!(j01Var instanceof q01)) {
                }
            }
        }
        double d2222 = d;
        String str2222 = str;
        int i6222 = i3;
        int i7222 = i2;
        if (!(j01Var instanceof q01)) {
            try {
                j01Var = new q01(new p42(j01Var, str2222, d2222, i7222, i6222).invoke());
            } catch (Exception e5) {
                j01Var = new j01(e5, null, null, 6);
            }
        } else if (!(j01Var instanceof i01)) {
            defpackage.iq3.a();
            return null;
        }
        boolean zA2222 = ds1.a(jsonObject2, "require", false);
        v42Var.getClass();
        if (!(j01Var instanceof q01)) {
            return ((q01) j01Var).b;
        }
        if (!(j01Var instanceof i01)) {
            defpackage.iq3.a();
            return null;
        }
        if (zA2222) {
            throw new w01((i01) j01Var);
        }
        f01.b("Error during loading assets.", null);
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(JsonObject jsonObject, String str, r10 r10Var) {
        n42 n42Var;
        JsonObject jsonObjectA;
        Object objA;
        v42 v42Var = this;
        if (r10Var instanceof n42) {
            n42Var = (n42) r10Var;
            int i2 = n42Var.e;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                n42Var.e = i2 - Integer.MIN_VALUE;
            } else {
                n42Var = new n42(v42Var, r10Var);
            }
        }
        Object obj = n42Var.c;
        Object objF = xz0.f();
        int i3 = n42Var.e;
        if (i3 == 0) {
            n32.b(obj);
            jsonObjectA = ds1.a(jsonObject, str, (JsonObject) null);
            if (jsonObjectA == null) {
                return null;
            }
            JsonArray jsonArrayE = ds1.e(jsonObjectA, "images");
            JsonObject jsonObjectA2 = ds1.a(jsonObjectA, "image", (JsonObject) null);
            if (jsonArrayE == null && jsonObjectA2 != null) {
                jsonArrayE = new JsonArray();
                jsonArrayE.x(jsonObjectA2);
            }
            n42Var.a = v42Var;
            n42Var.b = jsonObjectA;
            n42Var.e = 1;
            objA = v42Var.a(jsonArrayE, n42Var);
            if (objA == objF) {
                return objF;
            }
        } else {
            if (i3 != 1) {
                t72.a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            JsonObject jsonObject2 = n42Var.b;
            v42 v42Var2 = n42Var.a;
            n32.b(obj);
            jsonObjectA = jsonObject2;
            v42Var = v42Var2;
            objA = obj;
        }
        List list = (List) objA;
        v42Var.getClass();
        if (list.isEmpty()) {
            return null;
        }
        String strA = ds1.a(jsonObjectA, "text", RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED);
        Integer numA = yx3.a(jsonObjectA, "bg_color");
        Integer numA2 = yx3.a(jsonObjectA, "text_color");
        int iA = ds1.a(jsonObjectA, "text_size", -1);
        boolean zA = ds1.a(jsonObjectA, "allow_pub_rendering", false);
        a aVar = s80.b;
        int iA2 = ds1.a(jsonObjectA, "animation_ms", 1000);
        defpackage.w80 w80Var = defpackage.w80.d;
        long jS = u80.s(iA2, w80Var);
        long jS2 = u80.s(ds1.a(jsonObjectA, "presentation_ms", 4000), w80Var);
        int iIntValue = numA != null ? numA.intValue() : h;
        int iIntValue2 = numA2 != null ? numA2.intValue() : i;
        Integer numValueOf = iA > 0 ? Integer.valueOf(iA) : null;
        return new ak1(strA, list, iIntValue, iIntValue2, numValueOf != null ? numValueOf.intValue() : 12, s80.O(jS2, jS), v42Var.a.i(), zA);
    }

    /* JADX WARN: Code restructure failed: missing block: B:22:0x0053, code lost:
    
        if (r9 == r1) goto L29;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x007a, code lost:
    
        if (r9 == r1) goto L29;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x007c, code lost:
    
        return r1;
     */
    /* JADX WARN: Removed duplicated region for block: B:27:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:28:0x007a -> B:30:0x007d). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(JsonArray jsonArray, r10 r10Var) {
        q42 q42Var;
        Collection arrayList;
        Iterator it;
        if (r10Var instanceof q42) {
            q42Var = (q42) r10Var;
            int i2 = q42Var.e;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                q42Var.e = i2 - Integer.MIN_VALUE;
            } else {
                q42Var = new q42(this, r10Var);
            }
        }
        Object objE = q42Var.c;
        Object objF = xz0.f();
        int i3 = q42Var.e;
        if (i3 == 0) {
            n32.b(objE);
            if (jsonArray != null && !jsonArray.isEmpty()) {
                s42 s42Var = new s42(this, jsonArray, null, false);
                q42Var.e = 1;
                objE = p20.e(s42Var, q42Var);
            } else {
                return tv.l();
            }
        } else if (i3 == 1) {
            n32.b(objE);
        } else {
            if (i3 != 2) {
                t72.a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            it = q42Var.b;
            arrayList = q42Var.a;
            n32.b(objE);
            km1 km1Var = (km1) objE;
            if (km1Var != null) {
                arrayList.add(km1Var);
            }
            if (!it.hasNext()) {
                o50 o50Var = (o50) it.next();
                q42Var.a = arrayList;
                q42Var.b = it;
                q42Var.e = 2;
                objE = o50Var.G(q42Var);
            } else {
                return (List) arrayList;
            }
        }
        arrayList = new ArrayList();
        it = ((List) objE).iterator();
        if (!it.hasNext()) {
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:27:0x0098, code lost:
    
        if (r14 == r1) goto L43;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x00f2, code lost:
    
        if (r14 == r1) goto L43;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x00f4, code lost:
    
        return r1;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(JsonObject jsonObject, eo2 eo2Var, r10 r10Var) throws ok1 {
        t42 t42Var;
        if (r10Var instanceof t42) {
            t42Var = (t42) r10Var;
            int i2 = t42Var.c;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                t42Var.c = i2 - Integer.MIN_VALUE;
            } else {
                t42Var = new t42(this, r10Var);
            }
        }
        Object objC = t42Var.a;
        Object objF = xz0.f();
        int i3 = t42Var.c;
        if (i3 != 0) {
            if (i3 == 1) {
                n32.b(objC);
                ja4 ja4Var = (ja4) objC;
                if (ja4Var instanceof q01) {
                    return (r31) ((q01) ja4Var).b;
                }
                if (ja4Var instanceof i01) {
                    return null;
                }
                defpackage.iq3.a();
                return null;
            }
            if (i3 != 2) {
                t72.a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            n32.b(objC);
            ja4 ja4Var2 = (ja4) objC;
            if (ja4Var2 instanceof q01) {
                return (r31) ((q01) ja4Var2).b;
            }
            if (ja4Var2 instanceof i01) {
                return null;
            }
            defpackage.iq3.a();
            return null;
        }
        n32.b(objC);
        JsonObject jsonObjectA = ds1.a(jsonObject, "html_config", (JsonObject) null);
        boolean zI = jsonObjectA != null ? jsonObjectA.I("html") : false;
        JsonObject jsonObjectA2 = ds1.a(jsonObject, MimeTypes.BASE_TYPE_VIDEO, (JsonObject) null);
        boolean z = ds1.a(jsonObjectA2, "vast_xml", RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED).length() > 0;
        if (jsonObjectA == null) {
            if (jsonObjectA2 != null) {
                if (z) {
                    j62 j62Var = this.d;
                    t42Var.c = 2;
                    j62Var.getClass();
                    defpackage.wx3 wx3Var = o21.f;
                    ex0 ex0Var = j62Var.e;
                    ex0Var.getClass();
                    a aVar = s80.b;
                    objC = wx3Var.c(((s80) ex0Var.a("gads:native_video_load_timeout", hc4.a(10, defpackage.w80.e, "gads:native_video_load_timeout", "key"), yr.l)).W(), new h62(eo2Var, j62Var, jsonObjectA2, null), t42Var);
                } else {
                    f01.b("Has video field but 'vast_xml' is missing.", null);
                    ((as3) this.c).a("loadMediaAsset", (Throwable) new IllegalStateException("Has video field but 'vast_xml' is missing."));
                }
            }
            return null;
        }
        if (zI) {
            j62 j62Var2 = this.d;
            t42Var.c = 1;
            j62Var2.getClass();
            defpackage.wx3 wx3Var2 = o21.f;
            ex0 ex0Var2 = j62Var2.e;
            ex0Var2.getClass();
            a aVar2 = s80.b;
            objC = wx3Var2.c(((s80) ex0Var2.a("gads:native_video_load_timeout", hc4.a(10, defpackage.w80.e, "gads:native_video_load_timeout", "key"), yr.l)).W(), new d62(eo2Var, j62Var2, jsonObjectA, null), t42Var);
        } else {
            f01.b("Has 'html_config' but the html field is missing.", null);
            ((as3) this.c).a("loadMediaAsset", (Throwable) new IllegalStateException("Has 'html_config' but the html field is missing."));
            return null;
        }
    }
}
