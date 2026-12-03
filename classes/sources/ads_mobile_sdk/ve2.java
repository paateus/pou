package ads_mobile_sdk;

import android.view.View;
import com.google.gson.JsonObject;
import java.util.ArrayList;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class ve2 extends lt2 implements nm0 {
    public int a;
    public final /* synthetic */ h41 b;
    public final /* synthetic */ ze2 c;
    public final /* synthetic */ aq1 d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ve2(h41 h41Var, ze2 ze2Var, aq1 aq1Var, r10 r10Var) {
        super(1, r10Var);
        this.b = h41Var;
        this.c = ze2Var;
        this.d = aq1Var;
    }

    public final r10 create(r10 r10Var) {
        return new ve2(this.b, this.c, this.d, r10Var);
    }

    public final Object invoke(Object obj) {
        return create((r10) obj).invokeSuspend(j03.a);
    }

    public final Object invokeSuspend(Object obj) {
        Object objF = xz0.f();
        int i = this.a;
        if (i == 0) {
            n32.b(obj);
            h41 h41Var = this.b;
            h41Var.getClass();
            ArrayList arrayList = new ArrayList();
            int childCount = h41Var.getChildCount();
            int i2 = 0;
            for (int i3 = 0; i3 < childCount; i3++) {
                View childAt = h41Var.getChildAt(i3);
                if (!vz0.a(childAt, h41Var.a)) {
                    childAt.getClass();
                    arrayList.add(childAt);
                }
            }
            ze2 ze2Var = this.c;
            aq1 aq1Var = this.d;
            int size = arrayList.size();
            while (i2 < size) {
                Object obj2 = arrayList.get(i2);
                i2++;
                View view = (View) obj2;
                kd2 kd2Var = ze2Var.c;
                tx0 tx0Var = tx0.OTHER;
                kd2Var.getClass();
                aq1Var.getClass();
                view.getClass();
                tx0Var.getClass();
            }
            r31 r31Var = this.b.a;
            JsonObject jsonObject = new JsonObject();
            this.a = 1;
            if (r31Var.a(jsonObject, "onSdkLoaded", this) == objF) {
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
