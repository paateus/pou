package ads_mobile_sdk;

import android.content.ContentValues;
import android.database.sqlite.SQLiteDatabase;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class wb2 extends lt2 implements bn0 {
    public int a;
    public /* synthetic */ Object b;
    public final /* synthetic */ ac2 c;
    public final /* synthetic */ sb2 d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wb2(ac2 ac2Var, sb2 sb2Var, r10 r10Var) {
        super(2, r10Var);
        this.c = ac2Var;
        this.d = sb2Var;
    }

    public final r10 create(Object obj, r10 r10Var) {
        wb2 wb2Var = new wb2(this.c, this.d, r10Var);
        wb2Var.b = obj;
        return wb2Var;
    }

    public final Object invoke(Object obj, Object obj2) {
        return create((SQLiteDatabase) obj, (r10) obj2).invokeSuspend(j03.a);
    }

    public final Object invokeSuspend(Object obj) {
        Object objF = xz0.f();
        int i = this.a;
        if (i == 0) {
            n32.b(obj);
            SQLiteDatabase sQLiteDatabase = (SQLiteDatabase) this.b;
            ContentValues contentValues = new ContentValues();
            sb2 sb2Var = this.d;
            contentValues.put("timestamp", fn.d(sb2Var.a));
            contentValues.put("gws_query_id", sb2Var.b);
            contentValues.put("url", sb2Var.c);
            rb2 rb2Var = rb2.a;
            contentValues.put("event_state", fn.c(1));
            sQLiteDatabase.insert("offline_buffered_pings", null, contentValues);
            lc2 lc2Var = this.c.c;
            this.a = 1;
            lc2Var.getClass();
            if (lc2.a(lc2Var, this) == objF) {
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
