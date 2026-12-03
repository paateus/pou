package ads_mobile_sdk;

import android.webkit.ConsoleMessage;
import defpackage.ab4;
import defpackage.l54;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class s21 extends lt2 implements bn0 {
    public int a;
    public final /* synthetic */ u21 b;
    public final /* synthetic */ ConsoleMessage c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s21(u21 u21Var, ConsoleMessage consoleMessage, r10 r10Var) {
        super(2, r10Var);
        this.b = u21Var;
        this.c = consoleMessage;
    }

    public final r10 create(Object obj, r10 r10Var) {
        return new s21(this.b, this.c, r10Var);
    }

    public final Object invoke(Object obj, Object obj2) {
        return new s21(this.b, this.c, (r10) obj2).invokeSuspend(j03.a);
    }

    public final Object invokeSuspend(Object obj) {
        Object objF = xz0.f();
        int i = this.a;
        if (i == 0) {
            n32.b(obj);
            ab4 ab4Var = this.b.b;
            if (ab4Var != null) {
                this.a = 1;
                obj = if1.a((if1) ab4Var, (r10) this);
                if (obj == objF) {
                    return objF;
                }
            }
            return j03.a;
        }
        if (i != 1) {
            t72.a("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        n32.b(obj);
        if (((Boolean) obj).booleanValue()) {
            ConsoleMessage.MessageLevel messageLevel = this.c.messageLevel();
            int i2 = messageLevel == null ? -1 : l54.a[messageLevel.ordinal()];
            cq1 cq1Var = i2 != 1 ? i2 != 2 ? i2 != 3 ? cq1.d : cq1.c : cq1.b : cq1.a;
            String strMessage = this.c.message();
            strMessage.getClass();
            int iLineNumber = this.c.lineNumber();
            String strSourceId = this.c.sourceId();
            strSourceId.getClass();
            defpackage.fl3.a(strMessage, iLineNumber, strSourceId, cq1Var);
        }
        return j03.a;
    }
}
