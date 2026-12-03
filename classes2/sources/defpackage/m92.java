package defpackage;

import java.io.Externalizable;
import java.io.IOException;
import java.io.ObjectInput;
import java.io.ObjectOutput;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class m92 implements Externalizable {
    public static final a c = new a(null);
    private static final long serialVersionUID = 0;
    public Collection a;
    public final int b;

    public m92(Collection collection, int i) {
        collection.getClass();
        this.a = collection;
        this.b = i;
    }

    private final Object readResolve() {
        return this.a;
    }

    @Override // java.io.Externalizable
    public void readExternal(ObjectInput objectInput) throws IOException {
        List listA;
        objectInput.getClass();
        byte b = objectInput.readByte();
        int i = b & 1;
        if ((b & (-2)) != 0) {
            n92.a("Unsupported flags value: ", b);
            return;
        }
        int i2 = objectInput.readInt();
        if (i2 < 0) {
            n92.a("Illegal size value: ", i2);
            return;
        }
        int i3 = 0;
        if (i == 0) {
            List listD = sv.d(i2);
            while (i3 < i2) {
                listD.add(objectInput.readObject());
                i3++;
            }
            listA = sv.a(listD);
        } else {
            if (i != 1) {
                n92.a("Unsupported collection type tag: ", i);
                return;
            }
            Set setC = uj2.c(i2);
            while (i3 < i2) {
                setC.add(objectInput.readObject());
                i3++;
            }
            listA = uj2.a(setC);
        }
        this.a = listA;
    }

    @Override // java.io.Externalizable
    public void writeExternal(ObjectOutput objectOutput) throws IOException {
        objectOutput.getClass();
        objectOutput.writeByte(this.b);
        objectOutput.writeInt(this.a.size());
        Iterator it = this.a.iterator();
        while (it.hasNext()) {
            objectOutput.writeObject(it.next());
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class a {
        public /* synthetic */ a(d50 d50Var) {
            this();
        }

        public a() {
        }
    }
}
