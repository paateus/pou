package defpackage;

import android.webkit.WebView;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import java.util.Date;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: /content/classes2.dex */
public abstract class r3 {
    public String a;
    public gf3 b;
    public g3 c;
    public kd1 d;
    public a e;
    public long f;

    public enum a {
        AD_STATE_IDLE,
        AD_STATE_VISIBLE,
        AD_STATE_NOTVISIBLE
    }

    public r3(String str) {
        a();
        this.a = str;
        this.b = new gf3(null);
    }

    public void a() {
        this.f = kn3.b();
        this.e = a.AD_STATE_IDLE;
    }

    public void b(float f) {
        rp3.a().c(w(), this.a, f);
    }

    public void c(g3 g3Var) {
        this.c = g3Var;
    }

    public void d(m3 m3Var) {
        rp3.a().f(w(), this.a, m3Var.d());
    }

    public void e(kd1 kd1Var) {
        this.d = kd1Var;
    }

    public void f(nc3 nc3Var, o3 o3Var) throws JSONException {
        g(nc3Var, o3Var, null);
    }

    public void g(nc3 nc3Var, o3 o3Var, JSONObject jSONObject) throws JSONException {
        String strM = nc3Var.m();
        JSONObject jSONObject2 = new JSONObject();
        vh3.i(jSONObject2, "environment", "app");
        vh3.i(jSONObject2, "adSessionType", o3Var.c());
        vh3.i(jSONObject2, "deviceInfo", df3.d());
        vh3.i(jSONObject2, "deviceCategory", tc3.a().toString());
        JSONArray jSONArray = new JSONArray();
        jSONArray.put("clid");
        jSONArray.put("vlid");
        vh3.i(jSONObject2, "supports", jSONArray);
        JSONObject jSONObject3 = new JSONObject();
        vh3.i(jSONObject3, HandleInvocationsFromAdViewer.KEY_OM_PARTNER, o3Var.h().b());
        vh3.i(jSONObject3, HandleInvocationsFromAdViewer.KEY_OM_PARTNER_VERSION, o3Var.h().c());
        vh3.i(jSONObject2, "omidNativeInfo", jSONObject3);
        JSONObject jSONObject4 = new JSONObject();
        vh3.i(jSONObject4, "libraryVersion", "1.5.4-Fyber");
        vh3.i(jSONObject4, "appId", vo3.c().a().getApplicationContext().getPackageName());
        vh3.i(jSONObject2, "app", jSONObject4);
        if (o3Var.d() != null) {
            vh3.i(jSONObject2, "contentUrl", o3Var.d());
        }
        if (o3Var.e() != null) {
            vh3.i(jSONObject2, "customReferenceData", o3Var.e());
        }
        JSONObject jSONObject5 = new JSONObject();
        for (w23 w23Var : o3Var.i()) {
            vh3.i(jSONObject5, w23Var.d(), w23Var.e());
        }
        rp3.a().g(w(), strM, jSONObject2, jSONObject5, jSONObject);
    }

    public void h(WebView webView) {
        this.b = new gf3(webView);
    }

    public void i(String str) {
        k(str, null);
    }

    public void j(String str, long j) {
        if (j >= this.f) {
            a aVar = this.e;
            a aVar2 = a.AD_STATE_NOTVISIBLE;
            if (aVar != aVar2) {
                this.e = aVar2;
                rp3.a().m(w(), this.a, str);
            }
        }
    }

    public void k(String str, JSONObject jSONObject) {
        rp3.a().e(w(), this.a, str, jSONObject);
    }

    public void l(Date date) throws JSONException {
        if (date == null) {
            return;
        }
        JSONObject jSONObject = new JSONObject();
        vh3.i(jSONObject, "timestamp", Long.valueOf(date.getTime()));
        rp3.a().j(w(), jSONObject);
    }

    public void m(JSONObject jSONObject) {
        rp3.a().n(w(), this.a, jSONObject);
    }

    public void n(boolean z) {
        if (t()) {
            rp3.a().o(w(), this.a, z ? "foregrounded" : "backgrounded");
        }
    }

    public void o() {
        this.b.clear();
    }

    public void p(String str, long j) {
        if (j >= this.f) {
            this.e = a.AD_STATE_VISIBLE;
            rp3.a().m(w(), this.a, str);
        }
    }

    public void q(boolean z) {
        if (t()) {
            rp3.a().d(w(), this.a, z ? "locked" : "unlocked");
        }
    }

    public g3 r() {
        return this.c;
    }

    public kd1 s() {
        return this.d;
    }

    public boolean t() {
        return this.b.get() != 0;
    }

    public void u() {
        rp3.a().b(w(), this.a);
    }

    public void v() {
        rp3.a().l(w(), this.a);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public WebView w() {
        return (WebView) this.b.get();
    }

    public void x() {
        m(null);
    }

    public void y() {
    }
}
