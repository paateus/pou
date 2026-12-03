package ads_mobile_sdk;

import com.google.android.libraries.ads.mobile.sdk.banner.AdSize;
import com.google.android.libraries.ads.mobile.sdk.common.BaseRequest;
import java.util.Map;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class w83 extends lt2 implements bn0 {
    public int a;
    public final /* synthetic */ b93 b;
    public final /* synthetic */ Map.Entry c;
    public final /* synthetic */ BaseRequest d;
    public final /* synthetic */ Map e;
    public final /* synthetic */ j53 f;
    public final /* synthetic */ AdSize g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w83(b93 b93Var, Map.Entry entry, BaseRequest baseRequest, Map map, j53 j53Var, AdSize adSize, r10 r10Var) {
        super(2, r10Var);
        this.b = b93Var;
        this.c = entry;
        this.d = baseRequest;
        this.e = map;
        this.f = j53Var;
        this.g = adSize;
    }

    public final r10 create(Object obj, r10 r10Var) {
        return new w83(this.b, this.c, this.d, this.e, this.f, this.g, r10Var);
    }

    public final Object invoke(Object obj, Object obj2) {
        return create((o20) obj, (r10) obj2).invokeSuspend(j03.a);
    }

    public final Object invokeSuspend(Object obj) {
        Object objF = xz0.f();
        int i = this.a;
        if (i == 0) {
            n32.b(obj);
            b93 b93Var = this.b;
            Map.Entry entry = this.c;
            BaseRequest baseRequest = this.d;
            Map map = this.e;
            j53 j53Var = this.f;
            AdSize adSize = this.g;
            this.a = 1;
            if (b93Var.a(entry, baseRequest, map, j53Var, adSize, (r10) this) == objF) {
                return objF;
            }
        } else {
            if (i != 1) {
                t72.a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            n32.b(obj);
        }
        return j03.a;
    }
}
