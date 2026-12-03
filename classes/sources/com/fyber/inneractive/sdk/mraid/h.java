package com.fyber.inneractive.sdk.mraid;

import android.app.Activity;
import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import com.fyber.inneractive.sdk.util.IAlog;
import com.fyber.inneractive.sdk.util.h1;
import com.fyber.inneractive.sdk.web.h0;
import com.fyber.inneractive.sdk.web.w0;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class h extends e {
    public h(LinkedHashMap linkedHashMap, h0 h0Var, h1 h1Var) {
        super(linkedHashMap, h0Var, h1Var);
    }

    @Override // com.fyber.inneractive.sdk.mraid.f
    public final void a() {
        h0 h0Var = this.c;
        Map map = this.b;
        Context contextA = com.fyber.inneractive.sdk.util.o.a(h0Var.b);
        try {
            HashMap mapA = h0Var.a(map);
            Intent type = new Intent("android.intent.action.INSERT").setType("vnd.android.cursor.item/event");
            for (String str : mapA.keySet()) {
                Object obj = mapA.get(str);
                if (obj instanceof Long) {
                    type.putExtra(str, ((Long) obj).longValue());
                } else if (obj instanceof Integer) {
                    type.putExtra(str, ((Integer) obj).intValue());
                } else {
                    type.putExtra(str, (String) obj);
                }
            }
            if (!(contextA instanceof Activity)) {
                type.setFlags(268435456);
            }
            contextA.startActivity(type);
            w0 w0Var = h0Var.g;
            if (w0Var != null) {
                ((com.fyber.inneractive.sdk.web.a0) w0Var).e();
            }
        } catch (ActivityNotFoundException unused) {
            IAlog.a("There is no calendar app installed!", new Object[0]);
            h0Var.a(k.CREATE_CALENDAR_EVENT, "Action is unsupported on this device - no calendar app installed");
        } catch (IllegalArgumentException e) {
            IAlog.a("invalid parameters for create calendar ", e.getMessage());
            h0Var.a(k.CREATE_CALENDAR_EVENT, e.getMessage());
        } catch (Throwable unused2) {
            IAlog.a("Failed to create calendar event.", new Object[0]);
            h0Var.a(k.CREATE_CALENDAR_EVENT, "could not create calendar event");
        }
    }

    @Override // com.fyber.inneractive.sdk.mraid.e
    public final String c() {
        return null;
    }
}
