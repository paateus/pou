package com.fyber.inneractive.sdk.util;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import com.fyber.inneractive.sdk.config.IAConfigManager;
import java.lang.ref.WeakReference;
import org.json.JSONArray;
import org.json.JSONObject;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class e1 extends Handler {
    public final WeakReference a;

    public e1(Looper looper, com.fyber.inneractive.sdk.network.f fVar) {
        super(looper);
        this.a = new WeakReference(fVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v20, types: [org.json.JSONObject] */
    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        String string;
        String strA;
        super.handleMessage(message);
        f1 f1Var = (f1) v.a(this.a);
        if (f1Var != null) {
            com.fyber.inneractive.sdk.network.f fVar = (com.fyber.inneractive.sdk.network.f) f1Var;
            int i = message.what;
            if (i == 12312329 || i == 20150330) {
                if (fVar.f && fVar.a.size() > 0) {
                    while (true) {
                        string = null;
                        if (fVar.a.size() <= 0) {
                            break;
                        }
                        try {
                            string = (JSONObject) fVar.a.poll();
                        } catch (Throwable unused) {
                        }
                        if (string != null) {
                            fVar.b.put(string);
                        }
                    }
                    if (fVar.b.length() > 0) {
                        JSONArray jSONArray = fVar.b;
                        int i2 = com.fyber.inneractive.sdk.config.n.a;
                        String property = System.getProperty("ia.testEnvironmentConfiguration.name");
                        if (TextUtils.isEmpty(property)) {
                            strA = "https://" + IAConfigManager.Q.j.f;
                        } else {
                            strA = com.fyber.inneractive.sdk.config.a.a(property, "Event");
                        }
                        long jCurrentTimeMillis = System.currentTimeMillis();
                        try {
                            string = jSONArray.toString();
                        } catch (Throwable unused2) {
                        }
                        if (string != null) {
                            IAConfigManager.Q.s.a(new com.fyber.inneractive.sdk.network.x0(new com.fyber.inneractive.sdk.network.e(strA, jSONArray, jCurrentTimeMillis), strA, string));
                        }
                        fVar.b = new JSONArray();
                    }
                }
                e1 e1Var = fVar.d;
                if (e1Var != null) {
                    e1Var.removeMessages(12312329);
                    long j = fVar.e * 1000;
                    e1 e1Var2 = fVar.d;
                    if (e1Var2 != null) {
                        e1Var2.post(new com.fyber.inneractive.sdk.network.c(fVar, 12312329, j));
                    }
                }
            }
        }
    }
}
