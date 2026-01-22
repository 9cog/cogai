package androidx.activity;

import android.os.Build;
import android.window.BackEvent;
import android.window.OnBackAnimationCallback;
import android.window.OnBackInvokedCallback;
import android.window.OnBackInvokedDispatcher;
import androidx.activity.OnBackPressedDispatcher;
import androidx.lifecycle.g;
import java.util.Collection;
import java.util.Iterator;
import java.util.ListIterator;
/* loaded from: classes.dex */
public final class OnBackPressedDispatcher {

    /* renamed from: a  reason: collision with root package name */
    private final Runnable f250a;

    /* renamed from: b  reason: collision with root package name */
    private final w0.a<Boolean> f251b;

    /* renamed from: c  reason: collision with root package name */
    private final p7.e<t> f252c;

    /* renamed from: d  reason: collision with root package name */
    private t f253d;

    /* renamed from: e  reason: collision with root package name */
    private OnBackInvokedCallback f254e;

    /* renamed from: f  reason: collision with root package name */
    private OnBackInvokedDispatcher f255f;

    /* renamed from: g  reason: collision with root package name */
    private boolean f256g;

    /* renamed from: h  reason: collision with root package name */
    private boolean f257h;

    /* loaded from: classes.dex */
    private final class LifecycleOnBackPressedCancellable implements androidx.lifecycle.j, androidx.activity.c {

        /* renamed from: e  reason: collision with root package name */
        private final androidx.lifecycle.g f258e;

        /* renamed from: f  reason: collision with root package name */
        private final t f259f;

        /* renamed from: g  reason: collision with root package name */
        private androidx.activity.c f260g;

        /* renamed from: h  reason: collision with root package name */
        final /* synthetic */ OnBackPressedDispatcher f261h;

        public LifecycleOnBackPressedCancellable(OnBackPressedDispatcher onBackPressedDispatcher, androidx.lifecycle.g lifecycle, t onBackPressedCallback) {
            kotlin.jvm.internal.k.e(lifecycle, "lifecycle");
            kotlin.jvm.internal.k.e(onBackPressedCallback, "onBackPressedCallback");
            this.f261h = onBackPressedDispatcher;
            this.f258e = lifecycle;
            this.f259f = onBackPressedCallback;
            lifecycle.a(this);
        }

        @Override // androidx.activity.c
        public void cancel() {
            this.f258e.c(this);
            this.f259f.i(this);
            androidx.activity.c cVar = this.f260g;
            if (cVar != null) {
                cVar.cancel();
            }
            this.f260g = null;
        }

        @Override // androidx.lifecycle.j
        public void g(androidx.lifecycle.l source, g.a event) {
            kotlin.jvm.internal.k.e(source, "source");
            kotlin.jvm.internal.k.e(event, "event");
            if (event == g.a.ON_START) {
                this.f260g = this.f261h.i(this.f259f);
            } else if (event != g.a.ON_STOP) {
                if (event == g.a.ON_DESTROY) {
                    cancel();
                }
            } else {
                androidx.activity.c cVar = this.f260g;
                if (cVar != null) {
                    cVar.cancel();
                }
            }
        }
    }

    /* loaded from: classes.dex */
    static final class a extends kotlin.jvm.internal.l implements y7.l<androidx.activity.b, o7.r> {
        a() {
            super(1);
        }

        public final void a(androidx.activity.b backEvent) {
            kotlin.jvm.internal.k.e(backEvent, "backEvent");
            OnBackPressedDispatcher.this.m(backEvent);
        }

        @Override // y7.l
        public /* bridge */ /* synthetic */ o7.r invoke(androidx.activity.b bVar) {
            a(bVar);
            return o7.r.f12379a;
        }
    }

    /* loaded from: classes.dex */
    static final class b extends kotlin.jvm.internal.l implements y7.l<androidx.activity.b, o7.r> {
        b() {
            super(1);
        }

        public final void a(androidx.activity.b backEvent) {
            kotlin.jvm.internal.k.e(backEvent, "backEvent");
            OnBackPressedDispatcher.this.l(backEvent);
        }

        @Override // y7.l
        public /* bridge */ /* synthetic */ o7.r invoke(androidx.activity.b bVar) {
            a(bVar);
            return o7.r.f12379a;
        }
    }

    /* loaded from: classes.dex */
    static final class c extends kotlin.jvm.internal.l implements y7.a<o7.r> {
        c() {
            super(0);
        }

        public final void a() {
            OnBackPressedDispatcher.this.k();
        }

        @Override // y7.a
        public /* bridge */ /* synthetic */ o7.r invoke() {
            a();
            return o7.r.f12379a;
        }
    }

    /* loaded from: classes.dex */
    static final class d extends kotlin.jvm.internal.l implements y7.a<o7.r> {
        d() {
            super(0);
        }

        public final void a() {
            OnBackPressedDispatcher.this.j();
        }

        @Override // y7.a
        public /* bridge */ /* synthetic */ o7.r invoke() {
            a();
            return o7.r.f12379a;
        }
    }

    /* loaded from: classes.dex */
    static final class e extends kotlin.jvm.internal.l implements y7.a<o7.r> {
        e() {
            super(0);
        }

        public final void a() {
            OnBackPressedDispatcher.this.k();
        }

        @Override // y7.a
        public /* bridge */ /* synthetic */ o7.r invoke() {
            a();
            return o7.r.f12379a;
        }
    }

    /* loaded from: classes.dex */
    public static final class f {

        /* renamed from: a  reason: collision with root package name */
        public static final f f267a = new f();

        private f() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void c(y7.a onBackInvoked) {
            kotlin.jvm.internal.k.e(onBackInvoked, "$onBackInvoked");
            onBackInvoked.invoke();
        }

        public final OnBackInvokedCallback b(final y7.a<o7.r> onBackInvoked) {
            kotlin.jvm.internal.k.e(onBackInvoked, "onBackInvoked");
            return new OnBackInvokedCallback() { // from class: androidx.activity.u
                public final void onBackInvoked() {
                    OnBackPressedDispatcher.f.c(y7.a.this);
                }
            };
        }

        public final void d(Object dispatcher, int i10, Object callback) {
            kotlin.jvm.internal.k.e(dispatcher, "dispatcher");
            kotlin.jvm.internal.k.e(callback, "callback");
            ((OnBackInvokedDispatcher) dispatcher).registerOnBackInvokedCallback(i10, (OnBackInvokedCallback) callback);
        }

        public final void e(Object dispatcher, Object callback) {
            kotlin.jvm.internal.k.e(dispatcher, "dispatcher");
            kotlin.jvm.internal.k.e(callback, "callback");
            ((OnBackInvokedDispatcher) dispatcher).unregisterOnBackInvokedCallback((OnBackInvokedCallback) callback);
        }
    }

    /* loaded from: classes.dex */
    public static final class g {

        /* renamed from: a  reason: collision with root package name */
        public static final g f268a = new g();

        /* loaded from: classes.dex */
        public static final class a implements OnBackAnimationCallback {

            /* renamed from: a  reason: collision with root package name */
            final /* synthetic */ y7.l<androidx.activity.b, o7.r> f269a;

            /* renamed from: b  reason: collision with root package name */
            final /* synthetic */ y7.l<androidx.activity.b, o7.r> f270b;

            /* renamed from: c  reason: collision with root package name */
            final /* synthetic */ y7.a<o7.r> f271c;

            /* renamed from: d  reason: collision with root package name */
            final /* synthetic */ y7.a<o7.r> f272d;

            /* JADX WARN: Multi-variable type inference failed */
            a(y7.l<? super androidx.activity.b, o7.r> lVar, y7.l<? super androidx.activity.b, o7.r> lVar2, y7.a<o7.r> aVar, y7.a<o7.r> aVar2) {
                this.f269a = lVar;
                this.f270b = lVar2;
                this.f271c = aVar;
                this.f272d = aVar2;
            }

            public void onBackCancelled() {
                this.f272d.invoke();
            }

            public void onBackInvoked() {
                this.f271c.invoke();
            }

            public void onBackProgressed(BackEvent backEvent) {
                kotlin.jvm.internal.k.e(backEvent, "backEvent");
                this.f270b.invoke(new androidx.activity.b(backEvent));
            }

            public void onBackStarted(BackEvent backEvent) {
                kotlin.jvm.internal.k.e(backEvent, "backEvent");
                this.f269a.invoke(new androidx.activity.b(backEvent));
            }
        }

        private g() {
        }

        public final OnBackInvokedCallback a(y7.l<? super androidx.activity.b, o7.r> onBackStarted, y7.l<? super androidx.activity.b, o7.r> onBackProgressed, y7.a<o7.r> onBackInvoked, y7.a<o7.r> onBackCancelled) {
            kotlin.jvm.internal.k.e(onBackStarted, "onBackStarted");
            kotlin.jvm.internal.k.e(onBackProgressed, "onBackProgressed");
            kotlin.jvm.internal.k.e(onBackInvoked, "onBackInvoked");
            kotlin.jvm.internal.k.e(onBackCancelled, "onBackCancelled");
            return new a(onBackStarted, onBackProgressed, onBackInvoked, onBackCancelled);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public final class h implements androidx.activity.c {

        /* renamed from: e  reason: collision with root package name */
        private final t f273e;

        /* renamed from: f  reason: collision with root package name */
        final /* synthetic */ OnBackPressedDispatcher f274f;

        public h(OnBackPressedDispatcher onBackPressedDispatcher, t onBackPressedCallback) {
            kotlin.jvm.internal.k.e(onBackPressedCallback, "onBackPressedCallback");
            this.f274f = onBackPressedDispatcher;
            this.f273e = onBackPressedCallback;
        }

        @Override // androidx.activity.c
        public void cancel() {
            this.f274f.f252c.remove(this.f273e);
            if (kotlin.jvm.internal.k.a(this.f274f.f253d, this.f273e)) {
                this.f273e.c();
                this.f274f.f253d = null;
            }
            this.f273e.i(this);
            y7.a<o7.r> b10 = this.f273e.b();
            if (b10 != null) {
                b10.invoke();
            }
            this.f273e.k(null);
        }
    }

    /* loaded from: classes.dex */
    /* synthetic */ class i extends kotlin.jvm.internal.j implements y7.a<o7.r> {
        i(Object obj) {
            super(0, obj, OnBackPressedDispatcher.class, "updateEnabledCallbacks", "updateEnabledCallbacks()V", 0);
        }

        public final void d() {
            ((OnBackPressedDispatcher) this.receiver).p();
        }

        @Override // y7.a
        public /* bridge */ /* synthetic */ o7.r invoke() {
            d();
            return o7.r.f12379a;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public /* synthetic */ class j extends kotlin.jvm.internal.j implements y7.a<o7.r> {
        j(Object obj) {
            super(0, obj, OnBackPressedDispatcher.class, "updateEnabledCallbacks", "updateEnabledCallbacks()V", 0);
        }

        public final void d() {
            ((OnBackPressedDispatcher) this.receiver).p();
        }

        @Override // y7.a
        public /* bridge */ /* synthetic */ o7.r invoke() {
            d();
            return o7.r.f12379a;
        }
    }

    public OnBackPressedDispatcher() {
        this(null, 1, null);
    }

    public OnBackPressedDispatcher(Runnable runnable) {
        this(runnable, null);
    }

    public /* synthetic */ OnBackPressedDispatcher(Runnable runnable, int i10, kotlin.jvm.internal.g gVar) {
        this((i10 & 1) != 0 ? null : runnable);
    }

    public OnBackPressedDispatcher(Runnable runnable, w0.a<Boolean> aVar) {
        this.f250a = runnable;
        this.f251b = aVar;
        this.f252c = new p7.e<>();
        int i10 = Build.VERSION.SDK_INT;
        if (i10 >= 33) {
            this.f254e = i10 >= 34 ? g.f268a.a(new a(), new b(), new c(), new d()) : f.f267a.b(new e());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void j() {
        t tVar;
        t tVar2 = this.f253d;
        if (tVar2 == null) {
            p7.e<t> eVar = this.f252c;
            ListIterator<t> listIterator = eVar.listIterator(eVar.size());
            while (true) {
                if (!listIterator.hasPrevious()) {
                    tVar = null;
                    break;
                }
                tVar = listIterator.previous();
                if (tVar.g()) {
                    break;
                }
            }
            tVar2 = tVar;
        }
        this.f253d = null;
        if (tVar2 != null) {
            tVar2.c();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void l(androidx.activity.b bVar) {
        t tVar;
        t tVar2 = this.f253d;
        if (tVar2 == null) {
            p7.e<t> eVar = this.f252c;
            ListIterator<t> listIterator = eVar.listIterator(eVar.size());
            while (true) {
                if (!listIterator.hasPrevious()) {
                    tVar = null;
                    break;
                }
                tVar = listIterator.previous();
                if (tVar.g()) {
                    break;
                }
            }
            tVar2 = tVar;
        }
        if (tVar2 != null) {
            tVar2.e(bVar);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void m(androidx.activity.b bVar) {
        t tVar;
        p7.e<t> eVar = this.f252c;
        ListIterator<t> listIterator = eVar.listIterator(eVar.size());
        while (true) {
            if (!listIterator.hasPrevious()) {
                tVar = null;
                break;
            }
            tVar = listIterator.previous();
            if (tVar.g()) {
                break;
            }
        }
        t tVar2 = tVar;
        if (this.f253d != null) {
            j();
        }
        this.f253d = tVar2;
        if (tVar2 != null) {
            tVar2.f(bVar);
        }
    }

    private final void o(boolean z9) {
        OnBackInvokedDispatcher onBackInvokedDispatcher = this.f255f;
        OnBackInvokedCallback onBackInvokedCallback = this.f254e;
        if (onBackInvokedDispatcher == null || onBackInvokedCallback == null) {
            return;
        }
        if (z9 && !this.f256g) {
            f.f267a.d(onBackInvokedDispatcher, 0, onBackInvokedCallback);
            this.f256g = true;
        } else if (z9 || !this.f256g) {
        } else {
            f.f267a.e(onBackInvokedDispatcher, onBackInvokedCallback);
            this.f256g = false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void p() {
        boolean z9 = this.f257h;
        p7.e<t> eVar = this.f252c;
        boolean z10 = false;
        if (!(eVar instanceof Collection) || !eVar.isEmpty()) {
            Iterator<t> it = eVar.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                } else if (it.next().g()) {
                    z10 = true;
                    break;
                }
            }
        }
        this.f257h = z10;
        if (z10 != z9) {
            w0.a<Boolean> aVar = this.f251b;
            if (aVar != null) {
                aVar.accept(Boolean.valueOf(z10));
            }
            if (Build.VERSION.SDK_INT >= 33) {
                o(z10);
            }
        }
    }

    public final void h(androidx.lifecycle.l owner, t onBackPressedCallback) {
        kotlin.jvm.internal.k.e(owner, "owner");
        kotlin.jvm.internal.k.e(onBackPressedCallback, "onBackPressedCallback");
        androidx.lifecycle.g lifecycle = owner.getLifecycle();
        if (lifecycle.b() == g.b.DESTROYED) {
            return;
        }
        onBackPressedCallback.a(new LifecycleOnBackPressedCancellable(this, lifecycle, onBackPressedCallback));
        p();
        onBackPressedCallback.k(new i(this));
    }

    public final androidx.activity.c i(t onBackPressedCallback) {
        kotlin.jvm.internal.k.e(onBackPressedCallback, "onBackPressedCallback");
        this.f252c.add(onBackPressedCallback);
        h hVar = new h(this, onBackPressedCallback);
        onBackPressedCallback.a(hVar);
        p();
        onBackPressedCallback.k(new j(this));
        return hVar;
    }

    public final void k() {
        t tVar;
        t tVar2 = this.f253d;
        if (tVar2 == null) {
            p7.e<t> eVar = this.f252c;
            ListIterator<t> listIterator = eVar.listIterator(eVar.size());
            while (true) {
                if (!listIterator.hasPrevious()) {
                    tVar = null;
                    break;
                }
                tVar = listIterator.previous();
                if (tVar.g()) {
                    break;
                }
            }
            tVar2 = tVar;
        }
        this.f253d = null;
        if (tVar2 != null) {
            tVar2.d();
            return;
        }
        Runnable runnable = this.f250a;
        if (runnable != null) {
            runnable.run();
        }
    }

    public final void n(OnBackInvokedDispatcher invoker) {
        kotlin.jvm.internal.k.e(invoker, "invoker");
        this.f255f = invoker;
        o(this.f257h);
    }
}
