package com.fyber.inneractive.sdk.ignite;

import android.content.ComponentName;
import android.content.Context;
import android.os.Bundle;
import android.os.IBinder;
import android.text.TextUtils;
import com.digitalturbine.ignite.cl.aidl.IIgniteServiceAPI;
import com.fyber.inneractive.sdk.config.IAConfigManager;
import com.fyber.inneractive.sdk.external.InneractiveAdManager;
import com.fyber.inneractive.sdk.network.a1;
import com.fyber.inneractive.sdk.util.IAlog;
import defpackage.qd3;
import defpackage.rd3;
import defpackage.tj;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.TimeUnit;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class j implements qd3, tj {
    public Context a;
    public IIgniteServiceAPI b;
    public long k;
    public String l;
    public d m;
    public com.fyber.inneractive.sdk.config.global.r o;
    public q p;
    public k q;
    public final Bundle c = new Bundle();
    public boolean e = false;
    public boolean f = false;
    public final CopyOnWriteArrayList g = new CopyOnWriteArrayList();
    public final ConcurrentHashMap h = new ConcurrentHashMap();
    public boolean i = false;
    public boolean j = false;
    public final CopyOnWriteArrayList n = new CopyOnWriteArrayList();
    public final n d = new n(new g(this));

    public final void a(String str, i iVar) throws JSONException {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        if (!o() || f() || this.b == null) {
            Iterator it = this.g.iterator();
            while (it.hasNext()) {
                x xVar = (x) it.next();
                if (xVar != null) {
                    xVar.a((String) null, f() ? o.SESSION_EXPIRED.a() : o.NOT_CONNECTED.a(), (String) null);
                }
            }
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject();
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("packageName", str);
            jSONObject.put("data", jSONObject2);
            this.c.putInt("sdkFlowTypeKey", 1);
            n();
            IAlog.a("%sStarting install timeout with %d", "IgniteAdapter: ", Long.valueOf(this.k));
            d dVar = new d(this);
            this.m = dVar;
            com.fyber.inneractive.sdk.util.r.b.postDelayed(dVar, this.k);
            IIgniteServiceAPI iIgniteServiceAPI = this.b;
            String string = jSONObject.toString();
            Bundle bundle = this.c;
            Bundle bundle2 = new Bundle();
            n nVar = this.d;
            c cVar = new c(this, iVar);
            nVar.getClass();
            iIgniteServiceAPI.install(string, bundle, bundle2, new y((g) nVar.a, cVar));
        } catch (Exception unused) {
            IAlog.a("%sFailed to install app", "IgniteAdapter: ");
        }
    }

    public final void d(String str) {
        for (s sVar : this.h.values()) {
            if (sVar.b.equals(str)) {
                this.h.remove(sVar.a);
            }
        }
    }

    public final boolean f() {
        q qVar = this.p;
        return qVar == null || qVar.a.f();
    }

    public final byte[] m() {
        String str;
        Context context;
        try {
            u uVarNewBuilder = IgniteRequestOuterClass$IgniteRequest.newBuilder();
            String str2 = IAConfigManager.Q.c;
            uVarNewBuilder.c();
            ((IgniteRequestOuterClass$IgniteRequest) uVarNewBuilder.b).setAppId(str2);
            String packageName = com.fyber.inneractive.sdk.util.o.a.getPackageName();
            uVarNewBuilder.c();
            ((IgniteRequestOuterClass$IgniteRequest) uVarNewBuilder.b).setBundle(packageName);
            String version = InneractiveAdManager.getVersion();
            uVarNewBuilder.c();
            ((IgniteRequestOuterClass$IgniteRequest) uVarNewBuilder.b).setSdkVersion(version);
            String str3 = this.l;
            uVarNewBuilder.c();
            ((IgniteRequestOuterClass$IgniteRequest) uVarNewBuilder.b).setIgnitePackageName(str3);
            if (TextUtils.isEmpty(this.l) || (context = this.a) == null) {
                str = null;
            } else {
                try {
                    str = context.getPackageManager().getPackageInfo(this.l, 0).versionName;
                } catch (Exception unused) {
                    IAlog.a("Failed to resolve ignite version", new Object[0]);
                }
            }
            uVarNewBuilder.c();
            ((IgniteRequestOuterClass$IgniteRequest) uVarNewBuilder.b).setIgniteVersionName(str);
            String strA = com.fyber.inneractive.sdk.util.o.a(this.a);
            uVarNewBuilder.c();
            ((IgniteRequestOuterClass$IgniteRequest) uVarNewBuilder.b).setAppSignature(strA);
            return ((IgniteRequestOuterClass$IgniteRequest) uVarNewBuilder.a()).toByteArray();
        } catch (Throwable unused2) {
            IAlog.a("Failed to build ignite request", new Object[0]);
            return null;
        }
    }

    public final void n() {
        d dVar = this.m;
        if (dVar != null) {
            com.fyber.inneractive.sdk.util.r.b.removeCallbacks(dVar);
            this.m = null;
        }
    }

    public final boolean o() {
        q qVar = this.p;
        return qVar != null && qVar.isConnected() && this.p.isAuthenticated();
    }

    @Override // defpackage.qd3
    public final void onCredentialsRequestFailed(String str) {
        q qVar = this.p;
        if (qVar != null) {
            qVar.onCredentialsRequestFailed(str);
        }
    }

    @Override // defpackage.qd3
    public final void onCredentialsRequestSuccess(String str, String str2) {
        q qVar = this.p;
        if (qVar != null) {
            qVar.onCredentialsRequestSuccess(str, str2);
        }
    }

    @Override // defpackage.tj
    public final void onIgniteServiceAuthenticated(String str) {
        this.c.putString("clientToken", str);
        IAlog.a("IgniteAdapter: onIgniteServiceAuthenticated", new Object[0]);
        k kVar = this.q;
        if (kVar != null) {
            if (kVar.d == null) {
                com.fyber.inneractive.sdk.util.r.a.execute(new e(kVar));
            }
            if (kVar.e == null) {
                com.fyber.inneractive.sdk.util.r.a.execute(new f(kVar));
            }
        }
        a(true, (String) null);
    }

    @Override // defpackage.tj
    public final void onIgniteServiceAuthenticationFailed(String str) throws JSONException {
        this.b = null;
        a(o.FAILED_TO_AUTHENTICATE, str);
        IAlog.a("IgniteAdapter: onIgniteServiceAuthenticationFailed : error : %s", str);
        a(false, str);
    }

    @Override // defpackage.tj
    public final void onIgniteServiceConnected(ComponentName componentName, IBinder iBinder) {
        IAlog.a("IgniteAdapter: onIgniteServiceConnected", new Object[0]);
        this.l = componentName.getPackageName();
        this.b = IIgniteServiceAPI.Stub.asInterface(iBinder);
        if (this.j) {
            q qVar = this.p;
            if (qVar != null) {
                qVar.authenticate();
                return;
            }
            return;
        }
        this.j = true;
        byte[] bArrM = m();
        if (bArrM != null) {
            IAConfigManager.Q.s.a(new a1(new b(this), bArrM, this.o));
        }
    }

    @Override // defpackage.tj
    public final void onIgniteServiceConnectionFailed(String str) throws JSONException {
        IAlog.a("IgniteAdapter: onIgniteServiceConnectionFailed : error : %s", str);
        this.h.clear();
        a(o.FAILED_TO_BIND_SERVICE, str);
    }

    @Override // defpackage.tj
    public final void onOdtUnsupported() {
        q qVar;
        IAlog.f("%s: onOdtUnsupported : unsupported ignite version", "IgniteAdapter: ");
        if (this.f || (qVar = this.p) == null) {
            return;
        }
        qVar.destroy();
        this.p = null;
    }

    public final boolean p() {
        IIgniteServiceAPI iIgniteServiceAPI;
        q qVar = this.p;
        return qVar != null && qVar.isConnected() && (iIgniteServiceAPI = this.b) != null && iIgniteServiceAPI.asBinder().isBinderAlive();
    }

    public final void a(o oVar, String str) throws JSONException {
        if (this.i) {
            return;
        }
        this.i = true;
        com.fyber.inneractive.sdk.network.t tVar = com.fyber.inneractive.sdk.network.t.IGNITE_FLOW_FAILED_TO_START;
        com.fyber.inneractive.sdk.network.w wVar = new com.fyber.inneractive.sdk.network.w((com.fyber.inneractive.sdk.response.e) null);
        wVar.b = tVar;
        wVar.a = null;
        wVar.d = null;
        JSONObject jSONObject = new JSONObject();
        String strA = oVar.a();
        try {
            jSONObject.put("error_code", strA);
        } catch (Exception unused) {
            IAlog.f("Got exception adding param to json object: %s, %s", "error_code", strA);
        }
        if (!TextUtils.isEmpty(str)) {
            try {
                jSONObject.put("message", str);
            } catch (Exception unused2) {
                IAlog.f("Got exception adding param to json object: %s, %s", "message", str);
            }
        }
        wVar.f.put(jSONObject);
        wVar.a((String) null);
    }

    public final void a(rd3 rd3Var) {
        IAlog.a("IgniteAdapter : reconnectIgnite : with callback : " + rd3Var, new Object[0]);
        if (this.p == null) {
            if (rd3Var != null) {
                rd3Var.a("IgniteManager not initialized");
            }
        } else {
            if (rd3Var != null) {
                this.n.add(rd3Var);
            }
            this.p.authenticate();
        }
    }

    public final void a(com.fyber.inneractive.sdk.config.global.r rVar) {
        j jVar;
        this.o = rVar;
        if (TextUtils.isEmpty(this.l)) {
            return;
        }
        IAlog.a("%sIgnite installed will init IgniteManager", "IgniteAdapter: ");
        com.fyber.inneractive.sdk.config.global.features.j jVar2 = (com.fyber.inneractive.sdk.config.global.features.j) rVar.a(com.fyber.inneractive.sdk.config.global.features.j.class);
        IAlog.a("%sinitializing ignite features", "IgniteAdapter: ");
        Boolean boolC = jVar2.c("odt");
        this.e = boolC != null ? boolC.booleanValue() : false;
        Boolean boolC2 = jVar2.c("flow");
        this.f = boolC2 != null ? boolC2.booleanValue() : false;
        Boolean boolC3 = jVar2.c("updates");
        boolean zBooleanValue = boolC3 != null ? boolC3.booleanValue() : false;
        Context context = this.a;
        if (context != null) {
            boolean z = this.e;
            if (z || this.f) {
                if (this.p == null) {
                    this.j = false;
                    jVar = this;
                    q qVar = new q(context, new p(), new com.fyber.inneractive.sdk.ignite.events.wrappers.a(), z, this.f, zBooleanValue, jVar);
                    jVar.p = qVar;
                    qVar.authenticate();
                } else {
                    jVar = this;
                }
                jVar.k = TimeUnit.SECONDS.toMillis(IAConfigManager.Q.w.a.b.a("igniteInstallTimeOutInSeconds", 15, 1));
            }
        }
    }

    public final void a(boolean z, String str) {
        ArrayList arrayList = new ArrayList(this.n);
        if (arrayList.isEmpty()) {
            return;
        }
        this.n.removeAll(arrayList);
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            rd3 rd3Var = (rd3) obj;
            if (z) {
                try {
                    rd3Var.a();
                } catch (Exception e) {
                    IAlog.f("%sreconnect listener threw while being notified: %s", "IgniteAdapter: ", e);
                }
            } else {
                rd3Var.a(str);
            }
        }
    }
}
