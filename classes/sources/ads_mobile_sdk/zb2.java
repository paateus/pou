package ads_mobile_sdk;

import android.content.ContentValues;
import android.database.sqlite.SQLiteDatabase;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class zb2 extends lt2 implements bn0 {
    public /* synthetic */ Object a;
    public final /* synthetic */ ac2 b;
    public final /* synthetic */ String c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zb2(ac2 ac2Var, String str, r10 r10Var) {
        super(2, r10Var);
        this.b = ac2Var;
        this.c = str;
    }

    public final r10 create(Object obj, r10 r10Var) {
        zb2 zb2Var = new zb2(this.b, this.c, r10Var);
        zb2Var.a = obj;
        return zb2Var;
    }

    public final Object invoke(Object obj, Object obj2) {
        return create((SQLiteDatabase) obj, (r10) obj2).invokeSuspend(j03.a);
    }

    public final Object invokeSuspend(Object obj) {
        xz0.f();
        n32.b(obj);
        SQLiteDatabase sQLiteDatabase = (SQLiteDatabase) this.a;
        ac2 ac2Var = this.b;
        String str = this.c;
        String str2 = ac2.f;
        ac2Var.getClass();
        ContentValues contentValues = new ContentValues();
        rb2 rb2Var = rb2.a;
        contentValues.put("event_state", (Integer) 1);
        sQLiteDatabase.update("offline_buffered_pings", contentValues, "gws_query_id = ?", new String[]{str});
        ac2.a(this.b, sQLiteDatabase);
        return j03.a;
    }
}
