package com.google.android.datatransport.runtime;

import android.content.Context;
import com.google.android.datatransport.runtime.TransportRuntimeComponent;
import com.google.android.datatransport.runtime.backends.CreationContextFactory_Factory;
import com.google.android.datatransport.runtime.backends.MetadataBackendRegistry_Factory;
import com.google.android.datatransport.runtime.dagger.internal.DoubleCheck;
import com.google.android.datatransport.runtime.dagger.internal.Factory;
import com.google.android.datatransport.runtime.dagger.internal.InstanceFactory;
import com.google.android.datatransport.runtime.dagger.internal.Preconditions;
import com.google.android.datatransport.runtime.scheduling.DefaultScheduler_Factory;
import com.google.android.datatransport.runtime.scheduling.SchedulingConfigModule_ConfigFactory;
import com.google.android.datatransport.runtime.scheduling.SchedulingModule_WorkSchedulerFactory;
import com.google.android.datatransport.runtime.scheduling.jobscheduling.Uploader_Factory;
import com.google.android.datatransport.runtime.scheduling.jobscheduling.WorkInitializer_Factory;
import com.google.android.datatransport.runtime.scheduling.persistence.EventStore;
import com.google.android.datatransport.runtime.scheduling.persistence.EventStoreModule_DbNameFactory;
import com.google.android.datatransport.runtime.scheduling.persistence.EventStoreModule_PackageNameFactory;
import com.google.android.datatransport.runtime.scheduling.persistence.EventStoreModule_SchemaVersionFactory;
import com.google.android.datatransport.runtime.scheduling.persistence.EventStoreModule_StoreConfigFactory;
import com.google.android.datatransport.runtime.scheduling.persistence.SQLiteEventStore_Factory;
import com.google.android.datatransport.runtime.scheduling.persistence.SchemaManager_Factory;
import com.google.android.datatransport.runtime.time.TimeModule_EventClockFactory;
import com.google.android.datatransport.runtime.time.TimeModule_UptimeClockFactory;
import javax.inject.Provider;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
final class DaggerTransportRuntimeComponent extends TransportRuntimeComponent {
    public Provider a;
    public Provider b;
    public Provider c;
    public Provider d;
    public Provider e;
    public Provider f;
    public Provider g;
    public Provider h;
    public Provider i;
    public Provider j;
    public Provider k;
    public Provider l;
    public Provider m;

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class Builder implements TransportRuntimeComponent.Builder {
        public Context a;

        private Builder() {
        }

        @Override // com.google.android.datatransport.runtime.TransportRuntimeComponent.Builder
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public Builder a(Context context) {
            this.a = (Context) Preconditions.b(context);
            return this;
        }

        @Override // com.google.android.datatransport.runtime.TransportRuntimeComponent.Builder
        public TransportRuntimeComponent build() {
            Preconditions.a(this.a, Context.class);
            return new DaggerTransportRuntimeComponent(this.a);
        }
    }

    public DaggerTransportRuntimeComponent(Context context) {
        d(context);
    }

    public static TransportRuntimeComponent.Builder c() {
        return new Builder();
    }

    @Override // com.google.android.datatransport.runtime.TransportRuntimeComponent
    public EventStore a() {
        return (EventStore) this.g.get();
    }

    @Override // com.google.android.datatransport.runtime.TransportRuntimeComponent
    public TransportRuntime b() {
        return (TransportRuntime) this.m.get();
    }

    public final void d(Context context) {
        this.a = DoubleCheck.b(ExecutionModule_ExecutorFactory.a());
        Factory factoryA = InstanceFactory.a(context);
        this.b = factoryA;
        CreationContextFactory_Factory creationContextFactory_FactoryA = CreationContextFactory_Factory.a(factoryA, TimeModule_EventClockFactory.a(), TimeModule_UptimeClockFactory.a());
        this.c = creationContextFactory_FactoryA;
        this.d = DoubleCheck.b(MetadataBackendRegistry_Factory.a(this.b, creationContextFactory_FactoryA));
        this.e = SchemaManager_Factory.a(this.b, EventStoreModule_DbNameFactory.a(), EventStoreModule_SchemaVersionFactory.a());
        this.f = DoubleCheck.b(EventStoreModule_PackageNameFactory.a(this.b));
        this.g = DoubleCheck.b(SQLiteEventStore_Factory.a(TimeModule_EventClockFactory.a(), TimeModule_UptimeClockFactory.a(), EventStoreModule_StoreConfigFactory.a(), this.e, this.f));
        SchedulingConfigModule_ConfigFactory schedulingConfigModule_ConfigFactoryB = SchedulingConfigModule_ConfigFactory.b(TimeModule_EventClockFactory.a());
        this.h = schedulingConfigModule_ConfigFactoryB;
        SchedulingModule_WorkSchedulerFactory schedulingModule_WorkSchedulerFactoryA = SchedulingModule_WorkSchedulerFactory.a(this.b, this.g, schedulingConfigModule_ConfigFactoryB, TimeModule_UptimeClockFactory.a());
        this.i = schedulingModule_WorkSchedulerFactoryA;
        Provider provider = this.a;
        Provider provider2 = this.d;
        Provider provider3 = this.g;
        this.j = DefaultScheduler_Factory.a(provider, provider2, schedulingModule_WorkSchedulerFactoryA, provider3, provider3);
        Provider provider4 = this.b;
        Provider provider5 = this.d;
        Provider provider6 = this.g;
        this.k = Uploader_Factory.a(provider4, provider5, provider6, this.i, this.a, provider6, TimeModule_EventClockFactory.a(), TimeModule_UptimeClockFactory.a(), this.g);
        Provider provider7 = this.a;
        Provider provider8 = this.g;
        this.l = WorkInitializer_Factory.a(provider7, provider8, this.i, provider8);
        this.m = DoubleCheck.b(TransportRuntime_Factory.a(TimeModule_EventClockFactory.a(), TimeModule_UptimeClockFactory.a(), this.j, this.k, this.l));
    }
}
