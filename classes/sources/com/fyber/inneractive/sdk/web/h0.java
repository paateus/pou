package com.fyber.inneractive.sdk.web;

import android.app.Activity;
import android.content.Context;
import android.graphics.Rect;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.webkit.WebView;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.fyber.inneractive.sdk.R;
import com.fyber.inneractive.sdk.config.IAConfigManager;
import com.fyber.inneractive.sdk.config.enums.Orientation;
import com.fyber.inneractive.sdk.external.InneractiveAdRequest;
import com.fyber.inneractive.sdk.flow.z0;
import com.fyber.inneractive.sdk.ui.IAcloseButton;
import com.fyber.inneractive.sdk.util.IAlog;
import com.fyber.inneractive.sdk.util.h1;
import com.fyber.inneractive.sdk.util.i1;
import com.google.android.gms.ads.RequestConfiguration;
import defpackage.vl0;
import java.net.URI;
import java.net.URLDecoder;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;
import org.json.JSONArray;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public abstract class h0 extends v0 {
    public static final String[] r0 = {"yyyy-MM-dd'T'HH:mm:ssZZZZZ", "yyyy-MM-dd'T'HH:mmZZZZZ"};
    public static final Object s0 = new Object();
    public com.fyber.inneractive.sdk.mraid.f0 N;
    public final y O;
    public final c0 P;
    public final b0 Q;
    public ViewGroup R;
    public m S;
    public boolean T;
    public int U;
    public d0 V;
    public IAcloseButton W;
    public boolean X;
    public float Y;
    public int Z;
    public int a0;
    public int b0;
    public int c0;
    public int d0;
    public int e0;
    public Orientation f0;
    public int g0;
    public FrameLayout h0;
    public FrameLayout i0;
    public FrameLayout j0;
    public int k0;
    public int l0;
    public final com.fyber.inneractive.sdk.util.backpresshandler.d m0;
    public final o n0;
    public com.fyber.inneractive.sdk.rtb.watermark.b o0;
    public i1 p0;
    public z0 q0;

    public h0(boolean z, b0 b0Var, y yVar, c0 c0Var, com.fyber.inneractive.sdk.measurement.e eVar, com.fyber.inneractive.sdk.config.global.r rVar) {
        super(z, b0Var, rVar);
        this.N = com.fyber.inneractive.sdk.mraid.f0.HIDDEN;
        this.T = false;
        this.Z = -1;
        this.a0 = -1;
        this.b0 = -1;
        this.c0 = -1;
        this.d0 = -1;
        this.e0 = -1;
        this.f0 = Orientation.NONE;
        this.m0 = new com.fyber.inneractive.sdk.util.backpresshandler.d();
        this.H = eVar;
        this.Q = b0Var;
        this.O = yVar;
        this.P = c0Var;
        this.q0 = z0.c;
        this.n0 = new o(this);
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x00ef  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x010a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final HashMap a(Map map) throws NumberFormatException, ParseException {
        int i;
        String str;
        HashMap map2 = new HashMap();
        if (!map.containsKey("description") || !map.containsKey("start")) {
            kn.a("Missing start and description fields");
            return null;
        }
        map2.put("title", map.get("description"));
        if (!map.containsKey("start") || map.get("start") == null) {
            kn.a("Invalid calendar event: start is null.");
            return null;
        }
        Date dateA = a((String) map.get("start"));
        if (dateA == null) {
            kn.a("Invalid calendar event: start time is malformed. Date format expecting (yyyy-MM-DDTHH:MM:SS-xx:xx) or (yyyy-MM-DDTHH:MM-xx:xx) i.e. 2013-08-14T09:00:01-08:00");
            return null;
        }
        map2.put("beginTime", Long.valueOf(dateA.getTime()));
        if (map.containsKey("end") && map.get("end") != null) {
            Date dateA2 = a((String) map.get("end"));
            if (dateA2 == null) {
                kn.a("Invalid calendar event: end time is malformed. Date format expecting (yyyy-MM-DDTHH:MM:SS-xx:xx) or (yyyy-MM-DDTHH:MM-xx:xx) i.e. 2013-08-14T09:00:01-08:00");
                return null;
            }
            map2.put("endTime", Long.valueOf(dateA2.getTime()));
        }
        if (map.containsKey("location")) {
            map2.put("eventLocation", map.get("location"));
        }
        if (map.containsKey("summary")) {
            map2.put("description", map.get("summary"));
        }
        if (map.containsKey("transparency")) {
            map2.put("availability", Integer.valueOf("transparent".equals(map.get("transparency")) ? 1 : 0));
        }
        StringBuilder sb = new StringBuilder();
        if (map.containsKey("frequency")) {
            String str2 = (String) map.get("frequency");
            if (map.containsKey("interval")) {
                try {
                    i = Integer.parseInt((String) map.get("interval"));
                } catch (NumberFormatException e) {
                    IAlog.a("%sparseRecurrenceRule failed to parse params.get(\"interval\")", e, IAlog.a(this));
                }
                if ("daily".equals(str2)) {
                    if ("weekly".equals(str2)) {
                        sb.append("FREQ=WEEKLY;");
                        if (i != -1) {
                            sb.append("INTERVAL=" + i + ";");
                        }
                        if (map.containsKey("daysInWeek")) {
                            String str3 = (String) map.get("daysInWeek");
                            StringBuilder sb2 = new StringBuilder();
                            boolean[] zArr = new boolean[7];
                            String[] strArrSplit = str3.split(",");
                            for (int i2 = 0; i2 < strArrSplit.length; i2++) {
                                try {
                                    int i3 = Integer.parseInt(strArrSplit[i2]);
                                    if (i3 == 7) {
                                        i3 = 0;
                                    }
                                    if (!zArr[i3]) {
                                        StringBuilder sb3 = new StringBuilder();
                                        switch (i3) {
                                            case 0:
                                                str = "SU";
                                                break;
                                            case 1:
                                                str = "MO";
                                                break;
                                            case 2:
                                                str = "TU";
                                                break;
                                            case 3:
                                                str = "WE";
                                                break;
                                            case 4:
                                                str = "TH";
                                                break;
                                            case 5:
                                                str = "FR";
                                                break;
                                            case 6:
                                                str = "SA";
                                                break;
                                            default:
                                                kn.a(com.fyber.inneractive.sdk.player.exoplayer2.m.a("invalid day of week ", i3));
                                                return null;
                                        }
                                        sb3.append(str);
                                        sb3.append(",");
                                        sb2.append(sb3.toString());
                                        zArr[i3] = true;
                                    }
                                } catch (NumberFormatException e2) {
                                    throw new IllegalArgumentException("invalid day of week value: " + strArrSplit[i2], e2);
                                }
                            }
                            if (strArrSplit.length == 0) {
                                kn.a("must have at least 1 day of the week if specifying repeating weekly");
                                return null;
                            }
                            sb2.deleteCharAt(sb2.length() - 1);
                            sb.append("BYDAY=" + sb2.toString() + ";");
                        }
                    } else {
                        if (!"monthly".equals(str2)) {
                            kn.a("frequency is only supported for daily, weekly, and monthly.");
                            return null;
                        }
                        sb.append("FREQ=MONTHLY;");
                        if (i != -1) {
                            sb.append("INTERVAL=" + i + ";");
                        }
                        if (map.containsKey("daysInMonth")) {
                            String str4 = (String) map.get("daysInMonth");
                            StringBuilder sb4 = new StringBuilder();
                            boolean[] zArr2 = new boolean[63];
                            String[] strArrSplit2 = str4.split(",");
                            for (int i4 = 0; i4 < strArrSplit2.length; i4++) {
                                try {
                                    int i5 = Integer.parseInt(strArrSplit2[i4]);
                                    int i6 = i5 + 31;
                                    if (!zArr2[i6]) {
                                        StringBuilder sb5 = new StringBuilder();
                                        if (i5 == 0 || i5 < -31 || i5 > 31) {
                                            kn.a(com.fyber.inneractive.sdk.player.exoplayer2.m.a("invalid day of month ", i5));
                                            return null;
                                        }
                                        sb5.append(RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED + i5);
                                        sb5.append(",");
                                        sb4.append(sb5.toString());
                                        zArr2[i6] = true;
                                    }
                                } catch (NumberFormatException e3) {
                                    throw new IllegalArgumentException("invalid day of month value: " + strArrSplit2[i4], e3);
                                }
                            }
                            if (strArrSplit2.length == 0) {
                                kn.a("must have at least 1 day of the month if specifying repeating weekly");
                                return null;
                            }
                            sb4.deleteCharAt(sb4.length() - 1);
                            sb.append("BYMONTHDAY=" + sb4.toString() + ";");
                        }
                    }
                } else {
                    sb.append("FREQ=DAILY;");
                    if (i != -1) {
                        sb.append("INTERVAL=" + i + ";");
                    }
                }
            } else {
                i = -1;
                if ("daily".equals(str2)) {
                }
            }
        }
        String string = sb.toString();
        if (!TextUtils.isEmpty(string)) {
            map2.put("rrule", string);
        }
        return map2;
    }

    @Override // com.fyber.inneractive.sdk.web.i
    public final void b(boolean z) {
        m mVar = this.b;
        if (mVar != null && mVar.getViewTreeObserver() != null) {
            this.b.getViewTreeObserver().removeOnPreDrawListener(this.n0);
        }
        com.fyber.inneractive.sdk.util.r.b.post(new q(this));
        m mVar2 = this.S;
        if (mVar2 != null && mVar2.getParent() != null && (this.S.getParent() instanceof ViewGroup)) {
            ((ViewGroup) this.S.getParent()).removeView(this.S);
            this.S = null;
        }
        FrameLayout frameLayout = this.i0;
        if (frameLayout != null && this.j0 != null) {
            frameLayout.removeAllViewsInLayout();
            this.j0.removeAllViewsInLayout();
            ViewGroup viewGroup = this.R;
            if (viewGroup != null) {
                viewGroup.removeView(this.j0);
            }
        }
        this.i0 = null;
        this.j0 = null;
        this.h0 = null;
        this.a = false;
        com.fyber.inneractive.sdk.rtb.watermark.b bVar = this.o0;
        if (bVar != null) {
            com.fyber.inneractive.sdk.util.v.a(bVar.a);
            this.o0 = null;
        }
        this.m0.a();
        super.b(z);
    }

    public final void c(boolean z) {
        if (this.R == null) {
            return;
        }
        if (z) {
            int iB = com.fyber.inneractive.sdk.util.o.b(35);
            if (this.W == null) {
                IAcloseButton iAcloseButton = new IAcloseButton(com.fyber.inneractive.sdk.util.o.a(this.b), iB);
                this.W = iAcloseButton;
                iAcloseButton.setOnClickListener(new n(this));
            }
            com.fyber.inneractive.sdk.util.v.a((View) this.W);
            FrameLayout frameLayout = this.j0;
            if (frameLayout != null) {
                frameLayout.addView(this.W);
                IAcloseButton iAcloseButton2 = this.W;
                ViewGroup.LayoutParams layoutParams = iAcloseButton2.getLayoutParams();
                layoutParams.width = iB;
                layoutParams.height = iB;
                iAcloseButton2.setLayoutParams(layoutParams);
                com.fyber.inneractive.sdk.util.o.a((View) this.W, 53);
                IAcloseButton iAcloseButton3 = this.W;
                int iB2 = com.fyber.inneractive.sdk.util.o.b(10);
                int iB3 = com.fyber.inneractive.sdk.util.o.b(10);
                ViewGroup.LayoutParams layoutParams2 = iAcloseButton3.getLayoutParams();
                if (layoutParams2 instanceof ViewGroup.MarginLayoutParams) {
                    ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams2;
                    marginLayoutParams.leftMargin = 0;
                    marginLayoutParams.topMargin = iB2;
                    marginLayoutParams.rightMargin = iB3;
                    marginLayoutParams.bottomMargin = 0;
                    iAcloseButton3.setLayoutParams(marginLayoutParams);
                }
            }
        } else {
            FrameLayout frameLayout2 = this.j0;
            if (frameLayout2 != null) {
                frameLayout2.removeView(this.W);
            }
        }
        w0 w0Var = this.g;
        if (w0Var != null) {
            ((a0) w0Var).b(z);
        }
        this.X = !z;
    }

    public final void d(boolean z) {
        try {
            Activity activity = (Activity) com.fyber.inneractive.sdk.util.o.a(this.b);
            if (activity != null) {
                if (!z || activity.getResources() == null || activity.getResources().getConfiguration() == null) {
                    activity.setRequestedOrientation(this.U);
                } else {
                    activity.setRequestedOrientation(activity.getResources().getConfiguration().orientation);
                }
            }
        } catch (Exception unused) {
            IAlog.a("Failed to modify the device orientation.", new Object[0]);
        }
    }

    @Override // com.fyber.inneractive.sdk.web.i
    public final h1 g() {
        m mVar;
        return (this.N != com.fyber.inneractive.sdk.mraid.f0.EXPANDED || (mVar = this.S) == null) ? super.g() : mVar.getLastClickedLocation();
    }

    @Override // com.fyber.inneractive.sdk.web.i
    public final void h() {
        super.h();
        FrameLayout frameLayout = this.i0;
        if (frameLayout != null && this.j0 != null) {
            frameLayout.removeAllViewsInLayout();
            this.j0.removeAllViewsInLayout();
            ViewGroup viewGroup = this.R;
            if (viewGroup != null) {
                viewGroup.removeView(this.j0);
            }
        }
        this.N = com.fyber.inneractive.sdk.mraid.f0.LOADING;
        Context contextA = com.fyber.inneractive.sdk.util.o.a(this.b);
        this.U = contextA instanceof Activity ? ((Activity) contextA).getRequestedOrientation() : -1;
        this.i0 = new FrameLayout(contextA);
        this.j0 = new FrameLayout(contextA);
        FrameLayout frameLayout2 = new FrameLayout(contextA);
        frameLayout2.setBackgroundColor(-858993460);
        this.h0 = frameLayout2;
        a(contextA, false);
    }

    @Override // com.fyber.inneractive.sdk.web.v0
    public final void j() {
        m mVar = this.b;
        if (mVar != null) {
            mVar.a("window.mraidbridge.fireReadyEvent();");
        }
    }

    @Override // com.fyber.inneractive.sdk.web.v0
    public void k() {
        ArrayList arrayList = new ArrayList();
        m mVar = this.b;
        if (mVar == null || mVar.getScaleX() == 1.0f || this.b.getScaleY() == 1.0f) {
            arrayList.add(new com.fyber.inneractive.sdk.mraid.c0(this.Z, this.a0));
            arrayList.add(new com.fyber.inneractive.sdk.mraid.a0(this.b0, this.c0));
        } else {
            arrayList.add(new com.fyber.inneractive.sdk.mraid.c0(this.b.getWidthDp(), this.b.getHeightDp()));
            arrayList.add(new com.fyber.inneractive.sdk.mraid.a0(this.b.getWidthDp(), this.b.getHeightDp()));
        }
        m mVar2 = this.b;
        int iC = com.fyber.inneractive.sdk.util.o.c(mVar2 != null ? mVar2.getWidth() : this.b0);
        m mVar3 = this.b;
        arrayList.add(new com.fyber.inneractive.sdk.mraid.z(iC, com.fyber.inneractive.sdk.util.o.c(mVar3 != null ? mVar3.getHeight() : this.c0)));
        a(arrayList);
        com.fyber.inneractive.sdk.mraid.f0 f0Var = com.fyber.inneractive.sdk.mraid.f0.DEFAULT;
        this.N = f0Var;
        a(new com.fyber.inneractive.sdk.mraid.d0(f0Var));
    }

    @Override // com.fyber.inneractive.sdk.web.v0
    public final boolean m() {
        b0 b0Var = this.Q;
        return b0Var != null && b0Var.equals(b0.INTERSTITIAL);
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void o() {
        ViewGroup viewGroup;
        m mVar;
        ViewGroup viewGroup2;
        m mVar2;
        com.fyber.inneractive.sdk.mraid.f0 f0Var;
        ViewGroup viewGroup3 = this.R;
        ViewGroup viewGroup4 = null;
        if (viewGroup3 == null) {
            viewGroup = null;
        } else {
            View viewFindViewById = viewGroup3.findViewById(R.id.ia_identifier_overlay);
            if (viewFindViewById instanceof ViewGroup) {
                viewGroup = (ViewGroup) viewFindViewById;
            }
        }
        if (viewGroup == null) {
            m mVar3 = this.b;
            if (mVar3 != null) {
                View viewFindViewById2 = mVar3.findViewById(R.id.ia_identifier_overlay);
                if (viewFindViewById2 instanceof ViewGroup) {
                    viewGroup4 = (ViewGroup) viewFindViewById2;
                }
            }
        } else {
            viewGroup4 = viewGroup;
        }
        this.T = false;
        if (p() || (f0Var = this.N) == com.fyber.inneractive.sdk.mraid.f0.RESIZED) {
            c(false);
            m mVar4 = this.b;
            if (mVar4 != null) {
                com.fyber.inneractive.sdk.mraid.f0 f0Var2 = this.N;
                if (f0Var2 == com.fyber.inneractive.sdk.mraid.f0.EXPANDED) {
                    FrameLayout frameLayout = this.i0;
                    if (frameLayout != null && this.j0 != null) {
                        frameLayout.removeAllViewsInLayout();
                        this.j0.removeAllViewsInLayout();
                        ViewGroup viewGroup5 = this.R;
                        if (viewGroup5 != null) {
                            viewGroup5.removeView(this.j0);
                        }
                    }
                    FrameLayout frameLayout2 = this.h0;
                    if (frameLayout2 != null && (viewGroup2 = (ViewGroup) frameLayout2.getParent()) != null) {
                        viewGroup2.addView(this.b, this.g0);
                        m mVar5 = this.b;
                        int i = this.k0;
                        int i2 = this.l0;
                        ViewGroup.LayoutParams layoutParams = mVar5.getLayoutParams();
                        layoutParams.width = i;
                        layoutParams.height = i2;
                        mVar5.setLayoutParams(layoutParams);
                        com.fyber.inneractive.sdk.util.o.a(this.b, 17);
                        viewGroup2.removeView(this.h0);
                        viewGroup2.invalidate();
                        this.b.requestLayout();
                    }
                    this.d0 = this.k0;
                    this.e0 = this.l0;
                } else if (f0Var2 == com.fyber.inneractive.sdk.mraid.f0.RESIZED) {
                    int i3 = this.k0;
                    this.d0 = i3;
                    int i4 = this.l0;
                    this.e0 = i4;
                    ViewGroup.LayoutParams layoutParams2 = mVar4.getLayoutParams();
                    layoutParams2.width = i3;
                    layoutParams2.height = i4;
                    mVar4.setLayoutParams(layoutParams2);
                    com.fyber.inneractive.sdk.util.o.a(this.b, 17);
                }
            }
            if (viewGroup4 != null && (mVar = this.b) != null) {
                viewGroup4.setLayoutParams(mVar.getLayoutParams());
                if (p()) {
                    com.fyber.inneractive.sdk.util.v.a(viewGroup4);
                    this.b.addView(viewGroup4);
                }
            }
            this.N = com.fyber.inneractive.sdk.mraid.f0.DEFAULT;
            d(false);
            a(new com.fyber.inneractive.sdk.mraid.d0(this.N));
        } else if (f0Var == com.fyber.inneractive.sdk.mraid.f0.DEFAULT) {
            com.fyber.inneractive.sdk.mraid.f0 f0Var3 = com.fyber.inneractive.sdk.mraid.f0.HIDDEN;
            this.N = f0Var3;
            a(new com.fyber.inneractive.sdk.mraid.d0(f0Var3));
        }
        if (viewGroup4 != null) {
            viewGroup4.setPadding(0, 0, 0, 0);
        }
        w0 w0Var = this.g;
        if (w0Var != null) {
            ((a0) w0Var).onClose();
        }
        this.m0.a();
        com.fyber.inneractive.sdk.rtb.watermark.b bVar = this.o0;
        if (bVar == null || bVar.a == null || (mVar2 = this.b) == null || mVar2.getParent() == null || this.p0 == null) {
            return;
        }
        com.fyber.inneractive.sdk.util.v.a(this.o0.a);
        ImageView imageView = this.o0.a;
        i1 i1Var = this.p0;
        imageView.setLayoutParams(com.fyber.inneractive.sdk.util.v.a(i1Var.a, i1Var.b, 13));
        ((ViewGroup) this.b.getParent()).addView(this.o0.a);
    }

    public final boolean p() {
        return this.N == com.fyber.inneractive.sdk.mraid.f0.EXPANDED;
    }

    public final void q() {
        com.fyber.inneractive.sdk.measurement.tracker.e bVar;
        com.fyber.inneractive.sdk.response.e eVar;
        com.fyber.inneractive.sdk.measurement.e eVar2 = this.H;
        if (eVar2 != null) {
            m mVar = this.b;
            com.fyber.inneractive.sdk.flow.z zVar = this.s;
            boolean z = false;
            IAlog.a("omsdk initMraidSession", new Object[0]);
            to1 to1Var = eVar2.e;
            if (to1Var == null) {
                IAlog.a("omsdk partner is null", new Object[0]);
                bVar = null;
            } else {
                if (zVar != null && (eVar = zVar.b) != null && eVar.G) {
                    z = true;
                }
                eVar2.f.getClass();
                bVar = z ? new com.fyber.inneractive.sdk.measurement.tracker.b(to1Var, mVar) : new com.fyber.inneractive.sdk.measurement.tracker.a(to1Var, mVar);
                bVar.a(mVar);
            }
            this.I = bVar;
        }
        g gVar = this.f;
        if (gVar != null) {
            gVar.a(this);
        }
    }

    @Override // com.fyber.inneractive.sdk.web.v0
    public void setAdDefaultSize(int i, int i2) {
        this.k0 = i;
        this.l0 = i2;
        this.d0 = i;
        this.e0 = i2;
    }

    public void setOrientationProperties(boolean z, String str) {
        if ("portrait".equals(str)) {
            this.f0 = Orientation.PORTRAIT;
        } else if ("landscape".equals(str)) {
            this.f0 = Orientation.LANDSCAPE;
        } else {
            this.f0 = Orientation.NONE;
        }
        w0 w0Var = this.g;
        if (w0Var != null) {
            ((a0) w0Var).a(z, this.f0);
        }
    }

    public void setResizeProperties() {
    }

    @Override // com.fyber.inneractive.sdk.web.l
    public final void b() {
        com.fyber.inneractive.sdk.util.r.b.post(new p(this));
    }

    @Override // com.fyber.inneractive.sdk.web.l
    public final void c() {
        m mVar = this.b;
        if (mVar != null && mVar.getViewTreeObserver() != null) {
            this.b.getViewTreeObserver().removeOnPreDrawListener(this.n0);
        }
        com.fyber.inneractive.sdk.util.r.b.post(new q(this));
    }

    @Override // com.fyber.inneractive.sdk.web.i, com.fyber.inneractive.sdk.web.j
    public boolean a(WebView webView, String str) {
        IAlog.a("%shandle url for: %s webView = %s", IAlog.a(this), str, webView);
        if (this.N == com.fyber.inneractive.sdk.mraid.f0.EXPANDED && !TextUtils.isEmpty(str) && webView.equals(this.S) && !this.T) {
            this.T = true;
            return false;
        }
        return super.a(webView, str);
    }

    @Override // com.fyber.inneractive.sdk.web.v0
    public final void a(Context context, boolean z) {
        Window window;
        Window window2;
        DisplayMetrics displayMetrics = new DisplayMetrics();
        ((WindowManager) IAConfigManager.Q.v.a().getSystemService("window")).getDefaultDisplay().getRealMetrics(displayMetrics);
        this.Y = displayMetrics.density;
        Rect rect = new Rect();
        boolean z2 = context instanceof Activity;
        if (z2 && (window2 = ((Activity) context).getWindow()) != null) {
            window2.getDecorView().getWindowVisibleDisplayFrame(rect);
        }
        int i = rect.top;
        View viewFindViewById = (!z2 || (window = ((Activity) context).getWindow()) == null) ? null : window.findViewById(android.R.id.content);
        int top = viewFindViewById != null ? viewFindViewById.getTop() - i : 0;
        int i2 = displayMetrics.widthPixels;
        int i3 = displayMetrics.heightPixels;
        double d = i2;
        double d2 = 160.0d / displayMetrics.densityDpi;
        int widthDp = (int) (d2 * d);
        int heightDp = (int) (d2 * i3);
        int i4 = (i3 - i) - top;
        m mVar = this.b;
        if (mVar != null && mVar.getScaleX() != 1.0f && this.b.getScaleY() != 1.0f) {
            widthDp = this.b.getWidthDp();
            heightDp = this.b.getHeightDp();
            int iB = (com.fyber.inneractive.sdk.util.o.b(this.b.getHeightDp()) - i) - top;
            this.b0 = this.Z;
            this.c0 = (int) ((160.0d / displayMetrics.densityDpi) * iB);
        } else {
            double d3 = 160.0d / displayMetrics.densityDpi;
            this.b0 = (int) (d * d3);
            this.c0 = (int) (d3 * i4);
        }
        if (this.Z == widthDp && this.a0 == heightDp) {
            return;
        }
        this.Z = widthDp;
        this.a0 = heightDp;
        if (z) {
            a(new com.fyber.inneractive.sdk.mraid.c0(widthDp, heightDp));
            a(new com.fyber.inneractive.sdk.mraid.a0(this.b0, this.c0));
            a(new com.fyber.inneractive.sdk.mraid.z(this.b0, this.c0));
            int i5 = this.d0;
            if (i5 > 0 && this.e0 > 0) {
                a(new com.fyber.inneractive.sdk.mraid.x(com.fyber.inneractive.sdk.util.o.c(i5), com.fyber.inneractive.sdk.util.o.c(this.e0)));
                return;
            }
            m mVar2 = this.b;
            if (mVar2 == null || mVar2.getWidth() <= 0 || this.b.getHeight() <= 0) {
                return;
            }
            a(new com.fyber.inneractive.sdk.mraid.x(com.fyber.inneractive.sdk.util.o.c(this.b.getWidth()), com.fyber.inneractive.sdk.util.o.c(this.b.getHeight())));
        }
    }

    @Override // com.fyber.inneractive.sdk.web.i, com.fyber.inneractive.sdk.web.l
    public void a(boolean z) {
        a(new com.fyber.inneractive.sdk.mraid.g0(z));
        super.a(z);
    }

    public static Date a(String str) throws ParseException {
        Date date = null;
        int i = 0;
        while (true) {
            String[] strArr = r0;
            if (i >= 2) {
                break;
            }
            try {
                date = new SimpleDateFormat(strArr[i], Locale.getDefault()).parse(str);
            } catch (ParseException unused) {
            }
            if (date != null) {
                break;
            }
            i++;
        }
        return date;
    }

    public final void a(com.fyber.inneractive.sdk.mraid.k kVar, String str) {
        String strA = kVar.a();
        m mVar = this.b;
        if (mVar != null) {
            mVar.a("window.mraidbridge.fireErrorEvent('" + strA + "', '" + str + "');");
        }
    }

    public static LinkedHashMap a(URI uri) {
        int i;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        String rawQuery = uri.getRawQuery();
        if (rawQuery != null && rawQuery.length() > 0) {
            for (String str : rawQuery.split("&")) {
                int iIndexOf = str.indexOf("=");
                linkedHashMap.put(iIndexOf > 0 ? URLDecoder.decode(str.substring(0, iIndexOf), "UTF-8") : str, (iIndexOf <= 0 || str.length() <= (i = iIndexOf + 1)) ? null : URLDecoder.decode(str.substring(i), "UTF-8"));
            }
        }
        return linkedHashMap;
    }

    public final void a(View view, com.fyber.inneractive.sdk.measurement.tracker.d dVar) {
        com.fyber.inneractive.sdk.measurement.tracker.e eVar;
        if (view == null || (eVar = this.I) == null) {
            return;
        }
        try {
            k3 k3Var = eVar.a;
            if (k3Var != null) {
                if (dVar == com.fyber.inneractive.sdk.measurement.tracker.d.CloseButton) {
                    k3Var.a(view, vl0.CLOSE_AD, dVar.name());
                } else if (dVar == com.fyber.inneractive.sdk.measurement.tracker.d.Watermark) {
                    k3Var.a(view, vl0.NOT_VISIBLE, dVar.name());
                } else {
                    k3Var.a(view, vl0.OTHER, dVar.name());
                }
            }
        } catch (Throwable unused) {
        }
    }

    public final void a(com.fyber.inneractive.sdk.mraid.k kVar) {
        com.fyber.inneractive.sdk.config.global.r rVar;
        com.fyber.inneractive.sdk.network.u uVar = com.fyber.inneractive.sdk.network.u.BANNER_RESIZE_EXPAND;
        InneractiveAdRequest inneractiveAdRequest = this.r;
        com.fyber.inneractive.sdk.flow.z zVar = this.s;
        com.fyber.inneractive.sdk.response.e eVar = zVar != null ? zVar.b : null;
        JSONArray jSONArrayB = (zVar == null || (rVar = zVar.c) == null) ? null : rVar.b();
        com.fyber.inneractive.sdk.network.w wVar = new com.fyber.inneractive.sdk.network.w(eVar);
        wVar.c = uVar;
        wVar.a = inneractiveAdRequest;
        wVar.d = jSONArrayB;
        wVar.a("action", kVar.a()).a((String) null);
    }
}
