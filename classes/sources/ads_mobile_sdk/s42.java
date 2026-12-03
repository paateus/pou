package ads_mobile_sdk;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import java.util.ArrayList;
import java.util.Iterator;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class s42 extends lt2 implements bn0 {
    public /* synthetic */ Object a;
    public final /* synthetic */ JsonArray b;
    public final /* synthetic */ v42 c;
    public final /* synthetic */ boolean d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s42(v42 v42Var, JsonArray jsonArray, r10 r10Var, boolean z) {
        super(2, r10Var);
        this.b = jsonArray;
        this.c = v42Var;
        this.d = z;
    }

    public final r10 create(Object obj, r10 r10Var) {
        s42 s42Var = new s42(this.c, this.b, r10Var, this.d);
        s42Var.a = obj;
        return s42Var;
    }

    public final Object invoke(Object obj, Object obj2) {
        return create((o20) obj, (r10) obj2).invokeSuspend(j03.a);
    }

    public final Object invokeSuspend(Object obj) {
        xz0.f();
        n32.b(obj);
        o20 o20Var = (o20) this.a;
        JsonArray jsonArray = this.b;
        v42 v42Var = this.c;
        boolean z = this.d;
        ArrayList arrayList = new ArrayList(uv.w(jsonArray, 10));
        Iterator<JsonElement> it = jsonArray.iterator();
        while (it.hasNext()) {
            arrayList.add(zn.b(o20Var, (a20) null, (s20) null, new r42(v42Var, it.next(), z, null), 3, (Object) null));
        }
        return arrayList;
    }
}
