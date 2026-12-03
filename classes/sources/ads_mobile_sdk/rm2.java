package ads_mobile_sdk;

import ads_mobile_sdk.vz0;
import com.google.android.libraries.ads.mobile.sdk.common.AdRequest;
import com.google.android.libraries.ads.mobile.sdk.common.BaseRequest;
import com.google.gson.Gson;
import com.google.gson.JsonObject;
import defpackage.ja4;
import defpackage.xm3;
import defpackage.z94;
import java.util.Iterator;
import java.util.Optional;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class rm2 implements defpackage.y04 {
    public final BaseRequest a;
    public final xm3 b;
    public final k c;
    public final im2 d;
    public final v8 e;
    public final j53 f;
    public final bb2 g;
    public final Gson h;
    public final ex0 i;
    public final z94 j;
    public final Optional k;

    public rm2(BaseRequest baseRequest, xm3 xm3Var, k kVar, im2 im2Var, v8 v8Var, j53 j53Var, bb2 bb2Var, Gson gson, ex0 ex0Var, z94 z94Var, Optional optional) {
        baseRequest.getClass();
        xm3Var.getClass();
        kVar.getClass();
        im2Var.getClass();
        v8Var.getClass();
        j53Var.getClass();
        bb2Var.getClass();
        gson.getClass();
        ex0Var.getClass();
        z94Var.getClass();
        optional.getClass();
        this.a = baseRequest;
        this.b = xm3Var;
        this.c = kVar;
        this.d = im2Var;
        this.e = v8Var;
        this.f = j53Var;
        this.g = bb2Var;
        this.h = gson;
        this.i = ex0Var;
        this.j = z94Var;
        this.k = optional;
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x007f  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(ct1 ct1Var, r10 r10Var) {
        pm2 pm2Var;
        nm2 nm2Var;
        if (r10Var instanceof pm2) {
            pm2Var = (pm2) r10Var;
            int i = pm2Var.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                pm2Var.d = i - Integer.MIN_VALUE;
            } else {
                pm2Var = new pm2(this, r10Var);
            }
        }
        Object objB = pm2Var.b;
        Object objF = xz0.f();
        int i2 = pm2Var.d;
        if (i2 == 0) {
            n32.b(objB);
            im2 im2Var = this.d;
            om2 om2Var = ct1Var.b;
            pm2Var.a = this;
            pm2Var.d = 1;
            im2Var.getClass();
            objB = im2.b(im2Var, om2Var, (r10) pm2Var);
            if (objB == objF) {
                return objF;
            }
        } else {
            if (i2 != 1) {
                t72.a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            this = pm2Var.a;
            n32.b(objB);
        }
        ja4 ja4Var = (ja4) objB;
        rr3 rr3VarA = hs3.a();
        nm2 nm2Var2 = rr3VarA.a.b.f;
        if (nm2Var2 != null) {
            vz0.a aVarU = nm2Var2.u();
            aVarU.getClass();
            ld ldVar = (ld) aVarU;
            ldVar.getClass();
            ldVar.l(false);
            mm2 mm2Var = mm2.MISS_REASON_CORRUPTED;
            mm2Var.getClass();
            ldVar.j(mm2Var);
            ldVar.m(this.a());
            vz0 vz0VarB = ldVar.b();
            vz0VarB.getClass();
            nm2Var = (nm2) vz0VarB;
            if (nm2Var == null) {
                ld ldVarV = nm2.v();
                ldVarV.getClass();
                ldVarV.getClass();
                ldVarV.l(false);
                mm2 mm2Var2 = mm2.MISS_REASON_CORRUPTED;
                mm2Var2.getClass();
                ldVarV.j(mm2Var2);
                ldVarV.m(this.a());
                vz0 vz0VarB2 = ldVarV.b();
                vz0VarB2.getClass();
                nm2Var = (nm2) vz0VarB2;
            }
        }
        rr3VarA.a.b.f = nm2Var;
        if (ja4Var instanceof i01) {
            z94 z94Var = this.j;
            Throwable thB = ((i01) ja4Var).b();
            if (thB == null) {
                thB = new Exception(ja4Var.toString());
            }
            ((as3) z94Var).a("Failed to evict cached ad", thB);
        }
        return j03.a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:105:0x022d A[Catch: Exception -> 0x0280, TryCatch #0 {Exception -> 0x0280, blocks: (B:16:0x0040, B:97:0x01da, B:99:0x01e6, B:100:0x020d, B:102:0x0213, B:103:0x021f, B:110:0x0270, B:105:0x022d, B:106:0x0251, B:108:0x0257, B:109:0x0263), top: B:127:0x0040 }] */
    /* JADX WARN: Removed duplicated region for block: B:120:0x029b A[PHI: r13
      0x029b: PHI (r13v4 ads_mobile_sdk.rm2) = (r13v3 ads_mobile_sdk.rm2), (r13v26 ads_mobile_sdk.rm2) binds: [B:118:0x0298, B:14:0x0031] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:122:0x02ac A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:123:0x02ad A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:136:0x0136 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00a6  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00b0  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00b3  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00b6  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00f1  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x018b A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:96:0x01d8  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x01e6 A[Catch: Exception -> 0x0280, TryCatch #0 {Exception -> 0x0280, blocks: (B:16:0x0040, B:97:0x01da, B:99:0x01e6, B:100:0x020d, B:102:0x0213, B:103:0x021f, B:110:0x0270, B:105:0x022d, B:106:0x0251, B:108:0x0257, B:109:0x0263), top: B:127:0x0040 }] */
    /* JADX WARN: Type inference failed for: r2v0, types: [int] */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v10 */
    @Override // defpackage.y04
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(r10 r10Var) {
        qm2 qm2Var;
        ct1 ct1Var;
        rm2 rm2Var;
        Object objB;
        ct1 ct1Var2;
        Object j01Var;
        rm2 rm2Var2;
        ct1 ct1Var3;
        ac3 ac3Var;
        rm2 rm2Var3;
        ct1 ct1Var4;
        mm2 mm2Var;
        mm2 mm2Var2;
        Object objB2;
        ct1 ct1Var5;
        ec3 ec3Var;
        xm3 xm3Var;
        ec3 ec3Var2;
        nm2 nm2Var;
        nm2 nm2Var2;
        if (r10Var instanceof qm2) {
            qm2Var = (qm2) r10Var;
            int i = qm2Var.g;
            if ((i & Integer.MIN_VALUE) != 0) {
                qm2Var.g = i - Integer.MIN_VALUE;
            } else {
                qm2Var = new qm2(this, r10Var);
            }
        }
        Object objB3 = qm2Var.e;
        Object objF = xz0.f();
        ?? r2 = qm2Var.g;
        int iA = 0;
        switch (r2) {
            case 0:
                n32.b(objB3);
                BaseRequest baseRequest = this.a;
                AdRequest adRequest = baseRequest instanceof AdRequest ? (AdRequest) baseRequest : null;
                if (adRequest == null) {
                    return new m01("Expected AdRequest.", kk1.a);
                }
                String strA = this.e.a(adRequest);
                im2 im2Var = this.d;
                j53 j53Var = this.f;
                qm2Var.a = this;
                qm2Var.g = 1;
                objB3 = im2Var.b(j53Var, strA, (r10) qm2Var);
                if (objB3 != objF) {
                    ja4 ja4Var = (ja4) objB3;
                    eu euVar = !(ja4Var instanceof q01) ? (eu) ((q01) ja4Var).b : null;
                    ct1Var2 = euVar == null ? euVar.a : null;
                    if (ct1Var2 != null) {
                        rr3 rr3VarA = hs3.a();
                        nm2 nm2Var3 = rr3VarA.a.b.f;
                        if (nm2Var3 != null) {
                            vz0.a aVarU = nm2Var3.u();
                            aVarU.getClass();
                            ld ldVar = (ld) aVarU;
                            ldVar.getClass();
                            ldVar.l(false);
                            if (euVar == null || (mm2Var2 = euVar.b) == null) {
                                mm2Var2 = mm2.MISS_REASON_EMPTY;
                            }
                            mm2Var2.getClass();
                            ldVar.j(mm2Var2);
                            ldVar.m(this.a());
                            vz0 vz0VarB = ldVar.b();
                            vz0VarB.getClass();
                            nm2 nm2Var4 = (nm2) vz0VarB;
                            if (nm2Var4 == null) {
                                ld ldVarV = nm2.v();
                                ldVarV.getClass();
                                ldVarV.getClass();
                                ldVarV.l(false);
                                if (euVar == null || (mm2Var = euVar.b) == null) {
                                    mm2Var = mm2.MISS_REASON_EMPTY;
                                }
                                mm2Var.getClass();
                                ldVarV.j(mm2Var);
                                ldVarV.m(this.a());
                                vz0 vz0VarB2 = ldVarV.b();
                                vz0VarB2.getClass();
                                nm2Var4 = (nm2) vz0VarB2;
                            }
                            rr3VarA.a.b.f = nm2Var4;
                            bb2 bb2Var = this.g;
                            qm2Var.a = null;
                            qm2Var.g = 2;
                            bb2Var.getClass();
                            Object objB4 = bb2.b(bb2Var, qm2Var);
                            if (objB4 != objF) {
                                return objB4;
                            }
                        }
                    } else {
                        try {
                            JsonObject jsonObject = (JsonObject) this.h.fromJson(ct1Var2.a, JsonObject.class);
                            jsonObject.getClass();
                            ex0 ex0Var = this.i;
                            jsonObject.getClass();
                            try {
                                j01Var = new q01(new zb3(ex0Var, jsonObject, null).invoke());
                            } catch (Exception e) {
                                j01Var = new j01(e, null, null, 6);
                            }
                            if (j01Var instanceof i01) {
                                qm2Var.a = this;
                                qm2Var.b = ct1Var2;
                                qm2Var.g = 3;
                                if (this.a(ct1Var2, qm2Var) != objF) {
                                    ct1 ct1Var6 = ct1Var2;
                                    rm2Var3 = this;
                                    ct1Var4 = ct1Var6;
                                    bb2 bb2Var2 = rm2Var3.g;
                                    qm2Var.a = rm2Var3;
                                    qm2Var.b = ct1Var4;
                                    qm2Var.g = 4;
                                    bb2Var2.getClass();
                                    objB2 = bb2.b(bb2Var2, qm2Var);
                                    if (objB2 != objF) {
                                        return objB2;
                                    }
                                }
                            } else {
                                ac3 ac3Var2 = (ac3) ((q01) j01Var).b;
                                k kVar = this.c;
                                qm2Var.a = this;
                                qm2Var.b = ct1Var2;
                                qm2Var.c = ac3Var2;
                                qm2Var.g = 5;
                                if (kVar.a(ac3Var2, qm2Var) != objF) {
                                    rm2Var2 = this;
                                    ct1Var3 = ct1Var2;
                                    ac3Var = ac3Var2;
                                    try {
                                    } catch (Exception unused) {
                                        ct1Var5 = ct1Var3;
                                        ct1Var = ct1Var5;
                                        rm2Var = rm2Var2;
                                        qm2Var.a = rm2Var;
                                        qm2Var.b = null;
                                        qm2Var.c = null;
                                        qm2Var.d = null;
                                        qm2Var.g = 7;
                                        if (rm2Var.a(ct1Var, qm2Var) != objF) {
                                        }
                                        return objF;
                                    }
                                    try {
                                        hs3.a().a.b.b = ac3Var.b.h;
                                        ec3Var = new ec3(new wb3(rm2Var2.a), ac3Var, true, ct1Var3.b);
                                        xm3Var = rm2Var2.b;
                                        qm2Var.a = rm2Var2;
                                        qm2Var.b = ct1Var3;
                                        qm2Var.c = ac3Var;
                                        qm2Var.d = ec3Var;
                                        qm2Var.g = 6;
                                        if (xm3Var.a(ec3Var, (r10) qm2Var) != objF) {
                                            ct1Var5 = ct1Var3;
                                            ec3Var2 = ec3Var;
                                            rr3 rr3VarA2 = hs3.a();
                                            nm2Var = rr3VarA2.a.b.f;
                                            if (nm2Var == null) {
                                                vz0.a aVarU2 = nm2Var.u();
                                                aVarU2.getClass();
                                                ld ldVar2 = (ld) aVarU2;
                                                ldVar2.getClass();
                                                ldVar2.l(true);
                                                ldVar2.n(ct1Var5.c);
                                                ldVar2.i(ct1Var5.d);
                                                ldVar2.m(rm2Var2.a());
                                                Iterator it = ac3Var.a.iterator();
                                                int iA2 = 0;
                                                while (it.hasNext()) {
                                                    iA2 += ((i2) it.next()).a();
                                                }
                                                ldVar2.h(iA2);
                                                vz0 vz0VarB3 = ldVar2.b();
                                                vz0VarB3.getClass();
                                                nm2Var2 = (nm2) vz0VarB3;
                                                if (nm2Var2 == null) {
                                                    ld ldVarV2 = nm2.v();
                                                    ldVarV2.getClass();
                                                    ldVarV2.getClass();
                                                    ldVarV2.l(true);
                                                    ldVarV2.n(ct1Var5.c);
                                                    ldVarV2.i(ct1Var5.d);
                                                    ldVarV2.m(rm2Var2.a());
                                                    Iterator it2 = ac3Var.a.iterator();
                                                    while (it2.hasNext()) {
                                                        iA += ((i2) it2.next()).a();
                                                    }
                                                    ldVarV2.h(iA);
                                                    vz0 vz0VarB4 = ldVarV2.b();
                                                    vz0VarB4.getClass();
                                                    nm2Var2 = (nm2) vz0VarB4;
                                                }
                                            }
                                            rr3VarA2.a.b.f = nm2Var2;
                                            return new q01(ec3Var2);
                                        }
                                    } catch (Exception unused2) {
                                        ct1Var = ct1Var3;
                                        rm2Var = rm2Var2;
                                        qm2Var.a = rm2Var;
                                        qm2Var.b = null;
                                        qm2Var.c = null;
                                        qm2Var.d = null;
                                        qm2Var.g = 7;
                                        if (rm2Var.a(ct1Var, qm2Var) != objF) {
                                        }
                                        return objF;
                                    }
                                }
                            }
                        } catch (Exception unused3) {
                            rm2 rm2Var4 = ct1Var2;
                            r2 = this;
                            this = rm2Var4;
                            rm2 rm2Var5 = r2;
                            ct1Var = this;
                            rm2Var = rm2Var5;
                            qm2Var.a = rm2Var;
                            qm2Var.b = null;
                            qm2Var.c = null;
                            qm2Var.d = null;
                            qm2Var.g = 7;
                            if (rm2Var.a(ct1Var, qm2Var) != objF) {
                            }
                            return objF;
                        }
                    }
                }
                return objF;
            case 1:
                this = qm2Var.a;
                n32.b(objB3);
                ja4 ja4Var2 = (ja4) objB3;
                if (!(ja4Var2 instanceof q01)) {
                }
                if (euVar == null) {
                }
                if (ct1Var2 != null) {
                }
                return objF;
            case 2:
                n32.b(objB3);
                return objB3;
            case 3:
                ct1Var4 = qm2Var.b;
                rm2Var3 = qm2Var.a;
                n32.b(objB3);
                bb2 bb2Var22 = rm2Var3.g;
                qm2Var.a = rm2Var3;
                qm2Var.b = ct1Var4;
                qm2Var.g = 4;
                bb2Var22.getClass();
                objB2 = bb2.b(bb2Var22, qm2Var);
                if (objB2 != objF) {
                    return objF;
                }
                break;
            case 4:
                ct1 ct1Var7 = qm2Var.b;
                rm2 rm2Var6 = qm2Var.a;
                n32.b(objB3);
                return objB3;
            case 5:
                ac3 ac3Var3 = qm2Var.c;
                ct1Var = qm2Var.b;
                rm2Var2 = qm2Var.a;
                try {
                    n32.b(objB3);
                    ac3Var = ac3Var3;
                    ct1Var3 = ct1Var;
                    hs3.a().a.b.b = ac3Var.b.h;
                    ec3Var = new ec3(new wb3(rm2Var2.a), ac3Var, true, ct1Var3.b);
                    xm3Var = rm2Var2.b;
                    qm2Var.a = rm2Var2;
                    qm2Var.b = ct1Var3;
                    qm2Var.c = ac3Var;
                    qm2Var.d = ec3Var;
                    qm2Var.g = 6;
                    if (xm3Var.a(ec3Var, (r10) qm2Var) != objF) {
                    }
                } catch (Exception unused4) {
                    rm2Var = rm2Var2;
                    qm2Var.a = rm2Var;
                    qm2Var.b = null;
                    qm2Var.c = null;
                    qm2Var.d = null;
                    qm2Var.g = 7;
                    if (rm2Var.a(ct1Var, qm2Var) != objF) {
                    }
                    return objF;
                }
                return objF;
            case 6:
                ec3Var2 = qm2Var.d;
                ac3Var = qm2Var.c;
                ct1Var5 = qm2Var.b;
                rm2Var2 = qm2Var.a;
                try {
                    n32.b(objB3);
                    rr3 rr3VarA22 = hs3.a();
                    nm2Var = rr3VarA22.a.b.f;
                    if (nm2Var == null) {
                    }
                    rr3VarA22.a.b.f = nm2Var2;
                    return new q01(ec3Var2);
                } catch (Exception unused5) {
                    ct1Var = ct1Var5;
                    rm2Var = rm2Var2;
                    qm2Var.a = rm2Var;
                    qm2Var.b = null;
                    qm2Var.c = null;
                    qm2Var.d = null;
                    qm2Var.g = 7;
                    if (rm2Var.a(ct1Var, qm2Var) != objF) {
                        bb2 bb2Var3 = rm2Var.g;
                        qm2Var.a = null;
                        qm2Var.g = 8;
                        bb2Var3.getClass();
                        objB = bb2.b(bb2Var3, qm2Var);
                        if (objB == objF) {
                        }
                    }
                    return objF;
                }
            case 7:
                rm2Var = qm2Var.a;
                n32.b(objB3);
                bb2 bb2Var32 = rm2Var.g;
                qm2Var.a = null;
                qm2Var.g = 8;
                bb2Var32.getClass();
                objB = bb2.b(bb2Var32, qm2Var);
                if (objB == objF) {
                    return objB;
                }
                break;
            case 8:
                n32.b(objB3);
                return objB3;
            default:
                t72.a("call to 'resume' before 'invoke' with coroutine");
                return null;
        }
    }

    public final int a() {
        if (!this.k.isPresent()) {
            return 1;
        }
        Object obj = this.k.get();
        obj.getClass();
        return ((Number) obj).intValue();
    }
}
