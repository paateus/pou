package defpackage;

import defpackage.ff3;
import java.util.HashSet;
import org.json.JSONObject;

/* loaded from: /content/classes2.dex */
public abstract class vc3 extends ff3 {
    public final HashSet c;
    public final JSONObject d;
    public final long e;

    public vc3(ff3.b bVar, HashSet hashSet, JSONObject jSONObject, long j) {
        super(bVar);
        this.c = new HashSet(hashSet);
        this.d = jSONObject;
        this.e = j;
    }
}
