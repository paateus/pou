package ads_mobile_sdk;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import java.util.ArrayList;
import java.util.Iterator;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class f52 extends lt2 implements bn0 {
    public /* synthetic */ Object a;
    public final /* synthetic */ JsonArray b;
    public final /* synthetic */ g52 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f52(JsonArray jsonArray, g52 g52Var, r10 r10Var) {
        super(2, r10Var);
        this.b = jsonArray;
        this.c = g52Var;
    }

    public final r10 create(Object obj, r10 r10Var) {
        f52 f52Var = new f52(this.b, this.c, r10Var);
        f52Var.a = obj;
        return f52Var;
    }

    public final Object invoke(Object obj, Object obj2) {
        return create((o20) obj, (r10) obj2).invokeSuspend(j03.a);
    }

    public final Object invokeSuspend(Object obj) {
        xz0.f();
        n32.b(obj);
        o20 o20Var = (o20) this.a;
        JsonArray jsonArray = this.b;
        g52 g52Var = this.c;
        ArrayList arrayList = new ArrayList(uv.w(jsonArray, 10));
        Iterator<JsonElement> it = jsonArray.iterator();
        while (it.hasNext()) {
            arrayList.add(zn.b(o20Var, (a20) null, (s20) null, new e52(it.next(), g52Var, null), 3, (Object) null));
        }
        return arrayList;
    }
}
