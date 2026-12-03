package com.unity3d.ads.core.data.datasource;

import android.content.Context;
import com.unity3d.ads.core.data.datasource.AndroidUnityBootConfigDataSource;
import defpackage.as2;
import defpackage.dv2;
import defpackage.e12;
import defpackage.fu;
import defpackage.j03;
import defpackage.l32;
import defpackage.n32;
import defpackage.nm0;
import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class AndroidUnityBootConfigDataSource implements UnityBootConfigDataSource {
    private final Context context;

    public AndroidUnityBootConfigDataSource(Context context) {
        context.getClass();
        this.context = context;
    }

    public static j03 a(String str, e12 e12Var, String str2) {
        str2.getClass();
        if (as2.L(str2, str, false, 2, null)) {
            e12Var.a = str2.substring(str.length());
        }
        return j03.a;
    }

    @Override // com.unity3d.ads.core.data.datasource.UnityBootConfigDataSource
    public String getValue(String str) {
        Object objB;
        str.getClass();
        try {
            l32.a aVar = l32.b;
            final String str2 = str + '=';
            final e12 e12Var = new e12();
            InputStream inputStreamOpen = this.context.getAssets().open("bin/Data/boot.config");
            try {
                inputStreamOpen.getClass();
                dv2.c(new BufferedReader(new InputStreamReader(inputStreamOpen, zs.b), 8192), new nm0() { // from class: cc
                    @Override // defpackage.nm0
                    public final Object invoke(Object obj) {
                        return AndroidUnityBootConfigDataSource.a(str2, e12Var, (String) obj);
                    }
                });
                j03 j03Var = j03.a;
                fu.a(inputStreamOpen, null);
                objB = l32.b((String) e12Var.a);
            } finally {
            }
        } catch (Throwable th) {
            l32.a aVar2 = l32.b;
            objB = l32.b(n32.a(th));
        }
        return (String) (l32.g(objB) ? null : objB);
    }
}
