package io.flutter.plugins.imagepicker;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import androidx.lifecycle.DefaultLifecycleObserver;
import io.flutter.plugins.imagepicker.l;
import io.flutter.plugins.imagepicker.q;
import java.util.List;
import x6.a;
/* loaded from: classes.dex */
public class ImagePickerPlugin implements x6.a, y6.a, q.f {

    /* renamed from: e  reason: collision with root package name */
    private a.b f10255e;

    /* renamed from: f  reason: collision with root package name */
    b f10256f;

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public class LifeCycleObserver implements Application.ActivityLifecycleCallbacks, DefaultLifecycleObserver {

        /* renamed from: e  reason: collision with root package name */
        private final Activity f10257e;

        LifeCycleObserver(Activity activity) {
            this.f10257e = activity;
        }

        @Override // androidx.lifecycle.DefaultLifecycleObserver
        public void b(androidx.lifecycle.l lVar) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityCreated(Activity activity, Bundle bundle) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityDestroyed(Activity activity) {
            if (this.f10257e != activity || activity.getApplicationContext() == null) {
                return;
            }
            ((Application) activity.getApplicationContext()).unregisterActivityLifecycleCallbacks(this);
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPaused(Activity activity) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityResumed(Activity activity) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStarted(Activity activity) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStopped(Activity activity) {
            if (this.f10257e == activity) {
                ImagePickerPlugin.this.f10256f.b().U();
            }
        }

        @Override // androidx.lifecycle.DefaultLifecycleObserver
        public void onDestroy(androidx.lifecycle.l lVar) {
            onActivityDestroyed(this.f10257e);
        }

        @Override // androidx.lifecycle.DefaultLifecycleObserver
        public void onPause(androidx.lifecycle.l lVar) {
        }

        @Override // androidx.lifecycle.DefaultLifecycleObserver
        public void onResume(androidx.lifecycle.l lVar) {
        }

        @Override // androidx.lifecycle.DefaultLifecycleObserver
        public void onStart(androidx.lifecycle.l lVar) {
        }

        @Override // androidx.lifecycle.DefaultLifecycleObserver
        public void onStop(androidx.lifecycle.l lVar) {
            onActivityStopped(this.f10257e);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f10259a;

        /* renamed from: b  reason: collision with root package name */
        static final /* synthetic */ int[] f10260b;

        static {
            int[] iArr = new int[q.m.values().length];
            f10260b = iArr;
            try {
                iArr[q.m.GALLERY.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f10260b[q.m.CAMERA.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            int[] iArr2 = new int[q.k.values().length];
            f10259a = iArr2;
            try {
                iArr2[q.k.FRONT.ordinal()] = 1;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f10259a[q.k.REAR.ordinal()] = 2;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public class b {

        /* renamed from: a  reason: collision with root package name */
        private Application f10261a;

        /* renamed from: b  reason: collision with root package name */
        private Activity f10262b;

        /* renamed from: c  reason: collision with root package name */
        private l f10263c;

        /* renamed from: d  reason: collision with root package name */
        private LifeCycleObserver f10264d;

        /* renamed from: e  reason: collision with root package name */
        private y6.c f10265e;

        /* renamed from: f  reason: collision with root package name */
        private f7.c f10266f;

        /* renamed from: g  reason: collision with root package name */
        private androidx.lifecycle.g f10267g;

        b(Application application, Activity activity, f7.c cVar, q.f fVar, y6.c cVar2) {
            this.f10261a = application;
            this.f10262b = activity;
            this.f10265e = cVar2;
            this.f10266f = cVar;
            this.f10263c = ImagePickerPlugin.this.e(activity);
            v.f(cVar, fVar);
            this.f10264d = new LifeCycleObserver(activity);
            cVar2.a(this.f10263c);
            cVar2.e(this.f10263c);
            androidx.lifecycle.g a10 = b7.a.a(cVar2);
            this.f10267g = a10;
            a10.a(this.f10264d);
        }

        Activity a() {
            return this.f10262b;
        }

        l b() {
            return this.f10263c;
        }

        void c() {
            y6.c cVar = this.f10265e;
            if (cVar != null) {
                cVar.b(this.f10263c);
                this.f10265e.c(this.f10263c);
                this.f10265e = null;
            }
            androidx.lifecycle.g gVar = this.f10267g;
            if (gVar != null) {
                gVar.c(this.f10264d);
                this.f10267g = null;
            }
            v.f(this.f10266f, null);
            Application application = this.f10261a;
            if (application != null) {
                application.unregisterActivityLifecycleCallbacks(this.f10264d);
                this.f10261a = null;
            }
            this.f10262b = null;
            this.f10264d = null;
            this.f10263c = null;
        }
    }

    private l f() {
        b bVar = this.f10256f;
        if (bVar == null || bVar.a() == null) {
            return null;
        }
        return this.f10256f.b();
    }

    private void g(l lVar, q.l lVar2) {
        q.k b10 = lVar2.b();
        if (b10 != null) {
            lVar.V(a.f10259a[b10.ordinal()] != 1 ? l.c.REAR : l.c.FRONT);
        }
    }

    private void h(f7.c cVar, Application application, Activity activity, y6.c cVar2) {
        this.f10256f = new b(application, activity, cVar, this, cVar2);
    }

    private void i() {
        b bVar = this.f10256f;
        if (bVar != null) {
            bVar.c();
            this.f10256f = null;
        }
    }

    @Override // io.flutter.plugins.imagepicker.q.f
    public void a(q.i iVar, q.e eVar, q.j<List<String>> jVar) {
        l f10 = f();
        if (f10 == null) {
            jVar.a(new q.d("no_activity", "image_picker plugin requires a foreground activity.", null));
        } else {
            f10.j(iVar, eVar, jVar);
        }
    }

    @Override // io.flutter.plugins.imagepicker.q.f
    public void b(q.l lVar, q.h hVar, q.e eVar, q.j<List<String>> jVar) {
        l f10 = f();
        if (f10 == null) {
            jVar.a(new q.d("no_activity", "image_picker plugin requires a foreground activity.", null));
            return;
        }
        g(f10, lVar);
        if (eVar.b().booleanValue()) {
            f10.k(hVar, eVar.d().booleanValue(), o.a(eVar), jVar);
            return;
        }
        int i10 = a.f10260b[lVar.c().ordinal()];
        if (i10 == 1) {
            f10.i(hVar, eVar.d().booleanValue(), jVar);
        } else if (i10 != 2) {
        } else {
            f10.X(hVar, jVar);
        }
    }

    @Override // io.flutter.plugins.imagepicker.q.f
    public void c(q.l lVar, q.n nVar, q.e eVar, q.j<List<String>> jVar) {
        l f10 = f();
        if (f10 == null) {
            jVar.a(new q.d("no_activity", "image_picker plugin requires a foreground activity.", null));
            return;
        }
        g(f10, lVar);
        if (eVar.b().booleanValue()) {
            jVar.a(new RuntimeException("Multi-video selection is not implemented"));
            return;
        }
        int i10 = a.f10260b[lVar.c().ordinal()];
        if (i10 == 1) {
            f10.l(nVar, eVar.d().booleanValue(), jVar);
        } else if (i10 != 2) {
        } else {
            f10.Y(nVar, jVar);
        }
    }

    @Override // io.flutter.plugins.imagepicker.q.f
    public q.b d() {
        l f10 = f();
        if (f10 != null) {
            return f10.T();
        }
        throw new q.d("no_activity", "image_picker plugin requires a foreground activity.", null);
    }

    final l e(Activity activity) {
        return new l(activity, new p(activity, new io.flutter.plugins.imagepicker.a()), new c(activity));
    }

    @Override // y6.a
    public void onAttachedToActivity(y6.c cVar) {
        h(this.f10255e.b(), (Application) this.f10255e.a(), cVar.getActivity(), cVar);
    }

    @Override // x6.a
    public void onAttachedToEngine(a.b bVar) {
        this.f10255e = bVar;
    }

    @Override // y6.a
    public void onDetachedFromActivity() {
        i();
    }

    @Override // y6.a
    public void onDetachedFromActivityForConfigChanges() {
        onDetachedFromActivity();
    }

    @Override // x6.a
    public void onDetachedFromEngine(a.b bVar) {
        this.f10255e = null;
    }

    @Override // y6.a
    public void onReattachedToActivityForConfigChanges(y6.c cVar) {
        onAttachedToActivity(cVar);
    }
}
