package ads_mobile_sdk;

import com.google.android.gms.ads.RequestConfiguration;
import java.util.List;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class xk2 extends lt2 implements bn0 {
    public int a;
    public final /* synthetic */ al2 b;
    public final /* synthetic */ List c;
    public final /* synthetic */ ec3 d;
    public final /* synthetic */ i2 e;
    public final /* synthetic */ int f;
    public final /* synthetic */ String g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xk2(al2 al2Var, List list, ec3 ec3Var, i2 i2Var, int i, String str, r10 r10Var) {
        super(2, r10Var);
        this.b = al2Var;
        this.c = list;
        this.d = ec3Var;
        this.e = i2Var;
        this.f = i;
        this.g = str;
    }

    public final r10 create(Object obj, r10 r10Var) {
        return new xk2(this.b, this.c, this.d, this.e, this.f, this.g, r10Var);
    }

    public final Object invoke(Object obj, Object obj2) {
        return create((o20) obj, (r10) obj2).invokeSuspend(j03.a);
    }

    public final Object invokeSuspend(Object obj) {
        Object objA;
        Object objF = xz0.f();
        int i = this.a;
        if (i == 0) {
            n32.b(obj);
            du1 du1Var = this.b.h;
            List list = this.c;
            ec3 ec3Var = this.d;
            i2 i2Var = this.e;
            Integer numC = fn.c(this.f);
            String str = this.g;
            s80 s80VarK = s80.k(s80.b.c());
            this.a = 1;
            objA = du1Var.a(list, ec3Var, i2Var, (4080 & 8) != 0 ? null : numC, (4080 & 16) != 0 ? null : str, (4080 & 32) != 0 ? null : s80VarK, (4080 & 64) != 0 ? RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED : null, (4080 & 128) != 0 ? null : null, (4080 & 256) != 0 ? null : null, (4080 & 512) != 0 ? null : null, (4080 & 1024) != 0 ? null : null, (4080 & 2048) != 0 ? null : null, (r10) this);
            if (objA == objF) {
                return objF;
            }
        } else {
            if (i != 1) {
                t72.a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            n32.b(obj);
            objA = obj;
        }
        List list2 = (List) objA;
        i2 i2Var2 = this.e;
        al2 al2Var = this.b;
        if (i2Var2 != null) {
            c63.a(al2Var.i, list2, i2Var2, this.d.b.b, null, null, 56);
        } else {
            al2Var.i.a(list2);
        }
        return j03.a;
    }
}
