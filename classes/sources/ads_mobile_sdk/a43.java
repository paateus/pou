package ads_mobile_sdk;

import defpackage.sf4;
import defpackage.xd4;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class a43 extends lt2 implements bn0 {
    public int a;
    public /* synthetic */ Object b;
    public final /* synthetic */ b43 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a43(b43 b43Var, r10 r10Var) {
        super(2, r10Var);
        this.c = b43Var;
    }

    public final r10 create(Object obj, r10 r10Var) {
        a43 a43Var = new a43(this.c, r10Var);
        a43Var.b = obj;
        return a43Var;
    }

    public final Object invoke(Object obj, Object obj2) {
        a43 a43Var = new a43(this.c, (r10) obj2);
        a43Var.b = (o20) obj;
        return a43Var.invokeSuspend(j03.a);
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0033  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0074  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:17:0x0071 -> B:11:0x002d). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        o20 o20Var;
        b43 b43Var;
        Object objF = xz0.f();
        int i = this.a;
        if (i == 0) {
            n32.b(obj);
            o20Var = (o20) this.b;
        } else {
            if (i == 1) {
                o20Var = (o20) this.b;
                n32.b(obj);
                b43Var = this.c;
                this.b = o20Var;
                this.a = 2;
                if (b43Var.a((r10) this) != objF) {
                }
                return objF;
            }
            if (i != 2) {
                t72.a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            o20Var = (o20) this.b;
            n32.b(obj);
        }
        if (!p20.g(o20Var)) {
            b43 b43Var2 = this.c;
            f82 f82Var = new f82(getContext());
            tm1.a(f82Var, s80.y(b43Var2.b()), new xd4(null));
            f82Var.e(b43Var2.i.h(), new sf4(null));
            this.b = o20Var;
            this.a = 1;
            if (f82Var.o(this) != objF) {
                b43Var = this.c;
                this.b = o20Var;
                this.a = 2;
                if (b43Var.a((r10) this) != objF) {
                    if (!p20.g(o20Var)) {
                        return j03.a;
                    }
                }
            }
            return objF;
        }
    }
}
