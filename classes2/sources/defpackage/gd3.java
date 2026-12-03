package defpackage;

import defpackage.pf3;
import java.util.HashSet;
import org.json.JSONObject;

/* loaded from: /content/classes2.dex */
public abstract class gd3 extends pf3 {
    public final HashSet c;
    public final JSONObject d;
    public final long e;

    public gd3(pf3.b bVar, HashSet hashSet, JSONObject jSONObject, long j) {
        super(bVar);
        this.c = new HashSet(hashSet);
        this.d = jSONObject;
        this.e = j;
    }
}
