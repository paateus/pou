package ads_mobile_sdk;

import androidx.webkit.Profile;
import com.google.common.util.concurrent.AbstractListeningExecutorService;
import defpackage.nc4;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class l14 extends lt2 implements bn0 {
    public final /* synthetic */ Profile a;
    public final /* synthetic */ String b;
    public final /* synthetic */ r14 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l14(Profile profile, String str, r14 r14Var, r10 r10Var) {
        super(2, r10Var);
        this.a = profile;
        this.b = str;
        this.c = r14Var;
    }

    public final r10 create(Object obj, r10 r10Var) {
        return new l14(this.a, this.b, this.c, r10Var);
    }

    public final Object invoke(Object obj, Object obj2) {
        return create((o20) obj, (r10) obj2).invokeSuspend(j03.a);
    }

    public final Object invokeSuspend(Object obj) {
        xz0.f();
        n32.b(obj);
        AtomicBoolean atomicBoolean = az3.a;
        Profile profile = this.a;
        String str = this.b;
        AbstractListeningExecutorService abstractListeningExecutorService = this.c.g.d;
        profile.getClass();
        str.getClass();
        abstractListeningExecutorService.getClass();
        if (az3.d.get()) {
            try {
                profile.prefetchUrlAsync(str, null, abstractListeningExecutorService, new nc4());
            } catch (Throwable unused) {
                az3.d.set(false);
            }
        }
        return j03.a;
    }
}
