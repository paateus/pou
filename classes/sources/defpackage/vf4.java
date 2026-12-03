package defpackage;

import com.google.android.libraries.ads.mobile.sdk.internal.util.AndroidBundleTypeAdapterFactory;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class vf4 implements pu3 {
    @Override // defpackage.kj3
    public final Object get() {
        Gson gsonCreate = new GsonBuilder().registerTypeAdapterFactory(new AndroidBundleTypeAdapterFactory()).create();
        gsonCreate.getClass();
        return (Gson) xv3.c(gsonCreate);
    }
}
