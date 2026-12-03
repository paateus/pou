package ads_mobile_sdk;

import com.google.android.libraries.ads.mobile.sdk.common.VideoController;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class l41 extends lt2 implements bn0 {
    public final /* synthetic */ q41 a;
    public final /* synthetic */ k41 b;
    public final /* synthetic */ k41 c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ boolean e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l41(q41 q41Var, k41 k41Var, k41 k41Var2, boolean z, boolean z2, r10 r10Var) {
        super(2, r10Var);
        this.a = q41Var;
        this.b = k41Var;
        this.c = k41Var2;
        this.d = z;
        this.e = z2;
    }

    public final r10 create(Object obj, r10 r10Var) {
        return new l41(this.a, this.b, this.c, this.d, this.e, r10Var);
    }

    public final Object invoke(Object obj, Object obj2) {
        return create((o20) obj, (r10) obj2).invokeSuspend(j03.a);
    }

    public final Object invokeSuspend(Object obj) {
        j03 j03Var;
        VideoController.VideoLifecycleCallbacks videoLifecycleCallbacks;
        VideoController.VideoLifecycleCallbacks videoLifecycleCallbacks2;
        VideoController.VideoLifecycleCallbacks videoLifecycleCallbacks3;
        VideoController.VideoLifecycleCallbacks videoLifecycleCallbacks4;
        VideoController.VideoLifecycleCallbacks videoLifecycleCallbacks5;
        xz0.f();
        n32.b(obj);
        q41 q41Var = this.a;
        Object obj2 = q41Var.f;
        k41 k41Var = this.b;
        k41 k41Var2 = this.c;
        boolean z = this.d;
        boolean z2 = this.e;
        synchronized (obj2) {
            boolean z3 = k41Var != k41Var2;
            try {
                boolean z4 = q41Var.k;
                boolean z5 = !z4 && k41Var2 == k41.c;
                boolean z6 = z3 && k41Var2 == k41.c;
                boolean z7 = z3 && k41Var2 == k41.d;
                boolean z8 = z3 && k41Var2 == k41.e;
                boolean z9 = z != z2;
                q41Var.k = z4 || z5;
                if (z5 && (videoLifecycleCallbacks5 = q41Var.getVideoLifecycleCallbacks()) != null) {
                    videoLifecycleCallbacks5.onVideoStart();
                }
                if (z6 && (videoLifecycleCallbacks4 = q41Var.getVideoLifecycleCallbacks()) != null) {
                    videoLifecycleCallbacks4.onVideoPlay();
                }
                if (z7 && (videoLifecycleCallbacks3 = q41Var.getVideoLifecycleCallbacks()) != null) {
                    videoLifecycleCallbacks3.onVideoPause();
                }
                if (z8 && (videoLifecycleCallbacks2 = q41Var.getVideoLifecycleCallbacks()) != null) {
                    videoLifecycleCallbacks2.onVideoEnd();
                }
                if (z9 && (videoLifecycleCallbacks = q41Var.getVideoLifecycleCallbacks()) != null) {
                    videoLifecycleCallbacks.onVideoMute(z2);
                }
                j03Var = j03.a;
            } catch (Throwable th) {
                throw th;
            }
        }
        return j03Var;
    }
}
