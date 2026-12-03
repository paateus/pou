package ads_mobile_sdk;

import android.util.DisplayMetrics;
import android.view.MotionEvent;
import com.google.android.gms.ads.RequestConfiguration;
import com.google.common.base.Preconditions;
import defpackage.re4;
import java.lang.reflect.Method;
import java.util.Map;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class or3 extends jj3 {
    public final Map f;
    public final re4 g;
    public final DisplayMetrics h;

    public or3(zs zsVar, re4 re4Var, Map map, DisplayMetrics displayMetrics, ts3 ts3Var) {
        super("wIGOLfnk1nzTsp6li7k0BsIlCG7uMPqg0o75hlXQhc8b+SsFCnmi/DiYWcMC2l6c", "GnZ/3TJK6yLIUnfdHCU3GsIzeXoNAV7fJenlMCT7Qj4=", zsVar, re4Var, ts3Var.a(lq0.EVENT_ID_TOUCH_SIGNALS_TASK));
        this.g = re4Var;
        this.f = map;
        this.h = displayMetrics;
    }

    @Override // ads_mobile_sdk.jj3
    public final void a(Method method, zs zsVar) {
        MotionEvent motionEvent = (MotionEvent) this.f.get("nv");
        try {
            Object[] objArr = (Object[]) Preconditions.r((Object[]) method.invoke(RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED, motionEvent, this.h));
            n1 n1VarV = ch.v();
            Object obj = objArr[0];
            if (obj != null && objArr[1] != null) {
                n1VarV.r(((Long) obj).longValue()).t(((Long) objArr[1]).longValue());
            }
            Object obj2 = objArr[2];
            if (obj2 != null) {
                n1VarV.p(((Long) obj2).longValue());
            }
            Object obj3 = objArr[3];
            if (obj3 != null) {
                n1VarV.n(((Long) obj3).longValue());
            }
            Object obj4 = objArr[4];
            if (obj4 != null) {
                n1VarV.m(((Long) obj4).longValue());
            }
            Object obj5 = objArr[5];
            if (obj5 != null) {
                n1VarV.l(((Long) obj5).longValue() != 0 ? rh.ENUM_TRUE : rh.ENUM_FALSE);
            }
            Object obj6 = objArr[6];
            if (obj6 != null) {
                n1VarV.j(((Long) obj6).longValue());
            }
            Object obj7 = objArr[7];
            if (obj7 != null) {
                n1VarV.u(((Long) obj7).longValue());
            }
            Object obj8 = objArr[8];
            if (obj8 != null) {
                n1VarV.i(((Long) obj8).longValue() != 0 ? rh.ENUM_TRUE : rh.ENUM_FALSE);
            }
            synchronized (zsVar) {
                try {
                    a(zsVar);
                    zc1 zc1Var = (zc1) this.f.get("oe");
                    if (zc1Var != null) {
                        long j = zc1Var.a;
                        if (j > 0) {
                            zsVar.p0(j);
                        }
                        long j2 = zc1Var.b;
                        if (j2 > 0) {
                            zsVar.q0(j2);
                        }
                        long j3 = zc1Var.c;
                        if (j3 > 0) {
                            zsVar.j(j3);
                        }
                        long j4 = zc1Var.d;
                        if (j4 > 0) {
                            zsVar.n0(j4);
                        }
                    }
                    a(n1VarV);
                    zsVar.w(n1VarV);
                    b(zsVar);
                } finally {
                }
            }
            if (motionEvent != null) {
                motionEvent.recycle();
            }
        } catch (Throwable th) {
            if (motionEvent != null) {
                motionEvent.recycle();
            }
            throw th;
        }
    }

    public final void b(zs zsVar) {
        DisplayMetrics displayMetrics;
        ad1[] ad1VarArr = (ad1[]) this.f.get("ro");
        if (ad1VarArr == null || (displayMetrics = this.h) == null || displayMetrics.density == 0.0f) {
            return;
        }
        for (int i = 0; i <= ad1VarArr.length - 2; i++) {
            ad1 ad1Var = ad1VarArr[i];
            zsVar.x((ch) ch.v().r(Math.round(ad1Var.a / ((DisplayMetrics) Preconditions.r(this.h)).density)).t(Math.round(ad1Var.b / ((DisplayMetrics) Preconditions.r(this.h)).density)).b());
        }
    }

    public final void a(zs zsVar) {
        Object[] objArr = (Object[]) Preconditions.r((Object[]) ((Method) Preconditions.r(((zw1) this.g).a("ptkaUVDTLfNqaGRtRIraqNrTprMtGmt3IzCNSoNMVOfIZ9Ss/9Vh6PY9L+QVC4mg", "knYhVkDhcPjoxZ4MXCS3A9MdUHLgzvVXsVl0JJ2BOEQ="))).invoke(RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED, (MotionEvent) this.f.get("nv"), this.h));
        Object obj = objArr[0];
        if (obj != null) {
            zsVar.l(((Long) obj).longValue());
        }
        Object obj2 = objArr[1];
        if (obj2 != null) {
            zsVar.m(((Long) obj2).longValue());
        }
        Object obj3 = objArr[2];
        if (obj3 != null) {
            zsVar.i(((Long) obj3).longValue());
        }
        Object obj4 = objArr[3];
        if (obj4 != null) {
            zsVar.h(((Long) obj4).longValue());
        }
        Object obj5 = objArr[4];
        if (obj5 != null) {
            zsVar.o0(((Long) obj5).longValue());
        }
    }

    public final void a(n1 n1Var) {
        DisplayMetrics displayMetrics;
        zc1 zc1Var = (zc1) this.f.get("oe");
        if (zc1Var == null || zc1Var.a == 0 || (displayMetrics = this.h) == null || displayMetrics.density == 0.0f) {
            return;
        }
        n1Var.h(Math.round(zc1Var.g / ((DisplayMetrics) Preconditions.r(displayMetrics)).density));
        n1Var.x(Math.round((zc1Var.j - zc1Var.h) / this.h.density)).y(Math.round((zc1Var.k - zc1Var.i) / this.h.density)).q(Math.round(zc1Var.h / this.h.density)).s(Math.round(zc1Var.i / this.h.density));
        if (((MotionEvent) this.f.get("nv")) == null) {
            return;
        }
        long jRound = Math.round(((r1.getRawX() + (zc1Var.h - zc1Var.j)) - r1.getX()) / this.h.density);
        if (jRound != 0) {
            n1Var.v(jRound);
        }
        long jRound2 = Math.round(((r1.getRawY() + (zc1Var.i - zc1Var.k)) - r1.getY()) / this.h.density);
        if (jRound2 != 0) {
            n1Var.w(jRound2);
        }
    }
}
