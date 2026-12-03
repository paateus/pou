package com.google.android.datatransport;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
final class AutoValue_Event<T> extends Event<T> {
    public final Integer a;
    public final Object b;
    public final Priority c;

    public AutoValue_Event(Integer num, Object obj, Priority priority) {
        this.a = num;
        if (obj == null) {
            vo.a("Null payload");
            throw null;
        }
        this.b = obj;
        if (priority != null) {
            this.c = priority;
        } else {
            vo.a("Null priority");
            throw null;
        }
    }

    @Override // com.google.android.datatransport.Event
    public Integer a() {
        return this.a;
    }

    @Override // com.google.android.datatransport.Event
    public Object b() {
        return this.b;
    }

    @Override // com.google.android.datatransport.Event
    public Priority c() {
        return this.c;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof Event) {
            Event event = (Event) obj;
            Integer num = this.a;
            if (num != null ? num.equals(event.a()) : event.a() == null) {
                if (this.b.equals(event.b()) && this.c.equals(event.c())) {
                    return true;
                }
            }
        }
        return false;
    }

    public int hashCode() {
        Integer num = this.a;
        return this.c.hashCode() ^ (((((num == null ? 0 : num.hashCode()) ^ 1000003) * 1000003) ^ this.b.hashCode()) * 1000003);
    }

    public String toString() {
        return "Event{code=" + this.a + ", payload=" + this.b + ", priority=" + this.c + "}";
    }
}
