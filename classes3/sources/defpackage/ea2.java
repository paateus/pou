package defpackage;

import android.util.Base64;
import java.io.IOException;
import java.net.URLEncoder;
import java.util.ArrayList;
import me.pou.app.App;
import me.pou.app.App$x;
import me.pou.app.view.AppView;
import org.apache.http.Header;
import org.apache.http.HttpResponse;
import org.apache.http.client.methods.HttpGet;
import org.apache.http.client.methods.HttpPost;
import org.apache.http.client.methods.HttpUriRequest;
import org.apache.http.entity.ByteArrayEntity;
import org.apache.http.impl.client.DefaultHttpClient;
import org.apache.http.impl.cookie.BasicClientCookie;
import org.apache.http.util.EntityUtils;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import org.json.JSONStringer;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes3.dex */
public class ea2 {
    public App a;
    public int e;
    public String f;
    public o1 g;
    public String b = "http://app.pou.me/";
    public String c = "http://s3-ap-southeast-1.amazonaws.com/pou-list-thumbs/";
    public String d = "http://s3-ap-southeast-1.amazonaws.com/pou-store-thumbs/";
    public h13 h = new h13();

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public class a extends Thread {
        public final /* synthetic */ String a;
        public final /* synthetic */ m32 b;
        public final /* synthetic */ ea2 c;

        /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
        /* renamed from: ea2$a$a, reason: collision with other inner class name */
        public class C0001a implements App.y {
            public C0001a() {
            }

            public void a(String str) {
                a aVar = a.this;
                aVar.c.b0(aVar.a, str, aVar.b);
            }
        }

        /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
        public class b implements ym {
            public final /* synthetic */ JSONObject a;
            public final /* synthetic */ a b;

            /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
            /* renamed from: ea2$a$b$a, reason: collision with other inner class name */
            public class C0002a implements App.y {
                public C0002a() {
                }

                public void a(String str) {
                    a aVar = b.this.b;
                    aVar.c.g0(str, aVar.b);
                }
            }

            public b(a aVar, JSONObject jSONObject) {
                this.a = jSONObject;
                this.b = aVar;
            }

            @Override // defpackage.ym
            public void a(boolean z) {
                if (!z) {
                    this.b.c.a.W3(new C0002a(), this.b.a);
                    return;
                }
                String strOptString = this.a.optString("capId");
                String strOptString2 = this.a.optString("capImg");
                int iOptInt = this.a.optInt("capLen");
                boolean zEquals = strOptString.equals("");
                a aVar = this.b;
                if (zEquals) {
                    aVar.c.Z(aVar.a, "", "", aVar.b);
                } else {
                    aVar.c.l0(strOptString, iOptInt, strOptString2, aVar.a, aVar.b);
                }
            }
        }

        public a(ea2 ea2Var, String str, m32 m32Var) {
            this.a = str;
            this.b = m32Var;
            this.c = ea2Var;
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() throws JSONException {
            try {
                JSONObject jSONObject = new JSONObject(this.c.v(this.c.u("site/check_email?e=" + URLEncoder.encode(this.a)), false));
                try {
                    boolean z = jSONObject.getBoolean("registered");
                    ea2 ea2Var = this.c;
                    if (z) {
                        ea2Var.a.T3(true, new C0001a(), this.a, jSONObject.optBoolean("sentNewPassword"), false);
                    } else {
                        ea2Var.a.V3(this.c.a.getString(xz1.p3), this.c.a.getString(xz1.i0) + "\n" + this.a, new b(this, jSONObject));
                    }
                } catch (JSONException unused) {
                    JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("error");
                    if (jSONObjectOptJSONObject == null || this.c.R(jSONObjectOptJSONObject, false, true, null) || !jSONObjectOptJSONObject.optString("type").equals("TMR")) {
                        return;
                    }
                    this.c.a.P3((String) null, this.c.a.getString(xz1.e6));
                }
            } catch (Exception e) {
                this.c.S(e, false);
            }
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public class a0 extends Thread {
        public final /* synthetic */ y13 a;
        public final /* synthetic */ int b;
        public final /* synthetic */ m32 c;
        public final /* synthetic */ ea2 d;

        /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
        public class a implements m32 {
            public a() {
            }

            @Override // defpackage.m32
            public void q0() {
                a0 a0Var = a0.this;
                a0Var.d.k0(a0Var.a, a0Var.b, a0Var.c);
            }
        }

        public a0(ea2 ea2Var, y13 y13Var, int i, m32 m32Var) {
            this.a = y13Var;
            this.b = i;
            this.c = m32Var;
            this.d = ea2Var;
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            try {
                JSONObject jSONObject = new JSONObject(this.d.v(this.d.u("user/send_message?id=" + this.a.a + "&tI=" + this.b), false));
                if (jSONObject.optBoolean("success")) {
                    this.c.q0();
                    return;
                }
                a aVar = new a();
                JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("error");
                if (jSONObjectOptJSONObject != null) {
                    this.d.R(jSONObjectOptJSONObject, false, true, aVar);
                }
            } catch (Exception e) {
                this.d.S(e, false);
            }
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public class b extends Thread {
        public final /* synthetic */ String a;
        public final /* synthetic */ String b;
        public final /* synthetic */ boolean c;
        public final /* synthetic */ boolean d;
        public final /* synthetic */ m32 e;
        public final /* synthetic */ ea2 f;

        public b(ea2 ea2Var, String str, String str2, boolean z, boolean z2, m32 m32Var) {
            this.a = str;
            this.b = str2;
            this.c = z;
            this.d = z2;
            this.e = m32Var;
            this.f = ea2Var;
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() throws JSONException {
            try {
                JSONStringer jSONStringer = new JSONStringer();
                jSONStringer.object().key("state").value(this.a).key("minInfo").value(this.b).endObject();
                String string = jSONStringer.toString();
                String strC1 = this.f.a.C1(string + this.f.f);
                try {
                    HttpPost httpPostU = this.f.u("account/save?c=" + URLEncoder.encode(strC1));
                    httpPostU.setEntity(new ByteArrayEntity(string.getBytes("UTF-8")));
                    JSONObject jSONObject = new JSONObject(this.f.v(httpPostU, this.c));
                    if (!jSONObject.optBoolean("success")) {
                        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("error");
                        if (jSONObjectOptJSONObject != null) {
                            this.f.R(jSONObjectOptJSONObject, this.c, true, null);
                            return;
                        }
                        return;
                    }
                    if (!this.d) {
                        this.f.B(jSONObject.optJSONArray("unclaimedNotifications"));
                    }
                    m32 m32Var = this.e;
                    if (m32Var != null) {
                        m32Var.q0();
                    }
                } catch (Exception e) {
                    this.f.S(e, this.c);
                }
            } catch (Exception unused) {
            }
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public class b0 implements App.y {
        public final /* synthetic */ m32 a;
        public final /* synthetic */ ea2 b;

        public b0(ea2 ea2Var, m32 m32Var) {
            this.a = m32Var;
            this.b = ea2Var;
        }

        public void a(String str) {
            this.b.g0(str, this.a);
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public class c extends Thread {
        public final /* synthetic */ m32 a;
        public final /* synthetic */ ea2 b;

        public c(ea2 ea2Var, m32 m32Var) {
            this.a = m32Var;
            this.b = ea2Var;
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            try {
                JSONObject jSONObject = new JSONObject(this.b.v(this.b.u("account/logout"), false));
                if (jSONObject.optBoolean("success")) {
                    this.b.h.c();
                    this.a.q0();
                } else {
                    JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("error");
                    if (jSONObjectOptJSONObject != null) {
                        this.b.R(jSONObjectOptJSONObject, false, false, null);
                    }
                }
            } catch (Exception e) {
                this.b.S(e, false);
            }
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public class c0 extends Thread {
        public final /* synthetic */ byte[] a;
        public final /* synthetic */ ir2 b;
        public final /* synthetic */ ea2 c;

        public c0(ea2 ea2Var, byte[] bArr, ir2 ir2Var) {
            this.a = bArr;
            this.b = ir2Var;
            this.c = ea2Var;
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            try {
                String strEncodeToString = Base64.encodeToString(this.a, 0);
                ea2 ea2Var = this.c;
                StringBuilder sb = new StringBuilder("store/thumb?c=");
                sb.append(URLEncoder.encode(this.c.a.C1(strEncodeToString + "")));
                HttpPost httpPostU = ea2Var.u(sb.toString());
                httpPostU.setEntity(new ByteArrayEntity(strEncodeToString.getBytes("UTF-8")));
                JSONObject jSONObject = new JSONObject(this.c.v(httpPostU, false));
                if (jSONObject.optBoolean("success")) {
                    this.b.a(jSONObject.optString("url"));
                    return;
                }
                JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("error");
                if (jSONObjectOptJSONObject != null) {
                    this.c.R(jSONObjectOptJSONObject, false, true, null);
                }
            } catch (Exception e) {
                this.c.S(e, false);
            }
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public class d extends Thread {
        public final /* synthetic */ m32 a;
        public final /* synthetic */ ea2 b;

        public d(ea2 ea2Var, m32 m32Var) {
            this.a = m32Var;
            this.b = ea2Var;
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            try {
                JSONObject jSONObject = new JSONObject(this.b.v(this.b.u("account/delete?c=" + URLEncoder.encode(this.b.a.C1(this.b.f))), false));
                if (jSONObject.optBoolean("success")) {
                    this.b.h.c();
                    this.a.q0();
                } else {
                    JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("error");
                    if (jSONObjectOptJSONObject != null) {
                        this.b.R(jSONObjectOptJSONObject, false, false, null);
                    }
                }
            } catch (Exception e) {
                this.b.S(e, false);
            }
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public class d0 extends Thread {
        public final /* synthetic */ String a;
        public final /* synthetic */ App$x b;
        public final /* synthetic */ ea2 c;

        /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
        public class a implements App.y {
            public a() {
            }

            public void a(String str) {
                d0.this.c.g0(str, null);
            }
        }

        public d0(ea2 ea2Var, String str, App$x app$x) {
            this.a = str;
            this.b = app$x;
            this.c = ea2Var;
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            try {
                JSONObject jSONObject = new JSONObject(this.c.v(this.c.u("site/reset_password?e=" + URLEncoder.encode(this.a)), false));
                if (jSONObject.optBoolean("success")) {
                    this.b.a(1);
                    return;
                }
                JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("error");
                if (jSONObjectOptJSONObject == null || this.c.R(jSONObjectOptJSONObject, false, true, null) || !jSONObjectOptJSONObject.optString("type").equals("EmailNotRegistered")) {
                    return;
                }
                this.c.a.W3(new a(), this.a);
            } catch (Exception e) {
                this.c.S(e, false);
            }
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public class e extends Thread {
        public final /* synthetic */ xk1 a;
        public final /* synthetic */ ea2 b;

        public e(ea2 ea2Var, xk1 xk1Var) {
            this.a = xk1Var;
            this.b = ea2Var;
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            this.b.e++;
            try {
                if (new JSONObject(this.b.v(this.b.u("notification/claim?id=" + this.a.a), true)).optBoolean("success")) {
                    this.a.a(this.b.a, this.b.a.j, AppView.s);
                    this.b.a.D3();
                }
            } catch (Exception unused) {
            }
            this.b.e--;
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public class e0 extends Thread {
        public final /* synthetic */ p1 a;
        public final /* synthetic */ ea2 b;

        /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
        public class a implements m32 {
            public a() {
            }

            @Override // defpackage.m32
            public void q0() {
                e0 e0Var = e0.this;
                e0Var.b.F(e0Var.a);
            }
        }

        public e0(ea2 ea2Var, p1 p1Var) {
            this.a = p1Var;
            this.b = ea2Var;
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            try {
                JSONObject jSONObject = new JSONObject(this.b.v(this.b.t("account/info"), false));
                if (!jSONObject.optBoolean("ok")) {
                    a aVar = new a();
                    JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("error");
                    if (jSONObjectOptJSONObject != null) {
                        this.b.R(jSONObjectOptJSONObject, false, true, aVar);
                        return;
                    }
                    return;
                }
                this.b.g = new o1(jSONObject.optInt("i"), jSONObject.optString("e"), jSONObject.optBoolean("hP"), jSONObject.optString("n"), jSONObject.optString("t"), jSONObject.optInt("nF"), jSONObject.optInt("nL"));
                zp2 zp2Var = this.b.a.j;
                ea2 ea2Var = this.b;
                zp2Var.b = ea2Var.g;
                App app = ea2Var.a;
                ea2 ea2Var2 = this.b;
                app.i = ((y13) ea2Var2.g).i;
                ea2Var2.B(jSONObject.optJSONArray("unclaimedNotifications"));
                p1 p1Var = this.a;
                if (p1Var != null) {
                    p1Var.a(this.b.g);
                }
            } catch (Exception e) {
                this.b.S(e, false);
            }
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public class f extends Thread {
        public final /* synthetic */ y13 a;
        public final /* synthetic */ int b;
        public final /* synthetic */ b23 c;
        public final /* synthetic */ ea2 d;

        /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
        public class a implements m32 {
            public a() {
            }

            @Override // defpackage.m32
            public void q0() {
                f fVar = f.this;
                fVar.d.N(fVar.a, fVar.b, fVar.c);
            }
        }

        public f(ea2 ea2Var, y13 y13Var, int i, b23 b23Var) {
            this.a = y13Var;
            this.b = i;
            this.c = b23Var;
            this.d = ea2Var;
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            try {
                JSONObject jSONObject = new JSONObject(this.d.v(this.d.t("user/favorites?id=" + this.a.a + "&s=" + this.b), false));
                if (jSONObject.optBoolean("ok")) {
                    if (this.b == 0) {
                        this.a.c = jSONObject.optInt("count");
                    }
                    this.c.a(this.d.d0(jSONObject.optJSONArray("items")), jSONObject.optInt("next"));
                    return;
                }
                a aVar = new a();
                JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("error");
                if (jSONObjectOptJSONObject != null) {
                    this.d.R(jSONObjectOptJSONObject, false, true, aVar);
                }
            } catch (Exception e) {
                this.d.S(e, false);
            }
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public class f0 extends Thread {
        public final /* synthetic */ String a;
        public final /* synthetic */ m32 b;
        public final /* synthetic */ ea2 c;

        /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
        public class a implements App.y {
            public a() {
            }

            public void a(String str) {
                f0 f0Var = f0.this;
                f0Var.c.x(str, f0Var.b);
            }
        }

        /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
        public class b implements App.y {
            public b() {
            }

            public void a(String str) {
                f0 f0Var = f0.this;
                f0Var.c.x(str, f0Var.b);
            }
        }

        public f0(ea2 ea2Var, String str, m32 m32Var) {
            this.a = str;
            this.b = m32Var;
            this.c = ea2Var;
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            try {
                JSONObject jSONObject = new JSONObject(this.c.v(this.c.u("account/change_nickname?n=" + URLEncoder.encode(this.a)), false));
                if (jSONObject.optBoolean("success")) {
                    App app = this.c.a;
                    o1 o1Var = this.c.g;
                    String str = this.a;
                    ((y13) o1Var).i = str;
                    app.i = str;
                    m32 m32Var = this.b;
                    if (m32Var != null) {
                        m32Var.q0();
                        return;
                    }
                    return;
                }
                JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("error");
                if (jSONObjectOptJSONObject == null || this.c.R(jSONObjectOptJSONObject, false, true, null)) {
                    return;
                }
                String strOptString = jSONObjectOptJSONObject.optString("type");
                if (strOptString.equals("InvalidArgumentFormat")) {
                    this.c.a.L3(new a(), this.a, true, false);
                } else if (strOptString.equals("NicknameNotAvailable")) {
                    this.c.a.L3(new b(), this.a, false, true);
                }
            } catch (Exception e) {
                this.c.S(e, false);
            }
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public class g extends Thread {
        public final /* synthetic */ y13 a;
        public final /* synthetic */ int b;
        public final /* synthetic */ b23 c;
        public final /* synthetic */ ea2 d;

        /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
        public class a implements m32 {
            public a() {
            }

            @Override // defpackage.m32
            public void q0() {
                g gVar = g.this;
                gVar.d.Q(gVar.a, gVar.b, gVar.c);
            }
        }

        public g(ea2 ea2Var, y13 y13Var, int i, b23 b23Var) {
            this.a = y13Var;
            this.b = i;
            this.c = b23Var;
            this.d = ea2Var;
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            try {
                JSONObject jSONObject = new JSONObject(this.d.v(this.d.t("user/visitors?id=" + this.a.a + "&s=" + this.b), false));
                if (jSONObject.optBoolean("ok")) {
                    this.c.a(this.d.d0(jSONObject.optJSONArray("items")), jSONObject.optInt("next"));
                    return;
                }
                a aVar = new a();
                JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("error");
                if (jSONObjectOptJSONObject != null) {
                    this.d.R(jSONObjectOptJSONObject, false, true, aVar);
                }
            } catch (Exception e) {
                this.d.S(e, false);
            }
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public class g0 extends Thread {
        public final /* synthetic */ String a;
        public final /* synthetic */ ir2 b;
        public final /* synthetic */ ea2 c;

        /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
        public class a implements App.y {
            public a() {
            }

            public void a(String str) {
                g0 g0Var = g0.this;
                g0Var.c.w(str, g0Var.b);
            }
        }

        public g0(ea2 ea2Var, String str, ir2 ir2Var) {
            this.a = str;
            this.b = ir2Var;
            this.c = ea2Var;
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            try {
                JSONObject jSONObject = new JSONObject(this.c.v(this.c.u("account/change_email?e=" + URLEncoder.encode(this.a)), false));
                if (!jSONObject.optBoolean("success")) {
                    JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("error");
                    if (jSONObjectOptJSONObject == null || this.c.R(jSONObjectOptJSONObject, false, true, null) || !jSONObjectOptJSONObject.optString("type").equals("EmailAlreadyRegistered")) {
                        return;
                    }
                    this.c.a.K3(new a(), this.a, true);
                    return;
                }
                o1 o1Var = this.c.g;
                String str = this.a;
                o1Var.k = str;
                ir2 ir2Var = this.b;
                if (ir2Var != null) {
                    ir2Var.a(str);
                }
            } catch (Exception e) {
                this.c.S(e, false);
            }
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public class h extends Thread {
        public final /* synthetic */ y13 a;
        public final /* synthetic */ int b;
        public final /* synthetic */ b23 c;
        public final /* synthetic */ ea2 d;

        /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
        public class a implements m32 {
            public a() {
            }

            @Override // defpackage.m32
            public void q0() {
                h hVar = h.this;
                hVar.d.O(hVar.a, hVar.b, hVar.c);
            }
        }

        public h(ea2 ea2Var, y13 y13Var, int i, b23 b23Var) {
            this.a = y13Var;
            this.b = i;
            this.c = b23Var;
            this.d = ea2Var;
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            try {
                JSONObject jSONObject = new JSONObject(this.d.v(this.d.t("user/likers?id=" + this.a.a + "&s=" + this.b), false));
                if (jSONObject.optBoolean("ok")) {
                    if (this.b == 0) {
                        this.a.d = jSONObject.optInt("count");
                    }
                    this.c.a(this.d.d0(jSONObject.optJSONArray("items")), jSONObject.optInt("next"));
                    return;
                }
                a aVar = new a();
                JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("error");
                if (jSONObjectOptJSONObject != null) {
                    this.d.R(jSONObjectOptJSONObject, false, true, aVar);
                }
            } catch (Exception e) {
                this.d.S(e, false);
            }
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public class h0 extends Thread {
        public final /* synthetic */ String a;
        public final /* synthetic */ ir2 b;
        public final /* synthetic */ ea2 c;

        /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
        public class a implements App.y {
            public a() {
            }

            public void a(String str) {
                h0 h0Var = h0.this;
                h0Var.c.z(str, h0Var.b);
            }
        }

        public h0(ea2 ea2Var, String str, ir2 ir2Var) {
            this.a = str;
            this.b = ir2Var;
            this.c = ea2Var;
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            try {
                JSONObject jSONObject = new JSONObject(this.c.v(this.c.u("account/check_password?p=" + URLEncoder.encode(n23.x(this.a))), false));
                if (jSONObject.optBoolean("ok")) {
                    this.b.a(this.a);
                    return;
                }
                JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("error");
                if (jSONObjectOptJSONObject == null || this.c.R(jSONObjectOptJSONObject, false, true, null) || !jSONObjectOptJSONObject.optString("type").equals("IncorrectPassword")) {
                    return;
                }
                this.c.a.T3(false, new a(), this.c.g.k, false, true);
            } catch (Exception e) {
                this.c.S(e, false);
            }
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public class i extends Thread {
        public final /* synthetic */ b23 a;
        public final /* synthetic */ ea2 b;

        /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
        public class a implements m32 {
            public a() {
            }

            @Override // defpackage.m32
            public void q0() {
                i iVar = i.this;
                iVar.b.L(iVar.a);
            }
        }

        public i(ea2 ea2Var, b23 b23Var) {
            this.a = b23Var;
            this.b = ea2Var;
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            try {
                JSONObject jSONObject = new JSONObject(this.b.v(this.b.t("site/top_likes"), false));
                if (jSONObject.optBoolean("ok")) {
                    this.a.a(this.b.d0(jSONObject.optJSONArray("items")), 0);
                    return;
                }
                a aVar = new a();
                JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("error");
                if (jSONObjectOptJSONObject != null) {
                    this.b.R(jSONObjectOptJSONObject, false, true, aVar);
                }
            } catch (Exception e) {
                this.b.S(e, false);
            }
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public class i0 extends Thread {
        public final /* synthetic */ String a;
        public final /* synthetic */ String b;
        public final /* synthetic */ m32 c;
        public final /* synthetic */ ea2 d;

        /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
        public class a implements App.y {
            public a() {
            }

            public void a(String str) {
                i0 i0Var = i0.this;
                i0Var.d.y(str, i0Var.b, i0Var.c);
            }
        }

        public i0(ea2 ea2Var, String str, String str2, m32 m32Var) {
            this.a = str;
            this.b = str2;
            this.c = m32Var;
            this.d = ea2Var;
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            try {
                JSONObject jSONObject = new JSONObject(this.d.v(this.d.u("account/change_password?o=" + URLEncoder.encode(n23.x(this.a)) + "&n=" + URLEncoder.encode(n23.x(this.b))), false));
                if (!jSONObject.optBoolean("success")) {
                    JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("error");
                    if (jSONObjectOptJSONObject == null || this.d.R(jSONObjectOptJSONObject, false, true, null) || !jSONObjectOptJSONObject.optString("type").equals("IncorrectPassword")) {
                        return;
                    }
                    this.d.a.T3(false, new a(), this.d.g.k, false, true);
                    return;
                }
                o1 o1Var = this.d.g;
                if (o1Var != null) {
                    o1Var.l = true;
                }
                m32 m32Var = this.c;
                if (m32Var != null) {
                    m32Var.q0();
                }
            } catch (Exception e) {
                this.d.S(e, false);
            }
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public class j extends Thread {
        public final /* synthetic */ int a;
        public final /* synthetic */ ea2 b;

        public j(ea2 ea2Var, int i) {
            this.a = i;
            this.b = ea2Var;
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            try {
                HttpPost httpPostU = this.b.u("user/visit?id=" + this.a);
                ea2 ea2Var = this.b;
                ea2Var.U(ea2Var.v(httpPostU, false));
            } catch (Exception e) {
                this.b.S(e, false);
            }
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public class k extends Thread {
        public final /* synthetic */ String a;
        public final /* synthetic */ ea2 b;

        public k(ea2 ea2Var, String str) {
            this.a = str;
            this.b = ea2Var;
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            try {
                HttpPost httpPostU = this.b.u("search/visit_user_by_nickname?n=" + URLEncoder.encode(this.a));
                ea2 ea2Var = this.b;
                ea2Var.U(ea2Var.v(httpPostU, false));
            } catch (Exception e) {
                this.b.S(e, false);
            }
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public class l extends Thread {
        public final /* synthetic */ String a;
        public final /* synthetic */ String b;
        public final /* synthetic */ String c;
        public final /* synthetic */ m32 d;
        public final /* synthetic */ ea2 e;

        /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
        public class a implements App.y {

            /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
            /* renamed from: ea2$l$a$a, reason: collision with other inner class name */
            public class C0003a implements m32 {

                /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
                /* renamed from: ea2$l$a$a$a, reason: collision with other inner class name */
                public class C0004a implements App.y {

                    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
                    /* renamed from: ea2$l$a$a$a$a, reason: collision with other inner class name */
                    public class C0005a implements m32 {
                        public final /* synthetic */ String a;
                        public final /* synthetic */ C0004a b;

                        public C0005a(C0004a c0004a, String str) {
                            this.a = str;
                            this.b = c0004a;
                        }

                        @Override // defpackage.m32
                        public void q0() {
                            l lVar = l.this;
                            ((y13) lVar.e.g).i = this.a;
                            m32 m32Var = lVar.d;
                            if (m32Var != null) {
                                m32Var.q0();
                            }
                        }
                    }

                    public C0004a() {
                    }

                    public void a(String str) {
                        l.this.e.x(str, new C0005a(this, str));
                    }
                }

                public C0003a() {
                }

                @Override // defpackage.m32
                public void q0() {
                    l.this.e.a.L3(new C0004a(), ((y13) l.this.e.g).i, false, false);
                }
            }

            public a() {
            }

            public void a(String str) {
                l.this.e.y("", str, new C0003a());
            }
        }

        /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
        public class b implements App.y {
            public b() {
            }

            public void a(String str) {
                l lVar = l.this;
                lVar.e.b0(lVar.a, n23.x(str), l.this.d);
            }
        }

        public l(ea2 ea2Var, String str, String str2, String str3, m32 m32Var) {
            this.a = str;
            this.b = str2;
            this.c = str3;
            this.d = m32Var;
            this.e = ea2Var;
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            try {
                JSONObject jSONObject = new JSONObject(this.e.v(this.e.u("site/register?e=" + URLEncoder.encode(this.a) + "&cI=" + this.b + "&cA=" + URLEncoder.encode(this.c)), false));
                if (jSONObject.optBoolean("success")) {
                    this.e.g = new o1(jSONObject.optInt("i"), this.a, false, jSONObject.optString("n"), "", 0, 0);
                    zp2 zp2Var = this.e.a.j;
                    ea2 ea2Var = this.e;
                    zp2Var.b = ea2Var.g;
                    App app = ea2Var.a;
                    ea2 ea2Var2 = this.e;
                    app.i = ((y13) ea2Var2.g).i;
                    ea2Var2.a.B3(true, true, true, false, (m32) null);
                    this.e.a.R3(new a());
                    return;
                }
                JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("error");
                if (jSONObjectOptJSONObject == null || this.e.R(jSONObjectOptJSONObject, false, true, this.d)) {
                    return;
                }
                String strOptString = jSONObjectOptJSONObject.optString("type");
                if (strOptString.equals("EmailAlreadyRegistered")) {
                    this.e.a.T3(true, new b(), this.a, jSONObject.optBoolean("sentNewPassword"), false);
                    return;
                }
                if (!strOptString.equals("ICap")) {
                    if (strOptString.equals("TMR")) {
                        this.e.a.P3((String) null, this.e.a.getString(xz1.e6));
                    }
                } else {
                    String strOptString2 = jSONObject.optString("capId");
                    String strOptString3 = jSONObject.optString("capImg");
                    int iOptInt = jSONObject.optInt("capLen");
                    if (strOptString2.equals("")) {
                        return;
                    }
                    this.e.l0(strOptString2, iOptInt, strOptString3, this.a, this.d);
                }
            } catch (Exception e) {
                this.e.S(e, false);
            }
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public class m extends Thread {
        public final /* synthetic */ String a;
        public final /* synthetic */ ea2 b;

        public m(ea2 ea2Var, String str) {
            this.a = str;
            this.b = ea2Var;
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            try {
                HttpPost httpPostU = this.b.u("search/visit_user_by_email?e=" + URLEncoder.encode(this.a));
                ea2 ea2Var = this.b;
                ea2Var.U(ea2Var.v(httpPostU, false));
            } catch (Exception e) {
                this.b.S(e, false);
            }
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public class n extends Thread {
        public n() {
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            try {
                HttpPost httpPostU = ea2.this.u("search/visit_random_user");
                ea2 ea2Var = ea2.this;
                ea2Var.U(ea2Var.v(httpPostU, false));
            } catch (Exception e) {
                ea2.this.S(e, false);
            }
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public class o extends Thread {
        public final /* synthetic */ boolean a;
        public final /* synthetic */ y13 b;
        public final /* synthetic */ m32 c;
        public final /* synthetic */ ea2 d;

        /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
        public class a implements m32 {
            public a() {
            }

            @Override // defpackage.m32
            public void q0() {
                o oVar = o.this;
                oVar.d.a0(oVar.b, oVar.a, oVar.c);
            }
        }

        public o(ea2 ea2Var, boolean z, y13 y13Var, m32 m32Var) {
            this.a = z;
            this.b = y13Var;
            this.c = m32Var;
            this.d = ea2Var;
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            try {
                ea2 ea2Var = this.d;
                StringBuilder sb = new StringBuilder("user/");
                sb.append(this.a ? "" : "un");
                sb.append("like?id=");
                sb.append(this.b.a);
                JSONObject jSONObject = new JSONObject(this.d.v(ea2Var.u(sb.toString()), false));
                if (!jSONObject.optBoolean("success")) {
                    a aVar = new a();
                    JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("error");
                    if (jSONObjectOptJSONObject != null) {
                        this.d.R(jSONObjectOptJSONObject, false, true, aVar);
                        return;
                    }
                    return;
                }
                this.b.d = jSONObject.optInt("nL");
                y13 y13Var = this.b;
                y13Var.g = this.a;
                y13Var.h = jSONObject.optInt("lM") == 1;
                boolean z = this.a;
                ea2 ea2Var2 = this.d;
                if (z) {
                    ((y13) ea2Var2.g).c++;
                } else {
                    ((y13) ea2Var2.g).c--;
                }
                this.c.q0();
            } catch (Exception e) {
                this.d.S(e, false);
            }
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public class p extends Thread {
        public final /* synthetic */ m32 a;
        public final /* synthetic */ ea2 b;

        /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
        public class a implements m32 {
            public a() {
            }

            @Override // defpackage.m32
            public void q0() {
                p pVar = p.this;
                pVar.b.m0(pVar.a);
            }
        }

        public p(ea2 ea2Var, m32 m32Var) {
            this.a = m32Var;
            this.b = ea2Var;
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() throws JSONException {
            if (this.b.h.b()) {
                m32 m32Var = this.a;
                if (m32Var != null) {
                    m32Var.q0();
                    return;
                }
                return;
            }
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("scores", this.b.h.d());
                String string = jSONObject.toString();
                String strC1 = this.b.a.C1(string + this.b.f);
                HttpPost httpPostU = this.b.u("account/scores?c=" + URLEncoder.encode(strC1));
                httpPostU.setEntity(new ByteArrayEntity(string.getBytes("UTF-8")));
                JSONObject jSONObject2 = new JSONObject(this.b.v(httpPostU, false));
                if (jSONObject2.optBoolean("success")) {
                    this.b.h.c();
                    m32 m32Var2 = this.a;
                    if (m32Var2 != null) {
                        m32Var2.q0();
                        return;
                    }
                    return;
                }
                a aVar = new a();
                JSONObject jSONObjectOptJSONObject = jSONObject2.optJSONObject("error");
                if (jSONObjectOptJSONObject != null) {
                    this.b.R(jSONObjectOptJSONObject, false, true, aVar);
                }
            } catch (Exception e) {
                this.b.S(e, false);
            }
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public class q extends Thread {
        public final /* synthetic */ int a;
        public final /* synthetic */ String b;
        public final /* synthetic */ b23 c;
        public final /* synthetic */ ea2 d;

        /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
        public class a implements m32 {
            public a() {
            }

            @Override // defpackage.m32
            public void q0() {
                q qVar = q.this;
                qVar.d.M(qVar.a, qVar.b, qVar.c);
            }
        }

        public q(ea2 ea2Var, int i, String str, b23 b23Var) {
            this.a = i;
            this.b = str;
            this.c = b23Var;
            this.d = ea2Var;
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() throws JSONException {
            try {
                JSONObject jSONObject = new JSONObject(this.d.v(this.d.t("site/top_scores?g=" + this.a + "&d=" + this.b), false));
                if (!jSONObject.optBoolean("ok")) {
                    a aVar = new a();
                    JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("error");
                    if (jSONObjectOptJSONObject != null) {
                        this.d.R(jSONObjectOptJSONObject, false, true, aVar);
                        return;
                    }
                    return;
                }
                JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("items");
                int length = jSONArrayOptJSONArray.length();
                o1 o1Var = this.d.g;
                int i = o1Var != null ? ((y13) o1Var).a : -1;
                ArrayList arrayList = new ArrayList(length);
                for (int i2 = 0; i2 < length; i2++) {
                    JSONObject jSONObject2 = jSONArrayOptJSONArray.getJSONObject(i2);
                    int iOptInt = jSONObject2.optInt("i");
                    y13 y13Var = new y13(i == iOptInt, iOptInt, jSONObject2.optString("n"), jSONObject2.optString("minI"));
                    y13Var.b = jSONObject2.optInt("l");
                    y13Var.e = jSONObject2.optInt("s");
                    y13Var.g = jSONObject2.optInt("iL") == 1;
                    y13Var.h = jSONObject2.optInt("lM") == 1;
                    arrayList.add(y13Var);
                }
                this.c.a(arrayList, 0);
            } catch (Exception e) {
                this.d.S(e, false);
            }
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public class r extends Thread {
        public final /* synthetic */ String a;
        public final /* synthetic */ a23 b;
        public final /* synthetic */ ea2 c;

        public r(ea2 ea2Var, String str, a23 a23Var) {
            this.a = str;
            this.b = a23Var;
            this.c = ea2Var;
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            try {
                HttpGet httpGetT = this.c.t("search/friend_by_nickname?n=" + URLEncoder.encode(this.a));
                ea2 ea2Var = this.c;
                ea2Var.T(ea2Var.v(httpGetT, false), this.b);
            } catch (Exception e) {
                this.c.S(e, false);
            }
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public class s extends Thread {
        public final /* synthetic */ String a;
        public final /* synthetic */ a23 b;
        public final /* synthetic */ ea2 c;

        public s(ea2 ea2Var, String str, a23 a23Var) {
            this.a = str;
            this.b = a23Var;
            this.c = ea2Var;
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            try {
                HttpGet httpGetT = this.c.t("search/friend_by_email?e=" + URLEncoder.encode(this.a));
                ea2 ea2Var = this.c;
                ea2Var.T(ea2Var.v(httpGetT, false), this.b);
            } catch (Exception e) {
                this.c.S(e, false);
            }
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public class t extends Thread {
        public final /* synthetic */ a23 a;
        public final /* synthetic */ ea2 b;

        public t(ea2 ea2Var, a23 a23Var) {
            this.a = a23Var;
            this.b = ea2Var;
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            try {
                HttpGet httpGetT = this.b.t("search/random_friend");
                ea2 ea2Var = this.b;
                ea2Var.T(ea2Var.v(httpGetT, false), this.a);
            } catch (Exception e) {
                this.b.S(e, false);
            }
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public class u extends Thread {
        public final /* synthetic */ do0 a;
        public final /* synthetic */ lo0 b;
        public final /* synthetic */ ea2 c;

        /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
        public class a implements m32 {
            public a() {
            }

            @Override // defpackage.m32
            public void q0() {
                u.this.b.a(new ArrayList(), 0, 1, 1);
            }
        }

        public u(ea2 ea2Var, do0 do0Var, lo0 lo0Var) {
            this.a = do0Var;
            this.b = lo0Var;
            this.c = ea2Var;
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() throws JSONException {
            boolean z = false;
            try {
                JSONObject jSONObject = new JSONObject(this.c.v(this.c.t("user/game_sessions?id=" + ((y13) this.c.g).a + "&g=" + this.a.e() + "p=1&pP=100"), false));
                if (!jSONObject.optBoolean("ok")) {
                    a aVar = new a();
                    JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("error");
                    if (jSONObjectOptJSONObject != null) {
                        this.c.R(jSONObjectOptJSONObject, false, true, aVar);
                        return;
                    }
                    return;
                }
                JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("items");
                int length = jSONArrayOptJSONArray.length();
                ArrayList arrayList = new ArrayList(length);
                int i = 0;
                while (i < length) {
                    JSONObject jSONObject2 = jSONArrayOptJSONArray.getJSONObject(i);
                    arrayList.add(new io0(this.a, jSONObject2.optInt("i"), jSONObject2.optInt("mI"), new y13(z, jSONObject2.optInt("oI"), jSONObject2.optString("oN"), jSONObject2.optString("oMinI")), jSONObject2.optInt("t"), jSONObject2.optInt("tO"), jSONObject2.optInt("lT"), jSONObject2.optInt("e") == 1, jSONObject2.optInt("c") == 1, jSONObject2.optInt("wB"), jSONObject2.optInt("wC")));
                    i++;
                    z = false;
                }
                this.b.a(arrayList, jSONObject.optInt("count"), jSONObject.optInt("page"), jSONObject.optInt("perPage"));
                this.c.B(jSONObject.optJSONArray("unclaimedNotifications"));
            } catch (Exception e) {
                this.c.S(e, false);
            }
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public class v extends Thread {
        public final /* synthetic */ io0 a;
        public final /* synthetic */ m32 b;
        public final /* synthetic */ ea2 c;

        public v(ea2 ea2Var, io0 io0Var, m32 m32Var) {
            this.a = io0Var;
            this.b = m32Var;
            this.c = ea2Var;
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            try {
                JSONObject jSONObject = new JSONObject(this.c.v(this.c.t("game/session/info?id=" + this.a.c + "&v=" + this.a.a.v().x()), false));
                boolean z = true;
                if (!jSONObject.optBoolean("ok")) {
                    JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("error");
                    if (jSONObjectOptJSONObject != null) {
                        this.c.R(jSONObjectOptJSONObject, false, true, null);
                        return;
                    }
                    return;
                }
                this.a.e = jSONObject.optInt("t");
                this.a.f = jSONObject.optInt("tO");
                this.a.g = jSONObject.optInt("lT");
                this.a.k = jSONObject.optInt("e") == 1;
                io0 io0Var = this.a;
                if (jSONObject.optInt("c") != 1) {
                    z = false;
                }
                io0Var.l = z;
                this.a.h = jSONObject.optInt("wB");
                this.a.j = jSONObject.optInt("wC");
                this.a.m = jSONObject.optString("s");
                this.a.i = jSONObject.optInt("v");
                this.b.q0();
                this.c.B(jSONObject.optJSONArray("unclaimedNotifications"));
            } catch (Exception e) {
                this.c.S(e, false);
            }
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public class w extends Thread {
        public final /* synthetic */ String a;
        public final /* synthetic */ String b;
        public final /* synthetic */ m32 c;
        public final /* synthetic */ ea2 d;

        /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
        public class a implements App.y {
            public a() {
            }

            public void a(String str) {
                w wVar = w.this;
                wVar.d.g0(str, wVar.c);
            }
        }

        /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
        public class b implements App.y {
            public b() {
            }

            public void a(String str) {
                w wVar = w.this;
                wVar.d.b0(wVar.a, str, wVar.c);
            }
        }

        public w(ea2 ea2Var, String str, String str2, m32 m32Var) {
            this.a = str;
            this.b = str2;
            this.c = m32Var;
            this.d = ea2Var;
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            try {
                JSONObject jSONObject = new JSONObject(this.d.v(this.d.u("site/login?e=" + URLEncoder.encode(this.a) + "&p=" + URLEncoder.encode(n23.x(this.b))), false));
                if (!jSONObject.optBoolean("success")) {
                    JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("error");
                    if (jSONObjectOptJSONObject == null || this.d.R(jSONObjectOptJSONObject, false, true, this.c)) {
                        return;
                    }
                    String strOptString = jSONObjectOptJSONObject.optString("type");
                    if (strOptString.equals("EmailNotRegistered")) {
                        this.d.a.W3(new a(), this.a);
                        return;
                    } else {
                        if (strOptString.equals("IncorrectUserCredentials")) {
                            this.d.a.T3(true, new b(), this.a, false, true);
                            return;
                        }
                        return;
                    }
                }
                this.d.a.l4(true);
                String strOptString2 = jSONObject.optString("state");
                if (!strOptString2.equals("")) {
                    int iOptInt = jSONObject.optInt("version");
                    int iOptInt2 = jSONObject.optInt("revision");
                    zp2 zp2Var = new zp2(false);
                    if (strOptString2.equals("reset")) {
                        zp2Var.o();
                    } else {
                        if (!zp2Var.f(strOptString2, iOptInt, iOptInt2)) {
                            ea2 ea2Var = this.d;
                            ea2Var.f = "";
                            ea2Var.g = null;
                            ea2Var.a.j.b = null;
                            this.d.a.i = "";
                            this.d.a.l4(false);
                            this.d.a.P3((String) null, this.d.a.getString(xz1.Y2));
                            return;
                        }
                        zp2Var.l(System.currentTimeMillis() / 1000.0d, null);
                    }
                    this.d.a.j = zp2Var;
                    this.d.a.B1();
                    AppView.p(zp2Var.e(), zp2Var, (h33) null);
                    this.d.h.c();
                }
                this.d.a.l4(false);
                this.d.g = new o1(jSONObject.optInt("i"), this.a, jSONObject.optBoolean("hP"), jSONObject.optString("n"), jSONObject.optString("t"), jSONObject.optInt("nF"), jSONObject.optInt("nL"));
                zp2 zp2Var2 = this.d.a.j;
                ea2 ea2Var2 = this.d;
                zp2Var2.b = ea2Var2.g;
                App app = ea2Var2.a;
                ea2 ea2Var3 = this.d;
                app.i = ((y13) ea2Var3.g).i;
                ea2Var3.a.D3();
                this.d.B(jSONObject.optJSONArray("unclaimedNotifications"));
            } catch (Exception e) {
                this.d.S(e, false);
            }
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public class x extends Thread {
        public final /* synthetic */ y13 a;
        public final /* synthetic */ do0 b;
        public final /* synthetic */ jo0 c;
        public final /* synthetic */ ea2 d;

        public x(ea2 ea2Var, y13 y13Var, do0 do0Var, jo0 jo0Var) {
            this.a = y13Var;
            this.b = do0Var;
            this.c = jo0Var;
            this.d = ea2Var;
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            try {
                JSONObject jSONObject = new JSONObject(this.d.v(this.d.u("user/play?id=" + this.a.a + "&g=" + this.b.e() + "&v=" + this.b.v().x()), false));
                if (!jSONObject.optBoolean("ok")) {
                    JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("error");
                    if (jSONObjectOptJSONObject != null) {
                        this.d.R(jSONObjectOptJSONObject, false, true, null);
                        return;
                    }
                    return;
                }
                io0 io0Var = new io0(this.b, jSONObject.optInt("i"), jSONObject.optInt("mI"), this.a, jSONObject.optInt("t"), jSONObject.optInt("tO"), jSONObject.optInt("lT"), jSONObject.optInt("e") == 1, jSONObject.optInt("c") == 1, jSONObject.optInt("wB"), jSONObject.optInt("wC"));
                String strOptString = jSONObject.optString("s");
                if (!strOptString.equals("")) {
                    io0Var.m = strOptString;
                    io0Var.i = jSONObject.optInt("v");
                }
                this.c.a(io0Var);
                this.d.B(jSONObject.optJSONArray("unclaimedNotifications"));
            } catch (Exception e) {
                this.d.S(e, false);
            }
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public class y extends Thread {
        public final /* synthetic */ io0 a;
        public final /* synthetic */ m32 b;
        public final /* synthetic */ ym c;
        public final /* synthetic */ ea2 d;

        public y(ea2 ea2Var, io0 io0Var, m32 m32Var, ym ymVar) {
            this.a = io0Var;
            this.b = m32Var;
            this.c = ymVar;
            this.d = ea2Var;
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            try {
                int iX = this.a.a.v().x();
                String strC1 = this.d.a.C1(this.a.m + iX);
                HttpPost httpPostU = this.d.u("game/session/edit?id=" + this.a.c + "&v=" + iX + "&ch=" + URLEncoder.encode(strC1) + "&tO=" + this.a.f + "&e=" + (this.a.k ? 1 : 0) + "&c=" + (this.a.l ? 1 : 0) + "&wB=" + this.a.h + "&wC=" + this.a.j);
                httpPostU.setEntity(new ByteArrayEntity(this.a.m.getBytes("UTF-8")));
                JSONObject jSONObject = new JSONObject(this.d.v(httpPostU, false));
                if (jSONObject.optBoolean("success")) {
                    this.b.q0();
                    return;
                }
                JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("error");
                if (jSONObjectOptJSONObject == null || this.d.R(jSONObjectOptJSONObject, false, true, null)) {
                    return;
                }
                boolean zEquals = jSONObjectOptJSONObject.optString("type").equals("NotYourTurn");
                ym ymVar = this.c;
                if (zEquals) {
                    ymVar.a(true);
                } else {
                    ymVar.a(false);
                }
            } catch (Exception e) {
                this.d.S(e, false);
                this.c.a(false);
            }
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public class z extends Thread {
        public final /* synthetic */ y13 a;
        public final /* synthetic */ int b;
        public final /* synthetic */ qq0 c;
        public final /* synthetic */ ea2 d;

        /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
        public class a implements m32 {
            public a() {
            }

            @Override // defpackage.m32
            public void q0() {
                z zVar = z.this;
                zVar.d.P(zVar.a, zVar.b, zVar.c);
            }
        }

        public z(ea2 ea2Var, y13 y13Var, int i, qq0 qq0Var) {
            this.a = y13Var;
            this.b = i;
            this.c = qq0Var;
            this.d = ea2Var;
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() throws JSONException {
            try {
                JSONObject jSONObject = new JSONObject(this.d.v(this.d.t("user/messages?id=" + this.a.a + "&s=" + this.b), false));
                if (!jSONObject.optBoolean("ok")) {
                    a aVar = new a();
                    JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("error");
                    if (jSONObjectOptJSONObject != null) {
                        this.d.R(jSONObjectOptJSONObject, false, true, aVar);
                        return;
                    }
                    return;
                }
                JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("items");
                int length = jSONArrayOptJSONArray.length();
                ArrayList arrayList = new ArrayList(length);
                for (int i = 0; i < length; i++) {
                    JSONObject jSONObject2 = jSONArrayOptJSONArray.getJSONObject(i);
                    int iOptInt = jSONObject2.optInt("sI");
                    arrayList.add(new mq0(jSONObject2.optInt("i"), jSONObject2.optInt("tI"), new y13(iOptInt == ((y13) this.d.g).a, iOptInt, jSONObject2.optString("sN"), jSONObject2.optString("sMinI")), this.a));
                }
                this.c.a(arrayList, jSONObject.optInt("next"));
            } catch (Exception e) {
                this.d.S(e, false);
            }
        }
    }

    public ea2(App app, String str) {
        this.a = app;
        this.f = str;
    }

    public void A(xk1 xk1Var) {
        if (xk1Var.b(this.a.j)) {
            new e(this, xk1Var).start();
        }
    }

    public void B(JSONArray jSONArray) {
        if (jSONArray == null) {
            return;
        }
        int length = jSONArray.length();
        for (int i2 = 0; i2 < length; i2++) {
            JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i2);
            if (jSONObjectOptJSONObject != null) {
                A(new xk1(jSONObjectOptJSONObject.optInt("i"), jSONObjectOptJSONObject.optInt("t"), jSONObjectOptJSONObject.optInt("oT"), jSONObjectOptJSONObject.optInt("oI"), jSONObjectOptJSONObject.optInt("a"), jSONObjectOptJSONObject.optInt("u2I"), jSONObjectOptJSONObject.optInt("o2I")));
            }
        }
    }

    /* renamed from: C, reason: merged with bridge method [inline-methods] */
    public final void Y(final p1 p1Var) {
        this.a.W3(new App.y() { // from class: aa2
            public final void a(String str) {
                this.a.W(p1Var, str);
            }
        }, "");
    }

    public void D(m32 m32Var) {
        if (this.e > 0) {
            return;
        }
        new d(this, m32Var).start();
    }

    public void E(io0 io0Var, m32 m32Var, ym ymVar) {
        new y(this, io0Var, m32Var, ymVar).start();
    }

    public void F(p1 p1Var) {
        o1 o1Var = this.g;
        if (o1Var == null) {
            new e0(this, p1Var).start();
        } else if (p1Var != null) {
            p1Var.a(o1Var);
        }
    }

    public void G(String str, a23 a23Var) {
        new s(this, str, a23Var).start();
    }

    public void H(String str, a23 a23Var) {
        new r(this, str, a23Var).start();
    }

    public void I(io0 io0Var, m32 m32Var) {
        new v(this, io0Var, m32Var).start();
    }

    public void J(do0 do0Var, int i2, lo0 lo0Var) {
        new u(this, do0Var, lo0Var).start();
    }

    public void K(a23 a23Var) {
        new t(this, a23Var).start();
    }

    public void L(b23 b23Var) {
        new i(this, b23Var).start();
    }

    public void M(int i2, String str, b23 b23Var) {
        new q(this, i2, str, b23Var).start();
    }

    public void N(y13 y13Var, int i2, b23 b23Var) {
        new f(this, y13Var, i2, b23Var).start();
    }

    public void O(y13 y13Var, int i2, b23 b23Var) {
        new h(this, y13Var, i2, b23Var).start();
    }

    public void P(y13 y13Var, int i2, qq0 qq0Var) {
        new z(this, y13Var, i2, qq0Var).start();
    }

    public void Q(y13 y13Var, int i2, b23 b23Var) {
        new g(this, y13Var, i2, b23Var).start();
    }

    public final boolean R(JSONObject jSONObject, boolean z2, boolean z3, m32 m32Var) {
        this.a.l4(false);
        if (jSONObject != null) {
            String strOptString = jSONObject.optString("type");
            String str = "";
            if (strOptString.equals("UserNotLoggedIn")) {
                String str2 = this.f;
                if (str2 != null && !str2.equals("")) {
                    this.a.A3(true);
                    return true;
                }
                if (z3) {
                    if (!z2) {
                        this.a.W3(new b0(this, m32Var), "");
                    }
                    return true;
                }
            } else {
                if (strOptString.equals("ClientOutdated")) {
                    if (!z2) {
                        StringBuilder sb = new StringBuilder();
                        sb.append(this.a.getString(xz1.o6));
                        if (jSONObject.optBoolean("diffClient")) {
                            str = " " + this.a.getString(xz1.q6);
                        }
                        sb.append(str);
                        String string = sb.toString();
                        App app = this.a;
                        app.P3(app.getString(xz1.p6), string);
                    }
                    return true;
                }
                if (strOptString.equals("SiteOffline") || strOptString.equals("FeatureMaintenance")) {
                    if (!z2) {
                        App app2 = this.a;
                        app2.e4(app2.getString(xz1.D5));
                    }
                    return true;
                }
                if (strOptString.equals("TMSA")) {
                    if (!z2) {
                        App app3 = this.a;
                        app3.P3((String) null, app3.getString(xz1.f6));
                    }
                    return true;
                }
            }
        }
        return false;
    }

    public final void S(Exception exc, boolean z2) {
        this.a.l4(false);
        if (exc instanceof IOException) {
            if (z2) {
                return;
            }
            this.a.e4(App.X1(xz1.z3));
        } else if (exc instanceof JSONException) {
            if (z2) {
                return;
            }
            this.a.e4(App.X1(xz1.C5));
        } else {
            if (z2) {
                return;
            }
            this.a.e4(App.X1(xz1.W0));
        }
    }

    public final void T(String str, a23 a23Var) {
        JSONObject jSONObject = new JSONObject(str);
        try {
            if (jSONObject.getBoolean("found")) {
                a23Var.a(new y13(false, jSONObject.optInt("i"), jSONObject.optString("n"), jSONObject.optString("minI")));
            } else {
                App app = this.a;
                app.N3(app.getString(xz1.q1));
            }
        } catch (Exception unused) {
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("error");
            if (jSONObjectOptJSONObject != null) {
                R(jSONObjectOptJSONObject, false, true, null);
            }
        }
    }

    public final void U(String str) {
        JSONObject jSONObject = new JSONObject(str);
        if (!jSONObject.optBoolean("ok")) {
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("error");
            if (jSONObjectOptJSONObject == null || R(jSONObjectOptJSONObject, false, true, null)) {
                return;
            }
            if (jSONObjectOptJSONObject.optString("type").equals("ObjectNotFound")) {
                App app = this.a;
                app.N3(app.getString(xz1.q1));
                return;
            } else {
                if (jSONObjectOptJSONObject.optString("type").equals("UserIsMe")) {
                    App app2 = this.a;
                    app2.N3(app2.getString(xz1.q1));
                    return;
                }
                return;
            }
        }
        y13 y13Var = new y13(false, jSONObject.optInt("i"), jSONObject.optString("n"), "");
        y13Var.c = jSONObject.optInt("nF");
        y13Var.d = jSONObject.optInt("nL");
        y13Var.g = jSONObject.optInt("iL") == 1;
        y13Var.h = jSONObject.optInt("lM") == 1;
        int iOptInt = jSONObject.optInt("version");
        int iOptInt2 = jSONObject.optInt("revision");
        String strOptString = jSONObject.optString("state");
        zp2 zp2Var = new zp2(false);
        if (!zp2Var.f(strOptString, iOptInt, iOptInt2)) {
            zp2Var.o();
        }
        zp2Var.v = 80.0d;
        zp2Var.y = false;
        zp2Var.z = false;
        zp2Var.q = false;
        zp2Var.t = false;
        zp2Var.m = false;
        zp2Var.w = true;
        zp2Var.b = y13Var;
        zp2 zp2Var2 = this.a.j;
        zp2Var2.w = true;
        zp2Var2.A();
        AppView.l(1, 0, zp2Var);
    }

    public void V(zp2 zp2Var, g33 g33Var, j60 j60Var, final p1 p1Var) {
        String str = this.f;
        if (str != null && !str.equals("")) {
            F(new p1() { // from class: z92
                @Override // defpackage.p1
                public final void a(o1 o1Var) {
                    p1Var.a(o1Var);
                }
            });
        } else if (!this.a.o2()) {
            Y(p1Var);
        } else {
            App app = this.a;
            app.Q3((String) null, app.getString(xz1.r3), new y92(this, p1Var));
        }
    }

    public final /* synthetic */ void W(p1 p1Var, String str) {
        g0(str, new ba2(this, p1Var));
    }

    public final /* synthetic */ void X(final p1 p1Var) {
        F(new p1() { // from class: ca2
            @Override // defpackage.p1
            public final void a(o1 o1Var) {
                p1Var.a(o1Var);
            }
        });
    }

    public void a0(y13 y13Var, boolean z2, m32 m32Var) {
        new o(this, z2, y13Var, m32Var).start();
    }

    public final void b0(String str, String str2, m32 m32Var) {
        new w(this, str, str2, m32Var).start();
    }

    public void c0(m32 m32Var) {
        if (this.e > 0) {
            return;
        }
        new c(this, m32Var).start();
    }

    public ArrayList d0(JSONArray jSONArray) throws JSONException {
        int length = jSONArray.length();
        o1 o1Var = this.g;
        int i2 = o1Var != null ? ((y13) o1Var).a : -1;
        ArrayList arrayList = new ArrayList(length);
        for (int i3 = 0; i3 < length; i3++) {
            JSONObject jSONObject = jSONArray.getJSONObject(i3);
            int iOptInt = jSONObject.optInt("i");
            boolean z2 = true;
            y13 y13Var = new y13(i2 == iOptInt, iOptInt, jSONObject.optString("n"), jSONObject.optString("minI"));
            y13Var.b = jSONObject.optInt("l");
            y13Var.d = jSONObject.optInt("nL");
            y13Var.g = jSONObject.optInt("iL") == 1;
            if (jSONObject.optInt("lM") != 1) {
                z2 = false;
            }
            y13Var.h = z2;
            arrayList.add(y13Var);
        }
        return arrayList;
    }

    public void e0(y13 y13Var, do0 do0Var, jo0 jo0Var) {
        new x(this, y13Var, do0Var, jo0Var).start();
    }

    /* renamed from: f0, reason: merged with bridge method [inline-methods] */
    public final void Z(String str, String str2, String str3, m32 m32Var) {
        new l(this, str, str2, str3, m32Var).start();
    }

    public void g0(String str, m32 m32Var) {
        new a(this, str, m32Var).start();
    }

    public void h0(String str, App$x app$x) {
        new d0(this, str, app$x).start();
    }

    public void i0(String str, String str2, boolean z2, boolean z3, m32 m32Var) {
        if (this.e > 0) {
            return;
        }
        new b(this, str, str2, z2, z3, m32Var).start();
    }

    public void j0(byte[] bArr, ir2 ir2Var) {
        new c0(this, bArr, ir2Var).start();
    }

    public void k0(y13 y13Var, int i2, m32 m32Var) {
        new a0(this, y13Var, i2, m32Var).start();
    }

    public final void l0(final String str, int i2, String str2, final String str3, final m32 m32Var) {
        this.a.J3(str2.substring(0, 10).concat(str2.substring(11)), i2, new App.y() { // from class: da2
            public final void a(String str4) {
                this.a.Z(str3, str, m32Var, str4);
            }
        });
    }

    public void m0(m32 m32Var) {
        new p(this, m32Var).start();
    }

    public void n0() {
        new n().start();
    }

    public void o0(String str) {
        new m(this, str).start();
    }

    public void p0(int i2) {
        new j(this, i2).start();
    }

    public void q0(String str) {
        new k(this, str).start();
    }

    public final HttpGet t(String str) {
        StringBuilder sb = new StringBuilder();
        sb.append(this.b);
        sb.append("ajax/");
        sb.append(str);
        sb.append(str.indexOf("?") != -1 ? "&" : "?");
        sb.append("_a=1&_c=1&_v=4&_r=285");
        return new HttpGet(sb.toString());
    }

    public final HttpPost u(String str) {
        StringBuilder sb = new StringBuilder();
        sb.append(this.b);
        sb.append("ajax/");
        sb.append(str);
        sb.append(str.indexOf("?") != -1 ? "&" : "?");
        sb.append("_a=1&_c=1&_v=4&_r=285");
        return new HttpPost(sb.toString());
    }

    public final String v(HttpUriRequest httpUriRequest, boolean z2) {
        httpUriRequest.removeHeaders("Cookie");
        httpUriRequest.setHeader("Cookie", "unn_session=" + this.f + ";");
        if (!z2) {
            this.a.l4(true);
        }
        HttpResponse httpResponseExecute = new DefaultHttpClient().execute(httpUriRequest);
        if (!z2) {
            this.a.l4(false);
        }
        try {
            for (Header header : httpResponseExecute.getHeaders("Set-Cookie")) {
                BasicClientCookie basicClientCookieA = n23.A(header.getValue());
                if (basicClientCookieA.getName().equals("unn_session")) {
                    this.f = basicClientCookieA.getValue();
                }
            }
        } catch (Exception unused) {
        }
        return EntityUtils.toString(httpResponseExecute.getEntity());
    }

    public void w(String str, ir2 ir2Var) {
        new g0(this, str, ir2Var).start();
    }

    public void x(String str, m32 m32Var) {
        new f0(this, str, m32Var).start();
    }

    public void y(String str, String str2, m32 m32Var) {
        new i0(this, str, str2, m32Var).start();
    }

    public void z(String str, ir2 ir2Var) {
        new h0(this, str, ir2Var).start();
    }
}
