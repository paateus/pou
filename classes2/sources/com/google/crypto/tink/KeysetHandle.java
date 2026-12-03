package com.google.crypto.tink;

import com.google.crypto.tink.KeysetHandle;
import com.google.crypto.tink.config.GlobalTinkFlags;
import com.google.crypto.tink.internal.InternalConfiguration;
import com.google.crypto.tink.internal.KeysetHandleInterface;
import com.google.crypto.tink.internal.LegacyProtoKey;
import com.google.crypto.tink.internal.MonitoringAnnotations;
import com.google.crypto.tink.internal.MutableKeyCreationRegistry;
import com.google.crypto.tink.internal.MutableMonitoringRegistry;
import com.google.crypto.tink.internal.MutableSerializationRegistry;
import com.google.crypto.tink.internal.ProtoKeySerialization;
import com.google.crypto.tink.internal.TinkBugException;
import com.google.crypto.tink.proto.KeyData;
import com.google.crypto.tink.proto.KeyStatusType;
import com.google.crypto.tink.proto.Keyset;
import com.google.crypto.tink.proto.KeysetInfo;
import com.google.crypto.tink.proto.OutputPrefixType;
import com.google.crypto.tink.shaded.protobuf.ExtensionRegistryLite;
import com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException;
import com.google.errorprone.annotations.Immutable;
import defpackage.av3;
import java.security.GeneralSecurityException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class KeysetHandle implements KeysetHandleInterface {
    public final List a;
    public final MonitoringAnnotations b;
    public final KeysetHandle c;

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    /* renamed from: com.google.crypto.tink.KeysetHandle$1, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[KeyStatusType.values().length];
            a = iArr;
            try {
                iArr[KeyStatusType.ENABLED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[KeyStatusType.DESTROYED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[KeyStatusType.DISABLED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public KeysetHandle(List list, MonitoringAnnotations monitoringAnnotations) throws GeneralSecurityException {
        this.a = list;
        this.b = monitoringAnnotations;
        if (GlobalTinkFlags.a.getValue()) {
            H(list);
        }
        this.c = null;
    }

    public static final KeysetHandle A(KeysetReader keysetReader) throws GeneralSecurityException {
        try {
            return B(keysetReader.read().i());
        } catch (InvalidProtocolBufferException unused) {
            av3.a("invalid keyset");
            return null;
        }
    }

    public static final KeysetHandle B(byte[] bArr) throws GeneralSecurityException {
        try {
            Keyset keysetE0 = Keyset.e0(bArr, ExtensionRegistryLite.b());
            j(keysetE0);
            return m(keysetE0);
        } catch (InvalidProtocolBufferException unused) {
            av3.a("invalid keyset");
            return null;
        }
    }

    public static KeyStatusType C(KeyStatus keyStatus) {
        if (KeyStatus.b.equals(keyStatus)) {
            return KeyStatusType.ENABLED;
        }
        if (KeyStatus.c.equals(keyStatus)) {
            return KeyStatusType.DISABLED;
        }
        if (KeyStatus.d.equals(keyStatus)) {
            return KeyStatusType.DESTROYED;
        }
        t72.a("Unknown key status");
        return null;
    }

    public static Key D(Keyset.Key key) {
        return MutableSerializationRegistry.c().g(F(key), InsecureSecretKeyAccess.a());
    }

    public static Keyset.Key E(int i, KeyStatusType keyStatusType, ProtoKeySerialization protoKeySerialization) {
        return (Keyset.Key) Keyset.Key.d0().B(KeyData.b0().C(protoKeySerialization.f()).D(protoKeySerialization.g()).B(protoKeySerialization.d())).F(keyStatusType).D(i).E(protoKeySerialization.e()).build();
    }

    public static ProtoKeySerialization F(Keyset.Key key) {
        return ProtoKeySerialization.b(key.Y().Z(), key.Y().a0(), key.Y().Y(), key.a0(), key.a0() == OutputPrefixType.RAW ? null : Integer.valueOf(key.Z()));
    }

    public static void G(Key key, int i) throws GeneralSecurityException {
        Integer numA = key.a();
        if (numA == null || numA.intValue() == i) {
            return;
        }
        av3.a("Wrong ID set for key with ID requirement");
    }

    public static void H(List list) throws GeneralSecurityException {
        HashSet hashSet = new HashSet();
        Iterator it = list.iterator();
        boolean z = false;
        while (it.hasNext()) {
            Entry entry = (Entry) it.next();
            if (hashSet.contains(Integer.valueOf(entry.getId()))) {
                throw new GeneralSecurityException("KeyID " + entry.getId() + " is duplicated in the keyset, and Tink is configured to reject such keysets with the flag validateKeysetsOnParsing.");
            }
            hashSet.add(Integer.valueOf(entry.getId()));
            if (entry.a()) {
                z = true;
            }
        }
        if (z) {
            return;
        }
        av3.a("Primary key id not found in keyset, and Tink is configured to reject such keysets with the flag validateKeysetsOnParsing.");
    }

    public static KeysetHandle h(final KeysetHandle keysetHandle) {
        final MonitoringAnnotations monitoringAnnotations = keysetHandle.b;
        if (monitoringAnnotations.a()) {
            return keysetHandle;
        }
        Entry.EntryConsumer entryConsumer = new Entry.EntryConsumer() { // from class: com.google.crypto.tink.a
            @Override // com.google.crypto.tink.KeysetHandle.Entry.EntryConsumer
            public final void a(KeysetHandle.Entry entry) {
                MutableMonitoringRegistry.b().a().a(this.a, monitoringAnnotations, "keyset_handle", "get_key").a(entry.getId());
            }
        };
        ArrayList arrayList = new ArrayList(keysetHandle.a.size());
        for (Entry entry : keysetHandle.a) {
            arrayList.add(new Entry(entry.a, entry.b, entry.d, entry.e, entry.f, entryConsumer, null));
        }
        return new KeysetHandle(arrayList, monitoringAnnotations, keysetHandle);
    }

    public static void i(Keyset keyset) throws GeneralSecurityException {
        if (keyset == null || keyset.Z() <= 0) {
            av3.a("empty keyset");
        }
    }

    public static void j(Keyset keyset) throws GeneralSecurityException {
        for (Keyset.Key key : keyset.a0()) {
            if (key.Y().Y() == KeyData.KeyMaterialType.UNKNOWN_KEYMATERIAL || key.Y().Y() == KeyData.KeyMaterialType.SYMMETRIC || key.Y().Y() == KeyData.KeyMaterialType.ASYMMETRIC_PRIVATE) {
                throw new GeneralSecurityException(String.format("keyset contains key material of type %s for type url %s", key.Y().Y().name(), key.Y().Z()));
            }
        }
    }

    public static Keyset.Key k(Key key, KeyStatusType keyStatusType, int i) throws GeneralSecurityException {
        ProtoKeySerialization protoKeySerialization = (ProtoKeySerialization) MutableSerializationRegistry.c().n(key, ProtoKeySerialization.class, InsecureSecretKeyAccess.a());
        G(key, i);
        return E(i, keyStatusType, protoKeySerialization);
    }

    public static final KeysetHandle m(Keyset keyset) throws GeneralSecurityException {
        i(keyset);
        return new KeysetHandle(q(keyset), MonitoringAnnotations.b);
    }

    public static Builder.Entry n(Parameters parameters) {
        return new Builder.Entry(parameters, null);
    }

    public static final KeysetHandle o(Parameters parameters) {
        return y().b(n(parameters).j().i()).c();
    }

    public static List q(Keyset keyset) throws GeneralSecurityException {
        Key legacyProtoKey;
        boolean z;
        ArrayList arrayList = new ArrayList(keyset.Z());
        for (Keyset.Key key : keyset.a0()) {
            int iZ = key.Z();
            try {
                legacyProtoKey = D(key);
                z = false;
            } catch (GeneralSecurityException e) {
                if (GlobalTinkFlags.a.getValue()) {
                    throw e;
                }
                legacyProtoKey = new LegacyProtoKey(F(key), InsecureSecretKeyAccess.a());
                z = true;
            }
            if (GlobalTinkFlags.a.getValue() && !x(key.b0())) {
                av3.a("Parsing of a single key failed (wrong status) and Tink is configured via validateKeysetsOnParsing to reject such keysets.");
                return null;
            }
            arrayList.add(new Entry(legacyProtoKey, key.b0(), iZ, iZ == keyset.b0(), z, Entry.h, null));
        }
        return Collections.unmodifiableList(arrayList);
    }

    public static boolean x(KeyStatusType keyStatusType) {
        int i = AnonymousClass1.a[keyStatusType.ordinal()];
        return i == 1 || i == 2 || i == 3;
    }

    public static Builder y() {
        return new Builder();
    }

    public static KeyStatus z(KeyStatusType keyStatusType) {
        int i = AnonymousClass1.a[keyStatusType.ordinal()];
        return i != 1 ? i != 2 ? KeyStatus.c : KeyStatus.d : KeyStatus.b;
    }

    public final Entry l(int i) {
        Entry entry = (Entry) this.a.get(i);
        if (!x(entry.b)) {
            pz3.a("Keyset-Entry at position ", i, " has wrong status");
            return null;
        }
        if (!entry.f) {
            return (Entry) this.a.get(i);
        }
        pz3.a("Keyset-Entry at position ", i, " didn't parse correctly");
        return null;
    }

    @Override // com.google.crypto.tink.internal.KeysetHandleInterface
    /* renamed from: p, reason: merged with bridge method [inline-methods] */
    public Entry a(int i) {
        if (i >= 0 && i < size()) {
            return l(i);
        }
        throw new IndexOutOfBoundsException("Invalid index " + i + " for keyset of size " + size());
    }

    public Keyset r() {
        try {
            Keyset.Builder builderC0 = Keyset.c0();
            for (Entry entry : this.a) {
                builderC0.B(k(entry.getKey(), entry.b, entry.getId()));
                if (entry.a()) {
                    builderC0.E(entry.getId());
                }
            }
            return (Keyset) builderC0.build();
        } catch (GeneralSecurityException e) {
            throw new TinkBugException(e);
        }
    }

    public KeysetInfo s() {
        return Util.b(r());
    }

    @Override // com.google.crypto.tink.internal.KeysetHandleInterface
    public int size() {
        return this.a.size();
    }

    @Override // com.google.crypto.tink.internal.KeysetHandleInterface
    /* renamed from: t, reason: merged with bridge method [inline-methods] */
    public Entry b() {
        for (Entry entry : this.a) {
            if (entry != null && entry.a()) {
                if (entry.c() == KeyStatus.b) {
                    return entry;
                }
                t72.a("Keyset has primary which isn't enabled");
                return null;
            }
        }
        t72.a("Keyset has no valid primary");
        return null;
    }

    public String toString() {
        return s().toString();
    }

    public Object u(Configuration configuration, Class cls) throws GeneralSecurityException {
        if (configuration instanceof InternalConfiguration) {
            return v((InternalConfiguration) configuration, cls);
        }
        av3.a("Currently only subclasses of InternalConfiguration are accepted");
        return null;
    }

    public final Object v(InternalConfiguration internalConfiguration, Class cls) throws GeneralSecurityException {
        Keyset keysetR = w().r();
        Util.e(keysetR);
        for (int i = 0; i < size(); i++) {
            if (((Entry) this.a.get(i)).f || !x(((Entry) this.a.get(i)).b)) {
                throw new GeneralSecurityException("Key parsing of key with index " + i + " and type_url " + keysetR.Y(i).Y().Z() + " failed, unable to get primitive");
            }
        }
        return internalConfiguration.b(w(), this.b, cls);
    }

    public final KeysetHandle w() {
        KeysetHandle keysetHandle = this.c;
        return keysetHandle == null ? this : keysetHandle;
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class Builder {
        public final List a = new ArrayList();
        public GeneralSecurityException b = null;
        public MonitoringAnnotations c = MonitoringAnnotations.b;
        public boolean d = false;

        /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
        public static class KeyIdStrategy {
            public static final KeyIdStrategy b = new KeyIdStrategy();
            public final int a = 0;

            private KeyIdStrategy() {
            }

            public static KeyIdStrategy e() {
                return b;
            }

            public final int d() {
                return this.a;
            }
        }

        public static void d(List list) throws GeneralSecurityException {
            for (int i = 0; i < list.size() - 1; i++) {
                if (((Entry) list.get(i)).e == KeyIdStrategy.b && ((Entry) list.get(i + 1)).e != KeyIdStrategy.b) {
                    av3.a("Entries with 'withRandomId()' may only be followed by other entries with 'withRandomId()'.");
                    return;
                }
            }
        }

        public static int f(Entry entry, Set set) throws GeneralSecurityException {
            if (entry.e != null) {
                return entry.e == KeyIdStrategy.b ? g(set) : entry.e.d();
            }
            av3.a("No ID was set (with withFixedId or withRandomId)");
            return 0;
        }

        public static int g(Set set) {
            int iF = 0;
            while (true) {
                if (iF != 0 && !set.contains(Integer.valueOf(iF))) {
                    return iF;
                }
                iF = com.google.crypto.tink.internal.Util.f();
            }
        }

        public Builder b(Entry entry) {
            if (entry.f != null) {
                t72.a("Entry has already been added to a KeysetHandle.Builder");
                return null;
            }
            if (entry.a) {
                e();
            }
            entry.f = this;
            this.a.add(entry);
            return this;
        }

        public KeysetHandle c() throws GeneralSecurityException {
            Entry entry;
            if (this.b != null) {
                throw new GeneralSecurityException("Cannot build keyset due to error in original", this.b);
            }
            AnonymousClass1 anonymousClass1 = null;
            if (this.d) {
                av3.a("KeysetHandle.Builder#build must only be called once");
                return null;
            }
            this.d = true;
            ArrayList arrayList = new ArrayList(this.a.size());
            d(this.a);
            HashSet hashSet = new HashSet();
            Integer numValueOf = null;
            for (Entry entry2 : this.a) {
                if (entry2.b == null) {
                    av3.a("Key Status not set.");
                    return null;
                }
                int iF = f(entry2, hashSet);
                if (hashSet.contains(Integer.valueOf(iF))) {
                    throw new GeneralSecurityException("Id " + iF + " is used twice in the keyset");
                }
                hashSet.add(Integer.valueOf(iF));
                if (entry2.c != null) {
                    KeysetHandle.G(entry2.c, iF);
                    entry = new Entry(entry2.c, KeysetHandle.C(entry2.b), iF, entry2.a, false, Entry.h, null);
                } else {
                    entry = new Entry(MutableKeyCreationRegistry.f().c(entry2.d, entry2.d.a() ? Integer.valueOf(iF) : null), KeysetHandle.C(entry2.b), iF, entry2.a, false, Entry.h, null);
                }
                if (entry2.a) {
                    if (numValueOf != null) {
                        av3.a("Two primaries were set");
                        return null;
                    }
                    numValueOf = Integer.valueOf(iF);
                    if (entry2.b != KeyStatus.b) {
                        av3.a("Primary key is not enabled");
                        return null;
                    }
                }
                arrayList.add(entry);
            }
            if (numValueOf != null) {
                return KeysetHandle.h(new KeysetHandle(arrayList, this.c, anonymousClass1));
            }
            av3.a("No primary was set");
            return null;
        }

        public final void e() {
            Iterator it = this.a.iterator();
            while (it.hasNext()) {
                ((Entry) it.next()).a = false;
            }
        }

        /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
        public static final class Entry {
            public boolean a;
            public KeyStatus b;
            public final Key c;
            public final Parameters d;
            public KeyIdStrategy e;
            public Builder f;

            public Entry(Parameters parameters) {
                this.b = KeyStatus.b;
                this.e = null;
                this.f = null;
                this.c = null;
                this.d = parameters;
            }

            public Entry i() {
                Builder builder = this.f;
                if (builder != null) {
                    builder.e();
                }
                this.a = true;
                return this;
            }

            public Entry j() {
                this.e = KeyIdStrategy.e();
                return this;
            }

            public /* synthetic */ Entry(Parameters parameters, AnonymousClass1 anonymousClass1) {
                this(parameters);
            }
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    @Immutable
    public static final class Entry implements KeysetHandleInterface.Entry {
        public static final EntryConsumer h = new EntryConsumer() { // from class: com.google.crypto.tink.b
            @Override // com.google.crypto.tink.KeysetHandle.Entry.EntryConsumer
            public final void a(KeysetHandle.Entry entry) {
                KeysetHandle.Entry.b(entry);
            }
        };
        public final Key a;
        public final KeyStatusType b;
        public final KeyStatus c;
        public final int d;
        public final boolean e;
        public final boolean f;
        public final EntryConsumer g;

        /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
        @Immutable
        public interface EntryConsumer {
            void a(Entry entry);
        }

        public Entry(Key key, KeyStatusType keyStatusType, int i, boolean z, boolean z2, EntryConsumer entryConsumer) {
            this.a = key;
            this.b = keyStatusType;
            this.c = KeysetHandle.z(keyStatusType);
            this.d = i;
            this.e = z;
            this.f = z2;
            this.g = entryConsumer;
        }

        @Override // com.google.crypto.tink.internal.KeysetHandleInterface.Entry
        public boolean a() {
            return this.e;
        }

        @Override // com.google.crypto.tink.internal.KeysetHandleInterface.Entry
        public KeyStatus c() {
            return this.c;
        }

        @Override // com.google.crypto.tink.internal.KeysetHandleInterface.Entry
        public int getId() {
            return this.d;
        }

        @Override // com.google.crypto.tink.internal.KeysetHandleInterface.Entry
        public Key getKey() {
            this.g.a(this);
            return this.a;
        }

        public static /* synthetic */ void b(Entry entry) {
        }

        public /* synthetic */ Entry(Key key, KeyStatusType keyStatusType, int i, boolean z, boolean z2, EntryConsumer entryConsumer, AnonymousClass1 anonymousClass1) {
            this(key, keyStatusType, i, z, z2, entryConsumer);
        }
    }

    public /* synthetic */ KeysetHandle(List list, MonitoringAnnotations monitoringAnnotations, AnonymousClass1 anonymousClass1) {
        this(list, monitoringAnnotations);
    }

    public KeysetHandle(List list, MonitoringAnnotations monitoringAnnotations, KeysetHandle keysetHandle) {
        this.a = list;
        this.b = monitoringAnnotations;
        this.c = keysetHandle;
    }
}
