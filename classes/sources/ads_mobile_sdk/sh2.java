package ads_mobile_sdk;

import android.R;
import android.content.Context;
import android.content.Intent;
import android.util.TypedValue;
import android.view.ViewGroup;
import android.widget.TableRow;
import android.widget.TextView;
import com.google.android.libraries.ads.mobile.sdk.common.AdRequest;
import com.google.android.libraries.ads.mobile.sdk.common.BaseAdRequestBuilder;
import com.google.android.libraries.ads.mobile.sdk.internal.nativead.InternalNativeAd;
import defpackage.e74;
import defpackage.ng1;
import defpackage.y74;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class sh2 {
    public final Context a;
    public final o21 b;
    public final f0 c;
    public final if1 d;
    public final defpackage.kj3 e;
    public final defpackage.kj3 f;
    public final defpackage.kj3 g;
    public final defpackage.kj3 h;
    public final defpackage.kj3 i;
    public final ng1 j;
    public final LinkedHashMap k;

    public sh2(Context context, o21 o21Var, f0 f0Var, if1 if1Var, defpackage.vl3 vl3Var, defpackage.vl3 vl3Var2, defpackage.vl3 vl3Var3, defpackage.vl3 vl3Var4, defpackage.vl3 vl3Var5) {
        context.getClass();
        o21Var.getClass();
        f0Var.getClass();
        if1Var.getClass();
        vl3Var.getClass();
        vl3Var2.getClass();
        vl3Var3.getClass();
        vl3Var4.getClass();
        vl3Var5.getClass();
        this.a = context;
        this.b = o21Var;
        this.c = f0Var;
        this.d = if1Var;
        this.e = vl3Var;
        this.f = vl3Var2;
        this.g = vl3Var3;
        this.h = vl3Var4;
        this.i = vl3Var5;
        this.j = tg1.b(false, 1, (Object) null);
        this.k = new LinkedHashMap();
    }

    /* JADX WARN: Code restructure failed: missing block: B:61:0x0165, code lost:
    
        if (ads_mobile_sdk.if1.d(r10, r0) != r1) goto L63;
     */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00b2  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00b8  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00bf  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Object a(sh2 sh2Var, uh2 uh2Var, r10 r10Var) {
        ph2 ph2Var;
        ng1 ng1Var;
        sh2 sh2Var2;
        Object obj;
        Context contextG;
        if (r10Var instanceof ph2) {
            ph2Var = (ph2) r10Var;
            int i = ph2Var.f;
            if ((i & Integer.MIN_VALUE) != 0) {
                ph2Var.f = i - Integer.MIN_VALUE;
            } else {
                ph2Var = new ph2(sh2Var, r10Var);
            }
        }
        Object obj2 = ph2Var.d;
        Object objF = xz0.f();
        int i2 = ph2Var.f;
        try {
            if (i2 == 0) {
                n32.b(obj2);
                ng1Var = sh2Var.j;
                ph2Var.a = sh2Var;
                ph2Var.b = uh2Var;
                ph2Var.c = ng1Var;
                ph2Var.f = 1;
                if (ng1Var.c(null, ph2Var) != objF) {
                }
                return objF;
            }
            if (i2 == 1) {
                ng1 ng1Var2 = (ng1) ph2Var.c;
                uh2Var = ph2Var.b;
                sh2 sh2Var3 = ph2Var.a;
                n32.b(obj2);
                ng1Var = ng1Var2;
                sh2Var = sh2Var3;
            } else {
                if (i2 != 2) {
                    if (i2 == 3) {
                        n32.b(obj2);
                        return j03.a;
                    }
                    t72.a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                obj = ph2Var.c;
                uh2Var = ph2Var.b;
                sh2Var2 = ph2Var.a;
                n32.b(obj2);
                if (obj instanceof as) {
                    as asVar = (as) obj;
                    asVar.o = uh2Var.m;
                    asVar.p = true;
                }
                contextG = sh2Var2.c.g();
                if (contextG == null) {
                    contextG = sh2Var2.a;
                }
                if (!(obj instanceof sj1)) {
                    ((sj1) obj).a(contextG);
                } else if (obj instanceof defpackage.n34) {
                    ((defpackage.n34) obj).a(contextG);
                } else if (obj instanceof un1) {
                    ((un1) obj).a(contextG);
                } else if (obj instanceof ck1) {
                    Intent intentA = sh2Var2.b.a(contextG, new qh2(uh2Var, (ck1) obj));
                    intentA.addFlags(524288);
                    intentA.addFlags(134217728);
                    sh2Var2.b.a(intentA);
                } else if (obj instanceof InternalNativeAd) {
                    Intent intentA2 = sh2Var2.b.a(contextG, new rh2(contextG, sh2Var2, (InternalNativeAd) obj, uh2Var.n));
                    intentA2.addFlags(524288);
                    intentA2.addFlags(134217728);
                    sh2Var2.b.a(intentA2);
                } else if (obj instanceof wz1) {
                    Intent intentA3 = sh2Var2.b.a(contextG, new rh2(contextG, sh2Var2, ((wz1) obj).a, uh2Var.n));
                    intentA3.addFlags(524288);
                    intentA3.addFlags(134217728);
                    sh2Var2.b.a(intentA3);
                } else if (obj instanceof vz1) {
                    Intent intentA4 = sh2Var2.b.a(contextG, new qh2(uh2Var, ((vz1) obj).a));
                    intentA4.addFlags(524288);
                    intentA4.addFlags(134217728);
                    sh2Var2.b.a(intentA4);
                }
                if1 if1Var = sh2Var2.d;
                ph2Var.a = null;
                ph2Var.b = null;
                ph2Var.c = null;
                ph2Var.f = 3;
                if1Var.getClass();
            }
            defpackage.lo1 lo1Var = (defpackage.lo1) sh2Var.k.remove(uh2Var.a);
            if (lo1Var == null) {
                return j03.a;
            }
            ng1Var.b(null);
            md1 md1Var = (md1) lo1Var.a();
            Object objB = lo1Var.b();
            ph2Var.a = sh2Var;
            ph2Var.b = uh2Var;
            ph2Var.c = objB;
            ph2Var.f = 2;
            md1Var.getClass();
            if (md1.a(md1Var, (r10) ph2Var) != objF) {
                sh2Var2 = sh2Var;
                obj = objB;
                if (obj instanceof as) {
                }
                contextG = sh2Var2.c.g();
                if (contextG == null) {
                }
                if (!(obj instanceof sj1)) {
                }
                if1 if1Var2 = sh2Var2.d;
                ph2Var.a = null;
                ph2Var.b = null;
                ph2Var.c = null;
                ph2Var.f = 3;
                if1Var2.getClass();
            }
            return objF;
        } finally {
            ng1Var.b(null);
        }
    }

    public static final TextView b(sh2 sh2Var, Context context, String str, String str2) {
        sh2Var.getClass();
        TextView textView = new TextView(context);
        textView.setTag(str2);
        textView.setText(str);
        textView.setTextAppearance(R.style.TextAppearance.Medium);
        textView.setTextColor(-16777216);
        ViewGroup.LayoutParams layoutParams = textView.getLayoutParams();
        if (layoutParams == null) {
            layoutParams = new TableRow.LayoutParams();
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = new ViewGroup.MarginLayoutParams(layoutParams);
        marginLayoutParams.width = -2;
        marginLayoutParams.height = -2;
        marginLayoutParams.bottomMargin = (int) TypedValue.applyDimension(1, 12.0f, textView.getResources().getDisplayMetrics());
        textView.setLayoutParams(marginLayoutParams);
        return textView;
    }

    /* JADX WARN: Code restructure failed: missing block: B:42:0x00fe, code lost:
    
        if (r9.a(r0) == r1) goto L43;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(defpackage.to3 to3Var, uh2 uh2Var, r10 r10Var) {
        oh2 oh2Var;
        sh2 sh2Var;
        ng1 ng1Var;
        defpackage.to3 to3Var2;
        y74 y74Var;
        if (r10Var instanceof oh2) {
            oh2Var = (oh2) r10Var;
            int i = oh2Var.h;
            if ((i & Integer.MIN_VALUE) != 0) {
                oh2Var.h = i - Integer.MIN_VALUE;
            } else {
                oh2Var = new oh2(this, r10Var);
            }
        }
        Object objA = oh2Var.f;
        Object objF = xz0.f();
        int i2 = oh2Var.h;
        if (i2 == 0) {
            n32.b(objA);
            px2 px2VarA = to3Var.a();
            oh2Var.a = this;
            oh2Var.b = to3Var;
            oh2Var.c = uh2Var;
            oh2Var.h = 1;
            objA = px2VarA.a(oh2Var);
            if (objA != objF) {
            }
            return objF;
        }
        if (i2 == 1) {
            uh2Var = oh2Var.c;
            to3Var = oh2Var.b;
            this = oh2Var.a;
            n32.b(objA);
        } else {
            if (i2 != 2) {
                if (i2 == 3) {
                    n32.b(objA);
                    return j03.a;
                }
                t72.a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ng1Var = oh2Var.e;
            y74Var = oh2Var.d;
            uh2Var = oh2Var.c;
            to3Var2 = oh2Var.b;
            sh2Var = oh2Var.a;
            n32.b(objA);
            try {
                sh2Var.k.put(uh2Var.a(), new defpackage.lo1(to3Var2.b(), ((rx2) y74Var).a()));
                if ((((rx2) y74Var).a() instanceof un1) && uh2Var.b() != null) {
                    Object objA2 = ((rx2) y74Var).a();
                    objA2.getClass();
                    ((un1) objA2).a(uh2Var.b());
                }
                j03 j03Var = j03.a;
                ng1Var.b(null);
                this = sh2Var;
                if1 if1Var = this.d;
                oh2Var.a = null;
                oh2Var.b = null;
                oh2Var.c = null;
                oh2Var.d = null;
                oh2Var.e = null;
                oh2Var.h = 3;
            } catch (Throwable th) {
                ng1Var.b(null);
                throw th;
            }
        }
        y74 y74Var2 = (y74) objA;
        if (y74Var2 instanceof rx2) {
            ng1 ng1Var2 = this.j;
            oh2Var.a = this;
            oh2Var.b = to3Var;
            oh2Var.c = uh2Var;
            oh2Var.d = y74Var2;
            oh2Var.e = ng1Var2;
            oh2Var.h = 2;
            if (ng1Var2.c(null, oh2Var) != objF) {
                sh2Var = this;
                ng1Var = ng1Var2;
                to3Var2 = to3Var;
                y74Var = y74Var2;
                sh2Var.k.put(uh2Var.a(), new defpackage.lo1(to3Var2.b(), ((rx2) y74Var).a()));
                if (((rx2) y74Var).a() instanceof un1) {
                    Object objA22 = ((rx2) y74Var).a();
                    objA22.getClass();
                    ((un1) objA22).a(uh2Var.b());
                }
                j03 j03Var2 = j03.a;
                ng1Var.b(null);
                this = sh2Var;
                if1 if1Var2 = this.d;
                oh2Var.a = null;
                oh2Var.b = null;
                oh2Var.c = null;
                oh2Var.d = null;
                oh2Var.e = null;
                oh2Var.h = 3;
            }
            return objF;
        }
        if (y74Var2 instanceof qx2) {
            xs3.a("OOCT request failed to load: " + ((qx2) y74Var2).a(), null, 6);
        }
        if1 if1Var22 = this.d;
        oh2Var.a = null;
        oh2Var.b = null;
        oh2Var.c = null;
        oh2Var.d = null;
        oh2Var.e = null;
        oh2Var.h = 3;
    }

    public final Object a(uh2 uh2Var, r10 r10Var) {
        j53 j53Var = uh2Var.b;
        AdRequest adRequestV = uh2Var.d;
        if (adRequestV == null) {
            adRequestV = new AdRequest.Builder(uh2Var.a).v();
        }
        li0 li0Var = (li0) ((e74) ((li0) ((e74) ((li0) ((e74) this.i.get())).a(j53Var))).a(adRequestV));
        li0Var.c = adRequestV;
        Object objA = a(((li0) ((e74) ((li0) ((e74) li0Var.b(true))).a(false))).b(), uh2Var, r10Var);
        return objA == xz0.f() ? objA : j03.a;
    }

    public static void a(AdRequest adRequest, BaseAdRequestBuilder baseAdRequestBuilder) {
        Iterator it = adRequest.x().iterator();
        while (it.hasNext()) {
            baseAdRequestBuilder.c((String) it.next());
        }
        baseAdRequestBuilder.s(adRequest.w());
        for (Map.Entry entry : adRequest.v().entrySet()) {
            baseAdRequestBuilder.p((String) entry.getKey(), (String) entry.getValue());
        }
        String strU = adRequest.u();
        if (strU != null) {
        }
        baseAdRequestBuilder.t(adRequest.y());
        String strA = adRequest.A();
        if (strA != null) {
        }
        Iterator it2 = adRequest.t().iterator();
        while (it2.hasNext()) {
            baseAdRequestBuilder.b((String) it2.next());
        }
    }

    public static final TextView a(sh2 sh2Var, Context context, String str, String str2) {
        sh2Var.getClass();
        TextView textView = new TextView(context);
        textView.setTag(str2);
        textView.setText(str);
        textView.setTextAppearance(R.style.TextAppearance.Small);
        textView.setTextColor(-9210245);
        ViewGroup.LayoutParams layoutParams = textView.getLayoutParams();
        if (layoutParams == null) {
            layoutParams = new TableRow.LayoutParams();
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = new ViewGroup.MarginLayoutParams(layoutParams);
        marginLayoutParams.width = -2;
        marginLayoutParams.height = -2;
        marginLayoutParams.bottomMargin = (int) TypedValue.applyDimension(1, 0.0f, textView.getResources().getDisplayMetrics());
        textView.setLayoutParams(marginLayoutParams);
        return textView;
    }
}
