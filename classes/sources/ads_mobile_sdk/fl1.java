package ads_mobile_sdk;

import com.google.gson.JsonObject;
import defpackage.bn3;
import defpackage.ja4;
import defpackage.la4;
import defpackage.ng1;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.CancellationException;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class fl1 implements bn3 {
    public r31 a;
    public final o20 b;
    public final o20 c;
    public final g83 d;
    public final ex0 e;
    public final boolean f;
    public final ng1 g;
    public boolean h;
    public int i;

    public fl1(r31 r31Var, o20 o20Var, o20 o20Var2, g83 g83Var, ex0 ex0Var, boolean z) {
        o20Var.getClass();
        o20Var2.getClass();
        g83Var.getClass();
        ex0Var.getClass();
        this.a = r31Var;
        this.b = o20Var;
        this.c = o20Var2;
        this.d = g83Var;
        this.e = ex0Var;
        this.f = z;
        this.g = tg1.b(false, 1, (Object) null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:115:0x01aa A[Catch: all -> 0x0184, TRY_LEAVE, TryCatch #2 {all -> 0x0184, blocks: (B:93:0x0171, B:95:0x0178, B:97:0x017c, B:99:0x0180, B:102:0x0187, B:104:0x018b, B:106:0x018f, B:108:0x0193, B:109:0x0194, B:110:0x0199, B:111:0x019a, B:112:0x01a1, B:113:0x01a2, B:114:0x01a9, B:115:0x01aa), top: B:124:0x0171 }] */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00bd  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00c6 A[Catch: all -> 0x004e, TRY_LEAVE, TryCatch #6 {all -> 0x004e, blocks: (B:20:0x004a, B:33:0x00b9, B:37:0x00c0, B:38:0x00c2, B:40:0x00c6), top: B:130:0x004a }] */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00dc A[Catch: all -> 0x00e8, TryCatch #3 {all -> 0x00e8, blocks: (B:46:0x00d5, B:48:0x00dc, B:50:0x00e0, B:52:0x00e4, B:55:0x00eb, B:57:0x00ef, B:59:0x00f3, B:61:0x00f7, B:62:0x00f8, B:63:0x00fd, B:64:0x00fe, B:65:0x0105, B:66:0x0106, B:67:0x010d, B:68:0x010e), top: B:125:0x00d5 }] */
    /* JADX WARN: Removed duplicated region for block: B:68:0x010e A[Catch: all -> 0x00e8, TRY_LEAVE, TryCatch #3 {all -> 0x00e8, blocks: (B:46:0x00d5, B:48:0x00dc, B:50:0x00e0, B:52:0x00e4, B:55:0x00eb, B:57:0x00ef, B:59:0x00f3, B:61:0x00f7, B:62:0x00f8, B:63:0x00fd, B:64:0x00fe, B:65:0x0105, B:66:0x0106, B:67:0x010d, B:68:0x010e), top: B:125:0x00d5 }] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x001d  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0159  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0162 A[Catch: all -> 0x003d, TRY_LEAVE, TryCatch #5 {all -> 0x003d, blocks: (B:13:0x0038, B:80:0x0155, B:84:0x015c, B:85:0x015e, B:87:0x0162), top: B:128:0x0038 }] */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0178 A[Catch: all -> 0x0184, TryCatch #2 {all -> 0x0184, blocks: (B:93:0x0171, B:95:0x0178, B:97:0x017c, B:99:0x0180, B:102:0x0187, B:104:0x018b, B:106:0x018f, B:108:0x0193, B:109:0x0194, B:110:0x0199, B:111:0x019a, B:112:0x01a1, B:113:0x01a2, B:114:0x01a9, B:115:0x01aa), top: B:124:0x0171 }] */
    /* JADX WARN: Type inference failed for: r2v15 */
    /* JADX WARN: Type inference failed for: r2v16 */
    /* JADX WARN: Type inference failed for: r2v33, types: [ads_mobile_sdk.rr3] */
    /* JADX WARN: Type inference failed for: r2v37 */
    /* JADX WARN: Type inference failed for: r2v38 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Object a(fl1 fl1Var, String str, String str2, UUID uuid, r10 r10Var) {
        yk1 yk1Var;
        rr3 rr3VarA;
        rr3 rr3Var;
        rr3 rr3Var2;
        tu2 tu2VarA;
        rr3 rr3Var3;
        rr3 rr3Var4;
        rr3 rr3Var5;
        ?? r2;
        Object obj;
        Object obj2;
        if (r10Var instanceof yk1) {
            yk1Var = (yk1) r10Var;
            int i = yk1Var.e;
            if ((i & Integer.MIN_VALUE) != 0) {
                yk1Var.e = i - Integer.MIN_VALUE;
            } else {
                yk1Var = new yk1(fl1Var, r10Var);
            }
        }
        Object obj3 = yk1Var.c;
        Object objF = xz0.f();
        int i2 = yk1Var.e;
        if (i2 == 0) {
            n32.b(obj3);
            g83 g83Var = fl1Var.d;
            s11 s11Var = s11.CUI_NAME_WEBVIEW_CALL_JS;
            List listL = tv.l();
            ks3 ks3Var = new ks3(new n03(), new tn1(), new m33(), new zb());
            if (hs3.b().a == null) {
                tu2VarA = g83.a(g83Var, s11Var, listL, ks3Var);
                try {
                    uj2 uj2VarE = hs3.a().e();
                    x1 x1VarV = cs1.v();
                    x1VarV.getClass();
                    x1VarV.getClass();
                    str.getClass();
                    x1VarV.h(str);
                    vz0 vz0VarB = x1VarV.b();
                    vz0VarB.getClass();
                    uj2VarE.y = (cs1) vz0VarB;
                    r31 r31Var = fl1Var.a;
                    if (r31Var == null) {
                        rr3Var3 = tu2VarA;
                        rr3Var4 = rr3Var3;
                        obj = u01.c;
                        r2 = rr3Var4;
                        if (obj instanceof i01) {
                        }
                        fu.a(rr3Var3, (Throwable) null);
                        return obj;
                    }
                    yk1Var.a = tu2VarA;
                    yk1Var.b = tu2VarA;
                    yk1Var.e = 1;
                    Object objB = r31Var.b(str, str2, uuid, yk1Var);
                    if (objB != objF) {
                        rr3Var3 = tu2VarA;
                        rr3Var5 = rr3Var3;
                        obj3 = objB;
                        obj = (ja4) obj3;
                        r2 = rr3Var5;
                        if (obj == null) {
                        }
                        if (obj instanceof i01) {
                        }
                        fu.a(rr3Var3, (Throwable) null);
                        return obj;
                    }
                } catch (Throwable th) {
                    th = th;
                    rr3Var3 = tu2VarA;
                    tu2VarA.b(th);
                    if (!(th instanceof la4)) {
                        throw th;
                    }
                    if (!(th instanceof dw2) && !(th instanceof CancellationException)) {
                        tu2VarA.a(th);
                    }
                    if (th instanceof dw2) {
                        throw new i21((dw2) th);
                    }
                    if (th instanceof CancellationException) {
                        throw new wz0(th);
                    }
                    if (th instanceof w01) {
                        throw th;
                    }
                    throw new b01(th);
                }
            } else {
                rr3VarA = hs3.a(s11Var, tv.l(), true);
                try {
                    uj2 uj2VarE2 = hs3.a().e();
                    x1 x1VarV2 = cs1.v();
                    x1VarV2.getClass();
                    x1VarV2.getClass();
                    str.getClass();
                    x1VarV2.h(str);
                    vz0 vz0VarB2 = x1VarV2.b();
                    vz0VarB2.getClass();
                    uj2VarE2.y = (cs1) vz0VarB2;
                    r31 r31Var2 = fl1Var.a;
                    if (r31Var2 == null) {
                        rr3Var = rr3VarA;
                        rr3Var2 = rr3Var;
                        obj2 = u01.c;
                        if (obj2 instanceof i01) {
                        }
                        fu.a(rr3Var, (Throwable) null);
                        return obj2;
                    }
                    yk1Var.a = rr3VarA;
                    yk1Var.b = rr3VarA;
                    yk1Var.e = 2;
                    Object objB2 = r31Var2.b(str, str2, uuid, yk1Var);
                    if (objB2 != objF) {
                        rr3Var = rr3VarA;
                        rr3Var2 = rr3Var;
                        obj3 = objB2;
                        obj2 = (ja4) obj3;
                        if (obj2 == null) {
                        }
                        if (obj2 instanceof i01) {
                        }
                        fu.a(rr3Var, (Throwable) null);
                        return obj2;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    rr3Var = rr3VarA;
                    rr3VarA.b(th);
                    if (!(th instanceof la4)) {
                    }
                }
            }
            return objF;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                t72.a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            rr3Var = yk1Var.b;
            rr3Var2 = yk1Var.a;
            try {
                n32.b(obj3);
                obj2 = (ja4) obj3;
                if (obj2 == null) {
                    obj2 = u01.c;
                }
                if (obj2 instanceof i01) {
                    xs3.a((i01) obj2, false);
                }
                fu.a(rr3Var, (Throwable) null);
                return obj2;
            } catch (Throwable th3) {
                th = th3;
                rr3VarA = rr3Var2;
                try {
                    rr3VarA.b(th);
                    if (!(th instanceof la4)) {
                        throw th;
                    }
                    if (!(th instanceof dw2) && !(th instanceof CancellationException)) {
                        rr3VarA.a(th);
                    }
                    if (th instanceof dw2) {
                        throw new i21((dw2) th);
                    }
                    if (th instanceof CancellationException) {
                        throw new wz0(th);
                    }
                    if (th instanceof w01) {
                        throw th;
                    }
                    throw new b01(th);
                } finally {
                    try {
                        throw th;
                    } finally {
                    }
                }
            }
        }
        rr3Var3 = yk1Var.b;
        r2 = yk1Var.a;
        try {
            n32.b(obj3);
            rr3Var5 = r2;
            obj = (ja4) obj3;
            r2 = rr3Var5;
            if (obj == null) {
                rr3Var4 = rr3Var5;
                obj = u01.c;
                r2 = rr3Var4;
            }
            if (obj instanceof i01) {
                xs3.a((i01) obj, false);
            }
            fu.a(rr3Var3, (Throwable) null);
            return obj;
        } catch (Throwable th4) {
            th = th4;
            tu2VarA = r2;
            try {
                tu2VarA.b(th);
                if (!(th instanceof la4)) {
                }
            } finally {
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x0063, code lost:
    
        if (r6.e(r0) == r1) goto L22;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(r10 r10Var) {
        zk1 zk1Var;
        ng1 ng1Var;
        if (r10Var instanceof zk1) {
            zk1Var = (zk1) r10Var;
            int i = zk1Var.e;
            if ((i & Integer.MIN_VALUE) != 0) {
                zk1Var.e = i - Integer.MIN_VALUE;
            } else {
                zk1Var = new zk1(this, r10Var);
            }
        }
        Object obj = zk1Var.c;
        Object objF = xz0.f();
        int i2 = zk1Var.e;
        try {
            if (i2 == 0) {
                n32.b(obj);
                ng1Var = this.g;
                zk1Var.a = this;
                zk1Var.b = ng1Var;
                zk1Var.e = 1;
                if (ng1Var.c(null, zk1Var) != objF) {
                }
                return objF;
            }
            if (i2 != 1) {
                if (i2 == 2) {
                    n32.b(obj);
                    return j03.a;
                }
                t72.a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ng1 ng1Var2 = zk1Var.b;
            fl1 fl1Var = zk1Var.a;
            n32.b(obj);
            ng1Var = ng1Var2;
            this = fl1Var;
            this.i--;
            j03 j03Var = j03.a;
            ng1Var.b(null);
            zk1Var.a = null;
            zk1Var.b = null;
            zk1Var.e = 2;
        } catch (Throwable th) {
            ng1Var.b(null);
            throw th;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x0060, code lost:
    
        if (r6.e(r0) == r1) goto L22;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(r10 r10Var) {
        al1 al1Var;
        ng1 ng1Var;
        if (r10Var instanceof al1) {
            al1Var = (al1) r10Var;
            int i = al1Var.e;
            if ((i & Integer.MIN_VALUE) != 0) {
                al1Var.e = i - Integer.MIN_VALUE;
            } else {
                al1Var = new al1(this, r10Var);
            }
        }
        Object obj = al1Var.c;
        Object objF = xz0.f();
        int i2 = al1Var.e;
        try {
            if (i2 == 0) {
                n32.b(obj);
                ng1Var = this.g;
                al1Var.a = this;
                al1Var.b = ng1Var;
                al1Var.e = 1;
                if (ng1Var.c(null, al1Var) != objF) {
                }
                return objF;
            }
            if (i2 != 1) {
                if (i2 == 2) {
                    n32.b(obj);
                    return j03.a;
                }
                t72.a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ng1 ng1Var2 = al1Var.b;
            fl1 fl1Var = al1Var.a;
            n32.b(obj);
            ng1Var = ng1Var2;
            this = fl1Var;
            this.h = true;
            j03 j03Var = j03.a;
            ng1Var.b(null);
            al1Var.a = null;
            al1Var.b = null;
            al1Var.e = 2;
        } catch (Throwable th) {
            ng1Var.b(null);
            throw th;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object d(r10 r10Var) {
        bl1 bl1Var;
        ng1 ng1Var;
        if (r10Var instanceof bl1) {
            bl1Var = (bl1) r10Var;
            int i = bl1Var.e;
            if ((i & Integer.MIN_VALUE) != 0) {
                bl1Var.e = i - Integer.MIN_VALUE;
            } else {
                bl1Var = new bl1(this, r10Var);
            }
        }
        Object obj = bl1Var.c;
        Object objF = xz0.f();
        int i2 = bl1Var.e;
        if (i2 == 0) {
            n32.b(obj);
            ng1Var = this.g;
            bl1Var.a = this;
            bl1Var.b = ng1Var;
            bl1Var.e = 1;
            if (ng1Var.c(null, bl1Var) == objF) {
                return objF;
            }
        } else {
            if (i2 != 1) {
                t72.a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ng1 ng1Var2 = bl1Var.b;
            fl1 fl1Var = bl1Var.a;
            n32.b(obj);
            ng1Var = ng1Var2;
            this = fl1Var;
        }
        try {
            this.i++;
            return j03.a;
        } finally {
            ng1Var.b(null);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object e(r10 r10Var) {
        cl1 cl1Var;
        ng1 ng1Var;
        if (r10Var instanceof cl1) {
            cl1Var = (cl1) r10Var;
            int i = cl1Var.e;
            if ((i & Integer.MIN_VALUE) != 0) {
                cl1Var.e = i - Integer.MIN_VALUE;
            } else {
                cl1Var = new cl1(this, r10Var);
            }
        }
        Object obj = cl1Var.c;
        Object objF = xz0.f();
        int i2 = cl1Var.e;
        if (i2 == 0) {
            n32.b(obj);
            ng1Var = this.g;
            cl1Var.a = this;
            cl1Var.b = ng1Var;
            cl1Var.e = 1;
            if (ng1Var.c(null, cl1Var) == objF) {
                return objF;
            }
        } else {
            if (i2 != 1) {
                t72.a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ng1 ng1Var2 = cl1Var.b;
            fl1 fl1Var = cl1Var.a;
            n32.b(obj);
            ng1Var = ng1Var2;
            this = fl1Var;
        }
        try {
            if (this.h && this.i <= 0) {
                zn.d(this.c, (a20) null, (s20) null, new dl1(this, null), 3, (Object) null);
            }
            j03 j03Var = j03.a;
            ng1Var.b(null);
            return j03Var;
        } catch (Throwable th) {
            ng1Var.b(null);
            throw th;
        }
    }

    @Override // defpackage.bn3
    public final Object a(String str, String str2, r10 r10Var) {
        UUID uuidRandomUUID = UUID.randomUUID();
        uuidRandomUUID.getClass();
        return a(this, str, str2, uuidRandomUUID, r10Var);
    }

    @Override // defpackage.bn3
    public final Object a(JsonObject jsonObject, String str, r10 r10Var) {
        r31 r31Var = this.a;
        if (r31Var == null) {
            return j03.a;
        }
        Object objA = r31Var.a(jsonObject, str, r10Var);
        return objA == xz0.f() ? objA : j03.a;
    }
}
