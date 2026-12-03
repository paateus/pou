package com.fyber.inneractive.sdk.web;

import android.content.DialogInterface;
import android.os.Environment;
import com.fyber.inneractive.sdk.config.IAConfigManager;
import com.fyber.inneractive.sdk.network.b1;
import java.io.File;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class w implements DialogInterface.OnClickListener {
    public final /* synthetic */ String a;
    public final /* synthetic */ h0 b;

    public w(h0 h0Var, String str) {
        this.b = h0Var;
        this.a = str;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        h0 h0Var = this.b;
        String str = this.a;
        h0Var.getClass();
        new File(Environment.getExternalStorageDirectory(), "Pictures").mkdirs();
        com.fyber.inneractive.sdk.flow.z zVar = h0Var.s;
        IAConfigManager.Q.s.a(new b1(new v(h0Var), str, zVar != null ? zVar.c : null));
    }
}
