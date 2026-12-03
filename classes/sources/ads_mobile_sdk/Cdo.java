package ads_mobile_sdk;

import android.content.Context;
import android.util.Log;
import defpackage.an3;
import defpackage.k64;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* renamed from: ads_mobile_sdk.do, reason: invalid class name */
/* loaded from: /content/classes.dex */
public final class Cdo {
    public static final HashMap d = new HashMap();
    public static volatile Cdo e;
    public final an3 a = new an3();
    public final Context b;
    public volatile ArrayList c;

    public Cdo(Context context) {
        this.b = context != null ? context.getApplicationContext() : null;
        b();
    }

    public final List a() {
        if (this.c != null) {
            return this.c;
        }
        synchronized (this) {
            if (this.c != null) {
                return this.c;
            }
            try {
                ArrayList arrayList = new ArrayList();
                for (Map.Entry entry : d.entrySet()) {
                    if (((k64) entry.getValue()).a()) {
                        an3 an3Var = this.a;
                        String str = (String) entry.getKey();
                        Context context = this.b;
                        an3Var.getClass();
                        cs0 cs0VarA = an3.a(context, str);
                        if (cs0VarA != null) {
                            arrayList.add(cs0VarA);
                        }
                    }
                }
                this.c = arrayList;
                return this.c;
            } catch (Exception e2) {
                Log.e("OMIDLIB", "Error getting supported attestation mechanisms", e2);
                this.c = new ArrayList();
                return this.c;
            }
        }
    }

    public final void b() {
        d.put("FireTVFOSDAT", ds0.a(this.b));
    }

    public static Cdo a(Context context) {
        if (e == null) {
            synchronized (Cdo.class) {
                try {
                    if (e == null) {
                        e = new Cdo(context);
                    }
                } finally {
                }
            }
        }
        return e;
    }
}
