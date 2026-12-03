package ads_mobile_sdk;

import com.google.android.libraries.ads.mobile.sdk.common.VideoController;
import com.google.android.libraries.ads.mobile.sdk.common.VideoOptions;
import com.google.gson.JsonObject;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class q41 implements VideoController {
    public final o20 a;
    public final r31 b;
    public float c;
    public final boolean d;
    public final ax e;
    public final Object f;
    public float g;
    public float h;
    public k41 i;
    public boolean j;
    public boolean k;
    public VideoController.VideoLifecycleCallbacks l;
    public boolean m;

    public q41(o20 o20Var, r31 r31Var, float f, boolean z) {
        o20Var.getClass();
        r31Var.getClass();
        this.a = o20Var;
        this.b = r31Var;
        this.c = f;
        this.d = z;
        this.e = cx.c((b21) null, 1, (Object) null);
        this.f = new Object();
        this.i = k41.b;
        this.m = true;
    }

    public final Object a(VideoOptions videoOptions, s10 s10Var) {
        j03 j03Var;
        synchronized (this.f) {
            this.j = videoOptions.b();
            videoOptions.a();
            j03Var = j03.a;
        }
        JsonObject jsonObject = new JsonObject();
        jsonObject.B("muteStart", videoOptions.c() ? "1" : "0");
        jsonObject.B("customControlsRequested", videoOptions.b() ? "1" : "0");
        jsonObject.B("clickToExpandRequested", videoOptions.a() ? "1" : "0");
        Object objA = a(jsonObject, "initialState", s10Var);
        return objA == xz0.f() ? objA : j03Var;
    }

    @Override // com.google.android.libraries.ads.mobile.sdk.common.VideoController
    public final VideoController.VideoLifecycleCallbacks getVideoLifecycleCallbacks() {
        VideoController.VideoLifecycleCallbacks videoLifecycleCallbacks;
        synchronized (this.f) {
            videoLifecycleCallbacks = this.l;
        }
        return videoLifecycleCallbacks;
    }

    public final boolean isMuted() {
        boolean z;
        synchronized (this.f) {
            z = this.m;
        }
        return z;
    }

    public final Object a(JsonObject jsonObject, String str, r10 r10Var) {
        if (jsonObject == null) {
            jsonObject = new JsonObject();
        }
        jsonObject.B("action", str);
        Object objA = this.b.a(jsonObject, "pubVideoCmd", r10Var);
        return objA == xz0.f() ? objA : j03.a;
    }

    public final float a() {
        float f;
        synchronized (this.f) {
            f = this.h;
        }
        return f;
    }

    public final void a(float f, k41 k41Var, boolean z, float f2) {
        k41Var.getClass();
        synchronized (this.f) {
            try {
                this.c = f;
                boolean zIsMuted = isMuted();
                a(z);
                k41 k41Var2 = this.i;
                this.i = k41Var;
                float f3 = this.h;
                this.h = f2;
                if (Math.abs(f2 - f3) > 1.0E-4f) {
                    this.b.invalidate();
                }
                zn.d(this.a, (a20) null, (s20) null, new l41(this, k41Var2, k41Var, zIsMuted, z, null), 3, (Object) null);
                j03 j03Var = j03.a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void a(String str) {
        this.e.L(str);
    }

    public final void a(float f) {
        synchronized (this.f) {
            this.g = f;
            j03 j03Var = j03.a;
        }
    }

    public final void a(boolean z) {
        synchronized (this.f) {
            this.m = z;
            j03 j03Var = j03.a;
        }
    }
}
