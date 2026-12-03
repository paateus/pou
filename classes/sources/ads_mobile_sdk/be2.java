package ads_mobile_sdk;

import ads_mobile_sdk.be2;
import defpackage.hc4;
import defpackage.ig4;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class be2 extends lt2 implements bn0 {
    public je2 a;
    public int b;
    public final /* synthetic */ je2 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public be2(je2 je2Var, r10 r10Var) {
        super(2, r10Var);
        this.c = je2Var;
    }

    public static final void a(je2 je2Var, boolean z) {
        o20 o20Var = je2Var.c;
        ae2 ae2Var = new ae2(je2Var, null);
        sb0 sb0Var = sb0.a;
        o20Var.getClass();
        sb0Var.getClass();
        zn.d(o20Var, sb0Var, (s20) null, new ws3(ae2Var, null), 2, (Object) null);
    }

    public final r10 create(Object obj, r10 r10Var) {
        return new be2(this.c, r10Var);
    }

    public final Object invoke(Object obj, Object obj2) {
        return new be2(this.c, (r10) obj2).invokeSuspend(j03.a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x005d, code lost:
    
        if (ads_mobile_sdk.ze2.a(r10, r2, (r10) r9) == r0) goto L33;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x00ae, code lost:
    
        if (r10.a((r10) r9) != r0) goto L34;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x00bb, code lost:
    
        if (r10.a((r10) r9) == r0) goto L33;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        final je2 je2Var;
        Object objF = xz0.f();
        int i = this.b;
        if (i == 0) {
            n32.b(obj);
            ze2 ze2Var = this.c.g;
            this.b = 1;
            ze2Var.getClass();
            obj = ze2.a(ze2Var, (r10) this);
            if (obj != objF) {
            }
            return objF;
        }
        if (i != 1) {
            if (i != 2) {
                if (i == 3) {
                    je2Var = this.a;
                    n32.b(obj);
                    r31 r31Var = je2Var.f.a;
                    this.a = null;
                    this.b = 4;
                } else if (i != 4 && i != 5) {
                    t72.a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
            }
            n32.b(obj);
            return j03.a;
        }
        n32.b(obj);
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        je2Var = this.c;
        if (!zBooleanValue) {
            defpackage.lv3 lv3Var = je2Var.i;
            if (lv3Var != null) {
                kd2 kd2Var = je2Var.e;
                kd2Var.getClass();
                je2Var.i = null;
                ex0 ex0Var = je2Var.a;
                ex0Var.getClass();
                a aVar = s80.b;
                long jW = ((s80) ex0Var.a("gads:omid:destroy_webview_delay", hc4.a(2, defpackage.w80.e, "gads:omid:destroy_webview_delay", "key"), yr.j)).W();
                this.a = je2Var;
                this.b = 3;
                if (t50.b(jW, this) != objF) {
                    r31 r31Var2 = je2Var.f.a;
                    this.a = null;
                    this.b = 4;
                }
            } else {
                r31 r31Var3 = je2Var.f.a;
                this.b = 5;
            }
            return objF;
        }
        ze2 ze2Var2 = je2Var.g;
        ig4 ig4Var = new ig4() { // from class: fg3
            @Override // defpackage.ig4
            public final void a(boolean z) {
                be2.a(je2Var, z);
            }
        };
        this.b = 2;
        ze2Var2.getClass();
    }
}
