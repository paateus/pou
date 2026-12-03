package ads_mobile_sdk;

import com.google.android.libraries.ads.mobile.sdk.appopen.AppOpenAdRequest;
import com.google.android.libraries.ads.mobile.sdk.common.AdRequest;
import com.google.android.libraries.ads.mobile.sdk.nativead.NativeAd;
import com.google.android.libraries.ads.mobile.sdk.nativead.NativeRequest;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import defpackage.gg4;
import defpackage.gw3;
import defpackage.hc4;
import defpackage.in3;
import defpackage.ja4;
import defpackage.la4;
import defpackage.ng1;
import defpackage.z94;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CancellationException;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class al2 {
    public final o20 a;
    public final im2 b;
    public final defpackage.cj3 c;
    public final Map d;
    public final v8 e;
    public final g83 f;
    public final in3 g;
    public final du1 h;
    public final c63 i;
    public final ca2 j;
    public final z94 k;
    public final defpackage.kj3 l;
    public final ng1 m;
    public final LinkedHashSet n;

    public al2(o20 o20Var, im2 im2Var, defpackage.cj3 cj3Var, Map map, v8 v8Var, g83 g83Var, in3 in3Var, du1 du1Var, c63 c63Var, ca2 ca2Var, z94 z94Var, defpackage.vl3 vl3Var) {
        o20Var.getClass();
        im2Var.getClass();
        cj3Var.getClass();
        map.getClass();
        v8Var.getClass();
        g83Var.getClass();
        in3Var.getClass();
        du1Var.getClass();
        c63Var.getClass();
        ca2Var.getClass();
        z94Var.getClass();
        vl3Var.getClass();
        this.a = o20Var;
        this.b = im2Var;
        this.c = cj3Var;
        this.d = map;
        this.e = v8Var;
        this.f = g83Var;
        this.g = in3Var;
        this.h = du1Var;
        this.i = c63Var;
        this.j = ca2Var;
        this.k = z94Var;
        this.l = vl3Var;
        this.m = tg1.b(false, 1, (Object) null);
        this.n = new LinkedHashSet();
    }

    /* JADX WARN: Code restructure failed: missing block: B:105:0x026b, code lost:
    
        if (r8.a == null) goto L76;
     */
    /* JADX WARN: Code restructure failed: missing block: B:108:0x0270, code lost:
    
        if (r8.d != null) goto L109;
     */
    /* JADX WARN: Code restructure failed: missing block: B:124:0x0315, code lost:
    
        if (r11.a(r7, r3, r1, r0, r2) == r6) goto L141;
     */
    /* JADX WARN: Code restructure failed: missing block: B:140:0x03a3, code lost:
    
        if (r13.a(r4, r3, r1, r0, r2) == r6) goto L141;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x0167, code lost:
    
        if (r13.a(r3, (ads_mobile_sdk.ac3) null, r1, r0, r2) == r6) goto L141;
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x01c0, code lost:
    
        if (r13.a(r3, r4, "Failed to get ad config from server response", r0, r1) == r6) goto L141;
     */
    /* JADX WARN: Code restructure failed: missing block: B:93:0x024a, code lost:
    
        if (r8.a != null) goto L109;
     */
    /* JADX WARN: Removed duplicated region for block: B:120:0x02ca  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x02d2  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x031c  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0130  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x016e  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x001d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(AdRequest adRequest, j53 j53Var, String str, int i, rk2 rk2Var, om2 om2Var, r10 r10Var) throws ok1 {
        vk2 vk2Var;
        al2 al2Var;
        int i2;
        String str2;
        j53 j53Var2;
        om2 om2Var2;
        AdRequest adRequest2;
        int i3;
        rk2 rk2Var2;
        defpackage.bl3 bl3Var;
        ja4 ja4Var;
        ac3 ac3Var;
        String str3;
        i2 i2Var;
        rk2 rk2Var3;
        JsonElement jsonElementE;
        AdRequest adRequest3;
        j53 j53Var3;
        al2 al2Var2;
        ja4 ja4Var2;
        if (r10Var instanceof vk2) {
            vk2Var = (vk2) r10Var;
            int i4 = vk2Var.l;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                vk2Var.l = i4 - Integer.MIN_VALUE;
            } else {
                vk2Var = new vk2(this, r10Var);
            }
        }
        Object objA = vk2Var.j;
        Object objF = xz0.f();
        switch (vk2Var.l) {
            case 0:
                n32.b(objA);
                defpackage.kj3 kj3Var = (defpackage.kj3) this.d.get(j53Var);
                ja4 ja4VarA = (kj3Var == null || (bl3Var = (defpackage.bl3) kj3Var.get()) == null) ? null : bl3Var.a(adRequest, i);
                if (ja4VarA == null) {
                    xs3.a("Component factory is missing for request type: " + j53Var, null, 6);
                    return sk2.b;
                }
                if (ja4VarA instanceof i01) {
                    xs3.a("Failed to create internal request component: " + ja4VarA, null, 6);
                    return sk2.b;
                }
                if (!(ja4VarA instanceof q01)) {
                    defpackage.iq3.a();
                    return null;
                }
                kj1 kj1Var = (kj1) ((defpackage.ej3) ((q01) ja4VarA).a()).a();
                int iA = kj1Var.a();
                vk2Var.a = this;
                vk2Var.b = adRequest;
                vk2Var.c = j53Var;
                vk2Var.d = str;
                vk2Var.e = rk2Var;
                vk2Var.f = om2Var;
                vk2Var.h = i;
                vk2Var.i = iA;
                vk2Var.l = 1;
                objA = kj1Var.a(vk2Var);
                if (objA != objF) {
                    al2Var = this;
                    i2 = iA;
                    str2 = str;
                    j53Var2 = j53Var;
                    om2Var2 = om2Var;
                    adRequest2 = adRequest;
                    i3 = i;
                    rk2Var2 = rk2Var;
                    ja4Var = (ja4) objA;
                    if (!(ja4Var instanceof i01)) {
                        String str4 = "Failed to load ad response: " + ja4Var;
                        bs0.b.getClass();
                        bs0 bs0VarA = defpackage.ee3.a(ja4Var);
                        vk2Var.a = null;
                        vk2Var.b = null;
                        vk2Var.c = null;
                        vk2Var.d = null;
                        vk2Var.e = null;
                        vk2Var.f = null;
                        vk2Var.l = 2;
                        break;
                    } else {
                        if (!(ja4Var instanceof q01)) {
                            defpackage.iq3.a();
                            return null;
                        }
                        ac3 ac3Var2 = (ac3) ((q01) ja4Var).a();
                        if (ac3Var2.b.s && (!(adRequest2 instanceof AppOpenAdRequest) || !((AppOpenAdRequest) adRequest2).D() || ac3Var2.b.u)) {
                            if (!ac3Var2.a.isEmpty()) {
                                rk2 rk2Var4 = rk2Var2;
                                ac3Var = ac3Var2;
                                i2 i2Var2 = (i2) bw.W(ac3Var.a);
                                if (i2Var2 != null) {
                                    al2Var.getClass();
                                    vc1 vc1Var = i2Var2.J;
                                    if (vc1Var != null) {
                                        defpackage.cj3 cj3Var = al2Var.c;
                                        cj3Var.getClass();
                                        if (((Boolean) cj3Var.a("gads:pc:enable_sra_empty_slots_validation", Boolean.TRUE, yr.b)).booleanValue() && i2Var2.A0) {
                                            JsonObject jsonObject = vc1Var.d;
                                            if (jsonObject != null && (jsonElementE = ds1.e(jsonObject, "slots")) != null && (!(jsonElementE instanceof Collection) || !((Collection) jsonElementE).isEmpty())) {
                                                Iterator<JsonElement> it = jsonElementE.iterator();
                                                while (it.hasNext()) {
                                                    JsonElement next = it.next();
                                                    ds1 ds1Var = ds1.a;
                                                    JsonArray jsonArrayE = ds1.e(next.i(), "ads");
                                                    if (jsonArrayE == null || jsonArrayE.size() <= 0) {
                                                    }
                                                }
                                            }
                                            objF = objF;
                                        }
                                        int iOrdinal = j53Var2.ordinal();
                                        if (iOrdinal == 3) {
                                            break;
                                        } else if (iOrdinal != 5) {
                                            break;
                                        } else {
                                            boolean z = (adRequest2 instanceof NativeRequest) && ((NativeRequest) adRequest2).h().contains(NativeAd.NativeAdType.c);
                                            if (vc1Var.d == null) {
                                                if (z) {
                                                    break;
                                                }
                                                objF = objF;
                                            }
                                            if (om2Var2 != null) {
                                                im2 im2Var = al2Var.b;
                                                vk2Var.a = al2Var;
                                                vk2Var.b = adRequest2;
                                                vk2Var.c = j53Var2;
                                                vk2Var.d = str2;
                                                vk2Var.e = rk2Var4;
                                                vk2Var.f = ac3Var;
                                                vk2Var.g = i2Var2;
                                                vk2Var.h = i3;
                                                vk2Var.i = i2;
                                                vk2Var.l = 5;
                                                Object objA2 = im2Var.a(om2Var2, vk2Var);
                                                objF = objF;
                                                if (objA2 != objF) {
                                                    str3 = str2;
                                                    rk2Var3 = rk2Var4;
                                                    objA = objA2;
                                                    i2Var = i2Var2;
                                                    adRequest3 = adRequest2;
                                                    im2 im2Var2 = al2Var.b;
                                                    String strValueOf = String.valueOf(ac3Var.a());
                                                    vk2Var.a = al2Var;
                                                    vk2Var.b = adRequest3;
                                                    vk2Var.c = j53Var2;
                                                    vk2Var.d = rk2Var3;
                                                    vk2Var.e = ac3Var;
                                                    vk2Var.f = i2Var;
                                                    vk2Var.g = null;
                                                    vk2Var.h = i3;
                                                    vk2Var.i = i2;
                                                    vk2Var.l = 6;
                                                    objA = im2Var2.a(j53Var2, str3, strValueOf, vk2Var);
                                                    if (objA != objF) {
                                                        j53Var3 = j53Var2;
                                                        al2Var2 = al2Var;
                                                        ja4Var2 = (ja4) objA;
                                                        if (!(ja4Var2 instanceof i01)) {
                                                            String str5 = "Failed to cache ad after #" + rk2Var3.b() + " attempts: " + ja4Var2;
                                                            bs0.b.getClass();
                                                            bs0 bs0VarA2 = defpackage.ee3.a(ja4Var2);
                                                            vk2Var.a = null;
                                                            vk2Var.b = null;
                                                            vk2Var.c = null;
                                                            vk2Var.d = null;
                                                            vk2Var.e = null;
                                                            vk2Var.f = null;
                                                            vk2Var.l = 7;
                                                            break;
                                                        } else {
                                                            al2Var2.getClass();
                                                            al2Var2.a(bw.i0(i2Var.D, i2Var.e), i2Var, new ec3(new wb3(adRequest3), ac3Var), i2, gw3.b(i2Var, bs0.c, s80.b.c(), null));
                                                            q01 q01Var = ja4Var2 instanceof q01 ? (q01) ja4Var2 : null;
                                                            om2 om2Var3 = q01Var != null ? (om2) q01Var.a() : null;
                                                            if (om2Var3 != null) {
                                                                ((ek2) ((gg4) al2Var2.l.get())).a(adRequest3, j53Var3, i3, om2Var3);
                                                            }
                                                            return sk2.a;
                                                        }
                                                    }
                                                }
                                            } else {
                                                objF = objF;
                                                str3 = str2;
                                                i2Var = i2Var2;
                                                rk2Var3 = rk2Var4;
                                                adRequest3 = adRequest2;
                                                im2 im2Var22 = al2Var.b;
                                                String strValueOf2 = String.valueOf(ac3Var.a());
                                                vk2Var.a = al2Var;
                                                vk2Var.b = adRequest3;
                                                vk2Var.c = j53Var2;
                                                vk2Var.d = rk2Var3;
                                                vk2Var.e = ac3Var;
                                                vk2Var.f = i2Var;
                                                vk2Var.g = null;
                                                vk2Var.h = i3;
                                                vk2Var.i = i2;
                                                vk2Var.l = 6;
                                                objA = im2Var22.a(j53Var2, str3, strValueOf2, vk2Var);
                                                if (objA != objF) {
                                                }
                                            }
                                        }
                                    }
                                }
                                String str6 = "Failed to render ad for request type: " + j53Var2;
                                bs0 bs0Var = bs0.i;
                                vk2Var.a = null;
                                vk2Var.b = null;
                                vk2Var.c = null;
                                vk2Var.d = null;
                                vk2Var.e = null;
                                vk2Var.f = null;
                                vk2Var.l = 4;
                                break;
                            } else {
                                bs0 bs0Var2 = bs0.i;
                                vk2Var.a = null;
                                vk2Var.b = null;
                                vk2Var.c = null;
                                vk2Var.d = null;
                                vk2Var.e = null;
                                vk2Var.f = null;
                                vk2Var.l = 3;
                                break;
                            }
                        } else {
                            al2Var.b.a(adRequest2.s());
                            uj2 uj2VarE = hs3.a().e();
                            s8 s8VarV = kk2.v();
                            s8VarV.getClass();
                            mk2 mk2VarA = defpackage.cx3.a(s8VarV);
                            mk2VarA.b();
                            uj2VarE.N = mk2VarA.a();
                            return sk2.d;
                        }
                    }
                }
                return objF;
            case 1:
                i2 = vk2Var.i;
                i3 = vk2Var.h;
                om2Var2 = (om2) vk2Var.f;
                rk2Var2 = (rk2) vk2Var.e;
                str2 = (String) vk2Var.d;
                j53Var2 = vk2Var.c;
                adRequest2 = vk2Var.b;
                al2Var = vk2Var.a;
                n32.b(objA);
                ja4Var = (ja4) objA;
                if (!(ja4Var instanceof i01)) {
                }
                return objF;
            case 2:
                n32.b(objA);
                return sk2.c;
            case 3:
                n32.b(objA);
                return sk2.c;
            case 4:
                n32.b(objA);
                return sk2.c;
            case 5:
                i2 = vk2Var.i;
                i3 = vk2Var.h;
                i2Var = vk2Var.g;
                ac3Var = (ac3) vk2Var.f;
                rk2Var3 = (rk2) vk2Var.e;
                str3 = (String) vk2Var.d;
                j53Var2 = vk2Var.c;
                adRequest2 = vk2Var.b;
                al2Var = vk2Var.a;
                n32.b(objA);
                adRequest3 = adRequest2;
                im2 im2Var222 = al2Var.b;
                String strValueOf22 = String.valueOf(ac3Var.a());
                vk2Var.a = al2Var;
                vk2Var.b = adRequest3;
                vk2Var.c = j53Var2;
                vk2Var.d = rk2Var3;
                vk2Var.e = ac3Var;
                vk2Var.f = i2Var;
                vk2Var.g = null;
                vk2Var.h = i3;
                vk2Var.i = i2;
                vk2Var.l = 6;
                objA = im2Var222.a(j53Var2, str3, strValueOf22, vk2Var);
                if (objA != objF) {
                }
                return objF;
            case 6:
                i2 = vk2Var.i;
                i3 = vk2Var.h;
                i2Var = (i2) vk2Var.f;
                ac3Var = (ac3) vk2Var.e;
                rk2Var3 = (rk2) vk2Var.d;
                j53Var3 = vk2Var.c;
                adRequest3 = vk2Var.b;
                al2Var2 = vk2Var.a;
                n32.b(objA);
                ja4Var2 = (ja4) objA;
                if (!(ja4Var2 instanceof i01)) {
                }
                break;
            case 7:
                n32.b(objA);
                return sk2.c;
            default:
                t72.a("call to 'resume' before 'invoke' with coroutine");
                return null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x00b7  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x00ba  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00d7  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0130  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0150  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x015e  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x016c  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x001a  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:40:0x0150 -> B:41:0x0156). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object a(al2 al2Var, AdRequest adRequest, j53 j53Var, String str, int i, om2 om2Var, r10 r10Var) {
        uk2 uk2Var;
        j53 j53Var2;
        int i2;
        om2 om2Var2;
        int i3;
        uk2 uk2Var2;
        AdRequest adRequest2;
        String str2;
        om2 om2Var3;
        int i4;
        String str3;
        j53 j53Var3;
        AdRequest adRequest3;
        al2 al2Var2;
        int i5;
        al2 al2Var3;
        AdRequest adRequest4;
        j53 j53Var4;
        int i6;
        int i7;
        long jW;
        Object objA;
        al2 al2Var4 = al2Var;
        al2Var4.getClass();
        if (r10Var instanceof uk2) {
            uk2Var = (uk2) r10Var;
            int i8 = uk2Var.k;
            if ((i8 & Integer.MIN_VALUE) != 0) {
                uk2Var.k = i8 - Integer.MIN_VALUE;
            } else {
                uk2Var = new uk2(al2Var4, r10Var);
            }
        }
        Object objA2 = uk2Var.i;
        Object objF = xz0.f();
        int i9 = uk2Var.k;
        int i10 = 1;
        if (i9 == 0) {
            n32.b(objA2);
            j53Var2 = j53Var;
            int iA = al2Var4.b.a(j53Var2);
            defpackage.cj3 cj3Var = al2Var4.c;
            cj3Var.getClass();
            int iMin = Math.min(((Number) cj3Var.a("gads:pc:cache_fill_count_per_request", 2, yr.f)).intValue(), iA);
            i2 = i;
            om2Var2 = om2Var;
            i3 = iMin;
            uk2Var2 = uk2Var;
            adRequest2 = adRequest;
            str2 = str;
            if (om2Var2 != null) {
            }
            im2 im2Var = al2Var4.b;
            uk2Var2.a = al2Var4;
            uk2Var2.b = adRequest2;
            uk2Var2.c = j53Var2;
            uk2Var2.d = str2;
            uk2Var2.e = om2Var2;
            uk2Var2.f = i2;
            uk2Var2.g = i3;
            uk2Var2.h = i;
            uk2Var2.k = i10;
            objA = im2Var.a(j53Var2, str2, (r10) uk2Var2);
            if (objA != objF) {
            }
            return objF;
        }
        if (i9 == 1) {
            i7 = uk2Var.h;
            i6 = uk2Var.g;
            i2 = uk2Var.f;
            om2Var2 = uk2Var.e;
            str3 = uk2Var.d;
            j53Var4 = uk2Var.c;
            adRequest4 = uk2Var.b;
            al2Var3 = uk2Var.a;
            n32.b(objA2);
            if (((Number) objA2).intValue() < i7) {
                defpackage.cj3 cj3Var2 = al2Var3.c;
                cj3Var2.getClass();
                a aVar = s80.b;
                jW = ((s80) cj3Var2.a("gads:pc:refill_wait_time_ms", hc4.a(30, defpackage.w80.e, "gads:pc:refill_wait_time_ms", "key"), yr.j)).W();
                uk2Var.a = al2Var3;
                uk2Var.b = adRequest4;
                uk2Var.c = j53Var4;
                uk2Var.d = str3;
                uk2Var.e = om2Var2;
                uk2Var.f = i2;
                uk2Var.g = i6;
                uk2Var.k = 2;
                if (t50.b(jW, uk2Var) != objF) {
                }
                return objF;
            }
            return j03.a;
        }
        if (i9 == 2) {
            i5 = uk2Var.g;
            int i11 = uk2Var.f;
            om2 om2Var4 = uk2Var.e;
            String str4 = uk2Var.d;
            j53 j53Var5 = uk2Var.c;
            AdRequest adRequest5 = uk2Var.b;
            al2 al2Var5 = uk2Var.a;
            n32.b(objA2);
            str3 = str4;
            j53Var3 = j53Var5;
            al2Var2 = al2Var5;
            om2Var3 = om2Var4;
            adRequest3 = adRequest5;
            i4 = i11;
            uk2 uk2Var3 = uk2Var;
            uk2Var3.a = al2Var2;
            uk2Var3.b = adRequest3;
            uk2Var3.c = j53Var3;
            uk2Var3.d = str3;
            uk2Var3.e = om2Var3;
            uk2Var3.f = i4;
            uk2Var3.g = i5;
            uk2Var3.k = 3;
            objA2 = al2Var2.a(adRequest3, j53Var3, str3, i4, om2Var3, uk2Var3);
            if (objA2 != objF) {
            }
            return objF;
        }
        if (i9 != 3) {
            t72.a("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        int i12 = uk2Var.g;
        int i13 = uk2Var.f;
        om2 om2Var5 = uk2Var.e;
        String str5 = uk2Var.d;
        j53 j53Var6 = uk2Var.c;
        AdRequest adRequest6 = uk2Var.b;
        al2 al2Var6 = uk2Var.a;
        n32.b(objA2);
        uk2Var2 = uk2Var;
        str2 = str5;
        om2Var2 = om2Var5;
        adRequest3 = adRequest6;
        i4 = i13;
        j53Var2 = j53Var6;
        int i14 = i12;
        al2Var4 = al2Var6;
        int iOrdinal = ((qk2) objA2).ordinal();
        if (iOrdinal == 0) {
            i10 = 1;
            if (iOrdinal != 1 && iOrdinal != 2) {
                adRequest2 = adRequest3;
                i2 = i4;
            }
            return j03.a;
        }
        adRequest2 = adRequest3;
        i2 = i4;
        i10 = 1;
        om2Var2 = null;
        i3 = i14;
        int i15 = om2Var2 != null ? i3 + 1 : i3;
        im2 im2Var2 = al2Var4.b;
        uk2Var2.a = al2Var4;
        uk2Var2.b = adRequest2;
        uk2Var2.c = j53Var2;
        uk2Var2.d = str2;
        uk2Var2.e = om2Var2;
        uk2Var2.f = i2;
        uk2Var2.g = i3;
        uk2Var2.h = i15;
        uk2Var2.k = i10;
        objA = im2Var2.a(j53Var2, str2, (r10) uk2Var2);
        if (objA != objF) {
            al2Var3 = al2Var4;
            i7 = i15;
            adRequest4 = adRequest2;
            objA2 = objA;
            uk2 uk2Var4 = uk2Var2;
            str3 = str2;
            uk2Var = uk2Var4;
            int i16 = i3;
            j53Var4 = j53Var2;
            i6 = i16;
            if (((Number) objA2).intValue() < i7 && al2Var3.a(adRequest4, j53Var4) == null) {
                defpackage.cj3 cj3Var22 = al2Var3.c;
                cj3Var22.getClass();
                a aVar2 = s80.b;
                jW = ((s80) cj3Var22.a("gads:pc:refill_wait_time_ms", hc4.a(30, defpackage.w80.e, "gads:pc:refill_wait_time_ms", "key"), yr.j)).W();
                uk2Var.a = al2Var3;
                uk2Var.b = adRequest4;
                uk2Var.c = j53Var4;
                uk2Var.d = str3;
                uk2Var.e = om2Var2;
                uk2Var.f = i2;
                uk2Var.g = i6;
                uk2Var.k = 2;
                if (t50.b(jW, uk2Var) != objF) {
                    j53 j53Var7 = j53Var4;
                    i4 = i2;
                    adRequest3 = adRequest4;
                    om2Var3 = om2Var2;
                    j53Var3 = j53Var7;
                    i5 = i6;
                    al2Var2 = al2Var3;
                    uk2 uk2Var32 = uk2Var;
                    uk2Var32.a = al2Var2;
                    uk2Var32.b = adRequest3;
                    uk2Var32.c = j53Var3;
                    uk2Var32.d = str3;
                    uk2Var32.e = om2Var3;
                    uk2Var32.f = i4;
                    uk2Var32.g = i5;
                    uk2Var32.k = 3;
                    objA2 = al2Var2.a(adRequest3, j53Var3, str3, i4, om2Var3, uk2Var32);
                    if (objA2 != objF) {
                        i14 = i5;
                        al2Var4 = al2Var2;
                        j53Var2 = j53Var3;
                        str2 = str3;
                        om2Var2 = om2Var3;
                        uk2Var2 = uk2Var32;
                        int iOrdinal2 = ((qk2) objA2).ordinal();
                        if (iOrdinal2 == 0) {
                        }
                        i3 = i14;
                        if (om2Var2 != null) {
                        }
                        im2 im2Var22 = al2Var4.b;
                        uk2Var2.a = al2Var4;
                        uk2Var2.b = adRequest2;
                        uk2Var2.c = j53Var2;
                        uk2Var2.d = str2;
                        uk2Var2.e = om2Var2;
                        uk2Var2.f = i2;
                        uk2Var2.g = i3;
                        uk2Var2.h = i15;
                        uk2Var2.k = i10;
                        objA = im2Var22.a(j53Var2, str2, (r10) uk2Var2);
                        if (objA != objF) {
                        }
                    }
                }
            }
            return j03.a;
        }
        return objF;
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x00cb  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00cf A[Catch: all -> 0x0039, TryCatch #0 {all -> 0x0039, blocks: (B:13:0x0034, B:33:0x00c3, B:38:0x00d4, B:37:0x00cf), top: B:45:0x0034 }] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0016  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object a(al2 al2Var, defpackage.lo1 lo1Var, om2 om2Var, r10 r10Var) throws Throwable {
        tk2 tk2Var;
        int iMin;
        ng1 ng1Var;
        ng1 ng1Var2;
        al2 al2Var2;
        int i;
        defpackage.lo1 lo1Var2;
        al2Var.getClass();
        if (r10Var instanceof tk2) {
            tk2Var = (tk2) r10Var;
            int i2 = tk2Var.g;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                tk2Var.g = i2 - Integer.MIN_VALUE;
            } else {
                tk2Var = new tk2(al2Var, r10Var);
            }
        }
        Object obj = tk2Var.e;
        Object objF = xz0.f();
        int i3 = tk2Var.g;
        boolean z = true;
        try {
            if (i3 == 0) {
                n32.b(obj);
                int iA = al2Var.b.a((j53) lo1Var.c());
                defpackage.cj3 cj3Var = al2Var.c;
                cj3Var.getClass();
                iMin = Math.min(((Number) cj3Var.a("gads:pc:cache_fill_count_per_request", 2, yr.f)).intValue(), iA);
                if (om2Var != null) {
                    iMin++;
                }
                ng1Var = al2Var.m;
                tk2Var.a = al2Var;
                tk2Var.b = lo1Var;
                tk2Var.c = ng1Var;
                tk2Var.d = iMin;
                tk2Var.g = 1;
                if (ng1Var.c(null, tk2Var) != objF) {
                }
                return objF;
            }
            if (i3 != 1) {
                if (i3 != 2) {
                    t72.a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                i = tk2Var.d;
                ng1Var2 = tk2Var.c;
                lo1Var2 = tk2Var.b;
                al2Var2 = tk2Var.a;
                try {
                    n32.b(obj);
                    if (((Number) obj).intValue() >= i) {
                        al2Var2.n.add(lo1Var2);
                        Boolean boolA = fn.a(z);
                        ng1Var2.b(null);
                        return boolA;
                    }
                    ng1Var = ng1Var2;
                    z = false;
                    ng1Var2 = ng1Var;
                    Boolean boolA2 = fn.a(z);
                    ng1Var2.b(null);
                    return boolA2;
                } catch (Throwable th) {
                    th = th;
                    ng1Var2.b(null);
                    throw th;
                }
            }
            int i4 = tk2Var.d;
            ng1 ng1Var3 = tk2Var.c;
            defpackage.lo1 lo1Var3 = tk2Var.b;
            al2 al2Var3 = tk2Var.a;
            n32.b(obj);
            ng1Var = ng1Var3;
            lo1Var = lo1Var3;
            iMin = i4;
            al2Var = al2Var3;
            if (!al2Var.n.contains(lo1Var)) {
                im2 im2Var = al2Var.b;
                j53 j53Var = (j53) lo1Var.c();
                String str = (String) lo1Var.d();
                tk2Var.a = al2Var;
                tk2Var.b = lo1Var;
                tk2Var.c = ng1Var;
                tk2Var.d = iMin;
                tk2Var.g = 2;
                Object objA = im2Var.a(j53Var, str, (r10) tk2Var);
                if (objA != objF) {
                    al2Var2 = al2Var;
                    i = iMin;
                    obj = objA;
                    ng1 ng1Var4 = ng1Var;
                    lo1Var2 = lo1Var;
                    ng1Var2 = ng1Var4;
                    if (((Number) obj).intValue() >= i) {
                    }
                }
                return objF;
            }
            z = false;
            ng1Var2 = ng1Var;
            Boolean boolA22 = fn.a(z);
            ng1Var2.b(null);
            return boolA22;
        } catch (Throwable th2) {
            th = th2;
            ng1Var2 = ng1Var;
            ng1Var2.b(null);
            throw th;
        }
    }

    public final ik2 a(AdRequest adRequest, j53 j53Var) {
        ik2 ik2VarA = this.b.a(adRequest, j53Var);
        if (ik2VarA == null) {
            defpackage.cj3 cj3Var = this.c;
            cj3Var.getClass();
            ik2VarA = (((Boolean) cj3Var.a("gads:pc:enable_cache_fill_on_cellular", Boolean.TRUE, yr.b)).booleanValue() || this.j.n.get() != 0) ? null : ik2.FILL_DISABLED_REASON_CELLULAR_NETWORK;
        }
        if (ik2VarA == null) {
            return ik2VarA;
        }
        g83 g83Var = this.f;
        s11 s11Var = s11.CUI_NAME_PERSISTENT_CACHE_FILL_CHECK;
        List listL = tv.l();
        ks3 ks3Var = new ks3(new n03(), new tn1(), new m33(), new zb());
        if (hs3.b().a == null) {
            tu2 tu2VarA = g83.a(g83Var, s11Var, listL, ks3Var);
            try {
                rr3 rr3VarA = hs3.a();
                uj2 uj2VarE = rr3VarA.e();
                s8 s8VarV = kk2.v();
                s8VarV.getClass();
                s8VarV.getClass();
                s8VarV.i(ik2VarA);
                vz0 vz0VarB = s8VarV.b();
                vz0VarB.getClass();
                uj2VarE.N = (kk2) vz0VarB;
                rr3VarA.a.a.c = j53Var;
                j03 j03Var = j03.a;
                fu.a(tu2VarA, (Throwable) null);
                return ik2VarA;
            } catch (Throwable th) {
                try {
                    tu2VarA.b(th);
                    if (!(th instanceof la4)) {
                        if (!(th instanceof dw2) && !(th instanceof CancellationException)) {
                            tu2VarA.a(th);
                        }
                        if (!(th instanceof dw2)) {
                            if (!(th instanceof CancellationException)) {
                                if (th instanceof w01) {
                                    throw th;
                                }
                                throw new b01(th);
                            }
                            throw new wz0(th);
                        }
                        throw new i21((dw2) th);
                    }
                    throw th;
                } finally {
                }
            }
        } else {
            rr3 rr3VarA2 = hs3.a(s11Var, tv.l(), true);
            try {
                rr3 rr3VarA3 = hs3.a();
                uj2 uj2VarE2 = rr3VarA3.e();
                s8 s8VarV2 = kk2.v();
                s8VarV2.getClass();
                s8VarV2.getClass();
                s8VarV2.i(ik2VarA);
                vz0 vz0VarB2 = s8VarV2.b();
                vz0VarB2.getClass();
                uj2VarE2.N = (kk2) vz0VarB2;
                rr3VarA3.a.a.c = j53Var;
                j03 j03Var2 = j03.a;
                fu.a(rr3VarA2, (Throwable) null);
                return ik2VarA;
            } catch (Throwable th2) {
                try {
                    rr3VarA2.b(th2);
                    if (!(th2 instanceof la4)) {
                        if (!(th2 instanceof dw2) && !(th2 instanceof CancellationException)) {
                            rr3VarA2.a(th2);
                        }
                        if (!(th2 instanceof dw2)) {
                            if (!(th2 instanceof CancellationException)) {
                                if (th2 instanceof w01) {
                                    throw th2;
                                }
                                throw new b01(th2);
                            }
                            throw new wz0(th2);
                        }
                        throw new i21((dw2) th2);
                    }
                    throw th2;
                } finally {
                }
            }
        }
    }

    public final j03 a(rk2 rk2Var, ac3 ac3Var, String str, int i, bs0 bs0Var) {
        if (ac3Var != null) {
            a(ac3Var.b.m, (i2) null, new ec3(new wb3(rk2Var.a()), ac3Var), i, gw3.b((i2) bw.W(ac3Var.a), bs0Var, s80.b.c(), null));
        }
        if (rk2Var.b() < rk2Var.c()) {
            xs3.a(str, null, 6);
        } else {
            xs3.a("Terminal failure after " + rk2Var.c() + " attempts: " + str, null, 6);
        }
        return j03.a;
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x02f3  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x0301 A[Catch: all -> 0x030d, TryCatch #7 {all -> 0x030d, blocks: (B:107:0x02fa, B:109:0x0301, B:111:0x0305, B:113:0x0309, B:116:0x0310, B:118:0x0314, B:120:0x0318, B:122:0x031c, B:123:0x031d, B:124:0x0322, B:125:0x0323, B:126:0x032a, B:127:0x032b, B:128:0x0332, B:129:0x0333), top: B:149:0x02fa }] */
    /* JADX WARN: Removed duplicated region for block: B:129:0x0333 A[Catch: all -> 0x030d, TRY_LEAVE, TryCatch #7 {all -> 0x030d, blocks: (B:107:0x02fa, B:109:0x0301, B:111:0x0305, B:113:0x0309, B:116:0x0310, B:118:0x0314, B:120:0x0318, B:122:0x031c, B:123:0x031d, B:124:0x0322, B:125:0x0323, B:126:0x032a, B:127:0x032b, B:128:0x0332, B:129:0x0333), top: B:149:0x02fa }] */
    /* JADX WARN: Removed duplicated region for block: B:134:0x033a  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00f4  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0175 A[Catch: all -> 0x0181, TryCatch #0 {all -> 0x0181, blocks: (B:46:0x016e, B:48:0x0175, B:50:0x0179, B:52:0x017d, B:55:0x0184, B:57:0x0188, B:59:0x018c, B:61:0x0190, B:62:0x0191, B:63:0x0196, B:64:0x0197, B:65:0x019e, B:66:0x019f, B:67:0x01a6, B:68:0x01a7), top: B:136:0x016e }] */
    /* JADX WARN: Removed duplicated region for block: B:68:0x01a7 A[Catch: all -> 0x0181, TRY_LEAVE, TryCatch #0 {all -> 0x0181, blocks: (B:46:0x016e, B:48:0x0175, B:50:0x0179, B:52:0x017d, B:55:0x0184, B:57:0x0188, B:59:0x018c, B:61:0x0190, B:62:0x0191, B:63:0x0196, B:64:0x0197, B:65:0x019e, B:66:0x019f, B:67:0x01a6, B:68:0x01a7), top: B:136:0x016e }] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0215  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:87:0x021d -> B:88:0x0221). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:96:0x02d6 -> B:97:0x02dc). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:99:0x02e9 -> B:27:0x00ee). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(AdRequest adRequest, j53 j53Var, String str, int i, om2 om2Var, r10 r10Var) {
        wk2 wk2Var;
        j53 j53Var2;
        AdRequest adRequest2;
        ks3 ks3Var;
        wk2 wk2Var2;
        rk2 rk2Var;
        String str2;
        int i2;
        om2 om2Var2;
        rr3 rr3Var;
        rr3 rr3VarA;
        CancellationException th;
        rr3 rr3Var2;
        j53 j53Var3;
        String str3;
        om2 om2Var3;
        ks3 ks3Var2;
        rk2 rk2Var2;
        al2 al2Var;
        AdRequest adRequest3;
        int i3;
        int i4;
        om2 om2Var4;
        sk2 sk2Var;
        AdRequest adRequest4;
        rr3 rr3VarA2;
        rr3 rr3Var3;
        CancellationException th2;
        rr3 rr3Var4;
        int iOrdinal;
        al2 al2Var2;
        j53 j53Var4;
        String str4;
        ks3 ks3Var3;
        rk2 rk2Var3;
        int i5;
        al2 al2Var3 = this;
        if (r10Var instanceof wk2) {
            wk2Var = (wk2) r10Var;
            int i6 = wk2Var.m;
            if ((i6 & Integer.MIN_VALUE) != 0) {
                wk2Var.m = i6 - Integer.MIN_VALUE;
            } else {
                wk2Var = new wk2(al2Var3, r10Var);
            }
        }
        Object objA = wk2Var.k;
        Object objF = xz0.f();
        int i7 = wk2Var.m;
        boolean z = true;
        z = true;
        z = true;
        if (i7 == 0) {
            n32.b(objA);
            n03 n03Var = new n03();
            ks3 ks3Var4 = new ks3(n03Var, new tn1(), new m33(), new zb());
            j53Var2 = j53Var;
            n03Var.c = j53Var2;
            defpackage.cj3 cj3Var = al2Var3.c;
            cj3Var.getClass();
            int iIntValue = ((Number) cj3Var.a("gads:pc:max_fill_retry_attempts", 5, yr.f)).intValue() + 1;
            defpackage.cj3 cj3Var2 = al2Var3.c;
            cj3Var2.getClass();
            a aVar = s80.b;
            adRequest2 = adRequest;
            rk2 rk2Var4 = new rk2(iIntValue, adRequest2, ((s80) cj3Var2.a("gads:pc:fill_initial_refresh_interval", hc4.a(5, defpackage.w80.f, "gads:pc:fill_initial_refresh_interval", "key"), yr.j)).W());
            ks3Var = ks3Var4;
            wk2Var2 = wk2Var;
            rk2Var = rk2Var4;
            str2 = str;
            i2 = i;
            om2Var2 = om2Var;
            if (rk2Var.d < rk2Var.a) {
            }
        } else if (i7 == 1) {
            i5 = wk2Var.j;
            rr3Var3 = wk2Var.i;
            rr3Var4 = wk2Var.h;
            rk2Var3 = wk2Var.g;
            ks3Var3 = wk2Var.f;
            om2Var4 = wk2Var.e;
            str4 = wk2Var.d;
            j53Var4 = wk2Var.c;
            adRequest4 = wk2Var.b;
            al2Var2 = wk2Var.a;
            try {
                n32.b(objA);
                sk2 sk2Var2 = (sk2) objA;
                fu.a(rr3Var3, (Throwable) null);
                wk2 wk2Var3 = wk2Var;
                sk2Var = sk2Var2;
                str2 = str4;
                ks3Var2 = ks3Var3;
                rk2Var = rk2Var3;
                wk2Var2 = wk2Var3;
                i4 = i5;
                j53Var2 = j53Var4;
                al2Var3 = al2Var2;
                iOrdinal = sk2Var.ordinal();
                if (iOrdinal == 0) {
                }
            } catch (Throwable th3) {
                th2 = th3;
                rr3VarA2 = rr3Var4;
                rr3VarA2.b(th2);
                if (th2 instanceof la4) {
                    if (!(th2 instanceof dw2) && !(th2 instanceof CancellationException)) {
                        rr3VarA2.a(th2);
                    }
                    if (!(th2 instanceof dw2)) {
                        if (!(th2 instanceof CancellationException)) {
                            if (th2 instanceof w01) {
                                throw th2;
                            }
                            throw new b01(th2);
                        }
                        throw new wz0(th2);
                    }
                    throw new i21((dw2) th2);
                }
                throw th2;
            }
        } else {
            if (i7 != 2) {
                if (i7 != 3) {
                    t72.a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                int i8 = wk2Var.j;
                rk2 rk2Var5 = wk2Var.g;
                ks3 ks3Var5 = wk2Var.f;
                om2Var4 = wk2Var.e;
                String str5 = wk2Var.d;
                j53 j53Var5 = wk2Var.c;
                adRequest4 = wk2Var.b;
                al2 al2Var4 = wk2Var.a;
                n32.b(objA);
                j53Var2 = j53Var5;
                ks3 ks3Var6 = ks3Var5;
                rk2Var = rk2Var5;
                om2Var2 = om2Var4;
                ks3Var = ks3Var6;
                wk2Var2 = wk2Var;
                str2 = str5;
                i2 = i8;
                al2Var3 = al2Var4;
                adRequest2 = adRequest4;
                z = true;
                if (rk2Var.d < rk2Var.a) {
                    if (al2Var3.a(adRequest2, j53Var2) != null) {
                        return qk2.c;
                    }
                    rk2Var.d += z ? 1 : 0;
                    g83 g83Var = al2Var3.f;
                    s11 s11Var = s11.CUI_NAME_PERSISTENT_CACHE_FILL;
                    List listL = tv.l();
                    if (hs3.b().a == null) {
                        rr3VarA2 = g83.a(g83Var, s11Var, listL, ks3Var);
                        try {
                            wk2Var2.a = al2Var3;
                            wk2Var2.b = adRequest2;
                            wk2Var2.c = j53Var2;
                            wk2Var2.d = str2;
                            wk2Var2.e = om2Var2;
                            wk2Var2.f = ks3Var;
                            wk2Var2.g = rk2Var;
                            wk2Var2.h = rr3VarA2;
                            wk2Var2.i = rr3VarA2;
                            wk2Var2.j = i2;
                            wk2Var2.m = z ? 1 : 0;
                            al2 al2Var5 = al2Var3;
                            String str6 = str2;
                            int i9 = i2;
                            om2 om2Var5 = om2Var2;
                            j53 j53Var6 = j53Var2;
                            wk2 wk2Var4 = wk2Var2;
                            rk2 rk2Var6 = rk2Var;
                            AdRequest adRequest5 = adRequest2;
                            objA = al2Var5.a(adRequest5, j53Var6, str6, i9, rk2Var6, om2Var5, (r10) wk2Var4);
                            al2Var2 = al2Var5;
                            j53Var4 = j53Var6;
                            str4 = str6;
                            i5 = i9;
                            rk2Var3 = rk2Var6;
                            wk2Var = wk2Var4;
                            if (objA != objF) {
                                adRequest4 = adRequest5;
                                rr3Var4 = rr3VarA2;
                                ks3Var3 = ks3Var;
                                om2Var4 = om2Var5;
                                rr3Var3 = rr3Var4;
                                sk2 sk2Var22 = (sk2) objA;
                                fu.a(rr3Var3, (Throwable) null);
                                wk2 wk2Var32 = wk2Var;
                                sk2Var = sk2Var22;
                                str2 = str4;
                                ks3Var2 = ks3Var3;
                                rk2Var = rk2Var3;
                                wk2Var2 = wk2Var32;
                                i4 = i5;
                                j53Var2 = j53Var4;
                                al2Var3 = al2Var2;
                                iOrdinal = sk2Var.ordinal();
                                if (iOrdinal == 0) {
                                    return qk2.a;
                                }
                                if (iOrdinal == z) {
                                    return qk2.b;
                                }
                                if (iOrdinal == 2) {
                                    if (rk2Var.d >= rk2Var.a) {
                                        i2 = i4;
                                        om2Var2 = om2Var4;
                                        ks3Var = ks3Var2;
                                        adRequest2 = adRequest4;
                                        if (rk2Var.d < rk2Var.a) {
                                        }
                                    } else {
                                        long j = rk2Var.c;
                                        defpackage.cj3 cj3Var3 = al2Var3.c;
                                        cj3Var3.getClass();
                                        Double dValueOf = Double.valueOf(0.1d);
                                        kr krVar = yr.c;
                                        Object obj = objF;
                                        double dDoubleValue = ((Number) cj3Var3.a("gads:pc:fill_interval_jitter", dValueOf, krVar)).doubleValue();
                                        defpackage.cj3 cj3Var4 = al2Var3.c;
                                        cj3Var4.getClass();
                                        double dDoubleValue2 = ((Number) cj3Var4.a("gads:pc:fill_retry_interval_multiplier", Double.valueOf(1.5d), krVar)).doubleValue();
                                        defpackage.cj3 cj3Var5 = al2Var3.c;
                                        cj3Var5.getClass();
                                        a aVar2 = s80.b;
                                        long jW = ((s80) cj3Var5.a("gads:pc:fill_max_refresh_interval", hc4.a(1, defpackage.w80.g, "gads:pc:fill_max_refresh_interval", "key"), yr.j)).W();
                                        al2Var3.g.getClass();
                                        long jW2 = h02.g(s80.k(s80.P(j, (((d02.a.c() * (2.0d * dDoubleValue)) + 1.0d) - dDoubleValue) * dDoubleValue2)), s80.k(jW)).W();
                                        rk2Var.c = jW2;
                                        wk2Var2.a = al2Var3;
                                        wk2Var2.b = adRequest4;
                                        wk2Var2.c = j53Var2;
                                        wk2Var2.d = str2;
                                        wk2Var2.e = om2Var4;
                                        wk2Var2.f = ks3Var2;
                                        wk2Var2.g = rk2Var;
                                        wk2Var2.h = null;
                                        wk2Var2.i = null;
                                        wk2Var2.j = i4;
                                        wk2Var2.m = 3;
                                        objF = obj;
                                        if (t50.b(jW2, wk2Var2) != objF) {
                                            al2Var4 = al2Var3;
                                            i8 = i4;
                                            wk2Var = wk2Var2;
                                            rk2Var5 = rk2Var;
                                            ks3Var5 = ks3Var2;
                                            str5 = str2;
                                            ks3 ks3Var62 = ks3Var5;
                                            rk2Var = rk2Var5;
                                            om2Var2 = om2Var4;
                                            ks3Var = ks3Var62;
                                            wk2Var2 = wk2Var;
                                            str2 = str5;
                                            i2 = i8;
                                            al2Var3 = al2Var4;
                                            adRequest2 = adRequest4;
                                            z = true;
                                            if (rk2Var.d < rk2Var.a) {
                                            }
                                        }
                                    }
                                } else if (iOrdinal != 3) {
                                    i2 = i4;
                                    om2Var2 = om2Var4;
                                    ks3Var = ks3Var2;
                                    adRequest2 = adRequest4;
                                    z = true;
                                    if (rk2Var.d < rk2Var.a) {
                                    }
                                } else {
                                    return qk2.c;
                                }
                            }
                        } catch (Throwable th4) {
                            th2 = th4;
                            rr3Var3 = rr3VarA2;
                            try {
                                rr3VarA2.b(th2);
                                if (th2 instanceof la4) {
                                }
                            } finally {
                            }
                        }
                    } else {
                        al2 al2Var6 = al2Var3;
                        int i10 = i2;
                        j53 j53Var7 = j53Var2;
                        wk2 wk2Var5 = wk2Var2;
                        rk2 rk2Var7 = rk2Var;
                        AdRequest adRequest6 = adRequest2;
                        String str7 = str2;
                        rr3VarA = hs3.a(s11Var, tv.l(), z);
                        try {
                            wk2Var5.a = al2Var6;
                            wk2Var5.b = adRequest6;
                            wk2Var5.c = j53Var7;
                            wk2Var5.d = str7;
                            wk2Var5.e = om2Var2;
                            wk2Var5.f = ks3Var;
                            wk2Var5.g = rk2Var7;
                            wk2Var5.h = rr3VarA;
                            wk2Var5.i = rr3VarA;
                            wk2Var5.j = i10;
                            wk2Var5.m = 2;
                            om2 om2Var6 = om2Var2;
                            Object objA2 = al2Var6.a(adRequest6, j53Var7, str7, i10, rk2Var7, om2Var6, (r10) wk2Var5);
                            if (objA2 != objF) {
                                rr3Var = rr3VarA;
                                rr3Var2 = rr3Var;
                                ks3Var2 = ks3Var;
                                al2Var = al2Var6;
                                adRequest3 = adRequest6;
                                j53Var3 = j53Var7;
                                str3 = str7;
                                rk2Var2 = rk2Var7;
                                om2Var3 = om2Var6;
                                wk2Var = wk2Var5;
                                objA = objA2;
                                i3 = i10;
                                sk2 sk2Var3 = (sk2) objA;
                                fu.a(rr3Var, (Throwable) null);
                                i4 = i3;
                                al2Var3 = al2Var;
                                rk2Var = rk2Var2;
                                om2Var4 = om2Var3;
                                wk2Var2 = wk2Var;
                                sk2Var = sk2Var3;
                                str2 = str3;
                                adRequest4 = adRequest3;
                                j53Var2 = j53Var3;
                                iOrdinal = sk2Var.ordinal();
                                if (iOrdinal == 0) {
                                }
                            }
                        } catch (Throwable th5) {
                            th = th5;
                            rr3Var = rr3VarA;
                            try {
                                rr3VarA.b(th);
                                if (th instanceof la4) {
                                    if (!(th instanceof dw2) && !(th instanceof CancellationException)) {
                                        rr3VarA.a(th);
                                    }
                                    if (!(th instanceof dw2)) {
                                        if (!(th instanceof CancellationException)) {
                                            if (th instanceof w01) {
                                                throw th;
                                            }
                                            throw new b01(th);
                                        }
                                        throw new wz0(th);
                                    }
                                    throw new i21((dw2) th);
                                }
                                throw th;
                            } finally {
                                try {
                                    throw th;
                                } finally {
                                }
                            }
                        }
                    }
                    return objF;
                }
                return qk2.b;
            }
            i3 = wk2Var.j;
            rr3Var = wk2Var.i;
            rr3Var2 = wk2Var.h;
            rk2Var2 = wk2Var.g;
            ks3Var2 = wk2Var.f;
            om2Var3 = wk2Var.e;
            str3 = wk2Var.d;
            j53Var3 = wk2Var.c;
            adRequest3 = wk2Var.b;
            al2Var = wk2Var.a;
            try {
                n32.b(objA);
                sk2 sk2Var32 = (sk2) objA;
                fu.a(rr3Var, (Throwable) null);
                i4 = i3;
                al2Var3 = al2Var;
                rk2Var = rk2Var2;
                om2Var4 = om2Var3;
                wk2Var2 = wk2Var;
                sk2Var = sk2Var32;
                str2 = str3;
                adRequest4 = adRequest3;
                j53Var2 = j53Var3;
                iOrdinal = sk2Var.ordinal();
                if (iOrdinal == 0) {
                }
            } catch (Throwable th6) {
                th = th6;
                rr3VarA = rr3Var2;
                rr3VarA.b(th);
                if (th instanceof la4) {
                }
            }
        }
    }

    public final void a(List list, i2 i2Var, ec3 ec3Var, int i, String str) {
        o20 o20Var = this.a;
        xk2 xk2Var = new xk2(this, list, ec3Var, i2Var, i, str, null);
        sb0 sb0Var = sb0.a;
        o20Var.getClass();
        sb0Var.getClass();
        zn.d(o20Var, sb0Var, (s20) null, new ws3(xk2Var, null), 2, (Object) null);
    }

    public final void a(AdRequest adRequest, j53 j53Var, int i, om2 om2Var) {
        adRequest.getClass();
        j53Var.getClass();
        if (this.b.b(adRequest, j53Var) && a(adRequest, j53Var) == null) {
            o20 o20Var = this.a;
            zk2 zk2Var = new zk2(this, j53Var, om2Var, adRequest, i, null);
            sb0 sb0Var = sb0.a;
            o20Var.getClass();
            sb0Var.getClass();
            zn.d(o20Var, sb0Var, (s20) null, new ws3(zk2Var, null), 2, (Object) null);
        }
    }
}
