package ads_mobile_sdk;

import com.google.gson.JsonObject;
import defpackage.ja4;
import defpackage.la4;
import java.util.List;
import java.util.concurrent.CancellationException;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class tu0 extends lt2 implements bn0 {
    public rr3 a;
    public rr3 b;
    public int c;
    public final /* synthetic */ bv0 d;
    public final /* synthetic */ g32 e;
    public final /* synthetic */ JsonObject f;
    public final /* synthetic */ String g;
    public final /* synthetic */ boolean h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tu0(bv0 bv0Var, g32 g32Var, JsonObject jsonObject, String str, boolean z, r10 r10Var) {
        super(2, r10Var);
        this.d = bv0Var;
        this.e = g32Var;
        this.f = jsonObject;
        this.g = str;
        this.h = z;
    }

    public final r10 create(Object obj, r10 r10Var) {
        return new tu0(this.d, this.e, this.f, this.g, this.h, r10Var);
    }

    public final Object invoke(Object obj, Object obj2) {
        return create((o20) obj, (r10) obj2).invokeSuspend(j03.a);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:119:0x01be A[Catch: all -> 0x0199, TRY_LEAVE, TryCatch #6 {all -> 0x0199, blocks: (B:97:0x0186, B:99:0x018d, B:101:0x0191, B:103:0x0195, B:106:0x019b, B:108:0x019f, B:110:0x01a3, B:112:0x01a7, B:113:0x01a8, B:114:0x01ad, B:115:0x01ae, B:116:0x01b5, B:117:0x01b6, B:118:0x01bd, B:119:0x01be), top: B:136:0x0186 }] */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00f5 A[Catch: all -> 0x002b, TryCatch #8 {all -> 0x002b, blocks: (B:14:0x0026, B:39:0x00ef, B:41:0x00f5, B:42:0x00fa), top: B:139:0x0026 }] */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0110 A[Catch: all -> 0x011c, TryCatch #9 {all -> 0x011c, blocks: (B:50:0x0109, B:52:0x0110, B:54:0x0114, B:56:0x0118, B:59:0x011e, B:61:0x0122, B:63:0x0126, B:65:0x012a, B:66:0x012b, B:67:0x0130, B:68:0x0131, B:69:0x0138, B:70:0x0139, B:71:0x0140, B:72:0x0141), top: B:141:0x0109 }] */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0141 A[Catch: all -> 0x011c, TRY_LEAVE, TryCatch #9 {all -> 0x011c, blocks: (B:50:0x0109, B:52:0x0110, B:54:0x0114, B:56:0x0118, B:59:0x011e, B:61:0x0122, B:63:0x0126, B:65:0x012a, B:66:0x012b, B:67:0x0130, B:68:0x0131, B:69:0x0138, B:70:0x0139, B:71:0x0140, B:72:0x0141), top: B:141:0x0109 }] */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0171 A[Catch: all -> 0x0019, TryCatch #7 {all -> 0x0019, blocks: (B:7:0x0014, B:84:0x016b, B:86:0x0171, B:87:0x0176), top: B:137:0x0014 }] */
    /* JADX WARN: Removed duplicated region for block: B:99:0x018d A[Catch: all -> 0x0199, TryCatch #6 {all -> 0x0199, blocks: (B:97:0x0186, B:99:0x018d, B:101:0x0191, B:103:0x0195, B:106:0x019b, B:108:0x019f, B:110:0x01a3, B:112:0x01a7, B:113:0x01a8, B:114:0x01ad, B:115:0x01ae, B:116:0x01b5, B:117:0x01b6, B:118:0x01bd, B:119:0x01be), top: B:136:0x0186 }] */
    /* JADX WARN: Type inference failed for: r12v30, types: [ads_mobile_sdk.rr3] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        rr3 rr3VarA;
        CancellationException th;
        rr3 rr3Var;
        defpackage.g44 g44Var;
        tu2 tu2VarA;
        CancellationException th2;
        rr3 rr3Var2;
        defpackage.g44 g44Var2;
        ja4 ja4Var;
        ja4 ja4Var2;
        Object objF = xz0.f();
        int i = this.c;
        if (i == 0) {
            n32.b(obj);
            JsonObject jsonObject = new JsonObject();
            bv0 bv0Var = this.d;
            g32 g32Var = this.e;
            JsonObject jsonObject2 = this.f;
            String str = this.g;
            boolean z = this.h;
            jsonObject.x("ad", bv0Var.g);
            if (g32Var != null) {
                jsonObject.x("asset_view_signal", g32Var.a);
                jsonObject.x("ad_view_signal", g32Var.b);
                jsonObject.x("scroll_view_signal", g32Var.c);
                jsonObject.x("lock_screen_signal", g32Var.d);
                jsonObject.x("screen", g32Var.e);
            }
            if (jsonObject2 != null) {
                jsonObject.x("provided_signals", jsonObject2);
            }
            if (str != null) {
                jsonObject.B("view_signals", str);
            }
            jsonObject.y("policy_validator_enabled", fn.a(z));
            ex0 ex0Var = bv0Var.y;
            ex0Var.getClass();
            if (((Boolean) ex0Var.a("gads:enable_placement_id:enabled", Boolean.TRUE, yr.b)).booleanValue() && bv0Var.C.a.get() > 0) {
                jsonObject.z("placement_id", fn.d(bv0Var.C.a.get()));
            }
            bv0 bv0Var2 = this.d;
            g83 g83Var = bv0Var2.n;
            s11 s11Var = s11.CUI_NAME_NATIVE_AD_HANDLE_MEDIA_VIEW_READY;
            ks3 ks3Var = bv0Var2.o;
            List listL = tv.l();
            if (hs3.b().a == null) {
                tu2VarA = g83.a(g83Var, s11Var, listL, ks3Var);
                try {
                    g44Var2 = bv0Var2.q;
                    this.a = tu2VarA;
                    this.b = tu2VarA;
                } catch (Throwable th3) {
                    th2 = th3;
                }
                try {
                    this.c = 1;
                    g44Var2.getClass();
                    String string = jsonObject.toString();
                    string.getClass();
                    obj = g44Var2.a("google.afma.nativeAds.handleNativeAdSignalsLogging", string, (r10) this);
                    if (obj != objF) {
                        rr3Var2 = tu2VarA;
                        ja4Var = (ja4) obj;
                        if (ja4Var instanceof i01) {
                        }
                        j03 j03Var = j03.a;
                        fu.a(rr3Var2, (Throwable) null);
                    }
                } catch (Throwable th4) {
                    th2 = th4;
                    rr3Var2 = tu2VarA;
                    tu2VarA.b(th2);
                    if (!(th2 instanceof la4)) {
                        throw th2;
                    }
                    if (!(th2 instanceof dw2) && !(th2 instanceof CancellationException)) {
                        tu2VarA.a(th2);
                    }
                    if (th2 instanceof dw2) {
                        throw new i21((dw2) th2);
                    }
                    if (th2 instanceof CancellationException) {
                        throw new wz0(th2);
                    }
                    if (th2 instanceof w01) {
                        throw th2;
                    }
                    throw new b01(th2);
                }
            } else {
                rr3VarA = hs3.a(s11Var, tv.l(), true);
                try {
                    g44Var = bv0Var2.q;
                    this.a = rr3VarA;
                    this.b = rr3VarA;
                } catch (Throwable th5) {
                    th = th5;
                }
                try {
                    this.c = 2;
                    g44Var.getClass();
                    String string2 = jsonObject.toString();
                    string2.getClass();
                    obj = g44Var.a("google.afma.nativeAds.handleNativeAdSignalsLogging", string2, (r10) this);
                    if (obj != objF) {
                        rr3Var = rr3VarA;
                        ja4Var2 = (ja4) obj;
                        if (ja4Var2 instanceof i01) {
                        }
                        j03 j03Var2 = j03.a;
                        fu.a(rr3Var, (Throwable) null);
                    }
                } catch (Throwable th6) {
                    th = th6;
                    rr3Var = rr3VarA;
                    rr3VarA.b(th);
                    if (!(th instanceof la4)) {
                        throw th;
                    }
                    if (!(th instanceof dw2) && !(th instanceof CancellationException)) {
                        rr3VarA.a(th);
                    }
                    if (th instanceof dw2) {
                        throw new i21((dw2) th);
                    }
                    if (th instanceof CancellationException) {
                        throw new wz0(th);
                    }
                    if (th instanceof w01) {
                        throw th;
                    }
                    throw new b01(th);
                }
            }
            return objF;
        }
        if (i == 1) {
            rr3Var2 = this.b;
            ?? r12 = this.a;
            try {
                n32.b(obj);
                ja4Var = (ja4) obj;
                if (ja4Var instanceof i01) {
                    xs3.a((i01) ja4Var, false);
                }
                j03 j03Var3 = j03.a;
                fu.a(rr3Var2, (Throwable) null);
            } catch (Throwable th7) {
                th2 = th7;
                tu2VarA = r12;
                try {
                    tu2VarA.b(th2);
                    if (!(th2 instanceof la4)) {
                    }
                } finally {
                }
            }
        } else {
            if (i != 2) {
                t72.a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            rr3Var = this.b;
            rr3 rr3Var3 = this.a;
            try {
                n32.b(obj);
                ja4Var2 = (ja4) obj;
                if (ja4Var2 instanceof i01) {
                    xs3.a((i01) ja4Var2, false);
                }
                j03 j03Var22 = j03.a;
                fu.a(rr3Var, (Throwable) null);
            } catch (Throwable th8) {
                th = th8;
                rr3VarA = rr3Var3;
                try {
                    rr3VarA.b(th);
                    if (!(th instanceof la4)) {
                    }
                } finally {
                    try {
                        throw th;
                    } finally {
                    }
                }
            }
        }
        return j03.a;
    }
}
