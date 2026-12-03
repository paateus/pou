package com.google.android.libraries.ads.mobile.sdk.internal.offline;

import ads_mobile_sdk.ac2;
import ads_mobile_sdk.cc2;
import ads_mobile_sdk.ic2;
import ads_mobile_sdk.ja1;
import ads_mobile_sdk.k70;
import ads_mobile_sdk.nj0;
import ads_mobile_sdk.sz;
import ads_mobile_sdk.vf0;
import ads_mobile_sdk.xb2;
import ads_mobile_sdk.yb2;
import ads_mobile_sdk.zz0;
import android.content.Context;
import androidx.work.ListenableWorker;
import androidx.work.Worker;
import androidx.work.WorkerParameters;
import com.google.android.libraries.ads.mobile.sdk.initialization.InitializationConfig;
import defpackage.ec3;
import defpackage.w80;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class OfflinePingSender extends Worker {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OfflinePingSender(Context context, WorkerParameters workerParameters) {
        super(context, workerParameters);
        context.getClass();
        workerParameters.getClass();
    }

    @Override // androidx.work.Worker
    public final ListenableWorker.a a() {
        try {
            ec3.a.getClass();
            ac2 ac2Var = (ac2) ((vf0) zz0.a()).s1.get();
            ac2Var.getClass();
            zn.d(ac2Var.a, (a20) null, (s20) null, new xb2(ac2Var, new yb2(ac2Var, null), null), 3, (Object) null);
        } catch (Exception unused) {
            int iH = getInputData().h("OFFLINE_DATABASE_VERSION", 1);
            long j = getInputData().j("HTTP_CLIENT_TIMEOUT", 20L);
            String strK = getInputData().k("USER_AGENT");
            if (strK == null) {
                ListenableWorker.a aVarA = ListenableWorker.a.a();
                aVarA.getClass();
                return aVarA;
            }
            InitializationConfig initializationConfigA = new InitializationConfig.Builder("offline-ping-sender").a();
            ja1 ja1Var = new ja1();
            ja1Var.a = initializationConfigA;
            sz szVar = new sz(ja1Var);
            o20 o20VarA = p20.a(fd0.b(szVar.d));
            ic2 ic2Var = new ic2(strK);
            a aVar = s80.b;
            u80.t(j, w80.d);
            Context applicationContext = getApplicationContext();
            dd0 dd0VarB = fd0.b(szVar.d);
            applicationContext.getClass();
            cc2 cc2Var = new cc2(new k70(o20VarA, dd0VarB, null, szVar, ic2Var, applicationContext, null, null, null));
            Context applicationContext2 = getApplicationContext();
            applicationContext2.getClass();
            applicationContext2.getClass();
            ac2 ac2Var2 = (ac2) new nj0(applicationContext2, Integer.valueOf(iH), Long.valueOf(j), ic2Var, cc2Var, o20VarA).g.get();
            ac2Var2.getClass();
            zn.d(ac2Var2.a, (a20) null, (s20) null, new xb2(ac2Var2, new yb2(ac2Var2, null), null), 3, (Object) null);
        }
        ListenableWorker.a aVarC = ListenableWorker.a.c();
        aVarC.getClass();
        return aVarC;
    }
}
