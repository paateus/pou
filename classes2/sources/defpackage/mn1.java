package defpackage;

import android.graphics.Bitmap;
import android.text.TextUtils;
import com.unity3d.services.UnityAdsConstants;
import me.pou.app.App;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public class mn1 extends jl2 {
    public String c;
    public float d;

    public mn1(il2 il2Var, int i, String str, float f) {
        super(il2Var, i);
        this.c = str;
        this.d = f;
    }

    public static int b(int i, int i2) {
        return (i2 * UnityAdsConstants.SafeGuards.InitRequestTimeoutPolicy.MIN_TIMEOUT) + i;
    }

    public static int c(int i, int i2, int i3) {
        return (i3 * 100000) + (i2 * UnityAdsConstants.SafeGuards.InitRequestTimeoutPolicy.MIN_TIMEOUT) + i;
    }

    public static int d(int i, int i2, int i3, int i4) {
        return (i4 * 10000000) + (i3 * 100000) + (i2 * UnityAdsConstants.SafeGuards.InitRequestTimeoutPolicy.MIN_TIMEOUT) + i;
    }

    public static int o(int i, int i2) {
        return (i2 * 100000) + i;
    }

    public static int p(int i, int i2) {
        return (i2 * 10000000) + i;
    }

    public static int q(int i, int i2, int i3, int i4) {
        return (i4 * 10000000) + c(i, i2, i3);
    }

    private int s(int i, int i2) {
        int i3 = i / UnityAdsConstants.SafeGuards.InitRequestTimeoutPolicy.MIN_TIMEOUT;
        return i2 == 1 ? i3 % 100 : i2 == 2 ? (i3 / 100) % 100 : i3 / UnityAdsConstants.AdOperations.SHOW_TIMEOUT_MS;
    }

    public int j() {
        return 15;
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x0060 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0061 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:71:0x008e A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:72:0x008f A[FALL_THROUGH, RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public int k(j2 j2Var) {
        int iF = f();
        int iG = ((jl2) this).a.g();
        if (iG != 671 && iG != 672) {
            switch (iG) {
                case 100:
                    switch (iF) {
                        case 101:
                            return 1499;
                        case API_RESPONSE_DATA_ERROR_VALUE:
                        case API_RESPONSE_DECODE_ERROR_VALUE:
                        case API_FAILED_STATUS_CODE_VALUE:
                            return 1999;
                        case INVALID_TEMPLATE_URL_VALUE:
                        case INVALID_REQUEST_BUILDER_ERROR_VALUE:
                        case ASSET_RESPONSE_DATA_ERROR_VALUE:
                            return 2999;
                        case 107:
                        case 108:
                            return 2499;
                        case TEMPLATE_UNZIP_ERROR_VALUE:
                        case INVALID_CTA_URL_VALUE:
                        case INVALID_ASSET_URL_VALUE:
                            return 3499;
                        case ASSET_REQUEST_ERROR_VALUE:
                            return 4499;
                        default:
                            return 1;
                    }
                case 120:
                    return 4499;
                case 400:
                    if (iF == 403) {
                        return 2499;
                    }
                case 230:
                case 300:
                    return 1999;
                case 410:
                    return 2499;
                case 500:
                case NATIVE_ASSET_ERROR_VALUE:
                    return 4999;
                case 560:
                case 580:
                    return 4499;
                case 610:
                    return iF == 628 ? 999 : 1499;
                case 650:
                    if (iF == 651 || iF == 652) {
                        return 2499;
                    }
                    break;
                case 660:
                    return 3999;
                case 674:
                    return 3499;
                case 677:
                    return 3999;
                case DNS_OVER_HTTP_FAILED_VALUE:
                    return 2999;
                case 820:
                case 860:
                    return 999;
                default:
                    switch (iG) {
                        case 201:
                            return 899;
                        case AD_CONSUMED_VALUE:
                            return 949;
                        case AD_IS_LOADING_VALUE:
                            return 1099;
                        case AD_ALREADY_LOADED_VALUE:
                            return 1149;
                        case AD_IS_PLAYING_VALUE:
                            return 1499;
                        case AD_ALREADY_FAILED_VALUE:
                            return 1549;
                        case PLACEMENT_AD_TYPE_MISMATCH_VALUE:
                            return 1299;
                        case INVALID_BID_PAYLOAD_VALUE:
                            return 1349;
                        default:
                            switch (iG) {
                                default:
                                    switch (iG) {
                                        case 508:
                                        case 510:
                                            break;
                                        case 509:
                                            return 6999;
                                        default:
                                            switch (iG) {
                                                case 513:
                                                    return 2499;
                                                case 514:
                                                    return 4499;
                                                case 515:
                                                case 516:
                                                    return 3499;
                                                default:
                                                    switch (iG) {
                                                        case 521:
                                                            if (iF == 418521) {
                                                                return 5999;
                                                            }
                                                            return iF == 404521 ? 6999 : 4999;
                                                        case 522:
                                                        case 523:
                                                        case 528:
                                                            break;
                                                        case 524:
                                                            break;
                                                        case 525:
                                                        case 526:
                                                            break;
                                                        case 527:
                                                            return 2999;
                                                        case 529:
                                                        case 531:
                                                            return 2499;
                                                        case 530:
                                                            return 2999;
                                                        default:
                                                            switch (iG) {
                                                                case 800:
                                                                    return 199;
                                                                case 801:
                                                                    return 299;
                                                                case 802:
                                                                case 803:
                                                                    return 499;
                                                                default:
                                                                    switch (iG) {
                                                                        case 840:
                                                                            return 999;
                                                                        case 841:
                                                                            return 1499;
                                                                        case 842:
                                                                            return 1999;
                                                                        default:
                                                                            return 1;
                                                                    }
                                                            }
                                                    }
                                            }
                                    }
                                case 503:
                                case 504:
                                case 505:
                                case 506:
                                    break;
                            }
                    }
            }
        }
        return 2999;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:28:0x004c A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:40:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x006c A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public int l(j2 j2Var) {
        int iF = f();
        int iG = ((jl2) this).a.g();
        if (iG != 671 && iG != 672) {
            switch (iG) {
                case 100:
                    switch (iF) {
                        case API_RESPONSE_DATA_ERROR_VALUE:
                        case API_RESPONSE_DECODE_ERROR_VALUE:
                        case API_FAILED_STATUS_CODE_VALUE:
                            return 5;
                        case INVALID_TEMPLATE_URL_VALUE:
                        case INVALID_REQUEST_BUILDER_ERROR_VALUE:
                        case ASSET_RESPONSE_DATA_ERROR_VALUE:
                            return 40;
                        case 107:
                        case 108:
                            return 15;
                        case TEMPLATE_UNZIP_ERROR_VALUE:
                        case INVALID_CTA_URL_VALUE:
                        case INVALID_ASSET_URL_VALUE:
                            return 45;
                        case ASSET_REQUEST_ERROR_VALUE:
                            return 50;
                        default:
                            return 1;
                    }
                case 120:
                    return 90;
                case 230:
                    return 50;
                case 300:
                case DNS_OVER_HTTP_FAILED_VALUE:
                    return 20;
                case 400:
                    return 10;
                case 410:
                    return 15;
                case 500:
                case NATIVE_ASSET_ERROR_VALUE:
                    return zp2.w0.d() + 1;
                case 560:
                case 580:
                    return 50;
                case 650:
                    return 30;
                case 660:
                    switch (iF) {
                        case 661:
                        case 662:
                        case 663:
                        case 664:
                            return 60;
                        case 665:
                        case 666:
                        case 667:
                            return 80;
                    }
                case 674:
                case 677:
                    break;
                case 860:
                    return 30;
                default:
                    switch (iG) {
                        case 201:
                        case AD_CONSUMED_VALUE:
                            return 10;
                        case AD_IS_LOADING_VALUE:
                        case AD_ALREADY_LOADED_VALUE:
                            return 20;
                        case AD_IS_PLAYING_VALUE:
                        case AD_ALREADY_FAILED_VALUE:
                            return 40;
                        case PLACEMENT_AD_TYPE_MISMATCH_VALUE:
                        case INVALID_BID_PAYLOAD_VALUE:
                            return 30;
                        default:
                            switch (iG) {
                                case 503:
                                case 504:
                                    return 80;
                                case 505:
                                case 506:
                                    return 30;
                                default:
                                    switch (iG) {
                                        case 508:
                                        case 509:
                                            break;
                                        case 510:
                                            break;
                                        default:
                                            switch (iG) {
                                                case 513:
                                                    break;
                                                case 514:
                                                    return 120;
                                                case 515:
                                                case 516:
                                                    return 70;
                                                default:
                                                    switch (iG) {
                                                        case 521:
                                                            return 120;
                                                        case 522:
                                                        case 523:
                                                        case 524:
                                                        case 526:
                                                            return 100;
                                                        case 525:
                                                        case 527:
                                                        case 529:
                                                            break;
                                                        case 528:
                                                        case 530:
                                                            return 60;
                                                        case 531:
                                                            return 55;
                                                        default:
                                                            switch (iG) {
                                                                case 840:
                                                                    return 30;
                                                                case 841:
                                                                    return 40;
                                                                case 842:
                                                                    return 50;
                                                            }
                                                    }
                                            }
                                    }
                            }
                    }
            }
        }
        return 40;
    }

    public jn1 n() {
        return ((jl2) this).a;
    }

    /*  JADX ERROR: JadxRuntimeException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Failed to find switch 'out' block (already processed)
        	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.calcSwitchOut(SwitchRegionMaker.java:200)
        	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.process(SwitchRegionMaker.java:61)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:112)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:66)
        	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.processFallThroughCases(SwitchRegionMaker.java:105)
        	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.process(SwitchRegionMaker.java:64)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:112)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:66)
        	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.processFallThroughCases(SwitchRegionMaker.java:105)
        	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.process(SwitchRegionMaker.java:64)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:112)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:66)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:95)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:106)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:66)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:95)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:106)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:66)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeMthRegion(RegionMaker.java:48)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:25)
        */
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:205:0x04ec  */
    /* JADX WARN: Removed duplicated region for block: B:208:0x04f5  */
    /* JADX WARN: Removed duplicated region for block: B:209:0x04fa  */
    /* JADX WARN: Removed duplicated region for block: B:215:0x0504  */
    /* JADX WARN: Removed duplicated region for block: B:221:0x0511  */
    /* JADX WARN: Removed duplicated region for block: B:227:0x051e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public defpackage.vt1 r(me.pou.app.App r15, defpackage.ut1 r16, zp2 r17) {
        /*
            Method dump skipped, instructions count: 1956
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mn1.r(me.pou.app.App, ut1, zp2):vt1");
    }

    public String t() {
        String str = this.c;
        if (str != null && str.contains("-")) {
            String[] strArrSplit = this.c.split("-");
            String[] strArr = new String[strArrSplit.length];
            for (int i = 0; i < strArrSplit.length; i++) {
                strArr[i] = App.Y1(strArrSplit[i]);
            }
            return TextUtils.join("-", strArr);
        }
        int iF = f();
        int iG = ((jl2) this).a.g();
        if (iG == 120) {
            int i2 = iF - iG;
            return i2 != 1 ? mw.e(i2) : App.Y1("classic");
        }
        if (iG == 527) {
            return "" + w81.a(jl2.e(iF, 7, 2));
        }
        if (iG != 560 && iG != 580 && iG != 610 && iG != 820) {
            if (iG == 840 || iG == 842) {
                return "" + jl2.e(iF, 7, 2);
            }
            if (iG != 860) {
                int i3 = iF / UnityAdsConstants.SafeGuards.InitRequestTimeoutPolicy.MIN_TIMEOUT;
                int i4 = i3 % 100;
                if (i4 == 0) {
                    return App.Y1(this.c);
                }
                String strE = mw.e(i4);
                int i5 = (i3 / 100) % 100;
                if (i5 == 0) {
                    return strE;
                }
                int i6 = (i3 / UnityAdsConstants.AdOperations.SHOW_TIMEOUT_MS) % 100;
                if (i6 != 0) {
                    return mw.e(i6);
                }
                return strE + "-" + mw.e(i5);
            }
        }
        return mw.e(iF - iG);
    }

    public Bitmap u(App app, zp2 zp2Var, ut1 ut1Var, float f, nn1 nn1Var) {
        String str = "" + f() + "_" + f;
        Bitmap bitmapW1 = App.W1("outfits/previews", str);
        if (bitmapW1 != null) {
            return bitmapW1;
        }
        if (ut1Var == null) {
            zp2 zp2VarK = zp2Var.K();
            zp2VarK.j = 1.0f;
            zp2VarK.l = 0.0d;
            zp2VarK.v = 80.0d;
            zp2VarK.m = false;
            zp2VarK.y = false;
            zp2VarK.z = false;
            zp2VarK.q = false;
            zp2VarK.t = false;
            zp2VarK.w = true;
            ut1 ut1Var2 = new ut1(app, zp2VarK);
            ut1Var2.W();
            ut1Var2.V.m((ld0) zp2VarK.O.i(1));
            ut1Var2.g0(f);
            ut1Var = ut1Var2;
        }
        ut1Var.a0((mm) app.j.N.i(v()));
        ut1Var.f0(nn1Var);
        Bitmap bitmapG = ut1Var.g();
        App.C3(bitmapG, "outfits/previews", str);
        return bitmapG;
    }

    public final int v() {
        int iK = ((jl2) this).a.k();
        if (f() != 511) {
            return iK;
        }
        return 5;
    }
}
