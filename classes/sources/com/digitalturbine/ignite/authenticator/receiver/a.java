package com.digitalturbine.ignite.authenticator.receiver;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import defpackage.fq3;
import defpackage.sd3;
import defpackage.tf3;
import defpackage.ui3;
import defpackage.wf3;
import defpackage.zj3;
import org.json.JSONArray;
import org.json.JSONException;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class a extends BroadcastReceiver {
    public wf3 a;
    public boolean b = false;

    public a(wf3 wf3Var) {
        this.a = wf3Var;
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        wf3 wf3Var;
        if ("com.dt.ignite.service.action.PROPERTY_CHANGED".equals(intent.getAction())) {
            sd3.a("%s : broadcast received", "PropertyChangeReceiver");
            String stringExtra = intent.getStringExtra("PROPERTIES_CHANGED");
            if (stringExtra == null || (wf3Var = this.a) == null) {
                return;
            }
            ui3 ui3Var = (ui3) wf3Var;
            try {
                JSONArray jSONArray = new JSONArray(stringExtra);
                for (int i = 0; i < jSONArray.length(); i++) {
                    if ("DTID".equalsIgnoreCase(jSONArray.getString(i))) {
                        sd3.a("%s : onPropertiesChanged", "OneDTPropertyWatchdog");
                        if (!ui3Var.c.c()) {
                            fq3 fq3Var = ui3Var.d;
                            if (fq3Var != null) {
                                fq3Var.m();
                                return;
                            }
                            return;
                        }
                        sd3.a("%s : onPropertiesChanged: will reconnect", "OneDTPropertyWatchdog");
                        fq3 fq3Var2 = ui3Var.d;
                        if (fq3Var2 != null) {
                            sd3.a("%s : one dt refresh required", "OneDTAuthenticator");
                            fq3Var2.k.set(true);
                        }
                        ui3Var.c.l();
                        return;
                    }
                }
            } catch (JSONException e) {
                tf3.a(zj3.ONE_DT_BROADCAST_ERROR, e);
            }
        }
    }
}
