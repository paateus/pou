package ads_mobile_sdk;

import android.R;
import android.app.Activity;
import android.graphics.Rect;
import android.net.Uri;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import com.google.android.libraries.ads.mobile.sdk.swipeableinterstitial.SwipeableInterstitialRequest;
import com.google.common.base.Splitter;
import com.google.gson.JsonObject;
import defpackage.c64;
import defpackage.d94;
import java.util.HashSet;
import java.util.List;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class rv0 implements c64, defpackage.uw3, defpackage.wd3 {
    public final AtomicReference A;
    public final o20 a;
    public final o20 b;
    public final String c;
    public final rb d;
    public final SwipeableInterstitialRequest e;
    public final f0 f;
    public final g83 g;
    public final d63 h;
    public final d94 i;
    public final ex0 j;
    public final defpackage.gi3 k;
    public View l;
    public r31 m;
    public final AtomicBoolean n;
    public final AtomicInteger o;
    public boolean p;
    public boolean q;
    public final qb3 r;
    public final boolean s;
    public final String t;
    public final String u;
    public final String v;
    public final int w;
    public final boolean x;
    public final nn3 y;
    public b21 z;

    public rv0(o20 o20Var, o20 o20Var2, String str, h41 h41Var, rb rbVar, i2 i2Var, SwipeableInterstitialRequest swipeableInterstitialRequest, f0 f0Var, g83 g83Var, d63 d63Var, d94 d94Var, ex0 ex0Var, defpackage.gi3 gi3Var) {
        List list;
        List list2;
        o20Var.getClass();
        o20Var2.getClass();
        str.getClass();
        h41Var.getClass();
        rbVar.getClass();
        i2Var.getClass();
        swipeableInterstitialRequest.getClass();
        f0Var.getClass();
        g83Var.getClass();
        d63Var.getClass();
        d94Var.getClass();
        ex0Var.getClass();
        gi3Var.getClass();
        this.a = o20Var;
        this.b = o20Var2;
        this.c = str;
        this.d = rbVar;
        this.e = swipeableInterstitialRequest;
        this.f = f0Var;
        this.g = g83Var;
        this.h = d63Var;
        this.i = d94Var;
        this.j = ex0Var;
        this.k = gi3Var;
        a(h41Var, h41Var.a());
        this.n = new AtomicBoolean(false);
        this.o = new AtomicInteger(0);
        qm3 qm3Var = i2Var.v0;
        qb3 qb3Var = qm3Var != null ? qm3Var.b : null;
        this.r = qb3Var;
        this.s = qb3Var != null;
        this.t = (qm3Var == null || (list2 = qm3Var.d) == null) ? null : (String) bw.X(list2, 0);
        qm3 qm3Var2 = i2Var.v0;
        this.u = (qm3Var2 == null || (list = qm3Var2.d) == null) ? null : (String) bw.X(list, 1);
        qm3 qm3Var3 = i2Var.v0;
        this.v = qm3Var3 != null ? qm3Var3.c : null;
        int i = qm3Var3 != null ? qm3Var3.a : 0;
        this.w = i;
        this.x = i > 0;
        this.y = a(qb3Var);
        this.A = new AtomicReference(null);
    }

    public static boolean a(View view, View view2, HashSet hashSet) {
        if (view.getVisibility() == 0 && view.getWindowVisibility() != 8 && view.isAttachedToWindow() && !vz0.a(view, view2)) {
            boolean globalVisibleRect = view.getGlobalVisibleRect(new Rect());
            boolean zContains = hashSet.contains(view);
            if (globalVisibleRect && !zContains) {
                int[] iArr = new int[2];
                view.getLocationOnScreen(iArr);
                int i = iArr[0];
                Rect rect = new Rect(i, iArr[1], view.getWidth() + i, view.getHeight() + iArr[1]);
                int[] iArr2 = new int[2];
                view2.getLocationOnScreen(iArr2);
                int i2 = iArr2[0];
                Rect rect2 = new Rect(i2, iArr2[1], view2.getWidth() + i2, view2.getHeight() + iArr2[1]);
                int iWidth = rect2.width();
                int iHeight = rect2.height();
                if (rect2.intersect(rect) && rect2.width() >= iWidth && rect2.height() >= iHeight) {
                    Splitter splitter = f01.a;
                    f01.b("Swipeable Interstitial ad view is fully obscured by " + view, null);
                    return true;
                }
            }
            if (view instanceof ViewGroup) {
                ViewGroup viewGroup = (ViewGroup) view;
                int childCount = viewGroup.getChildCount();
                for (int i3 = 0; i3 < childCount; i3++) {
                    View childAt = viewGroup.getChildAt(i3);
                    childAt.getClass();
                    if (a(childAt, view2, hashSet)) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(r10 r10Var) {
        jv0 jv0Var;
        r31 r31Var;
        String str;
        if (r10Var instanceof jv0) {
            jv0Var = (jv0) r10Var;
            int i = jv0Var.e;
            if ((i & Integer.MIN_VALUE) != 0) {
                jv0Var.e = i - Integer.MIN_VALUE;
            } else {
                jv0Var = new jv0(this, r10Var);
            }
        }
        Object obj = jv0Var.c;
        Object objF = xz0.f();
        int i2 = jv0Var.e;
        Object objA = null;
        if (i2 == 0) {
            n32.b(obj);
            r31Var = this.m;
            if (r31Var == null) {
                return j03.a;
            }
            ky kyVar = ky.a;
            String strValueOf = String.valueOf(4);
            JsonObject jsonObject = new JsonObject();
            jsonObject.B("closetype", strValueOf);
            jsonObject.B("version", this.c);
            zn.d(this.a, (a20) null, (s20) null, new kv0(r31Var, jsonObject, null), 3, (Object) null);
            jv0Var.a = r31Var;
            jv0Var.b = strValueOf;
            jv0Var.e = 1;
            if (r31Var.d("aeh2", jv0Var) != objF) {
                str = strValueOf;
            }
        }
        if (i2 != 1) {
            if (i2 == 2) {
                n32.b(obj);
                return obj;
            }
            t72.a("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        str = jv0Var.b;
        r31Var = jv0Var.a;
        n32.b(obj);
        jv0Var.a = null;
        jv0Var.b = null;
        jv0Var.e = 2;
        mb0 mb0Var = r31Var.d;
        if (mb0Var != null && (objA = mb0Var.a("close_type", str, true, (r10) jv0Var)) != xz0.f()) {
            objA = j03.a;
        }
        return objA == objF ? objF : objA;
    }

    public final boolean f() {
        View viewFindViewById;
        f01.b("Swipeable Interstitial ad checking for obscuration", null);
        View view = this.l;
        if (view == null) {
            f01.b("Swipeable Interstitial ad view is null", null);
            return false;
        }
        Activity activityG = this.f.g();
        if (activityG == null || (viewFindViewById = activityG.findViewById(R.id.content)) == null) {
            return true;
        }
        HashSet hashSet = new HashSet();
        for (ViewParent parent = view.getParent(); parent != null; parent = parent.getParent()) {
            if (parent instanceof View) {
                hashSet.add(parent);
            }
        }
        boolean zA = a(viewFindViewById, view, hashSet);
        Splitter splitter = f01.a;
        f01.b("Swipeable Interstitial ad view is fully obscured: " + zA, null);
        return zA;
    }

    /* JADX WARN: Code restructure failed: missing block: B:34:0x008b, code lost:
    
        if (r4 == r1) goto L35;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object s(r10 r10Var) {
        lv0 lv0Var;
        r31 r31Var;
        if (r10Var instanceof lv0) {
            lv0Var = (lv0) r10Var;
            int i = lv0Var.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                lv0Var.d = i - Integer.MIN_VALUE;
            } else {
                lv0Var = new lv0(this, r10Var);
            }
        }
        Object obj = lv0Var.b;
        Object objF = xz0.f();
        int i2 = lv0Var.d;
        Object objA = null;
        if (i2 == 0) {
            n32.b(obj);
            if (this.q) {
                return j03.a;
            }
            this.q = true;
            r31 r31Var2 = this.m;
            if (r31Var2 == null) {
                return j03.a;
            }
            JsonObject jsonObject = new JsonObject();
            jsonObject.B("version", this.c);
            zn.d(this.a, (a20) null, (s20) null, new mv0(r31Var2, jsonObject, null), 3, (Object) null);
            lv0Var.a = r31Var2;
            lv0Var.d = 1;
            if (r31Var2.d("aes2", lv0Var) != objF) {
                r31Var = r31Var2;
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
        r31Var = lv0Var.a;
        n32.b(obj);
        lv0Var.a = null;
        lv0Var.d = 2;
        mb0 mb0Var = r31Var.d;
        if (mb0Var != null && (objA = mb0.a(mb0Var, "native:view_show", (r10) lv0Var)) != xz0.f()) {
            objA = (ir3) objA;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(boolean z, r10 r10Var) {
        nv0 nv0Var;
        String str;
        if (r10Var instanceof nv0) {
            nv0Var = (nv0) r10Var;
            int i = nv0Var.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                nv0Var.d = i - Integer.MIN_VALUE;
            } else {
                nv0Var = new nv0(this, r10Var);
            }
        }
        Object obj = nv0Var.b;
        Object objF = xz0.f();
        int i2 = nv0Var.d;
        if (i2 == 0) {
            n32.b(obj);
            if (!this.p) {
                return j03.a;
            }
            this.p = false;
            if (z) {
                this.k.b(gy3.b);
            }
            nv0Var.a = this;
            nv0Var.d = 1;
            if (b(nv0Var) == objF) {
                return objF;
            }
        } else {
            if (i2 != 1) {
                t72.a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            this = nv0Var.a;
            n32.b(obj);
        }
        this.q = false;
        b21 b21Var = this.z;
        if (b21Var != null) {
            a.a(b21Var, (CancellationException) null, 1, (Object) null);
        }
        this.z = null;
        if (this.n.getAndSet(false)) {
            boolean zI = this.f.i();
            this.a(s11.CUI_NAME_SI_SETTLE_END, zI);
            if (!zI && (str = this.u) != null) {
                this.a(str);
            }
        }
        return j03.a;
    }

    public static nn3 a(qb3 qb3Var) {
        int i = qb3Var == null ? -1 : defpackage.hr3.a[qb3Var.ordinal()];
        if (i == 1) {
            return nn3.VIDEO_AUTO_PLAY_START_TIME_ONE_PIXEL;
        }
        if (i != 2) {
            return nn3.VIDEO_AUTO_PLAY_START_TIME_UNKNOWN;
        }
        return nn3.VIDEO_AUTO_PLAY_START_TIME_AD_SETTLED;
    }

    @Override // defpackage.wd3
    public final Object a(r10 r10Var) {
        this.l = null;
        this.m = null;
        if (this.n.getAndSet(false)) {
            a(s11.CUI_NAME_SI_SETTLE_END, false);
            String str = this.u;
            if (str != null) {
                a(str);
            }
        }
        this.o.set(0);
        this.q = false;
        b21 b21Var = this.z;
        if (b21Var != null) {
            a.a(b21Var, (CancellationException) null, 1, (Object) null);
        }
        this.z = null;
        return j03.a;
    }

    /* JADX WARN: Code restructure failed: missing block: B:22:0x0052, code lost:
    
        if (s(r0) == r1) goto L35;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x007c, code lost:
    
        if (a(false, (r10) r0) == r1) goto L35;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.uw3
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(ey3 ey3Var, r10 r10Var) {
        ov0 ov0Var;
        View view;
        if (r10Var instanceof ov0) {
            ov0Var = (ov0) r10Var;
            int i = ov0Var.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                ov0Var.d = i - Integer.MIN_VALUE;
            } else {
                ov0Var = new ov0(this, r10Var);
            }
        }
        Object obj = ov0Var.b;
        Object objF = xz0.f();
        int i2 = ov0Var.d;
        if (i2 == 0) {
            n32.b(obj);
            boolean z = ey3Var.b;
            boolean z2 = this.p;
            if (z && !z2) {
                this.p = true;
                if (!this.s) {
                    ov0Var.a = this;
                    ov0Var.d = 1;
                }
                if (this.z == null) {
                    this.z = zn.d(this.a, (a20) null, (s20) null, new pv0(this, view, null), 3, (Object) null);
                }
            } else if (!z && z2) {
                ov0Var.d = 2;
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
        this = ov0Var.a;
        n32.b(obj);
        if (this.z == null && (view = this.l) != null) {
            this.z = zn.d(this.a, (a20) null, (s20) null, new pv0(this, view, null), 3, (Object) null);
        }
        return j03.a;
    }

    public final void a(String str) {
        String str2 = this.v;
        if (str2 == null) {
            return;
        }
        this.i.getClass();
        d63.a(this.h, sv.e(Uri.parse(as2.H(as2.H(str2, "@label@", str, false, 4, (Object) null), "@shts@", String.valueOf(System.currentTimeMillis() / 100), false, 4, (Object) null))));
    }

    public final void a(View view, r31 r31Var) {
        view.getClass();
        r31Var.getClass();
        this.l = view;
        this.m = r31Var;
    }

    public final void a(s11 s11Var, boolean z) {
        zn.d(this.b, (a20) null, (s20) null, new qv0(this, s11Var, (on3) on3.v().l(this.o.get()).h(this.w).i(this.y).j(z).b(), null), 3, (Object) null);
    }
}
