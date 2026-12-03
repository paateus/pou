package ads_mobile_sdk;

import defpackage.hc4;
import defpackage.vm3;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class mq1 extends lt2 implements nm0 {
    public String a;
    public int b;
    public final /* synthetic */ a12 c;
    public final /* synthetic */ yq1 d;
    public final /* synthetic */ String e;
    public final /* synthetic */ e12 f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mq1(a12 a12Var, yq1 yq1Var, String str, e12 e12Var, r10 r10Var) {
        super(1, r10Var);
        this.c = a12Var;
        this.d = yq1Var;
        this.e = str;
        this.f = e12Var;
    }

    public final r10 create(r10 r10Var) {
        return new mq1(this.c, this.d, this.e, this.f, r10Var);
    }

    public final Object invoke(Object obj) {
        return create((r10) obj).invokeSuspend(j03.a);
    }

    public final Object invokeSuspend(Object obj) {
        String str;
        CharSequence charSequence;
        yq1 yq1Var;
        Object objF = xz0.f();
        int i = this.b;
        if (i == 0) {
            n32.b(obj);
            if (!this.c.a) {
                vm3 vm3Var = this.d.f.s;
                vm3Var.getClass();
                a aVar = s80.b;
                long jW = ((s80) vm3Var.a("gads:sdk_core_update_delay_sec", hc4.a(120, defpackage.w80.e, "gads:sdk_core_update_delay_sec", "key"), yr.l)).W();
                this.b = 1;
                if (t50.b(jW, this) != objF) {
                }
            }
            return objF;
        }
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    t72.a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                String str2 = this.a;
                n32.b(obj);
                return str2;
            }
            n32.b(obj);
            str = (String) obj;
            if (!this.c.a && (charSequence = (CharSequence) this.f.a) != null && !es2.f0(charSequence) && str != null && !es2.f0(str)) {
                yq1Var = this.d;
                this.a = str;
                this.b = 3;
                if (yq1.a(yq1Var, str, (r10) this) != objF) {
                    return objF;
                }
            }
            return str;
        }
        n32.b(obj);
        yq1 yq1Var2 = this.d;
        String str3 = this.e;
        this.b = 2;
        obj = yq1.b(yq1Var2, str3, this);
        if (obj != objF) {
            str = (String) obj;
            if (!this.c.a) {
                yq1Var = this.d;
                this.a = str;
                this.b = 3;
                if (yq1.a(yq1Var, str, (r10) this) != objF) {
                }
            }
            return str;
        }
        return objF;
    }
}
