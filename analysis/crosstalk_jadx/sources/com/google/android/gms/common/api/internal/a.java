package com.google.android.gms.common.api.internal;

import android.annotation.TargetApi;
import android.app.Activity;
import android.app.ActivityManager;
import android.app.Application;
import android.content.ComponentCallbacks2;
import android.content.res.Configuration;
import android.os.Bundle;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicBoolean;
/* loaded from: classes.dex */
public final class a implements Application.ActivityLifecycleCallbacks, ComponentCallbacks2 {

    /* renamed from: i  reason: collision with root package name */
    private static final a f6342i = new a();

    /* renamed from: e  reason: collision with root package name */
    private final AtomicBoolean f6343e = new AtomicBoolean();

    /* renamed from: f  reason: collision with root package name */
    private final AtomicBoolean f6344f = new AtomicBoolean();

    /* renamed from: g  reason: collision with root package name */
    private final ArrayList f6345g = new ArrayList();

    /* renamed from: h  reason: collision with root package name */
    private boolean f6346h = false;

    /* renamed from: com.google.android.gms.common.api.internal.a$a  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public interface InterfaceC0085a {
        void a(boolean z9);
    }

    private a() {
    }

    public static a b() {
        return f6342i;
    }

    public static void c(Application application) {
        a aVar = f6342i;
        synchronized (aVar) {
            if (!aVar.f6346h) {
                application.registerActivityLifecycleCallbacks(aVar);
                application.registerComponentCallbacks(aVar);
                aVar.f6346h = true;
            }
        }
    }

    private final void f(boolean z9) {
        synchronized (f6342i) {
            Iterator it = this.f6345g.iterator();
            while (it.hasNext()) {
                ((InterfaceC0085a) it.next()).a(z9);
            }
        }
    }

    public void a(InterfaceC0085a interfaceC0085a) {
        synchronized (f6342i) {
            this.f6345g.add(interfaceC0085a);
        }
    }

    public boolean d() {
        return this.f6343e.get();
    }

    @TargetApi(16)
    public boolean e(boolean z9) {
        if (!this.f6344f.get()) {
            if (!h3.g.a()) {
                return z9;
            }
            ActivityManager.RunningAppProcessInfo runningAppProcessInfo = new ActivityManager.RunningAppProcessInfo();
            ActivityManager.getMyMemoryState(runningAppProcessInfo);
            if (!this.f6344f.getAndSet(true) && runningAppProcessInfo.importance > 100) {
                this.f6343e.set(true);
            }
        }
        return d();
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityCreated(Activity activity, Bundle bundle) {
        AtomicBoolean atomicBoolean = this.f6344f;
        boolean compareAndSet = this.f6343e.compareAndSet(true, false);
        atomicBoolean.set(true);
        if (compareAndSet) {
            f(false);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityDestroyed(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityPaused(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityResumed(Activity activity) {
        AtomicBoolean atomicBoolean = this.f6344f;
        boolean compareAndSet = this.f6343e.compareAndSet(true, false);
        atomicBoolean.set(true);
        if (compareAndSet) {
            f(false);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStarted(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStopped(Activity activity) {
    }

    @Override // android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
    }

    @Override // android.content.ComponentCallbacks
    public final void onLowMemory() {
    }

    @Override // android.content.ComponentCallbacks2
    public final void onTrimMemory(int i10) {
        if (i10 == 20 && this.f6343e.compareAndSet(false, true)) {
            this.f6344f.set(true);
            f(true);
        }
    }
}
