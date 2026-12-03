package com.vungle.ads.internal.util;

import android.content.Context;
import android.graphics.Bitmap;
import android.view.View;
import android.webkit.WebView;
import com.vungle.ads.internal.util.i;
import defpackage.bn0;
import defpackage.i81;
import defpackage.j03;
import defpackage.k81;
import defpackage.nm0;
import defpackage.t71;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class i extends t71 implements nm0 {
    public final /* synthetic */ View a;
    public final /* synthetic */ j b;
    public final /* synthetic */ int c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(WebView webView, j jVar, int i) {
        super(1);
        this.a = webView;
        this.b = jVar;
        this.c = i;
    }

    public static final void a(j jVar, Bitmap bitmap, int i) {
        jVar.getClass();
        try {
            jVar.getClass();
            lo1 lo1VarA = j.a(bitmap, i);
            int iIntValue = ((Number) lo1VarA.a()).intValue();
            String str = (String) lo1VarA.b();
            bn0 bn0Var = jVar.a;
            if (bn0Var != null) {
                bn0Var.invoke(Integer.valueOf(iIntValue), str);
            }
        } catch (Throwable th) {
            try {
                boolean z = u.a;
                t.a("BlackScreenDetector", "Black screen detection failed", th);
                bn0 bn0Var2 = jVar.a;
                if (bn0Var2 != null) {
                    bn0Var2.invoke(-1, "Internal calculation error: " + th.getMessage());
                }
            } finally {
                if (bitmap != null) {
                    bitmap.recycle();
                }
                jVar.a = null;
            }
        }
        if (bitmap != null) {
        }
    }

    @Override // defpackage.nm0
    public final /* bridge */ /* synthetic */ Object invoke(Object obj) {
        a((Bitmap) obj);
        return j03.a;
    }

    public final void a(final Bitmap bitmap) {
        Context context = this.a.getContext();
        context.getClass();
        com.vungle.ads.internal.executor.j jVarD = ((com.vungle.ads.internal.executor.d) ((com.vungle.ads.internal.executor.a) i81.b(k81.a, new h(context)).getValue())).d();
        final j jVar = this.b;
        final int i = this.c;
        jVarD.execute(new Runnable() { // from class: pr3
            @Override // java.lang.Runnable
            public final void run() {
                i.a(jVar, bitmap, i);
            }
        });
    }
}
