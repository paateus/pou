package com.vungle.ads.internal;

import android.content.Context;
import android.view.MotionEvent;
import com.vungle.ads.TpatError;
import com.vungle.ads.internal.protos.Sdk;
import defpackage.i12;
import defpackage.i81;
import defpackage.k81;
import java.util.List;
import java.util.regex.Pattern;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class o0 {
    public static final String d = Pattern.quote("{{{req_width}}}");
    public static final String e = Pattern.quote("{{{req_height}}}");
    public static final String f = Pattern.quote("{{{width}}}");
    public static final String g = Pattern.quote("{{{height}}}");
    public static final String h = Pattern.quote("{{{down_x}}}");
    public static final String i = Pattern.quote("{{{down_y}}}");
    public static final String j = Pattern.quote("{{{up_x}}}");
    public static final String k = Pattern.quote("{{{up_y}}}");
    public final Context a;
    public final com.vungle.ads.internal.model.i0 b;
    public final k0 c;

    public o0(Context context, com.vungle.ads.internal.model.i0 i0Var) {
        context.getClass();
        i0Var.getClass();
        this.a = context;
        this.b = i0Var;
        this.c = new k0(new l0(Integer.MIN_VALUE, Integer.MIN_VALUE), new l0(Integer.MIN_VALUE, Integer.MIN_VALUE));
    }

    public final void a(MotionEvent motionEvent) {
        motionEvent.getClass();
        if (this.b.x()) {
            int action = motionEvent.getAction();
            if (action == 0) {
                this.c.a(new l0((int) motionEvent.getX(), (int) motionEvent.getY()));
                return;
            }
            if (action != 1) {
                return;
            }
            this.c.b(new l0((int) motionEvent.getX(), (int) motionEvent.getY()));
            if (this.c.c()) {
                List<String> listA = com.vungle.ads.internal.model.i0.a(this.b, "video.clickCoordinates", (String) null, 6);
                if (listA == null || listA.isEmpty()) {
                    new TpatError(Sdk.SDKError.Reason.EMPTY_TPAT_ERROR, "Empty urls for tpat: video.clickCoordinates").setLogEntry$vungle_ads_release(this.b.q()).logErrorNoReturnValue$vungle_ads_release();
                    return;
                }
                int iD = this.b.d();
                Context context = this.a;
                int iA = iD == 0 ? new m0(context).b.widthPixels : com.vungle.ads.internal.util.a0.a(context, iD);
                int iA2 = this.b.a();
                Context context2 = this.a;
                int iA3 = iA2 == 0 ? new m0(context2).b.heightPixels : com.vungle.ads.internal.util.a0.a(context2, iA2);
                int iD2 = this.b.d();
                Context context3 = this.a;
                int iA4 = iD2 == 0 ? new m0(context3).b.widthPixels : com.vungle.ads.internal.util.a0.a(context3, iD2);
                int iA5 = this.b.a();
                Context context4 = this.a;
                int iA6 = iA5 == 0 ? new m0(context4).b.heightPixels : com.vungle.ads.internal.util.a0.a(context4, iA5);
                g81 g81VarB = i81.b(k81.a, new n0(this.a));
                for (String str : listA) {
                    String str2 = d;
                    str2.getClass();
                    String strG = new i12(str2).g(str, String.valueOf(iA));
                    String str3 = e;
                    str3.getClass();
                    String strG2 = new i12(str3).g(strG, String.valueOf(iA3));
                    String str4 = f;
                    str4.getClass();
                    String strG3 = new i12(str4).g(strG2, String.valueOf(iA4));
                    String str5 = g;
                    str5.getClass();
                    String strG4 = new i12(str5).g(strG3, String.valueOf(iA6));
                    String str6 = h;
                    str6.getClass();
                    String strG5 = new i12(str6).g(strG4, String.valueOf(this.c.a().a()));
                    String str7 = i;
                    str7.getClass();
                    String strG6 = new i12(str7).g(strG5, String.valueOf(this.c.a().b()));
                    String str8 = j;
                    str8.getClass();
                    String strG7 = new i12(str8).g(strG6, String.valueOf(this.c.b().a()));
                    String str9 = k;
                    str9.getClass();
                    ((com.vungle.ads.internal.network.r) g81VarB.getValue()).a(new com.vungle.ads.internal.network.p(new i12(str9).g(strG7, String.valueOf(this.c.b().b()))).b("coordinate").a(), false);
                }
            }
        }
    }
}
