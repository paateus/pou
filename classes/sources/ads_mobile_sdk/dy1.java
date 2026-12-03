package ads_mobile_sdk;

import android.content.Context;
import com.google.android.gms.ads.RequestConfiguration;
import com.google.common.base.Splitter;
import defpackage.a74;
import defpackage.aw3;
import defpackage.o54;
import java.util.Map;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class dy1 implements o54 {
    public final aw3 a;
    public final aw3 b;
    public final aw3 c;
    public final aw3 d;
    public final aw3 e;
    public final f0 f;
    public final s93 g;

    public dy1(aw3 aw3Var, aw3 aw3Var2, aw3 aw3Var3, aw3 aw3Var4, aw3 aw3Var5, f0 f0Var, s93 s93Var) {
        aw3Var.getClass();
        aw3Var2.getClass();
        aw3Var3.getClass();
        aw3Var4.getClass();
        aw3Var5.getClass();
        f0Var.getClass();
        s93Var.getClass();
        this.a = aw3Var;
        this.b = aw3Var2;
        this.c = aw3Var3;
        this.d = aw3Var4;
        this.e = aw3Var5;
        this.f = f0Var;
        this.g = s93Var;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x00ee, code lost:
    
        if (r10.a(r11, r12) == r1) goto L78;
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x010f, code lost:
    
        if (r10.a(r12, r11) == r1) goto L78;
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x012d, code lost:
    
        if (r10.a(r11, r12) == r1) goto L78;
     */
    /* JADX WARN: Code restructure failed: missing block: B:70:0x0148, code lost:
    
        if (r10.a(r0) == r1) goto L78;
     */
    /* JADX WARN: Code restructure failed: missing block: B:77:0x0165, code lost:
    
        if (r10.a(r12, r0) == r1) goto L78;
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0180  */
    @Override // defpackage.o54
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(r31 r31Var, Map map, r10 r10Var) {
        cy1 cy1Var;
        String str;
        if (r10Var instanceof cy1) {
            cy1Var = (cy1) r10Var;
            int i = cy1Var.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                cy1Var.d = i - Integer.MIN_VALUE;
            } else {
                cy1Var = new cy1(this, r10Var);
            }
        }
        Object obj = cy1Var.b;
        Object objF = xz0.f();
        switch (cy1Var.d) {
            case 0:
                n32.b(obj);
                String str2 = (String) map.get("a");
                if (str2 == null) {
                    str2 = RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED;
                }
                uj2 uj2VarE = hs3.a().e();
                ji jiVarV = qx1.v();
                jiVarV.getClass();
                sx1 sx1VarA = a74.a(jiVarV);
                sx1VarA.a(str2);
                uj2VarE.w = sx1VarA.a();
                if (vz0.a(str2, "setOrientationProperties") || vz0.a(str2, "unload") || this.g.f()) {
                    Context contextG = this.f.g();
                    if (contextG == null) {
                        contextG = r31Var.getContext();
                    }
                    String str3 = (String) map.get("a");
                    if (str3 != null) {
                        switch (str3.hashCode()) {
                            case -1995788453:
                                if (!str3.equals("closeResizedAd")) {
                                    xs3.a("Unknown MRAID gmsg action: ".concat(str2), null, 6);
                                    Splitter splitter = f01.a;
                                    f01.c("Unknown MRAID gmsg action: ".concat(str2), null);
                                    break;
                                } else {
                                    ((bz1) this.b.get()).a(true);
                                    break;
                                }
                            case -934437708:
                                if (str3.equals("resize")) {
                                    bz1 bz1Var = (bz1) this.b.get();
                                    cy1Var.d = 2;
                                    break;
                                }
                                xs3.a("Unknown MRAID gmsg action: ".concat(str2), null, 6);
                                Splitter splitter2 = f01.a;
                                f01.c("Unknown MRAID gmsg action: ".concat(str2), null);
                                break;
                            case -840442113:
                                if (str3.equals("unload")) {
                                    oz1 oz1Var = (oz1) this.e.get();
                                    cy1Var.d = 6;
                                    break;
                                }
                                xs3.a("Unknown MRAID gmsg action: ".concat(str2), null, 6);
                                Splitter splitter22 = f01.a;
                                f01.c("Unknown MRAID gmsg action: ".concat(str2), null);
                                break;
                            case -733616544:
                                if (str3.equals("createCalendarEvent")) {
                                    mx1 mx1Var = (mx1) this.c.get();
                                    cy1Var.d = 4;
                                    break;
                                }
                                xs3.a("Unknown MRAID gmsg action: ".concat(str2), null, 6);
                                Splitter splitter222 = f01.a;
                                f01.c("Unknown MRAID gmsg action: ".concat(str2), null);
                                break;
                            case 133423073:
                                if (str3.equals("setOrientationProperties")) {
                                    fz1 fz1Var = (fz1) this.a.get();
                                    contextG.getClass();
                                    cy1Var.d = 5;
                                    break;
                                }
                                xs3.a("Unknown MRAID gmsg action: ".concat(str2), null, 6);
                                Splitter splitter2222 = f01.a;
                                f01.c("Unknown MRAID gmsg action: ".concat(str2), null);
                                break;
                            case 459238621:
                                if (str3.equals("storePicture")) {
                                    mz1 mz1Var = (mz1) this.d.get();
                                    cy1Var.d = 3;
                                    break;
                                }
                                xs3.a("Unknown MRAID gmsg action: ".concat(str2), null, 6);
                                Splitter splitter22222 = f01.a;
                                f01.c("Unknown MRAID gmsg action: ".concat(str2), null);
                                break;
                        }
                    }
                    return j03.a;
                }
                s93 s93Var = this.g;
                cy1Var.a = str2;
                cy1Var.d = 1;
                if (s93Var.b(RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED, cy1Var) != objF) {
                    str = str2;
                    xs3.a("MRAID action " + str + " blocked by safe browsing", null, 6);
                    return j03.a;
                }
                return objF;
            case 1:
                str = cy1Var.a;
                n32.b(obj);
                xs3.a("MRAID action " + str + " blocked by safe browsing", null, 6);
                return j03.a;
            case 2:
                n32.b(obj);
                return j03.a;
            case 3:
                n32.b(obj);
                return j03.a;
            case 4:
                n32.b(obj);
                return j03.a;
            case 5:
                n32.b(obj);
                return j03.a;
            case 6:
                n32.b(obj);
                return j03.a;
            default:
                t72.a("call to 'resume' before 'invoke' with coroutine");
                return null;
        }
    }

    @Override // defpackage.o54
    public final u11 g() {
        return u11.GMSG_MRAID;
    }
}
