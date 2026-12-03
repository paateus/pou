package com.fyber.inneractive.sdk.config;

import com.fyber.inneractive.sdk.config.enums.Orientation;
import com.fyber.inneractive.sdk.config.enums.Skip;
import com.fyber.inneractive.sdk.config.enums.TapAction;
import com.fyber.inneractive.sdk.config.enums.UnitDisplayType;
import com.fyber.inneractive.sdk.util.d1;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class y0 implements com.fyber.inneractive.sdk.util.c1 {
    public Boolean a;
    public Integer b;
    public Integer c;
    public Boolean d;
    public Orientation e;
    public Integer f;
    public Integer g;
    public Skip h;
    public TapAction i;
    public UnitDisplayType j;
    public List k;

    public y0() {
        Boolean bool = Boolean.TRUE;
        this.a = bool;
        this.b = 5000;
        this.c = 0;
        this.d = bool;
        this.f = 0;
        this.g = 2048;
        this.h = Skip.fromValue(0);
        this.k = new ArrayList();
    }

    @Override // com.fyber.inneractive.sdk.util.c1
    public final JSONObject a() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        d1.a(jSONObject, "autoPlay", this.a);
        d1.a(jSONObject, "maxBitrate", this.b);
        d1.a(jSONObject, "minBitrate", this.c);
        d1.a(jSONObject, "muted", this.d);
        d1.a(jSONObject, "orientation", this.e);
        d1.a(jSONObject, "padding", this.f);
        d1.a(jSONObject, "pivotBitrate", this.g);
        d1.a(jSONObject, "skip", this.h);
        d1.a(jSONObject, "tapAction", this.i);
        d1.a(jSONObject, "unitDisplayType", this.j);
        JSONArray jSONArray = new JSONArray();
        List<Integer> list = this.k;
        if (list != null) {
            for (Integer num : list) {
                if (num != null) {
                    jSONArray.put(num);
                }
            }
        }
        d1.a(jSONObject, "filterApi", jSONArray);
        return jSONObject;
    }
}
