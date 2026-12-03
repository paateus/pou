package ads_mobile_sdk;

import ads_mobile_sdk.bz1;
import android.app.Activity;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Point;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.Window;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.PopupWindow;
import android.widget.RelativeLayout;
import com.google.android.gms.ads.RequestConfiguration;
import com.google.android.libraries.ads.mobile.sdk.R;
import com.google.common.collect.ImmutableList;
import defpackage.aw3;
import defpackage.cn1;
import defpackage.hg4;
import defpackage.ng1;
import java.util.Map;
import java.util.Optional;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class bz1 {
    public final ix1 a;
    public final o20 b;
    public final o20 c;
    public final tz1 d;
    public final f0 e;
    public final aw3 f;
    public final h41 g;
    public final r31 h;
    public final ng1 i;
    public PopupWindow j;
    public ImageView k;
    public ViewGroup.LayoutParams l;
    public v14 m;
    public ViewGroup n;

    public bz1(ix1 ix1Var, o20 o20Var, o20 o20Var2, tz1 tz1Var, Optional optional, f0 f0Var, aw3 aw3Var) {
        ix1Var.getClass();
        o20Var.getClass();
        o20Var2.getClass();
        tz1Var.getClass();
        optional.getClass();
        f0Var.getClass();
        aw3Var.getClass();
        this.a = ix1Var;
        this.b = o20Var;
        this.c = o20Var2;
        this.d = tz1Var;
        this.e = f0Var;
        this.f = aw3Var;
        h41 h41Var = (h41) cn1.b(optional);
        this.g = h41Var;
        this.h = h41Var != null ? h41Var.a() : null;
        this.i = tg1.b(false, 1, (Object) null);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:105:0x01a2  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x02a4  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x02b8  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0019  */
    /* JADX WARN: Type inference failed for: r0v11, types: [int] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Object a(bz1 bz1Var, Map map, r10 r10Var) throws ok1 {
        zy1 zy1Var;
        Activity activityG;
        Window window;
        ViewGroup viewGroup;
        int iIntValue;
        int iIntValue2;
        boolean zBooleanValue;
        gy gyVar;
        gy gyVar2;
        int i;
        int i2;
        Boolean boolZ0;
        Integer numQ;
        Integer numQ2;
        Integer numQ3;
        Integer numQ4;
        defpackage.lo1 lo1VarA;
        Point point;
        Point point2;
        int i3;
        int i4;
        bz1 bz1Var2 = bz1Var;
        if (r10Var instanceof zy1) {
            zy1Var = (zy1) r10Var;
            int i5 = zy1Var.m;
            if ((i5 & Integer.MIN_VALUE) != 0) {
                zy1Var.m = i5 - Integer.MIN_VALUE;
            } else {
                zy1Var = new zy1(bz1Var2, r10Var);
            }
        }
        Object obj = zy1Var.k;
        Object objF = xz0.f();
        int i6 = zy1Var.m;
        if (i6 == 0) {
            n32.b(obj);
            if (bz1Var2.h == null || bz1Var2.g == null) {
                return j03.a;
            }
            activityG = bz1Var2.e.g();
            r31 r31Var = bz1Var2.h;
            if (activityG == null) {
                bz1Var2.a(r31Var, "There is no active activity, cannot resize.");
                return j03.a;
            }
            u14 u14Var = r31Var.e().a;
            u14 u14Var2 = u14.d;
            r31 r31Var2 = bz1Var2.h;
            if (u14Var == u14Var2) {
                bz1Var2.a(r31Var2, "Cannot resize full screen webview.");
                return j03.a;
            }
            if (r31Var2.o.get()) {
                bz1Var2.a(bz1Var2.h, "Cannot resize expanded webview.");
                return j03.a;
            }
            window = activityG.getWindow();
            if (window == null) {
                bz1Var2.a(bz1Var2.h, "Activity does not have window, cannot resize.");
                return j03.a;
            }
            ViewParent parent = bz1Var2.g.getParent();
            viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
            if (viewGroup == null) {
                bz1Var2.a(bz1Var2.h, "Cannot resize webview that has no parent.");
                return j03.a;
            }
            String str = (String) map.get("width");
            iIntValue = -1;
            iIntValue2 = (str == null || (numQ4 = zr2.q(str)) == null) ? -1 : numQ4.intValue();
            String str2 = (String) map.get("height");
            if (str2 != null && (numQ3 = zr2.q(str2)) != null) {
                iIntValue = numQ3.intValue();
            }
            String str3 = (String) map.get("offsetX");
            int iIntValue3 = (str3 == null || (numQ2 = zr2.q(str3)) == null) ? 0 : numQ2.intValue();
            String str4 = (String) map.get("offsetY");
            int iIntValue4 = (str4 == null || (numQ = zr2.q(str4)) == null) ? 0 : numQ.intValue();
            String str5 = (String) map.get("allowOffscreen");
            zBooleanValue = (str5 == null || (boolZ0 = es2.Z0(str5)) == null) ? true : boolZ0.booleanValue();
            String str6 = (String) map.get("customClosePosition");
            gy.b.getClass();
            if (str6 != null) {
                switch (str6.hashCode()) {
                    case -1364013995:
                        if (!str6.equals("center")) {
                            gyVar = gy.e;
                            break;
                        } else {
                            gyVar = gy.f;
                            break;
                        }
                    case -1314880604:
                        if (str6.equals("top-right")) {
                            gyVar = gy.e;
                            break;
                        }
                        break;
                    case -1012429441:
                        if (str6.equals("top-left")) {
                            gyVar = gy.c;
                            break;
                        }
                        break;
                    case -655373719:
                        if (str6.equals("bottom-left")) {
                            gyVar = gy.g;
                            break;
                        }
                        break;
                    case 1163912186:
                        if (str6.equals("bottom-right")) {
                            gyVar = gy.i;
                            break;
                        }
                        break;
                    case 1288627767:
                        if (str6.equals("bottom-center")) {
                            gyVar = gy.h;
                            break;
                        }
                        break;
                    case 1755462605:
                        if (str6.equals("top-center")) {
                            gyVar = gy.d;
                            break;
                        }
                        break;
                }
                tz1 tz1Var = bz1Var2.d;
                zy1Var.a = bz1Var2;
                zy1Var.b = activityG;
                zy1Var.c = window;
                zy1Var.d = viewGroup;
                zy1Var.e = gyVar;
                zy1Var.f = iIntValue2;
                zy1Var.g = iIntValue;
                zy1Var.h = iIntValue3;
                zy1Var.i = iIntValue4;
                zy1Var.j = zBooleanValue ? 1 : 0;
                zy1Var.m = 1;
                tz1Var.getClass();
                Object objA = tz1.a(tz1Var, zy1Var);
                if (objA == objF) {
                    return objF;
                }
                gyVar2 = gyVar;
                i = iIntValue3;
                obj = objA;
                i2 = iIntValue4;
            }
        } else {
            if (i6 != 1) {
                t72.a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ?? r0 = zy1Var.j;
            int i7 = zy1Var.i;
            int i8 = zy1Var.h;
            iIntValue = zy1Var.g;
            iIntValue2 = zy1Var.f;
            gy gyVar3 = zy1Var.e;
            viewGroup = zy1Var.d;
            window = zy1Var.c;
            activityG = zy1Var.b;
            bz1 bz1Var3 = zy1Var.a;
            n32.b(obj);
            zBooleanValue = r0;
            i2 = i7;
            bz1Var2 = bz1Var3;
            i = i8;
            gyVar2 = gyVar3;
        }
        int i9 = iIntValue;
        int i10 = iIntValue2;
        Rect rect = (Rect) obj;
        if (rect == null) {
            rect = new Rect();
        }
        Rect rect2 = rect;
        defpackage.lo1 lo1VarF = hg4.f(activityG);
        defpackage.lo1 lo1VarB = hg4.b(activityG);
        boolean z = zBooleanValue;
        n53 n53Var = new n53(i10, i9, i, i2, z, gyVar2, rect2, lo1VarF, lo1VarB);
        boolean z2 = z;
        int iIntValue5 = ((Number) lo1VarF.a()).intValue();
        int iIntValue6 = ((Number) lo1VarF.b()).intValue();
        if (i10 < 50 || i10 > iIntValue5) {
            lo1VarA = xx2.a(Boolean.FALSE, "Invalid width. Cannot resize.");
        } else if (i9 < 50 || i9 > iIntValue6) {
            lo1VarA = xx2.a(Boolean.FALSE, "Invalid height. Cannot resize.");
        } else if (i9 >= iIntValue6 && i10 >= iIntValue5) {
            lo1VarA = xx2.a(Boolean.FALSE, "Resize cannot be used to resize to full screen.");
        } else if (z2) {
            int iIntValue7 = ((Number) lo1VarB.a()).intValue();
            int iIntValue8 = ((Number) lo1VarB.b()).intValue();
            int iIntValue9 = ((Number) lo1VarF.a()).intValue();
            int i11 = rect2.left + i;
            int i12 = i11 + i10;
            int i13 = (i10 / 2) + i11;
            int i14 = rect2.top + i2;
            int i15 = i14 + i9;
            int i16 = (i9 / 2) + i14;
            switch (gyVar2.ordinal()) {
                case 0:
                    point = new Point(i11, i14);
                    point2 = point;
                    i3 = point2.x;
                    if (i3 < 0 && i3 + 50 <= iIntValue9 && (i4 = point2.y) >= iIntValue7 && i4 + 50 <= iIntValue8) {
                        lo1VarA = xx2.a(Boolean.TRUE, RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED);
                        break;
                    } else {
                        lo1VarA = xx2.a(Boolean.FALSE, "Close button is not visible.");
                        break;
                    }
                case 1:
                    point = new Point(i13 - 25, i14);
                    point2 = point;
                    i3 = point2.x;
                    if (i3 < 0) {
                        break;
                    }
                    lo1VarA = xx2.a(Boolean.FALSE, "Close button is not visible.");
                    break;
                case 2:
                    point = new Point(i12 - 50, i14);
                    point2 = point;
                    i3 = point2.x;
                    if (i3 < 0) {
                    }
                    lo1VarA = xx2.a(Boolean.FALSE, "Close button is not visible.");
                    break;
                case 3:
                    point2 = new Point(i13 - 25, i16 - 25);
                    i3 = point2.x;
                    if (i3 < 0) {
                    }
                    lo1VarA = xx2.a(Boolean.FALSE, "Close button is not visible.");
                    break;
                case 4:
                    point2 = new Point(i11, i15 - 50);
                    i3 = point2.x;
                    if (i3 < 0) {
                    }
                    lo1VarA = xx2.a(Boolean.FALSE, "Close button is not visible.");
                    break;
                case 5:
                    point2 = new Point(i13 - 25, i15 - 50);
                    i3 = point2.x;
                    if (i3 < 0) {
                    }
                    lo1VarA = xx2.a(Boolean.FALSE, "Close button is not visible.");
                    break;
                case 6:
                    point2 = new Point(i12 - 50, i15 - 50);
                    i3 = point2.x;
                    if (i3 < 0) {
                    }
                    lo1VarA = xx2.a(Boolean.FALSE, "Close button is not visible.");
                    break;
                default:
                    defpackage.iq3.a();
                    return null;
            }
        }
        boolean zBooleanValue2 = ((Boolean) lo1VarA.a()).booleanValue();
        String str7 = (String) lo1VarA.b();
        if (zBooleanValue2) {
            zn.d(bz1Var2.b, (a20) null, (s20) null, new az1(bz1Var2, viewGroup, n53Var, activityG, window, null), 3, (Object) null);
            return j03.a;
        }
        bz1Var2.a(bz1Var2.h, str7);
        return j03.a;
    }

    public final void a(boolean z) {
        zn.d(this.b, (a20) null, (s20) null, new ty1(this, z, null), 3, (Object) null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final PopupWindow a(n53 n53Var, Activity activity, r31 r31Var) {
        String string;
        int iA = hg4.a(activity, n53Var.a);
        int iA2 = hg4.a(activity, n53Var.b);
        RelativeLayout relativeLayout = new RelativeLayout(activity);
        relativeLayout.setBackgroundColor(0);
        relativeLayout.setLayoutParams(new ViewGroup.LayoutParams(iA, iA2));
        relativeLayout.addView(this.g, -1, -1);
        r31Var.a(new v14(u14.b, iA, iA2, 8));
        LinearLayout linearLayout = new LinearLayout(activity);
        int iA3 = hg4.a(activity, 50);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(iA3, iA3);
        ImmutableList immutableList = n53Var.f.a;
        int size = immutableList.size();
        int i = 0;
        while (i < size) {
            E e = immutableList.get(i);
            i++;
            layoutParams.addRule(((Number) e).intValue());
        }
        linearLayout.setOnClickListener(new View.OnClickListener() { // from class: jh3
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                bz1.a(this.a, view);
            }
        });
        Resources resources = activity.getResources();
        if (resources == null || (string = resources.getString(R.string.a)) == null) {
            string = "Close button";
        }
        linearLayout.setContentDescription(string);
        relativeLayout.addView(linearLayout, layoutParams);
        PopupWindow popupWindow = new PopupWindow((View) relativeLayout, iA, iA2, false);
        popupWindow.setOutsideTouchable(false);
        popupWindow.setTouchable(true);
        popupWindow.setClippingEnabled(!n53Var.e);
        return popupWindow;
    }

    public static final void a(bz1 bz1Var, View view) {
        bz1Var.getClass();
        bz1Var.a(true);
    }

    public final void a(r31 r31Var, String str) {
        zn.d(this.b, (a20) null, (s20) null, new wy1(str, this, r31Var, null), 3, (Object) null);
    }

    /* JADX WARN: Can't wrap try/catch for region: R(15:(1:(1:(1:(7:13|94|14|60|86|87|88)(2:20|21))(8:22|102|23|24|104|56|(5:59|60|86|87|88)|58))(1:29))(3:30|(1:33)|58)|100|34|(5:36|98|37|38|(4:43|86|87|88)(1:44))|45|(1:47)|48|92|49|50|96|51|52|(4:55|104|56|(0))|58) */
    /* JADX WARN: Code restructure failed: missing block: B:67:0x01bb, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x01bc, code lost:
    
        r8 = r17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:69:0x01bf, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:70:0x01c0, code lost:
    
        r4 = r1;
     */
    /* JADX WARN: Removed duplicated region for block: B:59:0x01ad  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x01dc A[Catch: all -> 0x0049, TryCatch #7 {all -> 0x0049, blocks: (B:14:0x0044, B:60:0x01af, B:86:0x01fc, B:71:0x01c1, B:73:0x01dc, B:76:0x01e2, B:77:0x01e5, B:79:0x01e9, B:80:0x01ee, B:82:0x01f2, B:83:0x01f5, B:85:0x01f9), top: B:94:0x0044 }] */
    /* JADX WARN: Removed duplicated region for block: B:74:0x01df  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x01e2 A[Catch: all -> 0x0049, TryCatch #7 {all -> 0x0049, blocks: (B:14:0x0044, B:60:0x01af, B:86:0x01fc, B:71:0x01c1, B:73:0x01dc, B:76:0x01e2, B:77:0x01e5, B:79:0x01e9, B:80:0x01ee, B:82:0x01f2, B:83:0x01f5, B:85:0x01f9), top: B:94:0x0044 }] */
    /* JADX WARN: Removed duplicated region for block: B:79:0x01e9 A[Catch: all -> 0x0049, TryCatch #7 {all -> 0x0049, blocks: (B:14:0x0044, B:60:0x01af, B:86:0x01fc, B:71:0x01c1, B:73:0x01dc, B:76:0x01e2, B:77:0x01e5, B:79:0x01e9, B:80:0x01ee, B:82:0x01f2, B:83:0x01f5, B:85:0x01f9), top: B:94:0x0044 }] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0019  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x01f2 A[Catch: all -> 0x0049, TryCatch #7 {all -> 0x0049, blocks: (B:14:0x0044, B:60:0x01af, B:86:0x01fc, B:71:0x01c1, B:73:0x01dc, B:76:0x01e2, B:77:0x01e5, B:79:0x01e9, B:80:0x01ee, B:82:0x01f2, B:83:0x01f5, B:85:0x01f9), top: B:94:0x0044 }] */
    /* JADX WARN: Removed duplicated region for block: B:85:0x01f9 A[Catch: all -> 0x0049, TryCatch #7 {all -> 0x0049, blocks: (B:14:0x0044, B:60:0x01af, B:86:0x01fc, B:71:0x01c1, B:73:0x01dc, B:76:0x01e2, B:77:0x01e5, B:79:0x01e9, B:80:0x01ee, B:82:0x01f2, B:83:0x01f5, B:85:0x01f9), top: B:94:0x0044 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(ViewGroup viewGroup, n53 n53Var, Activity activity, Window window, r31 r31Var, h41 h41Var, r10 r10Var) throws Throwable {
        xy1 xy1Var;
        ng1 ng1Var;
        n53 n53Var2;
        Activity activity2;
        Window window2;
        r31 r31Var2;
        ViewGroup viewGroup2;
        h41 h41Var2;
        bz1 bz1Var;
        PopupWindow popupWindowA;
        ng1 ng1Var2;
        r31 r31Var3;
        xy1 xy1Var2;
        bz1 bz1Var2;
        ImageView imageView;
        r31 r31Var4;
        ViewGroup viewGroup3;
        ViewGroup viewGroup4;
        ViewGroup viewGroup5;
        v14 v14Var;
        if (r10Var instanceof xy1) {
            xy1Var = (xy1) r10Var;
            int i = xy1Var.k;
            if ((i & Integer.MIN_VALUE) != 0) {
                xy1Var.k = i - Integer.MIN_VALUE;
            } else {
                xy1Var = new xy1(this, r10Var);
            }
        }
        Object obj = xy1Var.i;
        Object objF = xz0.f();
        int i2 = xy1Var.k;
        try {
            if (i2 == 0) {
                n32.b(obj);
                ng1Var = this.i;
                xy1Var.a = this;
                xy1Var.b = viewGroup;
                n53Var2 = n53Var;
                xy1Var.c = n53Var2;
                activity2 = activity;
                xy1Var.d = activity2;
                window2 = window;
                xy1Var.e = window2;
                xy1Var.f = r31Var;
                xy1Var.g = h41Var;
                xy1Var.h = ng1Var;
                xy1Var.k = 1;
                if (ng1Var.c(null, xy1Var) != objF) {
                    r31Var2 = r31Var;
                    viewGroup2 = viewGroup;
                    h41Var2 = h41Var;
                    bz1Var = this;
                }
                return objF;
            }
            if (i2 != 1) {
                if (i2 != 2) {
                    if (i2 != 3) {
                        t72.a("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    popupWindowA = (PopupWindow) xy1Var.e;
                    ng1Var2 = (ng1) xy1Var.d;
                    h41Var2 = (h41) xy1Var.c;
                    r31Var4 = (r31) xy1Var.b;
                    bz1Var2 = xy1Var.a;
                    try {
                        try {
                            n32.b(obj);
                            bz1Var2.j = popupWindowA;
                        } catch (Exception e) {
                            e = e;
                            bz1Var = bz1Var2;
                            r31Var2 = r31Var4;
                            bz1Var.a(r31Var2, "Cannot show popup window: " + e.getMessage());
                            ViewParent parent = h41Var2.getParent();
                            viewGroup3 = !(parent instanceof ViewGroup) ? (ViewGroup) parent : null;
                            if (viewGroup3 != null) {
                                viewGroup3.removeView(h41Var2);
                            }
                            viewGroup4 = bz1Var.n;
                            if (viewGroup4 != null) {
                                viewGroup4.removeView(bz1Var.k);
                            }
                            viewGroup5 = bz1Var.n;
                            if (viewGroup5 != null) {
                                viewGroup5.addView(h41Var2);
                            }
                            v14Var = bz1Var.m;
                            if (v14Var != null) {
                                r31Var2.a(v14Var);
                            }
                            j03 j03Var = j03.a;
                            ng1Var2.b(null);
                            return j03Var;
                        }
                        j03 j03Var2 = j03.a;
                        ng1Var2.b(null);
                        return j03Var2;
                    } catch (Throwable th) {
                        th = th;
                        ng1Var = ng1Var2;
                        ng1Var.b(null);
                        throw th;
                    }
                }
                popupWindowA = (PopupWindow) xy1Var.e;
                ng1 ng1Var3 = (ng1) xy1Var.d;
                h41 h41Var3 = (h41) xy1Var.c;
                r31Var3 = (r31) xy1Var.b;
                bz1 bz1Var3 = xy1Var.a;
                try {
                    n32.b(obj);
                    xy1Var2 = xy1Var;
                    ng1Var = ng1Var3;
                    h41Var2 = h41Var3;
                    bz1Var2 = bz1Var3;
                } catch (Exception e2) {
                    e = e2;
                    ng1Var2 = ng1Var3;
                    h41Var2 = h41Var3;
                    r31Var4 = r31Var3;
                    bz1Var2 = bz1Var3;
                    bz1Var = bz1Var2;
                    r31Var2 = r31Var4;
                    bz1Var.a(r31Var2, "Cannot show popup window: " + e.getMessage());
                    ViewParent parent2 = h41Var2.getParent();
                    if (!(parent2 instanceof ViewGroup)) {
                    }
                    if (viewGroup3 != null) {
                    }
                    viewGroup4 = bz1Var.n;
                    if (viewGroup4 != null) {
                    }
                    viewGroup5 = bz1Var.n;
                    if (viewGroup5 != null) {
                    }
                    v14Var = bz1Var.m;
                    if (v14Var != null) {
                    }
                    j03 j03Var22 = j03.a;
                    ng1Var2.b(null);
                    return j03Var22;
                } catch (Throwable th2) {
                    th = th2;
                    ng1Var2 = ng1Var3;
                    ng1Var = ng1Var2;
                    ng1Var.b(null);
                    throw th;
                }
                try {
                    ix1 ix1Var = bz1Var2.a;
                    xy1Var2.a = bz1Var2;
                    xy1Var2.b = r31Var3;
                    xy1Var2.c = h41Var2;
                    xy1Var2.d = ng1Var;
                    xy1Var2.e = popupWindowA;
                    xy1Var2.k = 3;
                    ix1Var.getClass();
                } catch (Exception e3) {
                    e = e3;
                    ng1Var2 = ng1Var;
                    r31Var4 = r31Var3;
                    bz1Var = bz1Var2;
                    r31Var2 = r31Var4;
                    bz1Var.a(r31Var2, "Cannot show popup window: " + e.getMessage());
                    ViewParent parent22 = h41Var2.getParent();
                    if (!(parent22 instanceof ViewGroup)) {
                    }
                    if (viewGroup3 != null) {
                    }
                    viewGroup4 = bz1Var.n;
                    if (viewGroup4 != null) {
                    }
                    viewGroup5 = bz1Var.n;
                    if (viewGroup5 != null) {
                    }
                    v14Var = bz1Var.m;
                    if (v14Var != null) {
                    }
                    j03 j03Var222 = j03.a;
                    ng1Var2.b(null);
                    return j03Var222;
                } catch (Throwable th3) {
                    th = th3;
                    ng1Var2 = ng1Var;
                    ng1Var = ng1Var2;
                    ng1Var.b(null);
                    throw th;
                }
                if (ix1.a(r31Var3, "resized", xy1Var2) != objF) {
                    ng1Var2 = ng1Var;
                    r31Var4 = r31Var3;
                    bz1Var2.j = popupWindowA;
                    j03 j03Var2222 = j03.a;
                    ng1Var2.b(null);
                    return j03Var2222;
                }
                return objF;
            }
            ng1 ng1Var4 = xy1Var.h;
            h41Var2 = xy1Var.g;
            r31Var2 = xy1Var.f;
            Window window3 = (Window) xy1Var.e;
            activity2 = (Activity) xy1Var.d;
            n53 n53Var3 = (n53) xy1Var.c;
            viewGroup2 = xy1Var.b;
            bz1Var = xy1Var.a;
            n32.b(obj);
            window2 = window3;
            n53Var2 = n53Var3;
            ng1Var = ng1Var4;
            if (bz1Var.j == null) {
                bz1Var.m = r31Var2.e();
                bz1Var.l = h41Var2.getLayoutParams();
                ViewGroup.LayoutParams layoutParams = h41Var2.getLayoutParams();
                layoutParams.getClass();
                try {
                    Bitmap bitmapCreateBitmap = Bitmap.createBitmap(h41Var2.getWidth(), h41Var2.getHeight(), Bitmap.Config.ARGB_8888);
                    bitmapCreateBitmap.getClass();
                    h41Var2.draw(new Canvas(bitmapCreateBitmap));
                    imageView = new ImageView(activity2);
                    imageView.setLayoutParams(layoutParams);
                    imageView.setImageBitmap(bitmapCreateBitmap);
                    viewGroup2.addView(imageView);
                } catch (Exception unused) {
                    imageView = null;
                }
                if (imageView == null) {
                    bz1Var.a(r31Var2, "Unable to create snapshot of webview.");
                    ng1Var2 = ng1Var;
                    j03 j03Var22222 = j03.a;
                    ng1Var2.b(null);
                    return j03Var22222;
                }
                bz1Var.k = imageView;
                bz1Var.n = viewGroup2;
            }
            viewGroup2.removeView(h41Var2);
            PopupWindow popupWindow = bz1Var.j;
            if (popupWindow != null) {
                popupWindow.dismiss();
            }
            popupWindowA = bz1Var.a(n53Var2, activity2, r31Var2);
            Point pointA = n53Var2.a();
            popupWindowA.showAtLocation(window2.getDecorView(), 0, hg4.a(activity2, pointA.x), hg4.a(activity2, pointA.y));
            zn.d(bz1Var.c, (a20) null, (s20) null, new yy1(bz1Var, null), 3, (Object) null);
            ix1 ix1Var2 = bz1Var.a;
            int i3 = pointA.x;
            int i4 = pointA.y;
            int i5 = n53Var2.a;
            int i6 = n53Var2.b;
            xy1Var.a = bz1Var;
            xy1Var.b = r31Var2;
            xy1Var.c = h41Var2;
            xy1Var.d = ng1Var;
            xy1Var.e = popupWindowA;
            xy1Var.f = null;
            xy1Var.g = null;
            xy1Var.h = null;
            xy1Var.k = 2;
            ix1Var2.getClass();
            xy1 xy1Var3 = xy1Var;
            r31 r31Var5 = r31Var2;
            Object objA = ix1.a(r31Var5, i3, i4, i5, i6, xy1Var3);
            r31Var3 = r31Var5;
            xy1Var2 = xy1Var3;
            if (objA != objF) {
                bz1Var2 = bz1Var;
                ix1 ix1Var3 = bz1Var2.a;
                xy1Var2.a = bz1Var2;
                xy1Var2.b = r31Var3;
                xy1Var2.c = h41Var2;
                xy1Var2.d = ng1Var;
                xy1Var2.e = popupWindowA;
                xy1Var2.k = 3;
                ix1Var3.getClass();
                if (ix1.a(r31Var3, "resized", xy1Var2) != objF) {
                }
            }
            return objF;
        } catch (Throwable th4) {
            th = th4;
            ng1Var.b(null);
            throw th;
        }
    }

    public final Object a(Map map, cy1 cy1Var) {
        return a(this, map, (r10) cy1Var);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0016  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object a(bz1 bz1Var, boolean z, r10 r10Var) throws Throwable {
        uy1 uy1Var;
        ng1 ng1Var;
        PopupWindow popupWindow;
        bz1 bz1Var2;
        ng1 ng1Var2;
        ImageView imageView;
        Throwable th;
        bz1Var.getClass();
        if (r10Var instanceof uy1) {
            uy1Var = (uy1) r10Var;
            int i = uy1Var.f;
            if ((i & Integer.MIN_VALUE) != 0) {
                uy1Var.f = i - Integer.MIN_VALUE;
            } else {
                uy1Var = new uy1(bz1Var, r10Var);
            }
        }
        Object obj = uy1Var.d;
        Object objF = xz0.f();
        int i2 = uy1Var.f;
        try {
            if (i2 == 0) {
                n32.b(obj);
                ng1Var = bz1Var.i;
                uy1Var.a = bz1Var;
                uy1Var.b = ng1Var;
                uy1Var.c = z;
                uy1Var.f = 1;
                if (ng1Var.c(null, uy1Var) != objF) {
                }
                return objF;
            }
            if (i2 != 1) {
                if (i2 != 2) {
                    t72.a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ng1Var2 = uy1Var.b;
                bz1Var2 = uy1Var.a;
                try {
                    n32.b(obj);
                    zn.d(bz1Var2.c, (a20) null, (s20) null, new vy1(bz1Var2, null), 3, (Object) null);
                    ng1Var = ng1Var2;
                    bz1Var = bz1Var2;
                    bz1Var.j = null;
                    bz1Var.n = null;
                    bz1Var.k = null;
                    bz1Var.m = null;
                    ng1Var2 = ng1Var;
                    j03 j03Var = j03.a;
                    ng1Var2.b(null);
                    return j03Var;
                } catch (Throwable th2) {
                    th = th2;
                    ng1Var2.b(null);
                    throw th;
                }
            }
            z = uy1Var.c;
            ng1 ng1Var3 = uy1Var.b;
            bz1 bz1Var3 = uy1Var.a;
            n32.b(obj);
            ng1Var = ng1Var3;
            bz1Var = bz1Var3;
            if (bz1Var.h != null && bz1Var.g != null && (popupWindow = bz1Var.j) != null) {
                popupWindow.dismiss();
                ViewGroup viewGroup = bz1Var.n;
                if (viewGroup != null && (imageView = bz1Var.k) != null) {
                    viewGroup.removeView(imageView);
                    ViewParent parent = bz1Var.g.getParent();
                    ViewGroup viewGroup2 = parent instanceof ViewGroup ? (ViewGroup) parent : null;
                    if (viewGroup2 != null) {
                        viewGroup2.removeView(bz1Var.g);
                    }
                    v14 v14Var = bz1Var.m;
                    if (v14Var != null) {
                        bz1Var.h.a(v14Var);
                    }
                    bz1Var.g.setLayoutParams(bz1Var.l);
                    viewGroup.addView(bz1Var.g);
                }
                if (z) {
                    ix1 ix1Var = bz1Var.a;
                    r31 r31Var = bz1Var.h;
                    uy1Var.a = bz1Var;
                    uy1Var.b = ng1Var;
                    uy1Var.f = 2;
                    ix1Var.getClass();
                    if (ix1.a(r31Var, "default", uy1Var) != objF) {
                        bz1Var2 = bz1Var;
                        ng1Var2 = ng1Var;
                        zn.d(bz1Var2.c, (a20) null, (s20) null, new vy1(bz1Var2, null), 3, (Object) null);
                        ng1Var = ng1Var2;
                        bz1Var = bz1Var2;
                    }
                    return objF;
                }
                bz1Var.j = null;
                bz1Var.n = null;
                bz1Var.k = null;
                bz1Var.m = null;
            }
            ng1Var2 = ng1Var;
            j03 j03Var2 = j03.a;
            ng1Var2.b(null);
            return j03Var2;
        } catch (Throwable th3) {
            th = th3;
            ng1Var2 = ng1Var;
            ng1Var2.b(null);
            throw th;
        }
    }
}
