package defpackage;

import android.webkit.WebView;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import java.util.Date;
import java.util.Iterator;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: /content/classes2.dex */
public abstract class s3 {
    public String a;
    public qf3 b;
    public f3 c;
    public a d;
    public long e;

    public enum a {
        AD_STATE_IDLE,
        AD_STATE_VISIBLE,
        AD_STATE_NOTVISIBLE
    }

    public s3(String str) {
        a();
        this.a = str;
        this.b = new qf3(null);
    }

    public void a() {
        this.e = pn3.b();
        this.d = a.AD_STATE_IDLE;
    }

    public void b(float f) {
        so3.a().c(r(), this.a, f);
    }

    public void c(f3 f3Var) {
        this.c = f3Var;
    }

    public void d(l3 l3Var) {
        so3.a().e(r(), this.a, l3Var.c());
    }

    public void e(yc3 yc3Var, n3 n3Var) throws JSONException {
        f(yc3Var, n3Var, null);
    }

    public void f(yc3 yc3Var, n3 n3Var, JSONObject jSONObject) throws JSONException {
        String strO = yc3Var.o();
        JSONObject jSONObject2 = new JSONObject();
        bi3.i(jSONObject2, "environment", "app");
        bi3.i(jSONObject2, "adSessionType", n3Var.c());
        bi3.i(jSONObject2, "deviceInfo", mf3.d());
        bi3.i(jSONObject2, "deviceCategory", ed3.a().toString());
        JSONArray jSONArray = new JSONArray();
        jSONArray.put("clid");
        jSONArray.put("vlid");
        bi3.i(jSONObject2, "supports", jSONArray);
        JSONObject jSONObject3 = new JSONObject();
        bi3.i(jSONObject3, HandleInvocationsFromAdViewer.KEY_OM_PARTNER, n3Var.h().b());
        bi3.i(jSONObject3, HandleInvocationsFromAdViewer.KEY_OM_PARTNER_VERSION, n3Var.h().c());
        bi3.i(jSONObject2, "omidNativeInfo", jSONObject3);
        JSONObject jSONObject4 = new JSONObject();
        bi3.i(jSONObject4, "libraryVersion", "1.4.9-Unity3d");
        bi3.i(jSONObject4, "appId", on3.c().a().getApplicationContext().getPackageName());
        bi3.i(jSONObject2, "app", jSONObject4);
        if (n3Var.d() != null) {
            bi3.i(jSONObject2, "contentUrl", n3Var.d());
        }
        if (n3Var.e() != null) {
            bi3.i(jSONObject2, "customReferenceData", n3Var.e());
        }
        JSONObject jSONObject5 = new JSONObject();
        Iterator it = n3Var.i().iterator();
        if (it.hasNext()) {
            ae3.a(it.next());
            throw null;
        }
        so3.a().f(r(), strO, jSONObject2, jSONObject5, jSONObject);
    }

    public void g(WebView webView) {
        this.b = new qf3(webView);
    }

    public void h(String str, long j) {
        if (j >= this.e) {
            a aVar = this.d;
            a aVar2 = a.AD_STATE_NOTVISIBLE;
            if (aVar != aVar2) {
                this.d = aVar2;
                so3.a().d(r(), this.a, str);
            }
        }
    }

    public void i(Date date) throws JSONException {
        if (date == null) {
            return;
        }
        JSONObject jSONObject = new JSONObject();
        bi3.i(jSONObject, "timestamp", Long.valueOf(date.getTime()));
        so3.a().i(r(), jSONObject);
    }

    public void j(JSONObject jSONObject) {
        so3.a().m(r(), this.a, jSONObject);
    }

    public void k(boolean z) {
        if (o()) {
            so3.a().l(r(), this.a, z ? "foregrounded" : "backgrounded");
        }
    }

    public void l() {
        this.b.clear();
    }

    public void m(String str, long j) {
        if (j >= this.e) {
            this.d = a.AD_STATE_VISIBLE;
            so3.a().d(r(), this.a, str);
        }
    }

    public f3 n() {
        return this.c;
    }

    public boolean o() {
        return this.b.get() != 0;
    }

    public void p() {
        so3.a().b(r(), this.a);
    }

    public void q() {
        so3.a().k(r(), this.a);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public WebView r() {
        return (WebView) this.b.get();
    }

    public void s() {
        j(null);
    }

    public void t() {
    }
}
