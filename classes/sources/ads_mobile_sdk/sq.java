package ads_mobile_sdk;

import android.app.ActivityManager;
import android.app.ApplicationExitInfo;
import android.os.Build;
import com.google.gson.Gson;
import com.google.gson.JsonObject;
import java.util.List;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class sq extends lt2 implements bn0 {
    public Object a;
    public int b;
    public final /* synthetic */ hr c;
    public final /* synthetic */ o20 d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sq(hr hrVar, o20 o20Var, r10 r10Var) {
        super(2, r10Var);
        this.c = hrVar;
        this.d = o20Var;
    }

    public final r10 create(Object obj, r10 r10Var) {
        return new sq(this.c, this.d, r10Var);
    }

    public final Object invoke(Object obj, Object obj2) {
        return new sq(this.c, this.d, (r10) obj2).invokeSuspend(j03.a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:88:0x024c, code lost:
    
        if (r0.b(r23) != r2) goto L90;
     */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00fe  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x01c7 A[Catch: all -> 0x0034, TryCatch #2 {all -> 0x0034, blocks: (B:16:0x002f, B:85:0x01f7, B:21:0x003b, B:79:0x01e0, B:81:0x01e4, B:22:0x0043, B:25:0x004c, B:44:0x00e4, B:46:0x00ef, B:50:0x00ff, B:51:0x0103, B:59:0x0137, B:62:0x0161, B:64:0x018c, B:66:0x0190, B:72:0x01b4, B:73:0x01b9, B:76:0x01c7, B:54:0x0116, B:56:0x0129, B:57:0x0131, B:41:0x00d1, B:68:0x01a7), top: B:95:0x0011, outer: #0, inners: #1, #4 }] */
    /* JADX WARN: Removed duplicated region for block: B:81:0x01e4 A[Catch: all -> 0x0034, TryCatch #2 {all -> 0x0034, blocks: (B:16:0x002f, B:85:0x01f7, B:21:0x003b, B:79:0x01e0, B:81:0x01e4, B:22:0x0043, B:25:0x004c, B:44:0x00e4, B:46:0x00ef, B:50:0x00ff, B:51:0x0103, B:59:0x0137, B:62:0x0161, B:64:0x018c, B:66:0x0190, B:72:0x01b4, B:73:0x01b9, B:76:0x01c7, B:54:0x0116, B:56:0x0129, B:57:0x0131, B:41:0x00d1, B:68:0x01a7), top: B:95:0x0011, outer: #0, inners: #1, #4 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        ActivityManager activityManager;
        Object objB;
        vv0 vv0Var;
        JsonObject jsonObject;
        Object objA;
        qb0 qb0Var;
        vv0 vv0Var2;
        Object objF = xz0.f();
        int i = this.b;
        try {
            try {
            } finally {
                this.c.g.set(true);
            }
        } catch (Throwable th) {
            rr3 rr3VarA = hs3.a();
            rr3VarA.e().m = false;
            rr3VarA.a(th);
            hr hrVar = this.c;
            JsonObject jsonObject2 = new JsonObject();
            hrVar.getClass();
            hrVar.j = jsonObject2;
            jw0 jw0Var = this.c.c;
            this.a = null;
            this.b = 5;
        }
        if (i == 0) {
            n32.b(obj);
            if (this.c.h.getAndSet(true)) {
                return j03.a;
            }
            activityManager = (ActivityManager) this.c.b.getSystemService(ActivityManager.class);
            try {
                if (Build.VERSION.SDK_INT >= 30) {
                    List historicalProcessExitReasons = activityManager.getHistoricalProcessExitReasons(this.c.b.getPackageName(), 0, 1);
                    historicalProcessExitReasons.getClass();
                    ApplicationExitInfo applicationExitInfoA = defpackage.br3.a(bw.W(historicalProcessExitReasons));
                    if (applicationExitInfoA != null) {
                        hs3.a().e().Q = applicationExitInfoA.getReason();
                        hs3.a().e().R = applicationExitInfoA.getStatus();
                    }
                }
            } catch (Throwable th2) {
                xs3.a("Failed to get previous app exit reason, flags may still be loaded.", th2, 4);
            }
            o20 o20Var = this.d;
            oq oqVar = new oq(this.c, null);
            sb0 sb0Var = sb0.a;
            o20Var.getClass();
            sb0Var.getClass();
            zn.d(o20Var, sb0Var, (s20) null, new ws3(oqVar, null), 2, (Object) null);
            jw0 jw0Var2 = this.c.c;
            this.a = activityManager;
            this.b = 1;
            jw0Var2.getClass();
            objB = jw0.b(jw0Var2, this);
            if (objB == objF) {
            }
            return objF;
        }
        if (i != 1) {
            if (i == 2) {
                n32.b(obj);
                this.c.g.set(true);
                o20 o20Var2 = this.d;
                rq rqVar = new rq(this.c, null);
                sb0 sb0Var2 = sb0.a;
                o20Var2.getClass();
                sb0Var2.getClass();
                zn.d(o20Var2, sb0Var2, (s20) null, new ws3(rqVar, null), 2, (Object) null);
                return j03.a;
            }
            if (i == 3) {
                vv0 vv0Var3 = (vv0) this.a;
                n32.b(obj);
                vv0Var = vv0Var3;
                objA = obj;
                qb0Var = (qb0) objA;
                if (qb0Var != null) {
                    xb0 xb0Var = this.c.d;
                    this.a = vv0Var;
                    this.b = 4;
                    xb0Var.getClass();
                    if (xb0.a(xb0Var, qb0Var, this) == objF) {
                        return objF;
                    }
                }
                vv0Var2 = vv0Var;
                this.c.k.set(vv0Var2.w());
                o20 o20Var3 = this.d;
                qq qqVar = new qq(this.c, null);
                sb0 sb0Var3 = sb0.a;
                o20Var3.getClass();
                sb0Var3.getClass();
                zn.d(o20Var3, sb0Var3, (s20) null, new ws3(qqVar, null), 2, (Object) null);
                this.c.g.set(true);
                o20 o20Var22 = this.d;
                rq rqVar2 = new rq(this.c, null);
                sb0 sb0Var22 = sb0.a;
                o20Var22.getClass();
                sb0Var22.getClass();
                zn.d(o20Var22, sb0Var22, (s20) null, new ws3(rqVar2, null), 2, (Object) null);
                return j03.a;
            }
            if (i != 4) {
                if (i != 5) {
                    t72.a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                n32.b(obj);
                this.c.o.set(false);
                this.c.g.set(true);
                o20 o20Var222 = this.d;
                rq rqVar22 = new rq(this.c, null);
                sb0 sb0Var222 = sb0.a;
                o20Var222.getClass();
                sb0Var222.getClass();
                zn.d(o20Var222, sb0Var222, (s20) null, new ws3(rqVar22, null), 2, (Object) null);
                return j03.a;
            }
            vv0Var2 = (vv0) this.a;
            n32.b(obj);
            this.c.k.set(vv0Var2.w());
            o20 o20Var32 = this.d;
            qq qqVar2 = new qq(this.c, null);
            sb0 sb0Var32 = sb0.a;
            o20Var32.getClass();
            sb0Var32.getClass();
            zn.d(o20Var32, sb0Var32, (s20) null, new ws3(qqVar2, null), 2, (Object) null);
            this.c.g.set(true);
            o20 o20Var2222 = this.d;
            rq rqVar222 = new rq(this.c, null);
            sb0 sb0Var2222 = sb0.a;
            o20Var2222.getClass();
            sb0Var2222.getClass();
            zn.d(o20Var2222, sb0Var2222, (s20) null, new ws3(rqVar222, null), 2, (Object) null);
            return j03.a;
        }
        ActivityManager activityManager2 = (ActivityManager) this.a;
        n32.b(obj);
        activityManager = activityManager2;
        objB = obj;
        vv0Var = (vv0) objB;
        hr hrVar2 = this.c;
        if (!vv0Var.z()) {
            String strY = vv0Var.y();
            strY.getClass();
            boolean z = es2.f0(strY);
            hrVar2.r = z;
            ds1 ds1Var = ds1.a;
            try {
                jsonObject = (JsonObject) new Gson().fromJson(vv0Var.y(), JsonObject.class);
            } catch (Exception e) {
                rr3 rr3VarA2 = hs3.a();
                rr3VarA2.a(e);
                List list = rr3VarA2.e().s;
                String message = e.getMessage();
                if (message == null) {
                    message = e.getClass().getName();
                }
                list.add(message);
                jsonObject = null;
            }
            if (jsonObject == null) {
                o20 o20Var4 = this.d;
                pq pqVar = new pq(this.c, null);
                sb0 sb0Var4 = sb0.a;
                o20Var4.getClass();
                sb0Var4.getClass();
                zn.d(o20Var4, sb0Var4, (s20) null, new ws3(pqVar, null), 2, (Object) null);
                return j03.a;
            }
            this.c.p = true;
            int iA = vv0Var.A();
            this.c.getClass();
            if (iA < Math.max(1, Math.min(((Number) hr.a(jsonObject, "gads:max_sessions_before_flag_reset", 5, tq.a)).intValue(), 10))) {
                hr hrVar3 = this.c;
                hrVar3.getClass();
                hrVar3.j = jsonObject;
                jw0 jw0Var3 = this.c.c;
                this.a = vv0Var;
                this.b = 3;
                jw0Var3.getClass();
                objA = jw0.a(jw0Var3, this);
                if (objA != objF) {
                    qb0Var = (qb0) objA;
                    if (qb0Var != null) {
                    }
                    vv0Var2 = vv0Var;
                    this.c.k.set(vv0Var2.w());
                    o20 o20Var322 = this.d;
                    qq qqVar22 = new qq(this.c, null);
                    sb0 sb0Var322 = sb0.a;
                    o20Var322.getClass();
                    sb0Var322.getClass();
                    zn.d(o20Var322, sb0Var322, (s20) null, new ws3(qqVar22, null), 2, (Object) null);
                }
                return objF;
            }
            if (Build.VERSION.SDK_INT >= 30) {
                this.c.getClass();
                if (((Boolean) hr.a(jsonObject, "gads:use_previous_exit_reasons_for_crash_loop_detection", Boolean.TRUE, uq.a)).booleanValue()) {
                    try {
                        hr hrVar4 = this.c;
                        activityManager.getClass();
                        if (hr.a(hrVar4, activityManager, jsonObject)) {
                        }
                    } catch (Throwable th3) {
                        xs3.a("Failed to get previous app exit reasons, flags will be reset.", th3, 4);
                    }
                    return objF;
                }
            }
            hr hrVar5 = this.c;
            this.a = null;
            this.b = 2;
            if (hr.a(hrVar5, (r10) this) == objF) {
                return objF;
            }
        }
        this.c.g.set(true);
        o20 o20Var22222 = this.d;
        rq rqVar2222 = new rq(this.c, null);
        sb0 sb0Var22222 = sb0.a;
        o20Var22222.getClass();
        sb0Var22222.getClass();
        zn.d(o20Var22222, sb0Var22222, (s20) null, new ws3(rqVar2222, null), 2, (Object) null);
        return j03.a;
    }
}
