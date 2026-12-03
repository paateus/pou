package ads_mobile_sdk;

import java.util.List;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class e14 extends lt2 implements bn0 {
    public int a;
    public final /* synthetic */ r14 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e14(r14 r14Var, r10 r10Var) {
        super(2, r10Var);
        this.b = r14Var;
    }

    public final r10 create(Object obj, r10 r10Var) {
        return new e14(this.b, r10Var);
    }

    public final Object invoke(Object obj, Object obj2) {
        return new e14(this.b, (r10) obj2).invokeSuspend(j03.a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x005c, code lost:
    
        if (r5 == r0) goto L18;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        Object objF = xz0.f();
        int i = this.a;
        if (i == 0) {
            n32.b(obj);
            r14 r14Var = this.b;
            this.a = 1;
            if (r14.c(r14Var, this) != objF) {
            }
            return objF;
        }
        if (i != 1) {
            if (i == 2) {
                n32.b(obj);
                return j03.a;
            }
            t72.a("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        n32.b(obj);
        r14 r14Var2 = this.b;
        this.a = 2;
        ex0 ex0Var = r14Var2.c;
        ex0Var.getClass();
        List listO = tv.o(new String[]{"https://pagead2.googlesyndication.com/omsdk/releases/live/omsdk-v1.js", "https://pagead2.googlesyndication.com/omsdk/releases/live/omid_session_bin.js", "https://www.googletagservices.com/activeview/js/current/lidar.js?cache=r20110914"});
        listO.getClass();
        Object objA = r14.a(r14Var2, (List) ex0Var.a("gads:webview_prefetch_resources_url_list", listO, yr.g), this);
        if (objA != xz0.f()) {
            objA = j03.a;
        }
    }
}
