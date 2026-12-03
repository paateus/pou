package ads_mobile_sdk;

import androidx.webkit.Profile;
import java.util.List;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class x04 extends lt2 implements bn0 {
    public final /* synthetic */ Profile a;
    public final /* synthetic */ r14 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x04(Profile profile, r14 r14Var, r10 r10Var) {
        super(2, r10Var);
        this.a = profile;
        this.b = r14Var;
    }

    public final r10 create(Object obj, r10 r10Var) {
        return new x04(this.a, this.b, r10Var);
    }

    public final Object invoke(Object obj, Object obj2) {
        return new x04(this.a, this.b, (r10) obj2).invokeSuspend(j03.a);
    }

    public final Object invokeSuspend(Object obj) {
        xz0.f();
        n32.b(obj);
        AtomicBoolean atomicBoolean = az3.a;
        Profile profile = this.a;
        ex0 ex0Var = this.b.c;
        ex0Var.getClass();
        List listO = tv.o(new String[]{"https://fonts.googleapis.com", "https://googleads.g.doubleclick.net", "https://lh3.googleusercontent.com", "https://pagead2.googlesyndication.com", "https://pubads.g.doubleclick.net", "https://redirector.gvt1.com", "https://redirector.gvt1-cn.com", "https://static.doubleclick.net", "https://s0.2mdn.net", "https://s1.2mdn.net", "https://tpc.googlesyndication.com", "https://www.googletagservices.com", "https://www.gstatic.com"});
        listO.getClass();
        Set<String> setZ0 = bw.z0((List) ex0Var.a("gads:webview_quic_hints_domain_list", listO, yr.g));
        profile.getClass();
        setZ0.getClass();
        if (az3.b.get()) {
            try {
                profile.addQuicHints(setZ0);
            } catch (Throwable unused) {
                az3.b.set(false);
            }
        }
        return j03.a;
    }
}
