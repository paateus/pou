package ads_mobile_sdk;

import android.database.sqlite.SQLiteDatabase;
import com.google.common.base.Splitter;
import defpackage.ng1;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class xb2 extends lt2 implements bn0 {
    public ng1 a;
    public bn0 b;
    public ac2 c;
    public int d;
    public final /* synthetic */ ac2 e;
    public final /* synthetic */ bn0 f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xb2(ac2 ac2Var, bn0 bn0Var, r10 r10Var) {
        super(2, r10Var);
        this.e = ac2Var;
        this.f = bn0Var;
    }

    public final r10 create(Object obj, r10 r10Var) {
        return new xb2(this.e, this.f, r10Var);
    }

    public final Object invoke(Object obj, Object obj2) {
        return new xb2(this.e, this.f, (r10) obj2).invokeSuspend(j03.a);
    }

    /* JADX WARN: Can't wrap try/catch for region: R(8:0|2|(1:(1:(6:6|35|7|29|30|31)(2:13|14))(1:15))(3:16|(1:19)|22)|38|20|(4:23|29|30|31)|22|(1:(0))) */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0064, code lost:
    
        r8 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0066, code lost:
    
        r8 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0067, code lost:
    
        r7 = r9;
        r9 = r8;
        r8 = r7;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) throws Throwable {
        ng1 ng1Var;
        bn0 bn0Var;
        ac2 ac2Var;
        ng1 ng1Var2;
        Object objF = xz0.f();
        int i = this.d;
        if (i == 0) {
            n32.b(obj);
            ng1Var = this.e.e;
            bn0 bn0Var2 = this.f;
            ac2 ac2Var2 = this.e;
            this.a = ng1Var;
            this.b = bn0Var2;
            this.c = ac2Var2;
            this.d = 1;
            if (ng1Var.c(null, this) != objF) {
                bn0Var = bn0Var2;
                ac2Var = ac2Var2;
            }
            return objF;
        }
        if (i != 1) {
            if (i != 2) {
                t72.a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ng1Var2 = this.a;
            try {
                try {
                    n32.b(obj);
                } catch (Exception e) {
                    Exception e2 = e;
                    Splitter splitter = f01.a;
                    f01.a("Error interacting with offline buffered ping database: " + e2.getMessage(), (Throwable) null);
                    j03 j03Var = j03.a;
                    ng1Var2.b(null);
                    return j03Var;
                }
                j03 j03Var2 = j03.a;
                ng1Var2.b(null);
                return j03Var2;
            } catch (Throwable th) {
                ng1Var = ng1Var2;
                th = th;
                ng1Var.b(null);
                throw th;
            }
        }
        ac2Var = this.c;
        bn0Var = this.b;
        ng1 ng1Var3 = this.a;
        n32.b(obj);
        ng1Var = ng1Var3;
        SQLiteDatabase writableDatabase = ac2Var.getWritableDatabase();
        writableDatabase.getClass();
        this.a = ng1Var;
        this.b = null;
        this.c = null;
        this.d = 2;
        if (bn0Var.invoke(writableDatabase, this) != objF) {
            ng1Var2 = ng1Var;
            j03 j03Var22 = j03.a;
            ng1Var2.b(null);
            return j03Var22;
        }
        return objF;
    }
}
