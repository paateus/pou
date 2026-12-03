package ads_mobile_sdk;

import com.google.android.gms.ads.RequestConfiguration;
import java.util.List;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class r33 extends lt2 implements bn0 {
    public du1 a;
    public List b;
    public ec3 c;
    public i2 d;
    public Integer e;
    public int f;
    public final /* synthetic */ v33 g;
    public final /* synthetic */ List h;
    public final /* synthetic */ i2 i;
    public final /* synthetic */ long j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r33(v33 v33Var, List list, i2 i2Var, long j, r10 r10Var) {
        super(2, r10Var);
        this.g = v33Var;
        this.h = list;
        this.i = i2Var;
        this.j = j;
    }

    public final r10 create(Object obj, r10 r10Var) {
        return new r33(this.g, this.h, this.i, this.j, r10Var);
    }

    public final Object invoke(Object obj, Object obj2) {
        return create((o20) obj, (r10) obj2).invokeSuspend(j03.a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x009f, code lost:
    
        if (r0 == r15) goto L20;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        ec3 ec3Var;
        i2 i2Var;
        Object objA;
        ec3 ec3Var2;
        Integer num;
        du1 du1Var;
        List list;
        ec3 ec3Var3;
        Object objA2;
        Object objF = xz0.f();
        int i = this.f;
        if (i == 0) {
            n32.b(obj);
            v33 v33Var = this.g;
            du1 du1Var2 = v33Var.d;
            List list2 = this.h;
            ec3 ec3Var4 = v33Var.i;
            if (ec3Var4 == null) {
                vz0.l("serverTransaction");
                ec3Var = null;
            } else {
                ec3Var = ec3Var4;
            }
            i2Var = this.i;
            Integer numC = fn.c(this.g.g);
            v33 v33Var2 = this.g;
            this.a = du1Var2;
            this.b = list2;
            this.c = ec3Var;
            this.d = i2Var;
            this.e = numC;
            this.f = 1;
            objA = v33.a(v33Var2, (r10) this);
            if (objA != objF) {
                ec3Var2 = ec3Var;
                num = numC;
                du1Var = du1Var2;
                list = list2;
            }
            return objF;
        }
        if (i != 1) {
            if (i != 2) {
                t72.a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            n32.b(obj);
            objA2 = obj;
            ec3Var3 = null;
            List list3 = (List) objA2;
            i2 i2Var2 = this.i;
            v33 v33Var3 = this.g;
            if (i2Var2 != null) {
                c63 c63Var = v33Var3.c;
                ec3 ec3Var5 = v33Var3.i;
                if (ec3Var5 == null) {
                    vz0.l("serverTransaction");
                    ec3Var5 = ec3Var3;
                }
                c63.a(c63Var, list3, i2Var2, ec3Var5.b.b, null, null, 56);
            } else {
                v33Var3.c.a(list3);
            }
            return j03.a;
        }
        Integer num2 = this.e;
        i2 i2Var3 = this.d;
        ec3 ec3Var6 = this.c;
        List list4 = this.b;
        du1 du1Var3 = this.a;
        n32.b(obj);
        du1Var = du1Var3;
        list = list4;
        ec3Var2 = ec3Var6;
        num = num2;
        i2Var = i2Var3;
        objA = obj;
        s80 s80VarK = s80.k(this.j);
        this.a = null;
        this.b = null;
        this.c = null;
        this.d = null;
        this.e = null;
        this.f = 2;
        ec3Var3 = null;
        objA2 = du1Var.a(list, ec3Var2, i2Var, (4080 & 8) != 0 ? null : num, (4080 & 16) != 0 ? null : (String) objA, (4080 & 32) != 0 ? null : s80VarK, (4080 & 64) != 0 ? RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED : null, (4080 & 128) != 0 ? null : null, (4080 & 256) != 0 ? null : null, (4080 & 512) != 0 ? null : null, (4080 & 1024) != 0 ? null : null, (4080 & 2048) != 0 ? null : null, (r10) this);
    }
}
