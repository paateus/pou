package ads_mobile_sdk;

import android.content.Context;
import android.graphics.PointF;
import android.view.MotionEvent;
import android.view.ViewConfiguration;
import com.google.gson.JsonObject;
import defpackage.hc4;
import defpackage.v04;
import java.util.concurrent.CancellationException;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class tk0 implements v04 {
    public final o20 a;
    public final ok0 b;
    public final ex0 c;
    public final String d;
    public final String e;
    public final JsonObject f;
    public final ks3 g;
    public PointF h;
    public PointF i;
    public qk0 j;
    public final int k;
    public b21 l;

    public tk0(Context context, o20 o20Var, ok0 ok0Var, ex0 ex0Var, String str, String str2, JsonObject jsonObject, ks3 ks3Var) {
        context.getClass();
        o20Var.getClass();
        ok0Var.getClass();
        ex0Var.getClass();
        ks3Var.getClass();
        this.a = o20Var;
        this.b = ok0Var;
        this.c = ex0Var;
        this.d = str;
        this.e = str2;
        this.f = jsonObject;
        this.g = ks3Var;
        this.h = new PointF(-1.0f, -1.0f);
        this.i = new PointF(-1.0f, -1.0f);
        this.j = qk0.d;
        this.k = ViewConfiguration.get(context).getScaledTouchSlop();
    }

    public final void a(MotionEvent motionEvent) {
        motionEvent.getClass();
        int actionMasked = motionEvent.getActionMasked();
        int historySize = motionEvent.getHistorySize();
        int pointerCount = motionEvent.getPointerCount();
        if (actionMasked == 0) {
            this.j = qk0.a;
            this.h = new PointF(motionEvent.getX(), motionEvent.getY());
            return;
        }
        qk0 qk0Var = this.j;
        if (qk0Var == qk0.d) {
            return;
        }
        if (qk0Var == qk0.a && actionMasked == 5) {
            this.j = qk0.b;
            this.i = new PointF(motionEvent.getX(1), motionEvent.getY(1));
            o20 o20Var = this.a;
            rk0 rk0Var = new rk0(this, null);
            sb0 sb0Var = sb0.a;
            o20Var.getClass();
            sb0Var.getClass();
            this.l = zn.d(o20Var, sb0Var, (s20) null, new ws3(rk0Var, null), 2, (Object) null);
            return;
        }
        if (qk0Var == qk0.b) {
            if (pointerCount == 2) {
                if (actionMasked != 2) {
                    return;
                }
                boolean z = false;
                int i = 0;
                while (true) {
                    if (i >= historySize) {
                        break;
                    }
                    if (!a(motionEvent.getHistoricalX(0, i), motionEvent.getHistoricalY(0, i), motionEvent.getHistoricalX(1, i), motionEvent.getHistoricalY(1, i))) {
                        z = true;
                        break;
                    }
                    i++;
                }
                if (a(motionEvent.getX(), motionEvent.getY(), motionEvent.getX(1), motionEvent.getY(1)) && !z) {
                    return;
                }
            }
            b21 b21Var = this.l;
            if (b21Var != null) {
                a.a(b21Var, (CancellationException) null, 1, (Object) null);
            }
            this.j = qk0.d;
        }
    }

    public final boolean a(float f, float f2, float f3, float f4) {
        return Math.abs(this.h.x - f) < ((float) this.k) && Math.abs(this.h.y - f2) < ((float) this.k) && Math.abs(this.i.x - f3) < ((float) this.k) && Math.abs(this.i.y - f4) < ((float) this.k);
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x0085, code lost:
    
        if (ads_mobile_sdk.ok0.a(r1, r2, r3, r4, r9, r6) == r0) goto L22;
     */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0017  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object a(tk0 tk0Var, r10 r10Var) {
        sk0 sk0Var;
        tk0Var.getClass();
        if (r10Var instanceof sk0) {
            sk0Var = (sk0) r10Var;
            int i = sk0Var.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                sk0Var.d = i - Integer.MIN_VALUE;
            } else {
                sk0Var = new sk0(tk0Var, r10Var);
            }
        }
        sk0 sk0Var2 = sk0Var;
        Object obj = sk0Var2.b;
        Object objF = xz0.f();
        int i2 = sk0Var2.d;
        if (i2 == 0) {
            n32.b(obj);
            ex0 ex0Var = tk0Var.c;
            ex0Var.getClass();
            a aVar = s80.b;
            long jW = ((s80) ex0Var.a("gads:debug_hold_gesture:time_millis", hc4.a(2, defpackage.w80.e, "gads:debug_hold_gesture:time_millis", "key"), yr.j)).W();
            sk0Var2.a = tk0Var;
            sk0Var2.d = 1;
            if (t50.b(jW, sk0Var2) != objF) {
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
        tk0Var = sk0Var2.a;
        n32.b(obj);
        tk0Var.j = qk0.c;
        ok0 ok0Var = tk0Var.b;
        String str = tk0Var.d;
        String str2 = tk0Var.e;
        JsonObject jsonObject = tk0Var.f;
        ks3 ks3Var = tk0Var.g;
        sk0Var2.a = null;
        sk0Var2.d = 2;
        ok0Var.getClass();
    }
}
