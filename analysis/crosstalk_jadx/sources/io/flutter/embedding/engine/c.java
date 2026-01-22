package io.flutter.embedding.engine;

import android.app.Activity;
import android.app.Service;
import android.content.BroadcastReceiver;
import android.content.ContentProvider;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import f7.m;
import f7.n;
import f7.p;
import f7.q;
import io.flutter.embedding.engine.plugins.lifecycle.HiddenLifecycleReference;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import x6.a;
import y6.c;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public class c implements x6.b, y6.b {

    /* renamed from: b  reason: collision with root package name */
    private final io.flutter.embedding.engine.a f9987b;

    /* renamed from: c  reason: collision with root package name */
    private final a.b f9988c;

    /* renamed from: e  reason: collision with root package name */
    private io.flutter.embedding.android.b<Activity> f9990e;

    /* renamed from: f  reason: collision with root package name */
    private C0142c f9991f;

    /* renamed from: i  reason: collision with root package name */
    private Service f9994i;

    /* renamed from: k  reason: collision with root package name */
    private BroadcastReceiver f9996k;

    /* renamed from: m  reason: collision with root package name */
    private ContentProvider f9998m;

    /* renamed from: a  reason: collision with root package name */
    private final Map<Class<? extends x6.a>, x6.a> f9986a = new HashMap();

    /* renamed from: d  reason: collision with root package name */
    private final Map<Class<? extends x6.a>, y6.a> f9989d = new HashMap();

    /* renamed from: g  reason: collision with root package name */
    private boolean f9992g = false;

    /* renamed from: h  reason: collision with root package name */
    private final Map<Class<? extends x6.a>, c7.a> f9993h = new HashMap();

    /* renamed from: j  reason: collision with root package name */
    private final Map<Class<? extends x6.a>, z6.a> f9995j = new HashMap();

    /* renamed from: l  reason: collision with root package name */
    private final Map<Class<? extends x6.a>, a7.a> f9997l = new HashMap();

    /* loaded from: classes.dex */
    private static class b implements a.InterfaceC0227a {

        /* renamed from: a  reason: collision with root package name */
        final v6.f f9999a;

        private b(v6.f fVar) {
            this.f9999a = fVar;
        }

        @Override // x6.a.InterfaceC0227a
        public String a(String str) {
            return this.f9999a.l(str);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: io.flutter.embedding.engine.c$c  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static class C0142c implements y6.c {

        /* renamed from: a  reason: collision with root package name */
        private final Activity f10000a;

        /* renamed from: b  reason: collision with root package name */
        private final HiddenLifecycleReference f10001b;

        /* renamed from: c  reason: collision with root package name */
        private final Set<p> f10002c = new HashSet();

        /* renamed from: d  reason: collision with root package name */
        private final Set<m> f10003d = new HashSet();

        /* renamed from: e  reason: collision with root package name */
        private final Set<n> f10004e = new HashSet();

        /* renamed from: f  reason: collision with root package name */
        private final Set<q> f10005f = new HashSet();

        /* renamed from: g  reason: collision with root package name */
        private final Set<Object> f10006g = new HashSet();

        /* renamed from: h  reason: collision with root package name */
        private final Set<c.a> f10007h = new HashSet();

        public C0142c(Activity activity, androidx.lifecycle.g gVar) {
            this.f10000a = activity;
            this.f10001b = new HiddenLifecycleReference(gVar);
        }

        @Override // y6.c
        public void a(m mVar) {
            this.f10003d.add(mVar);
        }

        @Override // y6.c
        public void b(m mVar) {
            this.f10003d.remove(mVar);
        }

        @Override // y6.c
        public void c(p pVar) {
            this.f10002c.remove(pVar);
        }

        @Override // y6.c
        public void d(n nVar) {
            this.f10004e.remove(nVar);
        }

        @Override // y6.c
        public void e(p pVar) {
            this.f10002c.add(pVar);
        }

        @Override // y6.c
        public void f(n nVar) {
            this.f10004e.add(nVar);
        }

        boolean g(int i10, int i11, Intent intent) {
            boolean z9;
            Iterator it = new HashSet(this.f10003d).iterator();
            while (true) {
                while (it.hasNext()) {
                    z9 = ((m) it.next()).onActivityResult(i10, i11, intent) || z9;
                }
                return z9;
            }
        }

        @Override // y6.c
        public Activity getActivity() {
            return this.f10000a;
        }

        @Override // y6.c
        public Object getLifecycle() {
            return this.f10001b;
        }

        void h(Intent intent) {
            for (n nVar : this.f10004e) {
                nVar.d(intent);
            }
        }

        boolean i(int i10, String[] strArr, int[] iArr) {
            boolean z9;
            while (true) {
                for (p pVar : this.f10002c) {
                    z9 = pVar.onRequestPermissionsResult(i10, strArr, iArr) || z9;
                }
                return z9;
            }
        }

        void j(Bundle bundle) {
            for (c.a aVar : this.f10007h) {
                aVar.a(bundle);
            }
        }

        void k(Bundle bundle) {
            for (c.a aVar : this.f10007h) {
                aVar.b(bundle);
            }
        }

        void l() {
            for (q qVar : this.f10005f) {
                qVar.c();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public c(Context context, io.flutter.embedding.engine.a aVar, v6.f fVar, d dVar) {
        this.f9987b = aVar;
        this.f9988c = new a.b(context, aVar, aVar.j(), aVar.s(), aVar.p().W(), new b(fVar), dVar);
    }

    private void i(Activity activity, androidx.lifecycle.g gVar) {
        this.f9991f = new C0142c(activity, gVar);
        this.f9987b.p().u0(activity.getIntent() != null ? activity.getIntent().getBooleanExtra("enable-software-rendering", false) : false);
        this.f9987b.p().C(activity, this.f9987b.s(), this.f9987b.j());
        for (y6.a aVar : this.f9989d.values()) {
            if (this.f9992g) {
                aVar.onReattachedToActivityForConfigChanges(this.f9991f);
            } else {
                aVar.onAttachedToActivity(this.f9991f);
            }
        }
        this.f9992g = false;
    }

    private void k() {
        this.f9987b.p().O();
        this.f9990e = null;
        this.f9991f = null;
    }

    private void l() {
        if (q()) {
            f();
        } else if (t()) {
            o();
        } else if (r()) {
            m();
        } else if (s()) {
            n();
        }
    }

    private boolean q() {
        return this.f9990e != null;
    }

    private boolean r() {
        return this.f9996k != null;
    }

    private boolean s() {
        return this.f9998m != null;
    }

    private boolean t() {
        return this.f9994i != null;
    }

    @Override // y6.b
    public void a(Bundle bundle) {
        if (!q()) {
            r6.b.b("FlutterEngineCxnRegstry", "Attempted to notify ActivityAware plugins of onRestoreInstanceState, but no Activity was attached.");
            return;
        }
        m7.e i10 = m7.e.i("FlutterEngineConnectionRegistry#onRestoreInstanceState");
        try {
            this.f9991f.j(bundle);
            if (i10 != null) {
                i10.close();
            }
        } catch (Throwable th) {
            if (i10 != null) {
                try {
                    i10.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
            }
            throw th;
        }
    }

    @Override // y6.b
    public void b(Bundle bundle) {
        if (!q()) {
            r6.b.b("FlutterEngineCxnRegstry", "Attempted to notify ActivityAware plugins of onSaveInstanceState, but no Activity was attached.");
            return;
        }
        m7.e i10 = m7.e.i("FlutterEngineConnectionRegistry#onSaveInstanceState");
        try {
            this.f9991f.k(bundle);
            if (i10 != null) {
                i10.close();
            }
        } catch (Throwable th) {
            if (i10 != null) {
                try {
                    i10.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
            }
            throw th;
        }
    }

    @Override // y6.b
    public void c() {
        if (!q()) {
            r6.b.b("FlutterEngineCxnRegstry", "Attempted to notify ActivityAware plugins of onUserLeaveHint, but no Activity was attached.");
            return;
        }
        m7.e i10 = m7.e.i("FlutterEngineConnectionRegistry#onUserLeaveHint");
        try {
            this.f9991f.l();
            if (i10 != null) {
                i10.close();
            }
        } catch (Throwable th) {
            if (i10 != null) {
                try {
                    i10.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
            }
            throw th;
        }
    }

    @Override // y6.b
    public void d(Intent intent) {
        if (!q()) {
            r6.b.b("FlutterEngineCxnRegstry", "Attempted to notify ActivityAware plugins of onNewIntent, but no Activity was attached.");
            return;
        }
        m7.e i10 = m7.e.i("FlutterEngineConnectionRegistry#onNewIntent");
        try {
            this.f9991f.h(intent);
            if (i10 != null) {
                i10.close();
            }
        } catch (Throwable th) {
            if (i10 != null) {
                try {
                    i10.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
            }
            throw th;
        }
    }

    @Override // y6.b
    public void e(io.flutter.embedding.android.b<Activity> bVar, androidx.lifecycle.g gVar) {
        m7.e i10 = m7.e.i("FlutterEngineConnectionRegistry#attachToActivity");
        try {
            io.flutter.embedding.android.b<Activity> bVar2 = this.f9990e;
            if (bVar2 != null) {
                bVar2.c();
            }
            l();
            this.f9990e = bVar;
            i(bVar.d(), gVar);
            if (i10 != null) {
                i10.close();
            }
        } catch (Throwable th) {
            if (i10 != null) {
                try {
                    i10.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
            }
            throw th;
        }
    }

    @Override // y6.b
    public void f() {
        if (!q()) {
            r6.b.b("FlutterEngineCxnRegstry", "Attempted to detach plugins from an Activity when no Activity was attached.");
            return;
        }
        m7.e i10 = m7.e.i("FlutterEngineConnectionRegistry#detachFromActivity");
        try {
            for (y6.a aVar : this.f9989d.values()) {
                aVar.onDetachedFromActivity();
            }
            k();
            if (i10 != null) {
                i10.close();
            }
        } catch (Throwable th) {
            if (i10 != null) {
                try {
                    i10.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
            }
            throw th;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // x6.b
    public void g(x6.a aVar) {
        m7.e i10 = m7.e.i("FlutterEngineConnectionRegistry#add " + aVar.getClass().getSimpleName());
        try {
            if (p(aVar.getClass())) {
                r6.b.g("FlutterEngineCxnRegstry", "Attempted to register plugin (" + aVar + ") but it was already registered with this FlutterEngine (" + this.f9987b + ").");
                if (i10 != null) {
                    i10.close();
                    return;
                }
                return;
            }
            r6.b.f("FlutterEngineCxnRegstry", "Adding plugin: " + aVar);
            this.f9986a.put(aVar.getClass(), aVar);
            aVar.onAttachedToEngine(this.f9988c);
            if (aVar instanceof y6.a) {
                y6.a aVar2 = (y6.a) aVar;
                this.f9989d.put(aVar.getClass(), aVar2);
                if (q()) {
                    aVar2.onAttachedToActivity(this.f9991f);
                }
            }
            if (aVar instanceof c7.a) {
                c7.a aVar3 = (c7.a) aVar;
                this.f9993h.put(aVar.getClass(), aVar3);
                if (t()) {
                    aVar3.b(null);
                }
            }
            if (aVar instanceof z6.a) {
                z6.a aVar4 = (z6.a) aVar;
                this.f9995j.put(aVar.getClass(), aVar4);
                if (r()) {
                    aVar4.a(null);
                }
            }
            if (aVar instanceof a7.a) {
                a7.a aVar5 = (a7.a) aVar;
                this.f9997l.put(aVar.getClass(), aVar5);
                if (s()) {
                    aVar5.b(null);
                }
            }
            if (i10 != null) {
                i10.close();
            }
        } catch (Throwable th) {
            if (i10 != null) {
                try {
                    i10.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
            }
            throw th;
        }
    }

    @Override // y6.b
    public void h() {
        if (!q()) {
            r6.b.b("FlutterEngineCxnRegstry", "Attempted to detach plugins from an Activity when no Activity was attached.");
            return;
        }
        m7.e i10 = m7.e.i("FlutterEngineConnectionRegistry#detachFromActivityForConfigChanges");
        try {
            this.f9992g = true;
            for (y6.a aVar : this.f9989d.values()) {
                aVar.onDetachedFromActivityForConfigChanges();
            }
            k();
            if (i10 != null) {
                i10.close();
            }
        } catch (Throwable th) {
            if (i10 != null) {
                try {
                    i10.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
            }
            throw th;
        }
    }

    public void j() {
        r6.b.f("FlutterEngineCxnRegstry", "Destroying.");
        l();
        w();
    }

    public void m() {
        if (!r()) {
            r6.b.b("FlutterEngineCxnRegstry", "Attempted to detach plugins from a BroadcastReceiver when no BroadcastReceiver was attached.");
            return;
        }
        m7.e i10 = m7.e.i("FlutterEngineConnectionRegistry#detachFromBroadcastReceiver");
        try {
            for (z6.a aVar : this.f9995j.values()) {
                aVar.b();
            }
            if (i10 != null) {
                i10.close();
            }
        } catch (Throwable th) {
            if (i10 != null) {
                try {
                    i10.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
            }
            throw th;
        }
    }

    public void n() {
        if (!s()) {
            r6.b.b("FlutterEngineCxnRegstry", "Attempted to detach plugins from a ContentProvider when no ContentProvider was attached.");
            return;
        }
        m7.e i10 = m7.e.i("FlutterEngineConnectionRegistry#detachFromContentProvider");
        try {
            for (a7.a aVar : this.f9997l.values()) {
                aVar.a();
            }
            if (i10 != null) {
                i10.close();
            }
        } catch (Throwable th) {
            if (i10 != null) {
                try {
                    i10.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
            }
            throw th;
        }
    }

    public void o() {
        if (!t()) {
            r6.b.b("FlutterEngineCxnRegstry", "Attempted to detach plugins from a Service when no Service was attached.");
            return;
        }
        m7.e i10 = m7.e.i("FlutterEngineConnectionRegistry#detachFromService");
        try {
            for (c7.a aVar : this.f9993h.values()) {
                aVar.a();
            }
            this.f9994i = null;
            if (i10 != null) {
                i10.close();
            }
        } catch (Throwable th) {
            if (i10 != null) {
                try {
                    i10.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
            }
            throw th;
        }
    }

    @Override // y6.b
    public boolean onActivityResult(int i10, int i11, Intent intent) {
        if (!q()) {
            r6.b.b("FlutterEngineCxnRegstry", "Attempted to notify ActivityAware plugins of onActivityResult, but no Activity was attached.");
            return false;
        }
        m7.e i12 = m7.e.i("FlutterEngineConnectionRegistry#onActivityResult");
        try {
            boolean g10 = this.f9991f.g(i10, i11, intent);
            if (i12 != null) {
                i12.close();
            }
            return g10;
        } catch (Throwable th) {
            if (i12 != null) {
                try {
                    i12.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
            }
            throw th;
        }
    }

    @Override // y6.b
    public boolean onRequestPermissionsResult(int i10, String[] strArr, int[] iArr) {
        if (!q()) {
            r6.b.b("FlutterEngineCxnRegstry", "Attempted to notify ActivityAware plugins of onRequestPermissionsResult, but no Activity was attached.");
            return false;
        }
        m7.e i11 = m7.e.i("FlutterEngineConnectionRegistry#onRequestPermissionsResult");
        try {
            boolean i12 = this.f9991f.i(i10, strArr, iArr);
            if (i11 != null) {
                i11.close();
            }
            return i12;
        } catch (Throwable th) {
            if (i11 != null) {
                try {
                    i11.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
            }
            throw th;
        }
    }

    public boolean p(Class<? extends x6.a> cls) {
        return this.f9986a.containsKey(cls);
    }

    public void u(Class<? extends x6.a> cls) {
        x6.a aVar = this.f9986a.get(cls);
        if (aVar == null) {
            return;
        }
        m7.e i10 = m7.e.i("FlutterEngineConnectionRegistry#remove " + cls.getSimpleName());
        try {
            if (aVar instanceof y6.a) {
                if (q()) {
                    ((y6.a) aVar).onDetachedFromActivity();
                }
                this.f9989d.remove(cls);
            }
            if (aVar instanceof c7.a) {
                if (t()) {
                    ((c7.a) aVar).a();
                }
                this.f9993h.remove(cls);
            }
            if (aVar instanceof z6.a) {
                if (r()) {
                    ((z6.a) aVar).b();
                }
                this.f9995j.remove(cls);
            }
            if (aVar instanceof a7.a) {
                if (s()) {
                    ((a7.a) aVar).a();
                }
                this.f9997l.remove(cls);
            }
            aVar.onDetachedFromEngine(this.f9988c);
            this.f9986a.remove(cls);
            if (i10 != null) {
                i10.close();
            }
        } catch (Throwable th) {
            if (i10 != null) {
                try {
                    i10.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
            }
            throw th;
        }
    }

    public void v(Set<Class<? extends x6.a>> set) {
        for (Class<? extends x6.a> cls : set) {
            u(cls);
        }
    }

    public void w() {
        v(new HashSet(this.f9986a.keySet()));
        this.f9986a.clear();
    }
}
