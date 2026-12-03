package ads_mobile_sdk;

import android.graphics.Rect;
import android.util.DisplayMetrics;
import android.view.View;
import com.google.android.gms.ads.RequestConfiguration;
import com.google.android.libraries.ads.mobile.sdk.common.BaseRequest;
import com.google.android.libraries.ads.mobile.sdk.swipeableinterstitial.SwipeableInterstitialAdEventCallback;
import defpackage.hc4;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class pv0 extends lt2 implements bn0 {
    public int a;
    public final /* synthetic */ rv0 b;
    public final /* synthetic */ View c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pv0(rv0 rv0Var, View view, r10 r10Var) {
        super(2, r10Var);
        this.b = rv0Var;
        this.c = view;
    }

    public final r10 create(Object obj, r10 r10Var) {
        return new pv0(this.b, this.c, r10Var);
    }

    public final Object invoke(Object obj, Object obj2) {
        return new pv0(this.b, this.c, (r10) obj2).invokeSuspend(j03.a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:59:0x0103, code lost:
    
        if (((java.util.List) r8.a("gads:swipeable_interstitial_obscuration_check_required_admob_wp", r9, ads_mobile_sdk.yr.g)).contains(r7) != false) goto L82;
     */
    /* JADX WARN: Code restructure failed: missing block: B:83:0x0175, code lost:
    
        if (r13.b.f() != false) goto L87;
     */
    /* JADX WARN: Code restructure failed: missing block: B:90:0x01c4, code lost:
    
        if (r1.a(true, (r10) r13) == r0) goto L96;
     */
    /* JADX WARN: Path cross not found for [B:58:0x00e7, B:61:0x0106], limit reached: 93 */
    /* JADX WARN: Path cross not found for [B:61:0x0106, B:58:0x00e7], limit reached: 93 */
    /* JADX WARN: Path cross not found for [B:63:0x010e, B:71:0x0130], limit reached: 93 */
    /* JADX WARN: Path cross not found for [B:82:0x016f, B:61:0x0106], limit reached: 93 */
    /* JADX WARN: Path cross not found for [B:84:0x0177, B:53:0x00d7], limit reached: 93 */
    /* JADX WARN: Path cross not found for [B:84:0x0177, B:56:0x00df], limit reached: 93 */
    /* JADX WARN: Path cross not found for [B:87:0x0182, B:44:0x00bb], limit reached: 93 */
    /* JADX WARN: Path cross not found for [B:87:0x0182, B:48:0x00c9], limit reached: 93 */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0031  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00d1  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00d4  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00e7  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x013a  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x01be  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x01ca  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:95:0x01f3 -> B:13:0x0027). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        rv0 rv0Var;
        BaseRequest baseRequest;
        rv0 rv0Var2;
        String strS;
        String strK;
        defpackage.wc1 wc1VarC;
        List listL;
        defpackage.vc1 vc1VarC;
        uc1 uc1Var;
        String strA;
        SwipeableInterstitialAdEventCallback swipeableInterstitialAdEventCallback;
        boolean zIntersects;
        Object objF = xz0.f();
        int i = this.a;
        if (i != 0) {
            if (i == 1) {
                n32.b(obj);
                rv0 rv0Var3 = this.b;
                View view = this.c;
                rv0Var3.getClass();
                int[] iArr = new int[2];
                view.getLocationOnScreen(iArr);
                DisplayMetrics displayMetrics = view.getResources().getDisplayMetrics();
                Rect rect = new Rect(0, 0, displayMetrics.widthPixels + 1, displayMetrics.heightPixels + 1);
                int i2 = iArr[0];
                zIntersects = Rect.intersects(new Rect(i2, iArr[1], view.getWidth() + i2, view.getHeight() + iArr[1]), rect);
                rv0 rv0Var4 = this.b;
                if (zIntersects) {
                    ex0 ex0Var = rv0Var4.j;
                    ex0Var.getClass();
                    a aVar = s80.b;
                    long jY = s80.y(((s80) ex0Var.a("gads:swipeable_interstitial_ad_status_polling_interval_ms", hc4.a(200, defpackage.w80.d, "gads:swipeable_interstitial_ad_status_polling_interval_ms", "key"), yr.j)).W());
                    this.a = 3;
                    if (t50.a(jY, this) != objF) {
                        if (!this.b.n.get()) {
                            rv0 rv0Var5 = this.b;
                            View view2 = this.c;
                            rv0Var5.getClass();
                            if (view2.getWidth() != 0) {
                                int[] iArr2 = new int[2];
                                view2.getLocationOnScreen(iArr2);
                                int i3 = iArr2[0];
                                Rect rect2 = new Rect(i3, iArr2[1], view2.getWidth() + i3, view2.getHeight() + iArr2[1]);
                                DisplayMetrics displayMetrics2 = view2.getResources().getDisplayMetrics();
                                Rect rect3 = new Rect(0, 0, displayMetrics2.widthPixels + 1, displayMetrics2.heightPixels + 1);
                                boolean z = rect2.left >= rect3.left && rect2.top >= 0 && rect2.right <= rect3.right && rect2.bottom <= rect3.bottom;
                                boolean andSet = rv0Var5.n.getAndSet(z);
                                if (z && !andSet) {
                                    if (rv0Var5.o.incrementAndGet() == 1 && rv0Var5.x && (swipeableInterstitialAdEventCallback = (SwipeableInterstitialAdEventCallback) rv0Var5.A.get()) != null) {
                                        swipeableInterstitialAdEventCallback.k();
                                    }
                                    String str = rv0Var5.t;
                                    if (str != null) {
                                        rv0Var5.a(str);
                                    }
                                    rv0Var5.a(s11.CUI_NAME_SI_SETTLE_START, false);
                                }
                            }
                        }
                        rv0Var = this.b;
                        if (!rv0Var.q && (rv0Var.r != qb3.VIDEO_AUTO_PLAY_START_TIME_AD_SETTLED || rv0Var.n.get())) {
                            rv0 rv0Var6 = this.b;
                            Object obj2 = rv0Var6.e;
                            baseRequest = !(obj2 instanceof BaseRequest) ? (BaseRequest) obj2 : null;
                            if (baseRequest != null && (strS = baseRequest.s()) != null) {
                                defpackage.wx3 wx3Var = o21.f;
                                strK = defpackage.wx3.k(strS);
                                if (strK != null) {
                                    ex0 ex0Var2 = rv0Var6.j;
                                    ex0Var2.getClass();
                                    List listE = sv.e(RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED);
                                    listE.getClass();
                                }
                                wc1VarC = i12.c(o21.j, strS, 0, 2, (Object) null);
                                if (wc1VarC != null || (vc1VarC = wc1VarC.c()) == null || (uc1Var = vc1VarC.get(1)) == null || (strA = uc1Var.a()) == null || (listL = es2.F0(strA, new String[]{","}, false, 0, 6, (Object) null)) == null) {
                                    listL = tv.l();
                                }
                                if (!listL.isEmpty()) {
                                    ex0 ex0Var3 = rv0Var6.j;
                                    ex0Var3.getClass();
                                    List listE2 = sv.e("7214");
                                    listE2.getClass();
                                    List list = (List) ex0Var3.a("gads:swipeable_interstitial_obscuration_check_required_gam_network_codes", listE2, yr.g);
                                    if (!listL.isEmpty()) {
                                        Iterator it = listL.iterator();
                                        while (it.hasNext()) {
                                            if (list.contains((String) it.next())) {
                                                break;
                                            }
                                        }
                                    }
                                }
                            }
                            rv0Var2 = this.b;
                            this.a = 1;
                            if (rv0Var2.s(this) != objF) {
                            }
                        }
                        rv0 rv0Var32 = this.b;
                        View view3 = this.c;
                        rv0Var32.getClass();
                        int[] iArr3 = new int[2];
                        view3.getLocationOnScreen(iArr3);
                        DisplayMetrics displayMetrics3 = view3.getResources().getDisplayMetrics();
                        Rect rect4 = new Rect(0, 0, displayMetrics3.widthPixels + 1, displayMetrics3.heightPixels + 1);
                        int i22 = iArr3[0];
                        zIntersects = Rect.intersects(new Rect(i22, iArr3[1], view3.getWidth() + i22, view3.getHeight() + iArr3[1]), rect4);
                        rv0 rv0Var42 = this.b;
                        if (zIntersects) {
                        }
                    }
                } else {
                    this.a = 2;
                }
                return objF;
            }
            if (i == 2) {
                n32.b(obj);
                return j03.a;
            }
            if (i != 3) {
                t72.a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
        }
        n32.b(obj);
        if (!this.b.n.get()) {
        }
        rv0Var = this.b;
        if (!rv0Var.q) {
            rv0 rv0Var62 = this.b;
            Object obj22 = rv0Var62.e;
            if (!(obj22 instanceof BaseRequest)) {
            }
            if (baseRequest != null) {
                defpackage.wx3 wx3Var2 = o21.f;
                strK = defpackage.wx3.k(strS);
                if (strK != null) {
                }
                wc1VarC = i12.c(o21.j, strS, 0, 2, (Object) null);
                if (wc1VarC != null) {
                }
                listL = tv.l();
                if (!listL.isEmpty()) {
                }
            }
            rv0Var2 = this.b;
            this.a = 1;
            if (rv0Var2.s(this) != objF) {
            }
            return objF;
        }
        rv0 rv0Var322 = this.b;
        View view32 = this.c;
        rv0Var322.getClass();
        int[] iArr32 = new int[2];
        view32.getLocationOnScreen(iArr32);
        DisplayMetrics displayMetrics32 = view32.getResources().getDisplayMetrics();
        Rect rect42 = new Rect(0, 0, displayMetrics32.widthPixels + 1, displayMetrics32.heightPixels + 1);
        int i222 = iArr32[0];
        zIntersects = Rect.intersects(new Rect(i222, iArr32[1], view32.getWidth() + i222, view32.getHeight() + iArr32[1]), rect42);
        rv0 rv0Var422 = this.b;
        if (zIntersects) {
        }
        return objF;
    }
}
