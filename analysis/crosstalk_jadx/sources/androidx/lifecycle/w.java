package androidx.lifecycle;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import androidx.lifecycle.g;
import androidx.lifecycle.x;
/* loaded from: classes.dex */
public final class w implements l {

    /* renamed from: m  reason: collision with root package name */
    public static final b f4642m = new b(null);

    /* renamed from: n  reason: collision with root package name */
    private static final w f4643n = new w();

    /* renamed from: e  reason: collision with root package name */
    private int f4644e;

    /* renamed from: f  reason: collision with root package name */
    private int f4645f;

    /* renamed from: i  reason: collision with root package name */
    private Handler f4648i;

    /* renamed from: g  reason: collision with root package name */
    private boolean f4646g = true;

    /* renamed from: h  reason: collision with root package name */
    private boolean f4647h = true;

    /* renamed from: j  reason: collision with root package name */
    private final m f4649j = new m(this);

    /* renamed from: k  reason: collision with root package name */
    private final Runnable f4650k = new Runnable() { // from class: androidx.lifecycle.u
        @Override // java.lang.Runnable
        public final void run() {
            w.i(w.this);
        }
    };

    /* renamed from: l  reason: collision with root package name */
    private final x.a f4651l = new d();

    /* loaded from: classes.dex */
    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        public static final a f4652a = new a();

        private a() {
        }

        public static final void a(Activity activity, Application.ActivityLifecycleCallbacks callback) {
            kotlin.jvm.internal.k.e(activity, "activity");
            kotlin.jvm.internal.k.e(callback, "callback");
            activity.registerActivityLifecycleCallbacks(callback);
        }
    }

    /* loaded from: classes.dex */
    public static final class b {
        private b() {
        }

        public /* synthetic */ b(kotlin.jvm.internal.g gVar) {
            this();
        }

        public final l a() {
            return w.f4643n;
        }

        public final void b(Context context) {
            kotlin.jvm.internal.k.e(context, "context");
            w.f4643n.h(context);
        }
    }

    /* loaded from: classes.dex */
    public static final class c extends androidx.lifecycle.d {

        /* loaded from: classes.dex */
        public static final class a extends androidx.lifecycle.d {
            final /* synthetic */ w this$0;

            a(w wVar) {
                this.this$0 = wVar;
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public void onActivityPostResumed(Activity activity) {
                kotlin.jvm.internal.k.e(activity, "activity");
                this.this$0.e();
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public void onActivityPostStarted(Activity activity) {
                kotlin.jvm.internal.k.e(activity, "activity");
                this.this$0.f();
            }
        }

        c() {
        }

        @Override // androidx.lifecycle.d, android.app.Application.ActivityLifecycleCallbacks
        public void onActivityCreated(Activity activity, Bundle bundle) {
            kotlin.jvm.internal.k.e(activity, "activity");
            if (Build.VERSION.SDK_INT < 29) {
                x.f4654f.b(activity).e(w.this.f4651l);
            }
        }

        @Override // androidx.lifecycle.d, android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPaused(Activity activity) {
            kotlin.jvm.internal.k.e(activity, "activity");
            w.this.d();
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPreCreated(Activity activity, Bundle bundle) {
            kotlin.jvm.internal.k.e(activity, "activity");
            a.a(activity, new a(w.this));
        }

        @Override // androidx.lifecycle.d, android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStopped(Activity activity) {
            kotlin.jvm.internal.k.e(activity, "activity");
            w.this.g();
        }
    }

    /* loaded from: classes.dex */
    public static final class d implements x.a {
        d() {
        }

        @Override // androidx.lifecycle.x.a
        public void a() {
            w.this.f();
        }

        @Override // androidx.lifecycle.x.a
        public void onCreate() {
        }

        @Override // androidx.lifecycle.x.a
        public void onResume() {
            w.this.e();
        }
    }

    private w() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void i(w this$0) {
        kotlin.jvm.internal.k.e(this$0, "this$0");
        this$0.j();
        this$0.k();
    }

    public static final l l() {
        return f4642m.a();
    }

    public final void d() {
        int i10 = this.f4645f - 1;
        this.f4645f = i10;
        if (i10 == 0) {
            Handler handler = this.f4648i;
            kotlin.jvm.internal.k.b(handler);
            handler.postDelayed(this.f4650k, 700L);
        }
    }

    public final void e() {
        int i10 = this.f4645f + 1;
        this.f4645f = i10;
        if (i10 == 1) {
            if (this.f4646g) {
                this.f4649j.h(g.a.ON_RESUME);
                this.f4646g = false;
                return;
            }
            Handler handler = this.f4648i;
            kotlin.jvm.internal.k.b(handler);
            handler.removeCallbacks(this.f4650k);
        }
    }

    public final void f() {
        int i10 = this.f4644e + 1;
        this.f4644e = i10;
        if (i10 == 1 && this.f4647h) {
            this.f4649j.h(g.a.ON_START);
            this.f4647h = false;
        }
    }

    public final void g() {
        this.f4644e--;
        k();
    }

    @Override // androidx.lifecycle.l
    public g getLifecycle() {
        return this.f4649j;
    }

    public final void h(Context context) {
        kotlin.jvm.internal.k.e(context, "context");
        this.f4648i = new Handler();
        this.f4649j.h(g.a.ON_CREATE);
        Context applicationContext = context.getApplicationContext();
        kotlin.jvm.internal.k.c(applicationContext, "null cannot be cast to non-null type android.app.Application");
        ((Application) applicationContext).registerActivityLifecycleCallbacks(new c());
    }

    public final void j() {
        if (this.f4645f == 0) {
            this.f4646g = true;
            this.f4649j.h(g.a.ON_PAUSE);
        }
    }

    public final void k() {
        if (this.f4644e == 0 && this.f4646g) {
            this.f4649j.h(g.a.ON_STOP);
            this.f4647h = true;
        }
    }
}
