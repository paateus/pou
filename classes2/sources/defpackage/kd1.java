package defpackage;

import com.unity3d.services.UnityAdsConstants;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: /content/classes2.dex */
public final class kd1 {
    public final nc3 a;

    public kd1(nc3 nc3Var) {
        this.a = nc3Var;
    }

    public static kd1 g(k3 k3Var) {
        nc3 nc3Var = (nc3) k3Var;
        zo3.d(k3Var, "AdSession is null");
        zo3.k(nc3Var);
        zo3.h(nc3Var);
        zo3.g(nc3Var);
        zo3.m(nc3Var);
        kd1 kd1Var = new kd1(nc3Var);
        nc3Var.n().e(kd1Var);
        return kd1Var;
    }

    public void a(sz0 sz0Var) throws JSONException {
        zo3.d(sz0Var, "InteractionType is null");
        zo3.c(this.a);
        JSONObject jSONObject = new JSONObject();
        vh3.i(jSONObject, "interactionType", sz0Var);
        this.a.n().k("adUserInteraction", jSONObject);
    }

    public void b() {
        zo3.c(this.a);
        this.a.n().i("bufferFinish");
    }

    public void c() {
        zo3.c(this.a);
        this.a.n().i("bufferStart");
    }

    public void d() {
        zo3.c(this.a);
        this.a.n().i("complete");
    }

    public final void e(float f) {
        if (f > UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
            return;
        }
        kn.a("Invalid Media duration");
    }

    public final void f(float f) {
        if (f < UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT || f > 1.0f) {
            kn.a("Invalid Media volume");
        }
    }

    public void h() {
        zo3.c(this.a);
        this.a.n().i("firstQuartile");
    }

    public void i() {
        zo3.c(this.a);
        this.a.n().i("midpoint");
    }

    public void j() {
        zo3.c(this.a);
        this.a.n().i("pause");
    }

    public void k() {
        zo3.c(this.a);
        this.a.n().i("resume");
    }

    public void l() {
        zo3.c(this.a);
        this.a.n().i("skipped");
    }

    public void m(float f, float f2) throws JSONException {
        e(f);
        f(f2);
        zo3.c(this.a);
        JSONObject jSONObject = new JSONObject();
        vh3.i(jSONObject, "duration", Float.valueOf(f));
        vh3.i(jSONObject, "mediaPlayerVolume", Float.valueOf(f2));
        vh3.i(jSONObject, "deviceVolume", Float.valueOf(tr3.d().c()));
        this.a.n().k("start", jSONObject);
    }

    public void n() {
        zo3.c(this.a);
        this.a.n().i("thirdQuartile");
    }

    public void o(float f) throws JSONException {
        f(f);
        zo3.c(this.a);
        JSONObject jSONObject = new JSONObject();
        vh3.i(jSONObject, "mediaPlayerVolume", Float.valueOf(f));
        vh3.i(jSONObject, "deviceVolume", Float.valueOf(tr3.d().c()));
        this.a.n().k("volumeChange", jSONObject);
    }
}
