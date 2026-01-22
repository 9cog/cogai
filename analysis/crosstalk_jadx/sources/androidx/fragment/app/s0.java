package androidx.fragment.app;

import android.app.Application;
import android.content.Context;
import android.content.ContextWrapper;
import android.os.Bundle;
import androidx.lifecycle.g;
import androidx.lifecycle.g0;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public class s0 implements androidx.lifecycle.f, v1.d, androidx.lifecycle.k0 {

    /* renamed from: e  reason: collision with root package name */
    private final Fragment f4492e;

    /* renamed from: f  reason: collision with root package name */
    private final androidx.lifecycle.j0 f4493f;

    /* renamed from: g  reason: collision with root package name */
    private final Runnable f4494g;

    /* renamed from: h  reason: collision with root package name */
    private g0.b f4495h;

    /* renamed from: i  reason: collision with root package name */
    private androidx.lifecycle.m f4496i = null;

    /* renamed from: j  reason: collision with root package name */
    private v1.c f4497j = null;

    /* JADX INFO: Access modifiers changed from: package-private */
    public s0(Fragment fragment, androidx.lifecycle.j0 j0Var, Runnable runnable) {
        this.f4492e = fragment;
        this.f4493f = j0Var;
        this.f4494g = runnable;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a(g.a aVar) {
        this.f4496i.h(aVar);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void b() {
        if (this.f4496i == null) {
            this.f4496i = new androidx.lifecycle.m(this);
            v1.c a10 = v1.c.a(this);
            this.f4497j = a10;
            a10.c();
            this.f4494g.run();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean c() {
        return this.f4496i != null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void d(Bundle bundle) {
        this.f4497j.d(bundle);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void e(Bundle bundle) {
        this.f4497j.e(bundle);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void f(g.b bVar) {
        this.f4496i.m(bVar);
    }

    @Override // androidx.lifecycle.f
    public p1.a getDefaultViewModelCreationExtras() {
        Application application;
        Context applicationContext = this.f4492e.M1().getApplicationContext();
        while (true) {
            if (!(applicationContext instanceof ContextWrapper)) {
                application = null;
                break;
            } else if (applicationContext instanceof Application) {
                application = (Application) applicationContext;
                break;
            } else {
                applicationContext = ((ContextWrapper) applicationContext).getBaseContext();
            }
        }
        p1.d dVar = new p1.d();
        if (application != null) {
            dVar.c(g0.a.f4612g, application);
        }
        dVar.c(androidx.lifecycle.a0.f4577a, this.f4492e);
        dVar.c(androidx.lifecycle.a0.f4578b, this);
        if (this.f4492e.P() != null) {
            dVar.c(androidx.lifecycle.a0.f4579c, this.f4492e.P());
        }
        return dVar;
    }

    @Override // androidx.lifecycle.f
    public g0.b getDefaultViewModelProviderFactory() {
        g0.b defaultViewModelProviderFactory = this.f4492e.getDefaultViewModelProviderFactory();
        if (!defaultViewModelProviderFactory.equals(this.f4492e.f4196a0)) {
            this.f4495h = defaultViewModelProviderFactory;
            return defaultViewModelProviderFactory;
        }
        if (this.f4495h == null) {
            Application application = null;
            Context applicationContext = this.f4492e.M1().getApplicationContext();
            while (true) {
                if (!(applicationContext instanceof ContextWrapper)) {
                    break;
                } else if (applicationContext instanceof Application) {
                    application = applicationContext;
                    break;
                } else {
                    applicationContext = ((ContextWrapper) applicationContext).getBaseContext();
                }
            }
            Fragment fragment = this.f4492e;
            this.f4495h = new androidx.lifecycle.d0(application, fragment, fragment.P());
        }
        return this.f4495h;
    }

    @Override // androidx.lifecycle.l
    public androidx.lifecycle.g getLifecycle() {
        b();
        return this.f4496i;
    }

    @Override // v1.d
    public androidx.savedstate.a getSavedStateRegistry() {
        b();
        return this.f4497j.b();
    }

    @Override // androidx.lifecycle.k0
    public androidx.lifecycle.j0 getViewModelStore() {
        b();
        return this.f4493f;
    }
}
