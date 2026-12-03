package ads_mobile_sdk;

import android.content.Context;
import android.view.View;
import android.widget.RelativeLayout;
import android.widget.Toolbar;
import defpackage.ja4;
import defpackage.la4;
import defpackage.me3;
import defpackage.rk3;
import defpackage.u04;
import defpackage.ut3;
import defpackage.z94;
import java.io.Closeable;
import java.util.List;
import java.util.concurrent.CancellationException;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class nu3 extends ez0 {
    public static final /* synthetic */ int b0 = 0;
    public final mb0 T;
    public final ks3 U;
    public final iz3 V;
    public final defpackage.v34 W;
    public final g83 X;
    public r31 Y;
    public boolean Z;
    public String a0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nu3(Context context, o20 o20Var, a20 a20Var, o20 o20Var2, a20 a20Var2, ex0 ex0Var, z94 z94Var, String str, j53 j53Var, zy zyVar, i2 i2Var, f0 f0Var, v3 v3Var, rk3 rk3Var, o21 o21Var, mb0 mb0Var, ks3 ks3Var, iz3 iz3Var, defpackage.v34 v34Var, ut3 ut3Var, g83 g83Var) {
        super(context, o20Var, a20Var, o20Var2, a20Var2, ex0Var, z94Var, str, j53Var, zyVar, i2Var, f0Var, v3Var, rk3Var, o21Var, ut3Var);
        context.getClass();
        o20Var.getClass();
        a20Var.getClass();
        o20Var2.getClass();
        a20Var2.getClass();
        ex0Var.getClass();
        z94Var.getClass();
        str.getClass();
        j53Var.getClass();
        zyVar.getClass();
        i2Var.getClass();
        f0Var.getClass();
        v3Var.getClass();
        rk3Var.getClass();
        o21Var.getClass();
        mb0Var.getClass();
        ks3Var.getClass();
        iz3Var.getClass();
        v34Var.getClass();
        ut3Var.getClass();
        g83Var.getClass();
        this.T = mb0Var;
        this.U = ks3Var;
        this.V = iz3Var;
        this.W = v34Var;
        this.X = g83Var;
    }

    /* JADX WARN: Code restructure failed: missing block: B:25:0x0064, code lost:
    
        if (r6.a(r7, (r10) r0) == r1) goto L26;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Object b(nu3 nu3Var, r10 r10Var) {
        eu3 eu3Var;
        if (r10Var instanceof eu3) {
            eu3Var = (eu3) r10Var;
            int i = eu3Var.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                eu3Var.d = i - Integer.MIN_VALUE;
            } else {
                eu3Var = new eu3(nu3Var, r10Var);
            }
        }
        Object objB = eu3Var.b;
        Object objF = xz0.f();
        int i2 = eu3Var.d;
        boolean z = true;
        if (i2 == 0) {
            n32.b(objB);
            eu3Var.a = nu3Var;
            eu3Var.d = 1;
            nu3Var.getClass();
            objB = ez0.b((ez0) nu3Var, (r10) eu3Var);
            if (objB != objF) {
            }
            return objF;
        }
        if (i2 != 1) {
            if (i2 == 2) {
                n32.b(objB);
                return fn.a(z);
            }
            t72.a("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        nu3Var = eu3Var.a;
        n32.b(objB);
        if (((Boolean) objB).booleanValue()) {
            r31 r31Var = nu3Var.Y;
            if (r31Var == null) {
                vz0.l("previousWebView");
                r31Var = null;
            }
            eu3Var.a = null;
            eu3Var.d = 2;
        } else {
            z = false;
        }
        return fn.a(z);
    }

    /* JADX WARN: Removed duplicated region for block: B:45:0x015a  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0194  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x01cd  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x01d0  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x01d7  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x01e9  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x01ee  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0200  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0207  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0213  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0231  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001a  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0246  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(boolean z, int i, boolean z2, String str, String str2, String str3, r31 r31Var, boolean z3, boolean z4, r10 r10Var) throws ok1 {
        ku3 ku3Var;
        boolean z5;
        boolean z6;
        boolean z7;
        Object obj;
        Object objA;
        boolean z8;
        int i2;
        String str4;
        String str5;
        String str6;
        nu3 nu3Var;
        boolean z9;
        h41 h41Var;
        boolean z10;
        String str7;
        int i3;
        String str8;
        String str9;
        ex0 ex0Var;
        h41 h41Var2;
        boolean z11;
        nu3 nu3Var2;
        boolean z12;
        boolean z13;
        r31 r31Var2;
        boolean z14;
        boolean z15;
        Context contextG;
        if (r10Var instanceof ku3) {
            ku3Var = (ku3) r10Var;
            int i4 = ku3Var.m;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                ku3Var.m = i4 - Integer.MIN_VALUE;
            } else {
                ku3Var = new ku3(this, r10Var);
            }
        }
        ku3 ku3Var2 = ku3Var;
        Object objA2 = ku3Var2.k;
        Object objF = xz0.f();
        int i5 = ku3Var2.m;
        if (i5 == 0) {
            n32.b(objA2);
            this.a0 = str;
            this.Y = r31Var;
            iz3 iz3Var = this.V;
            v14 v14Var = new v14(u14.d, 0, 0, 14);
            ks3 ks3Var = this.U;
            mb0 mb0Var = this.T;
            ku3Var2.a = this;
            ku3Var2.b = str;
            ku3Var2.c = str2;
            ku3Var2.d = str3;
            ku3Var2.f = z;
            ku3Var2.j = i;
            z5 = z2;
            ku3Var2.g = z5;
            z6 = z3;
            ku3Var2.h = z6;
            ku3Var2.i = z4;
            ku3Var2.m = 1;
            z7 = false;
            obj = null;
            objA = iz3.a(iz3Var, v14Var, ks3Var, mb0Var, (eo2) null, (t91) null, ku3Var2, 56);
            if (objA != objF) {
                z8 = z;
                i2 = i;
                str4 = str3;
                str5 = str;
                str6 = str2;
                nu3Var = this;
                z9 = z4;
            }
            return objF;
        }
        if (i5 != 1) {
            if (i5 == 2) {
                z9 = ku3Var2.i;
                z10 = ku3Var2.h;
                boolean z16 = ku3Var2.g;
                int i6 = ku3Var2.j;
                boolean z17 = ku3Var2.f;
                h41Var = ku3Var2.e;
                str9 = ku3Var2.d;
                str7 = ku3Var2.c;
                str8 = (String) ku3Var2.b;
                nu3Var = ku3Var2.a;
                n32.b(objA2);
                z5 = z16;
                i3 = i6;
                z8 = z17;
                if (str8 != null && str7 == null) {
                    xs3.a("Cannot open two piece expandable with no url or html", null, 6);
                    return j03.a;
                }
                ex0Var = nu3Var.e;
                ex0Var.getClass();
                if (((Boolean) ex0Var.a("gads:should_show_two_piece_activity_before_load", Boolean.TRUE, yr.b)).booleanValue()) {
                    h41Var2 = h41Var;
                    r31 r31Var3 = h41Var2.a;
                    ku3Var2.a = nu3Var;
                    ku3Var2.b = h41Var2;
                    ku3Var2.c = null;
                    ku3Var2.d = null;
                    ku3Var2.e = null;
                    ku3Var2.f = z8;
                    ku3Var2.j = i3;
                    ku3Var2.g = z5;
                    ku3Var2.h = z10;
                    ku3Var2.i = z9;
                    ku3Var2.m = 3;
                    objA2 = nu3Var.a(r31Var3, str8, str7, str9, (r10) ku3Var2);
                    if (objA2 != objF) {
                        z11 = z5;
                        nu3Var2 = nu3Var;
                        if (((Boolean) objA2).booleanValue()) {
                        }
                    }
                    return objF;
                }
                o20 o20Var = nu3Var.d;
                h41 h41Var3 = h41Var;
                lu3 lu3Var = new lu3(nu3Var, h41Var3, str8, str7, str9, null);
                h41Var2 = h41Var3;
                sb0 sb0Var = sb0.a;
                o20Var.getClass();
                sb0Var.getClass();
                zn.d(o20Var, sb0Var, (s20) null, new ws3(lu3Var, null), 2, (Object) null);
                h41 h41Var4 = h41Var2;
                if (z5) {
                }
                nu3Var.R = z12;
                if (z9) {
                }
                nu3Var.Z = z13;
                r31Var2 = nu3Var.Y;
                if (r31Var2 == null) {
                }
                if (r31Var2.o.get()) {
                }
                z15 = z14;
                nu3Var.S = z15;
                nu3Var.u = z8;
                nu3Var.L = i3;
                nu3Var.v = z14;
                nu3Var.x = z10;
                contextG = nu3Var.P.g();
                if (contextG == null) {
                }
                h41Var4.getClass();
                nu3Var.r = h41Var4;
                h41Var4.getClass();
                nu3Var.I = h41Var4;
                o20 o20Var2 = nu3Var.b;
                mu3 mu3Var = new mu3(nu3Var, contextG, null);
                sb0 sb0Var2 = sb0.a;
                o20Var2.getClass();
                sb0Var2.getClass();
                zn.d(o20Var2, sb0Var2, (s20) null, new ws3(mu3Var, null), 2, (Object) null);
                return j03.a;
            }
            if (i5 != 3) {
                t72.a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            z9 = ku3Var2.i;
            z10 = ku3Var2.h;
            z11 = ku3Var2.g;
            i3 = ku3Var2.j;
            z8 = ku3Var2.f;
            h41Var2 = (h41) ku3Var2.b;
            nu3Var2 = ku3Var2.a;
            n32.b(objA2);
            if (((Boolean) objA2).booleanValue()) {
                return j03.a;
            }
            z5 = z11;
            nu3Var = nu3Var2;
            h41 h41Var42 = h41Var2;
            if (z5) {
                r31 r31Var4 = nu3Var.Y;
                if (r31Var4 == null) {
                    vz0.l("previousWebView");
                    r31Var4 = null;
                }
                if (!r31Var4.o.get()) {
                    z12 = true;
                }
            } else {
                z12 = false;
            }
            nu3Var.R = z12;
            if (z9) {
                r31 r31Var5 = nu3Var.Y;
                if (r31Var5 == null) {
                    vz0.l("previousWebView");
                    r31Var5 = null;
                }
                if (!r31Var5.o.get()) {
                    z13 = true;
                }
            } else {
                z13 = false;
            }
            nu3Var.Z = z13;
            r31Var2 = nu3Var.Y;
            if (r31Var2 == null) {
                vz0.l("previousWebView");
                r31Var2 = null;
            }
            if (r31Var2.o.get()) {
                r31 r31Var6 = nu3Var.Y;
                if (r31Var6 == null) {
                    vz0.l("previousWebView");
                    r31Var6 = null;
                }
                v14 v14VarE = r31Var6.e();
                z14 = false;
                if (!vz0.a(v14VarE, new v14(u14.d, 0, 0, 14))) {
                    z15 = true;
                }
                nu3Var.S = z15;
                nu3Var.u = z8;
                nu3Var.L = i3;
                nu3Var.v = z14;
                nu3Var.x = z10;
                contextG = nu3Var.P.g();
                if (contextG == null) {
                    contextG = nu3Var.a;
                }
                h41Var42.getClass();
                nu3Var.r = h41Var42;
                h41Var42.getClass();
                nu3Var.I = h41Var42;
                o20 o20Var22 = nu3Var.b;
                mu3 mu3Var2 = new mu3(nu3Var, contextG, null);
                sb0 sb0Var22 = sb0.a;
                o20Var22.getClass();
                sb0Var22.getClass();
                zn.d(o20Var22, sb0Var22, (s20) null, new ws3(mu3Var2, null), 2, (Object) null);
                return j03.a;
            }
            z14 = false;
            z15 = z14;
            nu3Var.S = z15;
            nu3Var.u = z8;
            nu3Var.L = i3;
            nu3Var.v = z14;
            nu3Var.x = z10;
            contextG = nu3Var.P.g();
            if (contextG == null) {
            }
            h41Var42.getClass();
            nu3Var.r = h41Var42;
            h41Var42.getClass();
            nu3Var.I = h41Var42;
            o20 o20Var222 = nu3Var.b;
            mu3 mu3Var22 = new mu3(nu3Var, contextG, null);
            sb0 sb0Var222 = sb0.a;
            o20Var222.getClass();
            sb0Var222.getClass();
            zn.d(o20Var222, sb0Var222, (s20) null, new ws3(mu3Var22, null), 2, (Object) null);
            return j03.a;
        }
        z9 = ku3Var2.i;
        boolean z18 = ku3Var2.h;
        boolean z19 = ku3Var2.g;
        i2 = ku3Var2.j;
        z8 = ku3Var2.f;
        str4 = ku3Var2.d;
        str6 = ku3Var2.c;
        str5 = (String) ku3Var2.b;
        nu3Var = ku3Var2.a;
        n32.b(objA2);
        z6 = z18;
        z5 = z19;
        obj = null;
        objA = objA2;
        z7 = false;
        ja4 ja4Var = (ja4) objA;
        if (ja4Var instanceof i01) {
            xs3.a((i01) ja4Var, z7);
            return j03.a;
        }
        if (!(ja4Var instanceof q01)) {
            defpackage.iq3.a();
            return obj;
        }
        h41 h41Var5 = (h41) ((q01) ja4Var).b;
        r31 r31Var7 = h41Var5.a;
        defpackage.v34 v34Var = nu3Var.W;
        u04 u04VarC = r31Var7.c();
        defpackage.fc3 km0Var = u04VarC instanceof defpackage.fc3 ? (defpackage.fc3) u04VarC : null;
        if (km0Var == null) {
            km0Var = new km0(r31Var7);
        }
        ku3Var2.a = nu3Var;
        ku3Var2.b = str5;
        ku3Var2.c = str6;
        ku3Var2.d = str4;
        ku3Var2.e = h41Var5;
        ku3Var2.f = z8;
        ku3Var2.j = i2;
        ku3Var2.g = z5;
        ku3Var2.h = z6;
        ku3Var2.i = z9;
        ku3Var2.m = 2;
        if (v34Var.a(km0Var, ku3Var2) != objF) {
            String str10 = str6;
            h41Var = h41Var5;
            z10 = z6;
            str7 = str10;
            i3 = i2;
            str8 = str5;
            str9 = str4;
            if (str8 != null) {
            }
            ex0Var = nu3Var.e;
            ex0Var.getClass();
            if (((Boolean) ex0Var.a("gads:should_show_two_piece_activity_before_load", Boolean.TRUE, yr.b)).booleanValue()) {
            }
        }
        return objF;
    }

    @Override // ads_mobile_sdk.yy0
    public final Object c(r10 r10Var) {
        return b(this, r10Var);
    }

    @Override // ads_mobile_sdk.ez0, ads_mobile_sdk.yy0
    public final Object b(r10 r10Var) {
        return a(this, r10Var);
    }

    @Override // ads_mobile_sdk.yy0
    public final Toolbar a(RelativeLayout relativeLayout) {
        relativeLayout.getClass();
        return a(relativeLayout, this.a0);
    }

    /* JADX WARN: Code restructure failed: missing block: B:126:0x01f7, code lost:
    
        if (r2 == r6) goto L127;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:120:0x01d1 A[Catch: all -> 0x01a4, TRY_LEAVE, TryCatch #4 {all -> 0x01a4, blocks: (B:14:0x003c, B:128:0x01fa, B:129:0x01fc, B:17:0x004d, B:118:0x01cd, B:120:0x01d1, B:123:0x01de, B:125:0x01e2, B:20:0x0060, B:105:0x01a1), top: B:171:0x002a }] */
    /* JADX WARN: Removed duplicated region for block: B:123:0x01de A[Catch: all -> 0x01a4, TRY_ENTER, TryCatch #4 {all -> 0x01a4, blocks: (B:14:0x003c, B:128:0x01fa, B:129:0x01fc, B:17:0x004d, B:118:0x01cd, B:120:0x01d1, B:123:0x01de, B:125:0x01e2, B:20:0x0060, B:105:0x01a1), top: B:171:0x002a }] */
    /* JADX WARN: Removed duplicated region for block: B:140:0x021c A[Catch: all -> 0x0228, TryCatch #6 {all -> 0x0228, blocks: (B:138:0x0215, B:140:0x021c, B:142:0x0220, B:144:0x0224, B:147:0x022b, B:149:0x022f, B:151:0x0233, B:153:0x0237, B:154:0x0238, B:155:0x023d, B:156:0x023e, B:157:0x0245, B:158:0x0246, B:159:0x024d, B:160:0x024e), top: B:173:0x0215 }] */
    /* JADX WARN: Removed duplicated region for block: B:160:0x024e A[Catch: all -> 0x0228, TRY_LEAVE, TryCatch #6 {all -> 0x0228, blocks: (B:138:0x0215, B:140:0x021c, B:142:0x0220, B:144:0x0224, B:147:0x022b, B:149:0x022f, B:151:0x0233, B:153:0x0237, B:154:0x0238, B:155:0x023d, B:156:0x023e, B:157:0x0245, B:158:0x0246, B:159:0x024d, B:160:0x024e), top: B:173:0x0215 }] */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00fa A[Catch: all -> 0x00cc, TRY_LEAVE, TryCatch #8 {all -> 0x00cc, blocks: (B:23:0x006e, B:62:0x0125, B:63:0x0127, B:26:0x007f, B:52:0x00f6, B:54:0x00fa, B:57:0x0107, B:59:0x010b, B:29:0x0092, B:39:0x00c9), top: B:171:0x002a }] */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0107 A[Catch: all -> 0x00cc, TRY_ENTER, TryCatch #8 {all -> 0x00cc, blocks: (B:23:0x006e, B:62:0x0125, B:63:0x0127, B:26:0x007f, B:52:0x00f6, B:54:0x00fa, B:57:0x0107, B:59:0x010b, B:29:0x0092, B:39:0x00c9), top: B:171:0x002a }] */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0147 A[Catch: all -> 0x0153, TryCatch #2 {all -> 0x0153, blocks: (B:72:0x0140, B:74:0x0147, B:76:0x014b, B:78:0x014f, B:81:0x0156, B:83:0x015a, B:85:0x015e, B:87:0x0162, B:88:0x0163, B:89:0x0168, B:90:0x0169, B:91:0x0170, B:92:0x0171, B:93:0x0178, B:94:0x0179), top: B:168:0x0140 }] */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0018  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0179 A[Catch: all -> 0x0153, TRY_LEAVE, TryCatch #2 {all -> 0x0153, blocks: (B:72:0x0140, B:74:0x0147, B:76:0x014b, B:78:0x014f, B:81:0x0156, B:83:0x015a, B:85:0x015e, B:87:0x0162, B:88:0x0163, B:89:0x0168, B:90:0x0169, B:91:0x0170, B:92:0x0171, B:93:0x0178, B:94:0x0179), top: B:168:0x0140 }] */
    /* JADX WARN: Type inference failed for: r11v0, types: [ads_mobile_sdk.rr3] */
    /* JADX WARN: Type inference failed for: r11v1 */
    /* JADX WARN: Type inference failed for: r11v10 */
    /* JADX WARN: Type inference failed for: r11v2, types: [ads_mobile_sdk.rr3] */
    /* JADX WARN: Type inference failed for: r11v3 */
    /* JADX WARN: Type inference failed for: r11v5, types: [ads_mobile_sdk.rr3, java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r11v6, types: [ads_mobile_sdk.rr3, ads_mobile_sdk.tu2, java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r11v7 */
    /* JADX WARN: Type inference failed for: r11v8 */
    /* JADX WARN: Type inference failed for: r11v9 */
    /* JADX WARN: Type inference failed for: r14v1, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r14v10 */
    /* JADX WARN: Type inference failed for: r14v16 */
    /* JADX WARN: Type inference failed for: r14v21 */
    /* JADX WARN: Type inference failed for: r14v29 */
    /* JADX WARN: Type inference failed for: r14v3, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r14v34 */
    /* JADX WARN: Type inference failed for: r14v39 */
    /* JADX WARN: Type inference failed for: r14v40 */
    /* JADX WARN: Type inference failed for: r14v41 */
    /* JADX WARN: Type inference failed for: r14v42 */
    /* JADX WARN: Type inference failed for: r14v6 */
    /* JADX WARN: Type inference failed for: r1v35, types: [ads_mobile_sdk.rr3] */
    /* JADX WARN: Type inference failed for: r1v42, types: [ads_mobile_sdk.rr3] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(r31 r31Var, String str, String str2, String str3, r10 r10Var) {
        fu3 fu3Var;
        ?? r14;
        ?? A;
        ?? r142;
        ?? A2;
        r31 r31Var2;
        nu3 nu3Var;
        Closeable closeable;
        Closeable closeable2;
        r31 r31Var3;
        nu3 nu3Var2;
        Closeable closeable3;
        Closeable closeable4;
        ja4 ja4Var;
        Object obj;
        ?? r143;
        ja4 ja4Var2;
        Object obj2;
        ?? r144;
        String str4 = str;
        if (r10Var instanceof fu3) {
            fu3Var = (fu3) r10Var;
            int i = fu3Var.g;
            if ((i & Integer.MIN_VALUE) != 0) {
                fu3Var.g = i - Integer.MIN_VALUE;
            } else {
                fu3Var = new fu3(this, r10Var);
            }
        }
        fu3 fu3Var2 = fu3Var;
        Object objA = fu3Var2.e;
        Object objF = xz0.f();
        try {
            try {
                switch (fu3Var2.g) {
                    case 0:
                        n32.b(objA);
                        g83 g83Var = this.X;
                        s11 s11Var = s11.CUI_NAME_TWO_PIECE_EXPANDABLE_LOAD;
                        ks3 ks3Var = this.U;
                        List listL = tv.l();
                        if (hs3.b().a == null) {
                            A = g83.a(g83Var, s11Var, listL, ks3Var);
                            try {
                                if (str4 != null) {
                                    fu3Var2.a = this;
                                    fu3Var2.b = r31Var;
                                    fu3Var2.c = A;
                                    fu3Var2.d = A;
                                    fu3Var2.g = 1;
                                    objA = r31Var.c(str4, fu3Var2);
                                    if (objA != objF) {
                                        nu3Var2 = this;
                                        r31Var3 = r31Var;
                                        closeable3 = A;
                                        closeable4 = closeable3;
                                        ja4Var = (ja4) objA;
                                        obj = closeable4;
                                        if (!(ja4Var instanceof i01)) {
                                            xs3.a((i01) ja4Var, false);
                                            Boolean boolA = fn.a(false);
                                            fu.a(closeable3, (Throwable) null);
                                            return boolA;
                                        }
                                        Toolbar toolbar = nu3Var2.t;
                                        if (toolbar != null) {
                                            a20 a20Var = nu3Var2.c;
                                            gu3 gu3Var = new gu3(r31Var3, toolbar, null);
                                            fu3Var2.a = obj;
                                            fu3Var2.b = closeable3;
                                            fu3Var2.c = null;
                                            fu3Var2.d = null;
                                            fu3Var2.g = 3;
                                            objA = zn.g(a20Var, gu3Var, fu3Var2);
                                            if (objA == objF) {
                                            }
                                        }
                                        Boolean boolA2 = fn.a(true);
                                        fu.a(closeable3, (Throwable) null);
                                        return boolA2;
                                    }
                                } else if (str2 != null) {
                                    fu3Var2.a = this;
                                    fu3Var2.b = r31Var;
                                    fu3Var2.c = A;
                                    fu3Var2.d = A;
                                    fu3Var2.g = 2;
                                    objA = r31.a(r31Var, str2, str3, false, (r10) fu3Var2, 12);
                                    if (objA != objF) {
                                        r31Var3 = r31Var;
                                        str4 = A;
                                        this = this;
                                        try {
                                            ja4Var = (ja4) objA;
                                            nu3Var2 = r143;
                                            closeable3 = A;
                                            obj = str4;
                                            if (!(ja4Var instanceof i01)) {
                                            }
                                        } catch (Throwable th) {
                                            th = th;
                                            this = A;
                                            A = str4;
                                            r14 = this;
                                            try {
                                                A.b(th);
                                                if (th instanceof la4) {
                                                }
                                            } finally {
                                            }
                                        }
                                    }
                                } else {
                                    xs3.a("Cannot open two piece expandable with no url or html", null, 6);
                                    Boolean boolA3 = fn.a(false);
                                    fu.a((Closeable) A, (Throwable) null);
                                    return boolA3;
                                }
                            } catch (Throwable th2) {
                                th = th2;
                                r14 = A;
                                A.b(th);
                                if (th instanceof la4) {
                                    if (!(th instanceof dw2) && !(th instanceof CancellationException)) {
                                        A.a(th);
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
                            }
                        } else {
                            A2 = hs3.a(s11Var, tv.l(), true);
                            try {
                                if (str4 != null) {
                                    fu3Var2.a = this;
                                    fu3Var2.b = r31Var;
                                    fu3Var2.c = A2;
                                    fu3Var2.d = A2;
                                    fu3Var2.g = 4;
                                    objA = r31Var.c(str4, fu3Var2);
                                    if (objA != objF) {
                                        nu3Var = this;
                                        r31Var2 = r31Var;
                                        closeable = A2;
                                        closeable2 = closeable;
                                        ja4Var2 = (ja4) objA;
                                        obj2 = closeable2;
                                        if (!(ja4Var2 instanceof i01)) {
                                            xs3.a((i01) ja4Var2, false);
                                            Boolean boolA4 = fn.a(false);
                                            fu.a(closeable, (Throwable) null);
                                            return boolA4;
                                        }
                                        Toolbar toolbar2 = nu3Var.t;
                                        if (toolbar2 != null) {
                                            a20 a20Var2 = nu3Var.c;
                                            gu3 gu3Var2 = new gu3(r31Var2, toolbar2, null);
                                            fu3Var2.a = obj2;
                                            fu3Var2.b = closeable;
                                            fu3Var2.c = null;
                                            fu3Var2.d = null;
                                            fu3Var2.g = 6;
                                            objA = zn.g(a20Var2, gu3Var2, fu3Var2);
                                            break;
                                        }
                                        Boolean boolA5 = fn.a(true);
                                        fu.a(closeable, (Throwable) null);
                                        return boolA5;
                                    }
                                } else if (str2 != null) {
                                    fu3Var2.a = this;
                                    fu3Var2.b = r31Var;
                                    fu3Var2.c = A2;
                                    fu3Var2.d = A2;
                                    fu3Var2.g = 5;
                                    objA = r31.a(r31Var, str2, str3, false, (r10) fu3Var2, 12);
                                    if (objA != objF) {
                                        r31Var2 = r31Var;
                                        str4 = A2;
                                        this = this;
                                        try {
                                            ja4Var2 = (ja4) objA;
                                            nu3Var = r144;
                                            closeable = A2;
                                            obj2 = str4;
                                            if (!(ja4Var2 instanceof i01)) {
                                            }
                                        } catch (Throwable th3) {
                                            th = th3;
                                            this = A2;
                                            A2 = str4;
                                            r142 = this;
                                            try {
                                                A2.b(th);
                                                if (th instanceof la4) {
                                                    if (!(th instanceof dw2) && !(th instanceof CancellationException)) {
                                                        A2.a(th);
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
                                } else {
                                    xs3.a("Cannot open two piece expandable with no url or html", null, 6);
                                    Boolean boolA6 = fn.a(false);
                                    fu.a((Closeable) A2, (Throwable) null);
                                    return boolA6;
                                }
                            } catch (Throwable th4) {
                                th = th4;
                                r142 = A2;
                                A2.b(th);
                                if (th instanceof la4) {
                                }
                            }
                        }
                        return objF;
                    case 1:
                        closeable3 = fu3Var2.d;
                        Closeable closeable5 = fu3Var2.c;
                        r31Var3 = (r31) fu3Var2.b;
                        nu3Var2 = (nu3) fu3Var2.a;
                        n32.b(objA);
                        closeable4 = closeable5;
                        ja4Var = (ja4) objA;
                        obj = closeable4;
                        if (!(ja4Var instanceof i01)) {
                        }
                        break;
                    case 2:
                        rr3 rr3Var = fu3Var2.d;
                        ?? r1 = fu3Var2.c;
                        r31Var3 = (r31) fu3Var2.b;
                        nu3 nu3Var3 = (nu3) fu3Var2.a;
                        n32.b(objA);
                        A = rr3Var;
                        r143 = nu3Var3;
                        str4 = r1;
                        ja4Var = (ja4) objA;
                        nu3Var2 = r143;
                        closeable3 = A;
                        obj = str4;
                        if (!(ja4Var instanceof i01)) {
                        }
                        break;
                    case 3:
                        closeable3 = (Closeable) fu3Var2.b;
                        n32.b(objA);
                        Boolean boolA22 = fn.a(true);
                        fu.a(closeable3, (Throwable) null);
                        return boolA22;
                    case 4:
                        closeable = fu3Var2.d;
                        Closeable closeable6 = fu3Var2.c;
                        r31Var2 = (r31) fu3Var2.b;
                        nu3Var = (nu3) fu3Var2.a;
                        n32.b(objA);
                        closeable2 = closeable6;
                        ja4Var2 = (ja4) objA;
                        obj2 = closeable2;
                        if (!(ja4Var2 instanceof i01)) {
                        }
                        break;
                    case 5:
                        rr3 rr3Var2 = fu3Var2.d;
                        ?? r12 = fu3Var2.c;
                        r31Var2 = (r31) fu3Var2.b;
                        nu3 nu3Var4 = (nu3) fu3Var2.a;
                        n32.b(objA);
                        A2 = rr3Var2;
                        r144 = nu3Var4;
                        str4 = r12;
                        ja4Var2 = (ja4) objA;
                        nu3Var = r144;
                        closeable = A2;
                        obj2 = str4;
                        if (!(ja4Var2 instanceof i01)) {
                        }
                        break;
                    case 6:
                        closeable = (Closeable) fu3Var2.b;
                        n32.b(objA);
                        Boolean boolA52 = fn.a(true);
                        fu.a(closeable, (Throwable) null);
                        return boolA52;
                    default:
                        t72.a("call to 'resume' before 'invoke' with coroutine");
                        return null;
                }
            } catch (Throwable th5) {
                th = th5;
            }
        } catch (Throwable th6) {
            th = th6;
        }
    }

    @Override // ads_mobile_sdk.ez0, ads_mobile_sdk.yx0, ads_mobile_sdk.yy0
    public final Object a(View view, r10 r10Var) {
        return a(this, view, r10Var);
    }

    /* JADX WARN: Code restructure failed: missing block: B:32:0x0099, code lost:
    
        if (zn.g(r14, r15, r0) != r1) goto L34;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Object a(nu3 nu3Var, View view, r10 r10Var) {
        hu3 hu3Var;
        if (r10Var instanceof hu3) {
            hu3Var = (hu3) r10Var;
            int i = hu3Var.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                hu3Var.d = i - Integer.MIN_VALUE;
            } else {
                hu3Var = new hu3(nu3Var, r10Var);
            }
        }
        Object obj = hu3Var.b;
        Object objF = xz0.f();
        int i2 = hu3Var.d;
        if (i2 == 0) {
            n32.b(obj);
            hu3Var.a = nu3Var;
            hu3Var.d = 1;
            nu3Var.getClass();
            if (ez0.a(nu3Var, view, hu3Var) != objF) {
            }
            return objF;
        }
        if (i2 == 1) {
            nu3Var = hu3Var.a;
            n32.b(obj);
        } else {
            if (i2 != 2) {
                if (i2 == 3) {
                    n32.b(obj);
                    return j03.a;
                }
                t72.a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            nu3Var = hu3Var.a;
            n32.b(obj);
            o20 o20Var = nu3Var.d;
            iu3 iu3Var = new iu3(nu3Var, null);
            sb0 sb0Var = sb0.a;
            o20Var.getClass();
            sb0Var.getClass();
            zn.d(o20Var, sb0Var, (s20) null, new ws3(iu3Var, null), 2, (Object) null);
            a20 a20Var = nu3Var.c;
            ju3 ju3Var = new ju3(nu3Var, null);
            hu3Var.a = null;
            hu3Var.d = 3;
        }
        if (nu3Var.Z) {
            r31 r31Var = nu3Var.Y;
            if (r31Var == null) {
                vz0.l("previousWebView");
                r31Var = null;
            }
            me3 me3Var = r31Var.p;
            if (me3Var != null) {
                hu3Var.a = nu3Var;
                hu3Var.d = 2;
                if (me3Var.a((r10) hu3Var) != objF) {
                }
                return objF;
            }
        }
        o20 o20Var2 = nu3Var.d;
        iu3 iu3Var2 = new iu3(nu3Var, null);
        sb0 sb0Var2 = sb0.a;
        o20Var2.getClass();
        sb0Var2.getClass();
        zn.d(o20Var2, sb0Var2, (s20) null, new ws3(iu3Var2, null), 2, (Object) null);
        a20 a20Var2 = nu3Var.c;
        ju3 ju3Var2 = new ju3(nu3Var, null);
        hu3Var.a = null;
        hu3Var.d = 3;
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x005a, code lost:
    
        if (r6.a((r10) r0) == r1) goto L21;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Object a(nu3 nu3Var, r10 r10Var) {
        du3 du3Var;
        if (r10Var instanceof du3) {
            du3Var = (du3) r10Var;
            int i = du3Var.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                du3Var.d = i - Integer.MIN_VALUE;
            } else {
                du3Var = new du3(nu3Var, r10Var);
            }
        }
        Object obj = du3Var.b;
        Object objF = xz0.f();
        int i2 = du3Var.d;
        if (i2 == 0) {
            n32.b(obj);
            du3Var.a = nu3Var;
            du3Var.d = 1;
            nu3Var.getClass();
            if (ez0.a((ez0) nu3Var, (r10) du3Var) != objF) {
            }
            return objF;
        }
        if (i2 != 1) {
            if (i2 == 2) {
                n32.b(obj);
                return j03.a;
            }
            t72.a("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        nu3Var = du3Var.a;
        n32.b(obj);
        r31 r31Var = (r31) nu3Var.J.getValue();
        du3Var.a = null;
        du3Var.d = 2;
    }
}
