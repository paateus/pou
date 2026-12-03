package defpackage;

import android.graphics.Canvas;
import android.os.SystemClock;
import com.vungle.ads.internal.protos.Sdk;
import java.io.IOException;
import java.util.ArrayList;
import me.pou.app.App;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public class ef1 extends fn1 {
    public df1 U;
    public ff1 V;
    public ArrayList W;
    public ArrayList X;
    public ArrayList Y;
    public ez2 Z;
    public ez2 a0;
    public ez2 b0;
    public ez2 c0;
    public double d0;
    public long e0;
    public boolean f0;
    public boolean g0;

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public class a implements kf1 {
        public a() {
        }

        /* JADX WARN: Type inference failed for: r6v1, types: [ef1, j60] */
        /* JADX WARN: Type inference failed for: r7v6, types: [ef1, j60] */
        @Override // defpackage.kf1
        public void a(mf1 mf1Var, JSONObject jSONObject) {
            App app = ef1.this.a;
            app.P3("", app.getString(xz1.W4));
            ef1.this.V.a.e();
            ?? r7 = ef1.this;
            g33 g33Var = r7.e;
            xn0 xn0Var = r7.U.d;
            ?? r6 = ef1.this;
            g33Var.I(xn0Var.s(r6.a, r6.b, r6.e, r6.U.c, null));
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public class b implements kf1 {
        public b() {
        }

        /* JADX WARN: Removed duplicated region for block: B:36:0x0141 A[Catch: Exception -> 0x01b0, TRY_LEAVE, TryCatch #0 {Exception -> 0x01b0, blocks: (B:2:0x0000, B:4:0x001b, B:34:0x0134, B:36:0x0141, B:50:0x019a, B:5:0x0022, B:7:0x0034, B:8:0x003a, B:10:0x0046, B:11:0x004c, B:13:0x0054, B:14:0x005a, B:16:0x006a, B:18:0x0082, B:19:0x0088, B:21:0x009f, B:23:0x00a7, B:24:0x00e4, B:33:0x012f, B:53:0x01af, B:25:0x00e5, B:27:0x00f2, B:29:0x0100, B:32:0x012e), top: B:57:0x0000, inners: #3 }] */
        /* JADX WARN: Removed duplicated region for block: B:54:0x01b0 A[ORIG_RETURN, RETURN] */
        @Override // defpackage.kf1
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public void a(mf1 mf1Var, JSONObject jSONObject) throws JSONException {
            try {
                JSONObject jSONObject2 = new JSONObject();
                int i = 0;
                boolean z = true;
                if (jSONObject.optInt("gI") != ef1.this.U.d.f()) {
                    jSONObject2.put("wG", true);
                } else if (jSONObject.optInt("gV") != ef1.this.U.f()) {
                    jSONObject2.put("dGV", true);
                } else if (!mf1Var.c(jSONObject.optJSONObject("pD"))) {
                    jSONObject2.put("bPD", true);
                } else if (ef1.this.g0) {
                    jSONObject2.put("gS", true);
                } else if (!ef1.this.U.f.equals("") && !jSONObject.optString("p").equals(n23.x(ef1.this.U.f))) {
                    jSONObject2.put("wP", true);
                } else {
                    if (ef1.this.W.size() + 1 < ef1.this.U.g()) {
                        jSONObject2.put("ok", true);
                        jSONObject2.put("gT", ef1.this.U.e);
                        jSONObject2.put("mD", ef1.this.V.a());
                        jSONObject2.put("mNW", ef1.this.V.l.d());
                        JSONArray jSONArray = new JSONArray();
                        synchronized (ef1.this.W) {
                            try {
                                ArrayList arrayList = ef1.this.W;
                                int size = arrayList.size();
                                int i2 = 0;
                                while (i2 < size) {
                                    Object obj = arrayList.get(i2);
                                    i2++;
                                    ff1 ff1Var = (ff1) obj;
                                    if (ff1Var.c != mf1Var.c) {
                                        JSONObject jSONObject3 = new JSONObject();
                                        jSONObject3.put("i", ff1Var.c);
                                        jSONObject3.put("n", ff1Var.d);
                                        jSONObject3.put("d", ff1Var.a());
                                        jSONObject3.put("nW", ff1Var.l.d());
                                        jSONArray.put(jSONObject3);
                                    }
                                }
                            } finally {
                            }
                        }
                        jSONObject2.put("oS", jSONArray);
                        mf1Var.a.i(Sdk.SDKError.Reason.DEEPLINK_OPEN_FAILED_VALUE, jSONObject2.toString());
                        if (z) {
                            return;
                        }
                        ef1.this.p0(mf1Var);
                        mf1Var.e(jSONObject.optJSONObject("pD"));
                        try {
                            JSONObject jSONObject4 = new JSONObject();
                            jSONObject4.put("i", mf1Var.c);
                            jSONObject4.put("n", mf1Var.d);
                            jSONObject4.put("d", mf1Var.a());
                            String string = jSONObject4.toString();
                            synchronized (ef1.this.W) {
                                try {
                                    ArrayList arrayList2 = ef1.this.W;
                                    int size2 = arrayList2.size();
                                    while (i < size2) {
                                        Object obj2 = arrayList2.get(i);
                                        i++;
                                        mf1 mf1Var2 = (mf1) obj2;
                                        if (mf1Var2 != mf1Var) {
                                            mf1Var2.a.i(Sdk.SDKError.Reason.EVALUATE_JAVASCRIPT_FAILED_VALUE, string);
                                        }
                                    }
                                } catch (Throwable th) {
                                    throw th;
                                }
                            }
                        } catch (Exception unused) {
                        }
                        ef1.this.e0 = SystemClock.elapsedRealtime() + 1500;
                        ef1.this.i0((ff1) mf1Var);
                        return;
                    }
                    jSONObject2.put("gF", true);
                }
                z = false;
                mf1Var.a.i(Sdk.SDKError.Reason.DEEPLINK_OPEN_FAILED_VALUE, jSONObject2.toString());
                if (z) {
                }
            } catch (Exception unused2) {
            }
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public class c implements nf1 {
        public c() {
        }

        @Override // defpackage.nf1
        public void a(mf1 mf1Var) {
            try {
                synchronized (ef1.this.W) {
                    try {
                        String string = new JSONObject().put("pI", mf1Var.c).toString();
                        ArrayList arrayList = ef1.this.W;
                        int size = arrayList.size();
                        int i = 0;
                        while (i < size) {
                            Object obj = arrayList.get(i);
                            i++;
                            mf1 mf1Var2 = (mf1) obj;
                            if (mf1Var != mf1Var2) {
                                mf1Var2.a.i(Sdk.SDKError.Reason.MRAID_UNRECOGNIZED_COMMAND_VALUE, string);
                            }
                        }
                    } finally {
                    }
                }
            } catch (Exception unused) {
            }
            ef1.this.n0(mf1Var.c);
            mf1Var.a.e();
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public class d implements kf1 {
        public d() {
        }

        @Override // defpackage.kf1
        public void a(mf1 mf1Var, JSONObject jSONObject) {
            nf1 nf1Var = mf1Var.a.k;
            if (nf1Var != null) {
                nf1Var.a(mf1Var);
            }
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public class e implements kf1 {
        public final /* synthetic */ ir2 a;
        public final /* synthetic */ JSONObject b;
        public final /* synthetic */ df1 c;
        public final /* synthetic */ cf1 d;

        /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
        public class a implements hr2 {
            public final /* synthetic */ mf1 a;
            public final /* synthetic */ e b;

            public a(e eVar, mf1 mf1Var) {
                this.a = mf1Var;
                this.b = eVar;
            }

            @Override // defpackage.hr2
            public boolean a(String str) throws JSONException {
                try {
                    this.b.b.put("p", n23.x(str));
                    this.a.a.i(Sdk.SDKError.Reason.MRAID_JS_CALL_EMPTY_VALUE, this.b.b.toString());
                    return true;
                } catch (JSONException unused) {
                    return true;
                }
            }
        }

        public e(ir2 ir2Var, JSONObject jSONObject, df1 df1Var, cf1 cf1Var) {
            this.a = ir2Var;
            this.b = jSONObject;
            this.c = df1Var;
            this.d = cf1Var;
        }

        @Override // defpackage.kf1
        public void a(mf1 mf1Var, JSONObject jSONObject) {
            if (jSONObject.optBoolean("wG")) {
                this.a.a(App.X1(xz1.M));
                return;
            }
            if (jSONObject.optBoolean("dGV") || jSONObject.optBoolean("bPD")) {
                this.a.a(App.X1(xz1.s0));
                return;
            }
            if (jSONObject.optBoolean("gS")) {
                this.a.a(App.X1(xz1.x1));
                return;
            }
            if (jSONObject.optBoolean("wP")) {
                App.n2().l4(false);
                App.n2().d4(App.X1(xz1.M0), null, false, "", true, new a(this, mf1Var));
                return;
            }
            if (jSONObject.optBoolean("gF")) {
                this.a.a(App.X1(xz1.D1));
                return;
            }
            if (!jSONObject.optBoolean("ok")) {
                this.a.a(App.X1(xz1.s0));
                return;
            }
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("mD");
            if (!mf1Var.c(jSONObjectOptJSONObject)) {
                mf1Var.a.i(Sdk.SDKError.Reason.BLACK_SCREEN_DETECTION_ERROR_VALUE, "{}");
                this.a.a(App.X1(xz1.s0));
                return;
            }
            mf1Var.e(jSONObjectOptJSONObject);
            ((ff1) mf1Var).l.g(jSONObject.optInt("mNW"));
            ArrayList arrayList = new ArrayList();
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("oS");
            if (jSONArrayOptJSONArray != null) {
                int length = jSONArrayOptJSONArray.length();
                for (int i = 0; i < length; i++) {
                    JSONObject jSONObjectOptJSONObject2 = jSONArrayOptJSONArray.optJSONObject(i);
                    ff1 ff1Var = (ff1) this.c.a(jSONObjectOptJSONObject2.optInt("i"), jSONObjectOptJSONObject2.optString("n"), jSONObjectOptJSONObject2.optJSONObject("d"), false);
                    ff1Var.l.g(jSONObjectOptJSONObject2.optInt("nW"));
                    arrayList.add(ff1Var);
                }
            }
            this.d.a(jSONObject.optString("gT"), arrayList);
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public class f implements hr2 {
        public f() {
        }

        @Override // defpackage.hr2
        public boolean a(String str) {
            ef1.this.q0(str);
            ef1.this.d0 = 0.0d;
            return true;
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public class g implements ym {
        public g() {
        }

        public void a(boolean z) {
            if (z) {
                ef1.this.a.G.B();
            }
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public class h implements ym {
        public h() {
        }

        /* JADX WARN: Type inference failed for: r2v1, types: [ef1, j60] */
        public void a(boolean z) throws IOException {
            if (z) {
                ef1.this.a.G.H();
                ?? r2 = ef1.this;
                r2.a.I = false;
                r2.d0 = 0.0d;
            }
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public class i implements ym {

        /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
        public class a implements m32 {

            /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
            /* renamed from: ef1$i$a$a, reason: collision with other inner class name */
            public class C0019a implements nf1 {
                public C0019a() {
                }

                @Override // defpackage.nf1
                public void a(mf1 mf1Var) {
                    ef1.this.l0(mf1Var);
                }
            }

            public a() {
            }

            /* JADX WARN: Type inference failed for: r0v5, types: [ef1, j60] */
            public void q0() throws IOException {
                ef1.this.a.G.B();
                ?? r0 = ef1.this;
                r0.a.G.D(r0.U, new C0019a());
                ef1.this.d0 = 0.0d;
                ef1.this.a.I = true;
            }
        }

        public i() {
        }

        public void a(boolean z) {
            if (z) {
                ef1.this.a.G.r(new a());
            }
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public class j implements i73 {
        public j() {
        }

        @Override // defpackage.i73
        public JSONObject a(JSONObject jSONObject) throws JSONException {
            if (jSONObject.optInt("gI") != ef1.this.U.d.f()) {
                return null;
            }
            try {
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("n", ef1.this.F());
                return jSONObject2;
            } catch (Exception unused) {
                return null;
            }
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public class k implements nf1 {
        public k() {
        }

        @Override // defpackage.nf1
        public void a(mf1 mf1Var) {
            ef1.this.l0(mf1Var);
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public class l implements m32 {

        /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
        public class a implements nf1 {
            public a() {
            }

            @Override // defpackage.nf1
            public void a(mf1 mf1Var) {
                ef1.this.l0(mf1Var);
            }
        }

        public l() {
        }

        /* JADX WARN: Type inference failed for: r0v3, types: [ef1, j60] */
        public void q0() throws IOException {
            ef1.this.a.G.B();
            ?? r0 = ef1.this;
            r0.a.G.D(r0.U, new a());
            ef1.this.d0 = 0.0d;
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public class m implements kf1 {
        public m() {
        }

        @Override // defpackage.kf1
        public void a(mf1 mf1Var, JSONObject jSONObject) {
            ef1.this.i0((ff1) ef1.this.U.a(jSONObject.optInt("i"), jSONObject.optString("n"), jSONObject.optJSONObject("d"), false));
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public class n implements kf1 {
        public n() {
        }

        @Override // defpackage.kf1
        public void a(mf1 mf1Var, JSONObject jSONObject) {
            ef1.this.n0(jSONObject.optInt("pI"));
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public class o implements kf1 {
        public o() {
        }

        @Override // defpackage.kf1
        public void a(mf1 mf1Var, JSONObject jSONObject) {
            ef1.this.n0(jSONObject.optInt("pI"));
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public class p implements kf1 {
        public p() {
        }

        /* JADX WARN: Type inference failed for: r3v1, types: [ef1, j60] */
        @Override // defpackage.kf1
        public void a(mf1 mf1Var, JSONObject jSONObject) {
            ?? r3 = ef1.this;
            ((uo0) r3.e).t0(r3.U, ef1.this.V, ef1.this.W, jSONObject);
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public class q implements nf1 {
        public q() {
        }

        /* JADX WARN: Type inference failed for: r7v1, types: [ef1, j60] */
        /* JADX WARN: Type inference failed for: r8v3, types: [ef1, j60] */
        @Override // defpackage.nf1
        public void a(mf1 mf1Var) {
            App app = ef1.this.a;
            app.P3("", app.getString(xz1.j0));
            ?? r8 = ef1.this;
            g33 g33Var = r8.e;
            xn0 xn0Var = r8.U.d;
            ?? r7 = ef1.this;
            g33Var.I(xn0Var.s(r7.a, r7.b, r7.e, r7.U.c, null));
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public class r implements kf1 {
        public r() {
        }

        /* JADX WARN: Type inference failed for: r6v1, types: [ef1, j60] */
        /* JADX WARN: Type inference failed for: r7v6, types: [ef1, j60] */
        @Override // defpackage.kf1
        public void a(mf1 mf1Var, JSONObject jSONObject) {
            App app = ef1.this.a;
            app.P3("", app.getString(xz1.s4).replace("#", ef1.this.V.d));
            ef1.this.V.a.e();
            ?? r7 = ef1.this;
            g33 g33Var = r7.e;
            xn0 xn0Var = r7.U.d;
            ?? r6 = ef1.this;
            g33Var.I(xn0Var.s(r6.a, r6.b, r6.e, r6.U.c, null));
        }
    }

    public ef1(App app, zp2 zp2Var, g33 g33Var, j60 j60Var, df1 df1Var, ff1 ff1Var, ArrayList arrayList, boolean z, ArrayList arrayList2) {
        super(app, zp2Var, g33Var, j60Var, false, df1Var.e, false);
        this.U = df1Var;
        this.V = ff1Var;
        this.W = arrayList;
        this.f0 = z;
        this.X = arrayList2;
        if (ff1Var.b) {
            this.Z = new ez2(n23.t("icons/multiplayer/start.png"));
            this.c0 = new ez2(null);
            q0(df1Var.f);
            this.a0 = new ez2(null);
            s0();
            this.b0 = new ez2(null);
            r0();
        }
        if (z) {
            this.e0 = SystemClock.elapsedRealtime() + 1000;
        }
    }

    public static void o0(mf1 mf1Var, df1 df1Var, cf1 cf1Var, ir2 ir2Var) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("gI", df1Var.d.f());
            jSONObject.put("gV", df1Var.f());
            jSONObject.put("pD", df1Var.c());
            mf1Var.a.j(Sdk.SDKError.Reason.DEEPLINK_OPEN_FAILED_VALUE, new e(ir2Var, jSONObject, df1Var, cf1Var));
            mf1Var.a.i(Sdk.SDKError.Reason.MRAID_JS_CALL_EMPTY_VALUE, jSONObject.toString());
        } catch (Exception unused) {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void H() {
        super/*jw2*/.H();
        m0();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public float P() {
        return this.d * 60.0f;
    }

    public ArrayList R() {
        ArrayList arrayList = new ArrayList();
        boolean z = this.f0 || this.V.l.d() > 0;
        boolean z2 = this.f0;
        arrayList.add(new gf1(this, this.V, z, z2, z2 && this.X.contains(this.V)));
        int size = this.W.size();
        int iMax = Math.max(size, this.U.g() - 1);
        this.Y = new ArrayList(iMax);
        int i2 = 0;
        while (i2 < iMax) {
            ff1 ff1Var = i2 < size ? (ff1) this.W.get(i2) : null;
            gf1 gf1Var = new gf1(this, ff1Var, ff1Var != null && (this.f0 || ff1Var.l.d() > 0), ff1Var != null && this.f0, ff1Var != null && this.f0 && this.X.contains(ff1Var));
            this.Y.add(gf1Var);
            arrayList.add(gf1Var);
            i2++;
        }
        return arrayList;
    }

    public void c(Canvas canvas) {
        super.c(canvas);
        if (this.V.b) {
            this.Z.f(canvas);
            this.c0.f(canvas);
            this.a0.f(canvas);
            this.b0.f(canvas);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void i() throws IOException {
        super/*j60*/.i();
        if (this.V.b) {
            this.a.F.w();
            this.a.F.x();
            if (this.a.i4()) {
                this.a.G.H();
            }
        }
    }

    public final void i0(ff1 ff1Var) {
        gf1 gf1Var;
        n0(ff1Var.c);
        synchronized (this.W) {
            this.W.add(ff1Var);
        }
        synchronized (this.Y) {
            try {
                ArrayList arrayList = this.Y;
                int size = arrayList.size();
                int i2 = 0;
                while (true) {
                    if (i2 >= size) {
                        gf1Var = null;
                        break;
                    }
                    Object obj = arrayList.get(i2);
                    i2++;
                    gf1Var = (gf1) obj;
                    if (gf1Var.j == null) {
                        break;
                    }
                }
                if (gf1Var != null) {
                    gf1Var.f(ff1Var);
                } else {
                    gf1 gf1Var2 = new gf1(this, ff1Var, false, false, false);
                    K(gf1Var2);
                    this.Y.add(gf1Var2);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public boolean j0() {
        return this.V.b;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void k() {
        super/*j60*/.k();
        m0();
    }

    public void k0(mf1 mf1Var) {
        try {
            mf1Var.a.i(323, "{}");
        } catch (Exception unused) {
        }
        try {
            synchronized (this.W) {
                try {
                    String string = new JSONObject().put("pI", mf1Var.c).toString();
                    ArrayList arrayList = this.W;
                    int size = arrayList.size();
                    int i2 = 0;
                    while (i2 < size) {
                        Object obj = arrayList.get(i2);
                        i2++;
                        mf1 mf1Var2 = (mf1) obj;
                        if (mf1Var2 != mf1Var) {
                            mf1Var2.a.i(324, string);
                        }
                    }
                } finally {
                }
            }
        } catch (Exception unused2) {
        }
        try {
            n0(mf1Var.c);
        } catch (Exception unused3) {
        }
        try {
            mf1Var.a.e();
        } catch (Exception unused4) {
        }
    }

    public final void l0(mf1 mf1Var) {
        mf1Var.a.j(Sdk.SDKError.Reason.MRAID_JS_CALL_EMPTY_VALUE, new b());
    }

    public final void m0() {
        ff1 ff1Var = this.V;
        if (!ff1Var.b) {
            if1 if1Var = ff1Var.a;
            if1Var.k = null;
            if1Var.i(Sdk.SDKError.Reason.BLACK_SCREEN_DETECTION_ERROR_VALUE, "{}");
            this.V.a.f();
            return;
        }
        synchronized (this.W) {
            try {
                ArrayList arrayList = this.W;
                int size = arrayList.size();
                int i2 = 0;
                while (i2 < size) {
                    Object obj = arrayList.get(i2);
                    i2++;
                    ((mf1) obj).a.i(Sdk.SDKError.Reason.BLACK_SCREEN_DETECTION_ERROR_VALUE, "{}");
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void n0(int i2) {
        int i3;
        synchronized (this.W) {
            try {
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = this.W;
                int size = arrayList2.size();
                i3 = 0;
                int i4 = 0;
                while (i4 < size) {
                    Object obj = arrayList2.get(i4);
                    i4++;
                    mf1 mf1Var = (mf1) obj;
                    if (mf1Var.c == i2) {
                        arrayList.add(mf1Var);
                    }
                }
                int size2 = arrayList.size();
                int i5 = 0;
                while (i5 < size2) {
                    Object obj2 = arrayList.get(i5);
                    i5++;
                    this.W.remove((mf1) obj2);
                }
            } finally {
            }
        }
        synchronized (this.Y) {
            try {
                ArrayList arrayList3 = this.Y;
                int size3 = arrayList3.size();
                while (true) {
                    if (i3 >= size3) {
                        break;
                    }
                    Object obj3 = arrayList3.get(i3);
                    i3++;
                    gf1 gf1Var = (gf1) obj3;
                    mf1 mf1Var2 = gf1Var.j;
                    if (mf1Var2 != null && mf1Var2.c == i2) {
                        gf1Var.f(null);
                        break;
                    }
                }
            } finally {
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void o() throws IOException {
        super/*j60*/.o();
        if (this.i) {
            return;
        }
        int i2 = 0;
        if (this.f0) {
            ff1 ff1Var = this.V;
            if (!ff1Var.b) {
                ArrayList arrayList = this.W;
                int size = arrayList.size();
                int i3 = 0;
                while (true) {
                    if (i3 >= size) {
                        break;
                    }
                    Object obj = arrayList.get(i3);
                    i3++;
                    ff1 ff1Var2 = (ff1) obj;
                    if (ff1Var2.b) {
                        this.a.m.d(this.X.contains(ff1Var2) ? ap2.y : ap2.D);
                        int iD = ff1Var2.k.d();
                        this.U.c.n.a(iD);
                        this.b.D.l.a(iD);
                        this.e.P();
                        if (this.X.contains(ff1Var2)) {
                            this.U.c.j.e();
                        }
                    }
                }
            } else {
                this.a.m.d(this.X.contains(ff1Var) ? ap2.y : ap2.D);
                int iD2 = this.V.k.d();
                this.U.c.n.a(iD2);
                this.b.D.l.a(iD2);
                this.e.P();
                if (this.X.contains(this.V)) {
                    this.U.c.j.e();
                }
            }
            this.a.D3();
        }
        ff1 ff1Var3 = this.V;
        if (!ff1Var3.b) {
            ff1Var3.a.d();
            this.V.a.j(Sdk.SDKError.Reason.EVALUATE_JAVASCRIPT_FAILED_VALUE, new m());
            this.V.a.j(Sdk.SDKError.Reason.MRAID_UNRECOGNIZED_COMMAND_VALUE, new n());
            this.V.a.j(324, new o());
            this.V.a.j(341, new p());
            this.V.a.k = new q();
            this.V.a.j(Sdk.SDKError.Reason.BLACK_SCREEN_DETECTION_ERROR_VALUE, new r());
            this.V.a.j(323, new a());
            return;
        }
        ArrayList arrayList2 = this.W;
        if (arrayList2 != null) {
            int size2 = arrayList2.size();
            while (i2 < size2) {
                Object obj2 = arrayList2.get(i2);
                i2++;
                p0((mf1) obj2);
            }
        }
        if (this.U.d()) {
            this.a.F.r(new j());
            this.a.F.s(this.U, new k());
        }
        if (!this.a.i4() || this.U.d()) {
            return;
        }
        this.a.G.r(new l());
    }

    public final void p0(mf1 mf1Var) {
        mf1Var.a.d();
        mf1Var.a.k = new c();
        mf1Var.a.j(Sdk.SDKError.Reason.BLACK_SCREEN_DETECTION_ERROR_VALUE, new d());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public boolean q(float f2, float f3) throws SecurityException {
        String string;
        if (SystemClock.elapsedRealtime() < this.e0 || super.q(f2, f3)) {
            return true;
        }
        if (this.V.b) {
            if (this.c0.k(f2, f3, false)) {
                this.a.m.d(ap2.B);
                App app = this.a;
                app.d4(app.getString(xz1.m0), null, false, this.U.f, true, new f());
                return true;
            }
            if (this.a0.k(f2, f3, false)) {
                this.a.m.d(ap2.B);
                boolean zD = this.U.d();
                App app2 = this.a;
                if (zD) {
                    String strP = app2.F.p();
                    App app3 = this.a;
                    if (strP != null) {
                        string = app3.getString(xz1.G6).replace("#", strP) + " " + this.a.getString(xz1.I6);
                    } else {
                        boolean zQ = app3.F.q();
                        App app4 = this.a;
                        if (zQ) {
                            string = app4.getString(xz1.M6) + " " + this.a.getString(xz1.O6);
                        } else {
                            string = app4.getString(xz1.J6) + " " + this.a.getString(xz1.L6);
                        }
                    }
                } else {
                    string = app2.getString(xz1.F6);
                }
                this.a.P3(null, string);
                return true;
            }
            if (this.b0.k(f2, f3, false)) {
                this.a.m.d(ap2.B);
                boolean zI4 = this.a.i4();
                App app5 = this.a;
                if (zI4) {
                    boolean zX = app5.G.x();
                    App app6 = this.a;
                    if (zX) {
                        String strS = app6.G.s();
                        boolean zV = this.a.G.v();
                        App app7 = this.a;
                        if (zV) {
                            app7.V3(null, app7.getString(xz1.B).replace("#", strS), new h());
                        } else {
                            app7.V3(null, app7.getString(xz1.z).replace("#", strS), new g());
                        }
                    } else {
                        app6.V3(null, app6.getString(xz1.D), new i());
                    }
                } else {
                    app5.P3(null, app5.getString(xz1.y3));
                }
                return true;
            }
            if (this.Z.k(f2, f3, false)) {
                this.a.m.d(ap2.B);
                if (this.W.size() + 1 < this.U.h()) {
                    App app8 = this.a;
                    app8.P3(null, app8.getString(xz1.C3).replace("#", "" + this.U.h()));
                } else {
                    this.g0 = true;
                    ((uo0) this.e).s0(this.U, this.V, this.W);
                }
                return true;
            }
        }
        return false;
    }

    public final void q0(String str) {
        if (str == null) {
            str = "";
        }
        boolean zEquals = str.equals("");
        ez2 ez2Var = this.c0;
        StringBuilder sb = new StringBuilder("icons/multiplayer/password_o");
        sb.append(!zEquals ? "n" : "ff");
        sb.append(".png");
        ez2Var.q(n23.t(sb.toString()));
        this.U.f = str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void r0() {
        boolean z = false;
        boolean z2 = this.a.i4() && this.a.G.x();
        if (this.a.i4() && !this.a.G.v()) {
            z = true;
        }
        ez2 ez2Var = this.b0;
        StringBuilder sb = new StringBuilder("icons/multiplayer/bluetooth_");
        sb.append(z2 ? z ? "hidden" : "on" : "off");
        sb.append(".png");
        ez2Var.q(n23.t(sb.toString()));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void s() {
        super.s();
        if (this.V.b) {
            ez2 ez2Var = this.Z;
            ez2Var.x((this.p - this.m) - ez2Var.e, (this.q - (this.d * 10.0f)) - ez2Var.f);
            this.c0.x(this.n + this.m, this.Z.l);
            ez2 ez2Var2 = this.a0;
            ez2 ez2Var3 = this.c0;
            ez2Var2.x(ez2Var3.k + ez2Var3.e + this.m, this.Z.l);
            ez2 ez2Var4 = this.b0;
            ez2 ez2Var5 = this.a0;
            ez2Var4.x(ez2Var5.k + ez2Var5.e + this.m, this.Z.l);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void s0() {
        boolean z = this.U.d() && (this.a.F.p() != null || this.a.F.q());
        ez2 ez2Var = this.a0;
        StringBuilder sb = new StringBuilder("icons/multiplayer/wifi_o");
        sb.append(z ? "n" : "ff");
        sb.append(".png");
        ez2Var.q(n23.t(sb.toString()));
    }

    public void u(double d2) {
        super.u(d2);
        if (!this.V.b || d2 <= this.d0) {
            return;
        }
        this.d0 = d2 + 0.5d;
        s0();
        r0();
    }

    public ef1(App app, zp2 zp2Var, g33 g33Var, j60 j60Var, df1 df1Var, ff1 ff1Var, ArrayList arrayList) {
        this(app, zp2Var, g33Var, j60Var, df1Var, ff1Var, arrayList, false, null);
    }
}
