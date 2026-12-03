package defpackage;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.os.SystemClock;
import com.fyber.inneractive.sdk.external.InneractiveMediationDefs;
import com.unity3d.ads.core.domain.WebViewScreenCapture;
import com.unity3d.services.UnityAdsConstants;
import com.vungle.ads.internal.protos.Sdk;
import java.util.ArrayList;
import java.util.Timer;
import java.util.TimerTask;
import me.pou.app.App;
import me.pou.app.view.AppView;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public abstract class uo0 extends g33 {
    public ez2 A0;
    public boolean B0;
    public boolean C0;
    public boolean D0;
    public boolean E0;
    public int F0;
    public ff1 G0;
    public ff1 H0;
    public ArrayList I0;
    public ArrayList J0;
    public df1 K0;
    public dz2 L0;
    public double M0;
    public do0 k0;
    public xn0 l0;
    public double m0;
    public double n0;
    public double o0;
    public long p0;
    public boolean q0;
    public ez2 r0;
    public dz2 s0;
    public boolean t0;
    public ez2 u0;
    public c62 v0;
    public c62 w0;
    public String x0;
    public dz2 y0;
    public dz2 z0;

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public class a implements kf1 {
        public a() {
        }

        @Override // defpackage.kf1
        public void a(mf1 mf1Var, JSONObject jSONObject) {
            uo0.this.m0();
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public class b implements kf1 {
        public b() {
        }

        @Override // defpackage.kf1
        public void a(mf1 mf1Var, JSONObject jSONObject) {
            uo0.this.h0(jSONObject);
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public class c implements kf1 {
        public c() {
        }

        @Override // defpackage.kf1
        public void a(mf1 mf1Var, JSONObject jSONObject) {
            uo0 uo0Var = uo0.this;
            uo0Var.t0(uo0Var.K0, uo0Var.G0, uo0Var.I0, jSONObject);
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public class d implements kf1 {
        public d() {
        }

        @Override // defpackage.kf1
        public void a(mf1 mf1Var, JSONObject jSONObject) {
            uo0.this.g0(jSONObject);
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public class e implements kf1 {
        public e() {
        }

        @Override // defpackage.kf1
        public void a(mf1 mf1Var, JSONObject jSONObject) {
            uo0 uo0Var = uo0.this;
            double d = uo0Var.m0;
            ff1 ff1Var = uo0Var.G0;
            float f = ((float) (d - ff1Var.h)) * 0.5f;
            float f2 = ff1Var.i;
            if (f2 == UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
                ff1Var.i = f;
            } else {
                ff1Var.i = (f2 * 0.1f) + (f * 0.9f);
            }
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public class f implements nf1 {
        public final /* synthetic */ g33 a;
        public final /* synthetic */ uo0 b;

        public f(uo0 uo0Var, g33 g33Var) {
            this.a = g33Var;
            this.b = uo0Var;
        }

        @Override // defpackage.nf1
        public void a(mf1 mf1Var) throws JSONException {
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("pI", mf1Var.c);
                jSONObject.put(InneractiveMediationDefs.GENDER_FEMALE, true);
                this.b.y0(Sdk.SDKError.Reason.MRAID_UNRECOGNIZED_COMMAND_VALUE, jSONObject.toString(), mf1Var);
            } catch (Exception unused) {
            }
            App app = this.b.a;
            app.P3("", app.getString(xz1.s4).replace("#", mf1Var.d));
            uo0 uo0Var = this.b;
            uo0Var.q0 = false;
            uo0Var.I(uo0Var.l0.s(uo0Var.a, uo0Var.j, this.a, this.b.k0, null));
            this.b.a.n.f();
            this.b.x0(Sdk.SDKError.Reason.BLACK_SCREEN_DETECTION_ERROR_VALUE, "{}");
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public class g implements kf1 {
        public final /* synthetic */ nf1 a;
        public final /* synthetic */ uo0 b;

        public g(uo0 uo0Var, nf1 nf1Var) {
            this.a = nf1Var;
            this.b = uo0Var;
        }

        @Override // defpackage.kf1
        public void a(mf1 mf1Var, JSONObject jSONObject) {
            this.a.a(mf1Var);
            mf1Var.a.e();
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public class h implements kf1 {
        public h() {
        }

        @Override // defpackage.kf1
        public void a(mf1 mf1Var, JSONObject jSONObject) {
            mf1Var.a.i(352, uo0.this.e0(jSONObject).toString());
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public class i implements kf1 {
        public i() {
        }

        @Override // defpackage.kf1
        public void a(mf1 mf1Var, JSONObject jSONObject) {
            mf1Var.i = (float) jSONObject.optDouble("l");
            mf1Var.a.i(Sdk.SDKError.Reason.INVALID_WATERFALL_PLACEMENT_ID_VALUE, "{}");
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public class j extends TimerTask {
        public j() {
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            uo0 uo0Var = uo0.this;
            if (uo0Var.q0) {
                uo0Var.x0(342, "{}");
                uo0.this.m0();
            }
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public class k implements nf1 {
        public final /* synthetic */ g33 a;
        public final /* synthetic */ uo0 b;

        public k(uo0 uo0Var, g33 g33Var) {
            this.a = g33Var;
            this.b = uo0Var;
        }

        @Override // defpackage.nf1
        public void a(mf1 mf1Var) {
            App app = this.b.a;
            app.P3("", app.getString(xz1.j0));
            uo0 uo0Var = this.b;
            uo0Var.q0 = false;
            uo0Var.I(uo0Var.l0.s(uo0Var.a, uo0Var.j, this.a, this.b.k0, null));
            this.b.a.n.f();
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public class l implements kf1 {
        public final /* synthetic */ g33 a;
        public final /* synthetic */ uo0 b;

        public l(uo0 uo0Var, g33 g33Var) {
            this.a = g33Var;
            this.b = uo0Var;
        }

        @Override // defpackage.kf1
        public void a(mf1 mf1Var, JSONObject jSONObject) {
            App app = this.b.a;
            app.P3("", app.getString(xz1.s4).replace("#", mf1Var.d));
            mf1Var.a.e();
            uo0 uo0Var = this.b;
            uo0Var.q0 = false;
            uo0Var.I(uo0Var.l0.s(uo0Var.a, uo0Var.j, this.a, this.b.k0, null));
            this.b.a.n.f();
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public class m implements kf1 {
        public final /* synthetic */ g33 a;
        public final /* synthetic */ uo0 b;

        public m(uo0 uo0Var, g33 g33Var) {
            this.a = g33Var;
            this.b = uo0Var;
        }

        @Override // defpackage.kf1
        public void a(mf1 mf1Var, JSONObject jSONObject) {
            App app = this.b.a;
            app.P3("", app.getString(xz1.W4));
            mf1Var.a.e();
            uo0 uo0Var = this.b;
            uo0Var.q0 = false;
            uo0Var.I(uo0Var.l0.s(uo0Var.a, uo0Var.j, this.a, this.b.k0, null));
            this.b.a.n.f();
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public class n implements kf1 {
        public final /* synthetic */ g33 a;
        public final /* synthetic */ uo0 b;

        public n(uo0 uo0Var, g33 g33Var) {
            this.a = g33Var;
            this.b = uo0Var;
        }

        @Override // defpackage.kf1
        public void a(mf1 mf1Var, JSONObject jSONObject) {
            ff1 ff1VarF0 = this.b.f0(jSONObject.optInt("pI"));
            if (!jSONObject.optBoolean(InneractiveMediationDefs.GENDER_FEMALE)) {
                if (ff1VarF0 != null) {
                    this.b.n0(ff1VarF0);
                    return;
                }
                return;
            }
            if (ff1VarF0 != null) {
                App app = this.b.a;
                app.P3("", app.getString(xz1.s4).replace("#", ff1VarF0.d));
            }
            mf1Var.a.e();
            uo0 uo0Var = this.b;
            uo0Var.q0 = false;
            uo0Var.I(uo0Var.l0.s(uo0Var.a, uo0Var.j, this.a, this.b.k0, null));
            this.b.a.n.f();
        }
    }

    public uo0(App app, zp2 zp2Var, do0 do0Var) {
        super(app, zp2Var);
        this.k0 = do0Var;
        this.l0 = do0Var.v();
    }

    @Override // defpackage.g33
    public boolean A(int i2, float f2, float f3) {
        if (super.A(i2, f2, f3)) {
            return true;
        }
        if (this.b0 == null) {
            if (this.t0 && this.u0.k(f2, f3, false)) {
                this.a.m.d(ap2.x);
                this.r0.n(0);
                this.u0.n(0);
                l0();
                if (this.s0 == null) {
                    dz2 dz2Var = new dz2(this.l0.w(), 30.0f, -1, 6.0f, -16777216, this.a.z);
                    this.s0 = dz2Var;
                    dz2Var.h(Paint.Align.RIGHT);
                    dz2 dz2Var2 = this.s0;
                    float f4 = this.b;
                    float f5 = this.f;
                    dz2Var2.l(f4 - (15.0f * f5), f5 * 35.0f);
                }
                E();
                this.Y.m(26);
                this.Y.n(6);
                dz2 dz2Var3 = this.Y;
                dz2 dz2Var4 = this.s0;
                dz2Var3.l(dz2Var4.b, dz2Var4.c + (this.f * 30.0f));
                this.Y.h(Paint.Align.RIGHT);
                try {
                    Bitmap bitmapCreateBitmap = Bitmap.createBitmap((int) this.b, (int) this.c, Bitmap.Config.RGB_565);
                    Canvas canvas = new Canvas(bitmapCreateBitmap);
                    b(canvas, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
                    this.s0.c(canvas);
                    this.Y.c(canvas);
                    Z(canvas);
                    I(new ik1(this.a, this.j, this, bitmapCreateBitmap));
                } catch (Exception unused) {
                } catch (OutOfMemoryError unused2) {
                    this.a.e4("Oups, not enough memory! Try again");
                }
                this.r0.n(255);
                this.u0.n(255);
                k0();
                return true;
            }
            if (this.r0.k(f2, f3, false)) {
                this.a.m.d(ap2.B);
                I(new zo1(this.a, this.j, this));
                return true;
            }
        }
        return false;
    }

    public void A0(int i2, kf1 kf1Var) {
        ArrayList arrayList = this.J0;
        int size = arrayList.size();
        int i3 = 0;
        while (i3 < size) {
            Object obj = arrayList.get(i3);
            i3++;
            ((mf1) obj).a.j(i2, kf1Var);
        }
    }

    public void B0() {
        this.C0 = false;
        v0();
        this.a.n.b(this.l0.v());
        this.p0 = SystemClock.elapsedRealtime();
        this.q0 = true;
        j();
        this.k0.h.e();
        this.a.z0++;
    }

    public void C0(int i2) {
        this.z0.o(i2 + "");
    }

    @Override // defpackage.g33
    public void D() {
        if1 if1Var;
        super.D();
        rn0.a = null;
        this.a.n.f();
        if (this.B0) {
            this.a.F.u();
            if (this.a.i4()) {
                this.a.G.F();
            }
            if (this.q0) {
                ff1 ff1Var = this.G0;
                if (ff1Var != null && (if1Var = ff1Var.a) != null) {
                    if1Var.k = null;
                    if1Var.i(Sdk.SDKError.Reason.BLACK_SCREEN_DETECTION_ERROR_VALUE, "{}");
                    this.G0.a.f();
                }
                ArrayList arrayList = this.I0;
                if (arrayList != null) {
                    int size = arrayList.size();
                    int i2 = 0;
                    while (i2 < size) {
                        Object obj = arrayList.get(i2);
                        i2++;
                        ff1 ff1Var2 = (ff1) obj;
                        if1 if1Var2 = ff1Var2.a;
                        if (if1Var2 != null) {
                            if1Var2.k = null;
                            if1Var2.i(Sdk.SDKError.Reason.BLACK_SCREEN_DETECTION_ERROR_VALUE, "{}");
                            ff1Var2.a.f();
                        }
                    }
                }
            }
        }
    }

    public abstract void D0(double d2);

    @Override // defpackage.g33
    public void F() {
        super.F();
        dz2 dz2Var = this.y0;
        float f2 = this.f;
        dz2Var.l(f2 * 15.0f, f2 * 37.0f);
        ez2 ez2Var = this.A0;
        dz2 dz2Var2 = this.y0;
        ez2Var.x(dz2Var2.b, dz2Var2.c + (this.f * 9.0f));
        dz2 dz2Var3 = this.z0;
        ez2 ez2Var2 = this.A0;
        float f3 = ez2Var2.k + ez2Var2.e;
        float f4 = this.f;
        dz2Var3.l(f3 + (5.0f * f4), ez2Var2.l + (f4 * 18.0f));
        ez2 ez2Var3 = this.r0;
        ez2Var3.x((this.b - this.y0.b) - ez2Var3.e, this.f * 10.0f);
        if (this.t0) {
            ez2 ez2Var4 = this.u0;
            ez2 ez2Var5 = this.r0;
            ez2Var4.x((ez2Var5.k - (this.f * 15.0f)) - ez2Var4.e, ez2Var5.l);
        }
        if (this.B0) {
            this.L0.l(this.d, this.e + (this.f * 40.0f));
        }
    }

    @Override // defpackage.g33
    public void I(j60 j60Var) {
        this.a.n.a();
        if (this.l0.K()) {
            this.a.K1();
        }
        this.n0 = this.m0;
        super.I(j60Var);
    }

    @Override // defpackage.g33
    public void K(double d2) {
        super.K(d2);
        if (this.b0 == null) {
            double dElapsedRealtime = this.n0 + ((SystemClock.elapsedRealtime() - this.p0) / 1000.0d);
            this.m0 = dElapsedRealtime;
            D0(dElapsedRealtime);
            this.j.x();
            if (!this.C0 || this.D0) {
                return;
            }
            double d3 = this.m0;
            if (d3 > this.M0) {
                this.M0 = 0.95d + d3;
                ff1 ff1Var = this.G0;
                ff1Var.h = d3;
                ff1Var.a.i(Sdk.SDKError.Reason.AD_LOAD_FAIL_RETRY_AFTER_VALUE, "{\"l\":" + this.G0.i + "}");
            }
        }
    }

    public void W(int i2) {
        this.w0.a(i2);
        C0(this.w0.d());
        if (this.C0) {
            return;
        }
        this.k0.n.a(i2);
        this.j.D.l.a(i2);
    }

    public void X() {
        if (this.C0) {
            if (this.D0) {
                x0(Sdk.SDKError.Reason.BLACK_SCREEN_DETECTION_ERROR_VALUE, "{}");
            } else {
                this.G0.a.i(Sdk.SDKError.Reason.BLACK_SCREEN_DETECTION_ERROR_VALUE, "{}");
                this.G0.a.f();
            }
        }
        this.q0 = false;
        I(this.l0.s(this.a, this.j, this, this.k0, null));
        this.a.n.f();
    }

    public ArrayList Y() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(this.G0);
        int iD = this.v0.d();
        ArrayList arrayList2 = this.I0;
        int size = arrayList2.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList2.get(i2);
            i2++;
            ff1 ff1Var = (ff1) obj;
            int iD2 = ff1Var.j.d();
            if (iD2 == iD) {
                arrayList.add(ff1Var);
            } else if (iD2 > iD) {
                arrayList.clear();
                arrayList.add(ff1Var);
                iD = iD2;
            }
        }
        return arrayList;
    }

    @Override // defpackage.g33
    public boolean a() {
        return !this.q0;
    }

    public void a0(boolean z, String str) {
        b0(z, str, null);
    }

    @Override // defpackage.g33
    public void b(Canvas canvas, float f2) {
        super.b(canvas, f2);
        if (this.b0 == null) {
            this.y0.c(canvas);
            this.A0.f(canvas);
            this.z0.c(canvas);
            this.r0.f(canvas);
            if (this.t0) {
                this.u0.f(canvas);
            }
            if (!this.C0 || this.E0) {
                return;
            }
            this.L0.c(canvas);
        }
    }

    public void b0(boolean z, String str, Object obj) {
        this.a.m.d(z ? ap2.y : ap2.D);
        this.q0 = false;
        I(this.l0.s(this.a, this.j, this, this.k0, new go0(z, str, this.v0.d(), this.w0.d(), obj)));
    }

    public JSONObject c0() {
        return new JSONObject();
    }

    public JSONObject d0() {
        return new JSONObject();
    }

    public JSONObject e0(JSONObject jSONObject) {
        return null;
    }

    public ff1 f0(int i2) {
        ArrayList arrayList = this.J0;
        int size = arrayList.size();
        int i3 = 0;
        while (i3 < size) {
            Object obj = arrayList.get(i3);
            i3++;
            ff1 ff1Var = (ff1) obj;
            if (ff1Var.c == i2) {
                return ff1Var;
            }
        }
        return null;
    }

    public void g0(JSONObject jSONObject) {
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("pS");
        if (jSONArrayOptJSONArray != null) {
            int length = jSONArrayOptJSONArray.length();
            for (int i2 = 0; i2 < length; i2++) {
                JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i2);
                int iOptInt = jSONObjectOptJSONObject.optInt("pI");
                if (iOptInt == this.F0) {
                    this.H0.j.g(jSONObjectOptJSONObject.optInt("sc"));
                    this.H0.k.g(jSONObjectOptJSONObject.optInt("cC"));
                    this.H0.l.g(jSONObjectOptJSONObject.optInt("nW"));
                } else {
                    ff1 ff1VarF0 = f0(iOptInt);
                    if (ff1VarF0 != null) {
                        ff1VarF0.j.g(jSONObjectOptJSONObject.optInt("sc"));
                        ff1VarF0.k.g(jSONObjectOptJSONObject.optInt("cC"));
                        ff1VarF0.l.g(jSONObjectOptJSONObject.optInt("nW"));
                    }
                }
            }
        }
        ArrayList arrayList = new ArrayList();
        JSONArray jSONArrayOptJSONArray2 = jSONObject.optJSONArray("wI");
        if (jSONArrayOptJSONArray2 != null) {
            int length2 = jSONArrayOptJSONArray2.length();
            for (int i3 = 0; i3 < length2; i3++) {
                int iOptInt2 = jSONArrayOptJSONArray2.optInt(i3);
                if (iOptInt2 == this.F0) {
                    arrayList.add(this.H0);
                } else {
                    ff1 ff1VarF02 = f0(iOptInt2);
                    if (ff1VarF02 != null) {
                        arrayList.add(ff1VarF02);
                    }
                }
            }
        }
        this.q0 = false;
        I(new ef1(this.a, this.j, this, this.l0.s(this.a, this.j, this, this.k0, null), this.K0, this.G0, this.I0, true, arrayList));
        this.a.n.f();
    }

    public boolean i0() {
        return this.D0;
    }

    @Override // defpackage.g33
    public void j() {
        if (!this.q0) {
            j60 j60Var = this.b0;
            if (j60Var == null) {
                AppView.p(4, this.j, null);
                return;
            }
            while (true) {
                j60 j60Var2 = j60Var.f;
                if (j60Var2 == null || (j60Var instanceof ef1)) {
                    break;
                } else {
                    j60Var = j60Var2;
                }
            }
            I(j60Var);
            return;
        }
        if (!this.C0) {
            this.a.n.d();
        } else if (this.E0) {
            if (this.D0) {
                z0();
            } else {
                u0();
            }
            this.a.n.d();
        }
        if (this.l0.K()) {
            this.a.n1();
        }
        this.p0 = SystemClock.elapsedRealtime();
        super.j();
    }

    public boolean j0() {
        return this.C0;
    }

    @Override // defpackage.g33
    public void l() {
        this.o0 = 0.016666666666666666d;
        this.r0 = new ez2(n23.t("icons/pause.png"));
        boolean zP = this.l0.p();
        this.t0 = zP;
        if (zP) {
            this.u0 = new ez2(n23.t("icons/camera.png"));
        }
        this.v0 = new c62();
        this.x0 = App.X1(xz1.h5);
        this.y0 = new dz2("", 33.0f, -1, 6.0f, -16777216, this.a.z, this.f * 225.0f);
        this.w0 = new c62();
        this.z0 = new dz2("", 20.0f, -256, 3.0f, -16777216, this.a.z);
        this.A0 = new ez2(n23.t("coin/coin_tiny.png"));
        boolean zJ = this.l0.J();
        this.B0 = zJ;
        if (zJ) {
            dz2 dz2Var = new dz2(App.X1(xz1.U1), 100.0f, -1, 30.0f, -16777216, this.a.z, this.f * 450.0f);
            this.L0 = dz2Var;
            dz2Var.h(Paint.Align.CENTER);
        }
    }

    public void m0() {
        this.E0 = true;
        this.a.m.d(ap2.P);
        if (this.D0) {
            this.a.n.b(this.l0.v());
        }
        this.k0.i.e();
    }

    @Override // defpackage.g33
    public boolean n() {
        return this.l0.B();
    }

    @Override // defpackage.g33
    public void q() {
        super.q();
        if (this.b0 == null) {
            I(new zo1(this.a, this.j, this));
        }
    }

    public void r0() {
        s0(this.K0, this.G0, this.I0);
    }

    public final void s0(df1 df1Var, ff1 ff1Var, ArrayList arrayList) {
        this.C0 = true;
        this.D0 = true;
        int i2 = 0;
        this.F0 = 0;
        this.G0 = ff1Var;
        this.I0 = arrayList;
        this.J0 = arrayList;
        this.K0 = df1Var;
        f fVar = new f(this, this);
        g gVar = new g(this, fVar);
        h hVar = new h();
        i iVar = new i();
        int size = arrayList.size();
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            mf1 mf1Var = (mf1) obj;
            mf1Var.a.d();
            if1 if1Var = mf1Var.a;
            if1Var.k = fVar;
            if1Var.j(Sdk.SDKError.Reason.BLACK_SCREEN_DETECTION_ERROR_VALUE, gVar);
            mf1Var.a.j(351, hVar);
            mf1Var.a.j(Sdk.SDKError.Reason.AD_LOAD_FAIL_RETRY_AFTER_VALUE, iVar);
        }
        p0();
        v0();
        try {
            x0(341, c0().toString());
        } catch (Exception unused) {
        }
        this.q0 = true;
        j();
        this.a.m.d(ap2.O);
        new Timer().schedule(new j(), WebViewScreenCapture.CACHE_TTL_MS);
    }

    public final void t0(df1 df1Var, ff1 ff1Var, ArrayList arrayList, JSONObject jSONObject) {
        this.C0 = true;
        int i2 = 0;
        this.D0 = false;
        this.G0 = ff1Var;
        this.I0 = arrayList;
        this.K0 = df1Var;
        ArrayList arrayList2 = new ArrayList();
        this.J0 = arrayList2;
        arrayList2.add(ff1Var);
        int size = arrayList.size();
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            ff1 ff1Var2 = (ff1) obj;
            if (ff1Var2.b) {
                this.H0 = ff1Var2;
                this.F0 = ff1Var2.c;
            } else {
                this.J0.add(ff1Var2);
            }
        }
        ff1Var.a.d();
        ff1Var.a.k = new k(this, this);
        ff1Var.a.j(Sdk.SDKError.Reason.BLACK_SCREEN_DETECTION_ERROR_VALUE, new l(this, this));
        ff1Var.a.j(323, new m(this, this));
        ff1Var.a.j(Sdk.SDKError.Reason.MRAID_UNRECOGNIZED_COMMAND_VALUE, new n(this, this));
        ff1Var.a.j(342, new a());
        ff1Var.a.j(352, new b());
        ff1Var.a.j(341, new c());
        ff1Var.a.j(391, new d());
        ff1Var.a.j(Sdk.SDKError.Reason.INVALID_WATERFALL_PLACEMENT_ID_VALUE, new e());
        q0();
        v0();
        o0(jSONObject);
        this.q0 = true;
        j();
        this.a.n.f();
        this.a.m.d(ap2.O);
    }

    @Override // defpackage.g33
    public void u() {
        super.u();
        this.a.m.d(ap2.B);
        j60 j60Var = this.b0;
        if (j60Var == null) {
            I(new zo1(this.a, this.j, this));
            return;
        }
        if ((j60Var instanceof ao0) || (j60Var instanceof zo1) || (j60Var instanceof nw2)) {
            AppView.p(4, this.j, null);
            return;
        }
        j60 j60Var2 = j60Var.f;
        if (j60Var2 != null) {
            I(j60Var2);
        } else {
            I(new zo1(this.a, this.j, this));
        }
    }

    public final void u0() {
        this.G0.a.i(351, d0().toString());
    }

    @Override // defpackage.g33
    public void v() {
        if (this.b0 == null) {
            this.a.m.d(ap2.B);
            I(new zo1(this.a, this.j, this));
        }
    }

    public void v0() {
        this.n0 = 0.0d;
        this.m0 = 0.0d;
        this.p0 = SystemClock.elapsedRealtime();
        k();
        int i2 = 0;
        this.v0.g(0);
        this.w0.g(0);
        this.z0.o("0");
        if (this.C0) {
            this.E0 = false;
            if (this.D0) {
                this.G0.d();
            } else {
                this.H0.d();
            }
            ArrayList arrayList = this.J0;
            int size = arrayList.size();
            while (i2 < size) {
                Object obj = arrayList.get(i2);
                i2++;
                ((mf1) obj).d();
            }
            if (this.D0) {
                return;
            }
            this.M0 = 1.0d;
        }
    }

    public void w0() throws JSONException {
        try {
            this.G0.j.g(this.v0.d());
            this.G0.k.g(this.w0.d());
            ArrayList arrayListY = Y();
            JSONArray jSONArray = new JSONArray();
            int size = arrayListY.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayListY.get(i2);
                i2++;
                ff1 ff1Var = (ff1) obj;
                jSONArray.put(ff1Var.c);
                ff1Var.l.e();
            }
            JSONArray jSONArray2 = new JSONArray();
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("pI", 0);
            jSONObject.put("sc", this.G0.j.d());
            jSONObject.put("cC", this.G0.k.d());
            jSONObject.put("nW", this.G0.l.d());
            jSONArray2.put(jSONObject);
            ArrayList arrayList = this.J0;
            int size2 = arrayList.size();
            int i3 = 0;
            while (i3 < size2) {
                Object obj2 = arrayList.get(i3);
                i3++;
                ff1 ff1Var2 = (ff1) obj2;
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("pI", ff1Var2.c);
                jSONObject2.put("sc", ff1Var2.j.d());
                jSONObject2.put("cC", ff1Var2.k.d());
                jSONObject2.put("nW", ff1Var2.l.d());
                jSONArray2.put(jSONObject2);
            }
            JSONObject jSONObject3 = new JSONObject();
            jSONObject3.put("pS", jSONArray2);
            jSONObject3.put("wI", jSONArray);
            x0(391, jSONObject3.toString());
            this.q0 = false;
            I(new ef1(this.a, this.j, this, this.l0.s(this.a, this.j, this, this.k0, null), this.K0, this.G0, this.I0, true, arrayListY));
            this.a.n.f();
        } catch (Exception unused) {
        }
    }

    public void x0(int i2, String str) {
        ArrayList arrayList = this.J0;
        int size = arrayList.size();
        int i3 = 0;
        while (i3 < size) {
            Object obj = arrayList.get(i3);
            i3++;
            ((mf1) obj).a.i(i2, str);
        }
    }

    public void y0(int i2, String str, mf1 mf1Var) {
        ArrayList arrayList = this.J0;
        int size = arrayList.size();
        int i3 = 0;
        while (i3 < size) {
            Object obj = arrayList.get(i3);
            i3++;
            mf1 mf1Var2 = (mf1) obj;
            if (mf1Var2 != mf1Var) {
                mf1Var2.a.i(i2, str);
            }
        }
    }

    @Override // defpackage.g33
    public void z(boolean z) {
        super.z(z);
        I(this.l0.s(this.a, this.j, this, this.k0, null));
    }

    public final void z0() {
        x0(352, e0(null).toString());
    }

    public void k0() {
    }

    public void l0() {
    }

    public void p0() {
    }

    public void q0() {
    }

    public void Z(Canvas canvas) {
    }

    public void h0(JSONObject jSONObject) {
    }

    public void n0(mf1 mf1Var) {
    }

    public void o0(JSONObject jSONObject) {
    }
}
