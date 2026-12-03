package com.google.android.libraries.ads.mobile.sdk.internal.util;

import android.os.Bundle;
import com.google.gson.Gson;
import com.google.gson.TypeAdapter;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonWriter;
import java.io.IOException;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class BundleTypeAdapter extends TypeAdapter<Bundle> {
    public final Gson a;

    public BundleTypeAdapter(Gson gson) {
        gson.getClass();
        this.a = gson;
    }

    @Override // com.google.gson.TypeAdapter
    public final Object b(JsonReader jsonReader) {
        return new Bundle();
    }

    @Override // com.google.gson.TypeAdapter
    public final void d(JsonWriter jsonWriter, Object obj) throws IOException {
        Bundle bundle = (Bundle) obj;
        if (jsonWriter == null) {
            return;
        }
        if (bundle == null) {
            jsonWriter.nullValue();
            return;
        }
        jsonWriter.beginObject();
        for (String str : bundle.keySet()) {
            if (str != null) {
                jsonWriter.name(str);
                Object obj2 = bundle.get(str);
                if (obj2 == null) {
                    jsonWriter.nullValue();
                } else {
                    this.a.toJson(obj2, obj2.getClass(), jsonWriter);
                }
            }
        }
        jsonWriter.endObject();
    }
}
