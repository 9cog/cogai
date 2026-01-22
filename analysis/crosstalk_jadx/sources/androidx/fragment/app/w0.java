package androidx.fragment.app;

import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.core.os.e;
import androidx.fragment.app.w0;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.ListIterator;
import java.util.Set;
/* loaded from: classes.dex */
public abstract class w0 {

    /* renamed from: f  reason: collision with root package name */
    public static final a f4513f = new a(null);

    /* renamed from: a  reason: collision with root package name */
    private final ViewGroup f4514a;

    /* renamed from: b  reason: collision with root package name */
    private final List<c> f4515b;

    /* renamed from: c  reason: collision with root package name */
    private final List<c> f4516c;

    /* renamed from: d  reason: collision with root package name */
    private boolean f4517d;

    /* renamed from: e  reason: collision with root package name */
    private boolean f4518e;

    /* loaded from: classes.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(kotlin.jvm.internal.g gVar) {
            this();
        }

        public final w0 a(ViewGroup container, f0 fragmentManager) {
            kotlin.jvm.internal.k.e(container, "container");
            kotlin.jvm.internal.k.e(fragmentManager, "fragmentManager");
            y0 B0 = fragmentManager.B0();
            kotlin.jvm.internal.k.d(B0, "fragmentManager.specialEffectsControllerFactory");
            return b(container, B0);
        }

        public final w0 b(ViewGroup container, y0 factory) {
            kotlin.jvm.internal.k.e(container, "container");
            kotlin.jvm.internal.k.e(factory, "factory");
            int i10 = l1.b.f11542b;
            Object tag = container.getTag(i10);
            if (tag instanceof w0) {
                return (w0) tag;
            }
            w0 a10 = factory.a(container);
            kotlin.jvm.internal.k.d(a10, "factory.createController(container)");
            container.setTag(i10, a10);
            return a10;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static final class b extends c {

        /* renamed from: h  reason: collision with root package name */
        private final m0 f4519h;

        /* JADX WARN: Illegal instructions before constructor call */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public b(c.b finalState, c.a lifecycleImpact, m0 fragmentStateManager, androidx.core.os.e cancellationSignal) {
            super(finalState, lifecycleImpact, r0, cancellationSignal);
            kotlin.jvm.internal.k.e(finalState, "finalState");
            kotlin.jvm.internal.k.e(lifecycleImpact, "lifecycleImpact");
            kotlin.jvm.internal.k.e(fragmentStateManager, "fragmentStateManager");
            kotlin.jvm.internal.k.e(cancellationSignal, "cancellationSignal");
            Fragment k10 = fragmentStateManager.k();
            kotlin.jvm.internal.k.d(k10, "fragmentStateManager.fragment");
            this.f4519h = fragmentStateManager;
        }

        @Override // androidx.fragment.app.w0.c
        public void e() {
            super.e();
            this.f4519h.m();
        }

        @Override // androidx.fragment.app.w0.c
        public void n() {
            if (i() != c.a.ADDING) {
                if (i() == c.a.REMOVING) {
                    Fragment k10 = this.f4519h.k();
                    kotlin.jvm.internal.k.d(k10, "fragmentStateManager.fragment");
                    View N1 = k10.N1();
                    kotlin.jvm.internal.k.d(N1, "fragment.requireView()");
                    if (f0.J0(2)) {
                        Log.v("FragmentManager", "Clearing focus " + N1.findFocus() + " on view " + N1 + " for Fragment " + k10);
                    }
                    N1.clearFocus();
                    return;
                }
                return;
            }
            Fragment k11 = this.f4519h.k();
            kotlin.jvm.internal.k.d(k11, "fragmentStateManager.fragment");
            View findFocus = k11.M.findFocus();
            if (findFocus != null) {
                k11.T1(findFocus);
                if (f0.J0(2)) {
                    Log.v("FragmentManager", "requestFocus: Saved focused view " + findFocus + " for Fragment " + k11);
                }
            }
            View N12 = h().N1();
            kotlin.jvm.internal.k.d(N12, "this.fragment.requireView()");
            if (N12.getParent() == null) {
                this.f4519h.b();
                N12.setAlpha(0.0f);
            }
            if ((N12.getAlpha() == 0.0f) && N12.getVisibility() == 0) {
                N12.setVisibility(4);
            }
            N12.setAlpha(k11.h0());
        }
    }

    /* loaded from: classes.dex */
    public static class c {

        /* renamed from: a  reason: collision with root package name */
        private b f4520a;

        /* renamed from: b  reason: collision with root package name */
        private a f4521b;

        /* renamed from: c  reason: collision with root package name */
        private final Fragment f4522c;

        /* renamed from: d  reason: collision with root package name */
        private final List<Runnable> f4523d;

        /* renamed from: e  reason: collision with root package name */
        private final Set<androidx.core.os.e> f4524e;

        /* renamed from: f  reason: collision with root package name */
        private boolean f4525f;

        /* renamed from: g  reason: collision with root package name */
        private boolean f4526g;

        /* loaded from: classes.dex */
        public enum a {
            NONE,
            ADDING,
            REMOVING
        }

        /* loaded from: classes.dex */
        public enum b {
            REMOVED,
            VISIBLE,
            GONE,
            INVISIBLE;
            
            public static final a Companion = new a(null);

            /* loaded from: classes.dex */
            public static final class a {
                private a() {
                }

                public /* synthetic */ a(kotlin.jvm.internal.g gVar) {
                    this();
                }

                public final b a(View view) {
                    kotlin.jvm.internal.k.e(view, "<this>");
                    return (((view.getAlpha() > 0.0f ? 1 : (view.getAlpha() == 0.0f ? 0 : -1)) == 0) && view.getVisibility() == 0) ? b.INVISIBLE : b(view.getVisibility());
                }

                public final b b(int i10) {
                    if (i10 != 0) {
                        if (i10 != 4) {
                            if (i10 == 8) {
                                return b.GONE;
                            }
                            throw new IllegalArgumentException("Unknown visibility " + i10);
                        }
                        return b.INVISIBLE;
                    }
                    return b.VISIBLE;
                }
            }

            /* renamed from: androidx.fragment.app.w0$c$b$b  reason: collision with other inner class name */
            /* loaded from: classes.dex */
            public /* synthetic */ class C0052b {

                /* renamed from: a  reason: collision with root package name */
                public static final /* synthetic */ int[] f4527a;

                static {
                    int[] iArr = new int[b.values().length];
                    try {
                        iArr[b.REMOVED.ordinal()] = 1;
                    } catch (NoSuchFieldError unused) {
                    }
                    try {
                        iArr[b.VISIBLE.ordinal()] = 2;
                    } catch (NoSuchFieldError unused2) {
                    }
                    try {
                        iArr[b.GONE.ordinal()] = 3;
                    } catch (NoSuchFieldError unused3) {
                    }
                    try {
                        iArr[b.INVISIBLE.ordinal()] = 4;
                    } catch (NoSuchFieldError unused4) {
                    }
                    f4527a = iArr;
                }
            }

            public static final b k(int i10) {
                return Companion.b(i10);
            }

            public final void i(View view) {
                int i10;
                kotlin.jvm.internal.k.e(view, "view");
                int i11 = C0052b.f4527a[ordinal()];
                if (i11 == 1) {
                    ViewParent parent = view.getParent();
                    ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
                    if (viewGroup != null) {
                        if (f0.J0(2)) {
                            Log.v("FragmentManager", "SpecialEffectsController: Removing view " + view + " from container " + viewGroup);
                        }
                        viewGroup.removeView(view);
                        return;
                    }
                    return;
                }
                if (i11 == 2) {
                    if (f0.J0(2)) {
                        Log.v("FragmentManager", "SpecialEffectsController: Setting view " + view + " to VISIBLE");
                    }
                    i10 = 0;
                } else if (i11 != 3) {
                    if (i11 != 4) {
                        return;
                    }
                    if (f0.J0(2)) {
                        Log.v("FragmentManager", "SpecialEffectsController: Setting view " + view + " to INVISIBLE");
                    }
                    view.setVisibility(4);
                    return;
                } else {
                    if (f0.J0(2)) {
                        Log.v("FragmentManager", "SpecialEffectsController: Setting view " + view + " to GONE");
                    }
                    i10 = 8;
                }
                view.setVisibility(i10);
            }
        }

        /* renamed from: androidx.fragment.app.w0$c$c  reason: collision with other inner class name */
        /* loaded from: classes.dex */
        public /* synthetic */ class C0053c {

            /* renamed from: a  reason: collision with root package name */
            public static final /* synthetic */ int[] f4528a;

            static {
                int[] iArr = new int[a.values().length];
                try {
                    iArr[a.ADDING.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[a.REMOVING.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[a.NONE.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                f4528a = iArr;
            }
        }

        public c(b finalState, a lifecycleImpact, Fragment fragment, androidx.core.os.e cancellationSignal) {
            kotlin.jvm.internal.k.e(finalState, "finalState");
            kotlin.jvm.internal.k.e(lifecycleImpact, "lifecycleImpact");
            kotlin.jvm.internal.k.e(fragment, "fragment");
            kotlin.jvm.internal.k.e(cancellationSignal, "cancellationSignal");
            this.f4520a = finalState;
            this.f4521b = lifecycleImpact;
            this.f4522c = fragment;
            this.f4523d = new ArrayList();
            this.f4524e = new LinkedHashSet();
            cancellationSignal.c(new e.a() { // from class: androidx.fragment.app.x0
                @Override // androidx.core.os.e.a
                public final void onCancel() {
                    w0.c.b(w0.c.this);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void b(c this$0) {
            kotlin.jvm.internal.k.e(this$0, "this$0");
            this$0.d();
        }

        public final void c(Runnable listener) {
            kotlin.jvm.internal.k.e(listener, "listener");
            this.f4523d.add(listener);
        }

        public final void d() {
            Set<androidx.core.os.e> I;
            if (this.f4525f) {
                return;
            }
            this.f4525f = true;
            if (this.f4524e.isEmpty()) {
                e();
                return;
            }
            I = p7.v.I(this.f4524e);
            for (androidx.core.os.e eVar : I) {
                eVar.a();
            }
        }

        public void e() {
            if (this.f4526g) {
                return;
            }
            if (f0.J0(2)) {
                Log.v("FragmentManager", "SpecialEffectsController: " + this + " has called complete.");
            }
            this.f4526g = true;
            for (Runnable runnable : this.f4523d) {
                runnable.run();
            }
        }

        public final void f(androidx.core.os.e signal) {
            kotlin.jvm.internal.k.e(signal, "signal");
            if (this.f4524e.remove(signal) && this.f4524e.isEmpty()) {
                e();
            }
        }

        public final b g() {
            return this.f4520a;
        }

        public final Fragment h() {
            return this.f4522c;
        }

        public final a i() {
            return this.f4521b;
        }

        public final boolean j() {
            return this.f4525f;
        }

        public final boolean k() {
            return this.f4526g;
        }

        public final void l(androidx.core.os.e signal) {
            kotlin.jvm.internal.k.e(signal, "signal");
            n();
            this.f4524e.add(signal);
        }

        public final void m(b finalState, a lifecycleImpact) {
            a aVar;
            kotlin.jvm.internal.k.e(finalState, "finalState");
            kotlin.jvm.internal.k.e(lifecycleImpact, "lifecycleImpact");
            int i10 = C0053c.f4528a[lifecycleImpact.ordinal()];
            if (i10 != 1) {
                if (i10 != 2) {
                    if (i10 == 3 && this.f4520a != b.REMOVED) {
                        if (f0.J0(2)) {
                            Log.v("FragmentManager", "SpecialEffectsController: For fragment " + this.f4522c + " mFinalState = " + this.f4520a + " -> " + finalState + '.');
                        }
                        this.f4520a = finalState;
                        return;
                    }
                    return;
                }
                if (f0.J0(2)) {
                    Log.v("FragmentManager", "SpecialEffectsController: For fragment " + this.f4522c + " mFinalState = " + this.f4520a + " -> REMOVED. mLifecycleImpact  = " + this.f4521b + " to REMOVING.");
                }
                this.f4520a = b.REMOVED;
                aVar = a.REMOVING;
            } else if (this.f4520a != b.REMOVED) {
                return;
            } else {
                if (f0.J0(2)) {
                    Log.v("FragmentManager", "SpecialEffectsController: For fragment " + this.f4522c + " mFinalState = REMOVED -> VISIBLE. mLifecycleImpact = " + this.f4521b + " to ADDING.");
                }
                this.f4520a = b.VISIBLE;
                aVar = a.ADDING;
            }
            this.f4521b = aVar;
        }

        public void n() {
        }

        public String toString() {
            String hexString = Integer.toHexString(System.identityHashCode(this));
            return "Operation {" + hexString + "} {finalState = " + this.f4520a + " lifecycleImpact = " + this.f4521b + " fragment = " + this.f4522c + '}';
        }
    }

    /* loaded from: classes.dex */
    public /* synthetic */ class d {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f4529a;

        static {
            int[] iArr = new int[c.a.values().length];
            try {
                iArr[c.a.NONE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            f4529a = iArr;
        }
    }

    public w0(ViewGroup container) {
        kotlin.jvm.internal.k.e(container, "container");
        this.f4514a = container;
        this.f4515b = new ArrayList();
        this.f4516c = new ArrayList();
    }

    private final void c(c.b bVar, c.a aVar, m0 m0Var) {
        synchronized (this.f4515b) {
            androidx.core.os.e eVar = new androidx.core.os.e();
            Fragment k10 = m0Var.k();
            kotlin.jvm.internal.k.d(k10, "fragmentStateManager.fragment");
            c l10 = l(k10);
            if (l10 != null) {
                l10.m(bVar, aVar);
                return;
            }
            final b bVar2 = new b(bVar, aVar, m0Var, eVar);
            this.f4515b.add(bVar2);
            bVar2.c(new Runnable() { // from class: androidx.fragment.app.u0
                @Override // java.lang.Runnable
                public final void run() {
                    w0.d(w0.this, bVar2);
                }
            });
            bVar2.c(new Runnable() { // from class: androidx.fragment.app.v0
                @Override // java.lang.Runnable
                public final void run() {
                    w0.e(w0.this, bVar2);
                }
            });
            o7.r rVar = o7.r.f12379a;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void d(w0 this$0, b operation) {
        kotlin.jvm.internal.k.e(this$0, "this$0");
        kotlin.jvm.internal.k.e(operation, "$operation");
        if (this$0.f4515b.contains(operation)) {
            c.b g10 = operation.g();
            View view = operation.h().M;
            kotlin.jvm.internal.k.d(view, "operation.fragment.mView");
            g10.i(view);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void e(w0 this$0, b operation) {
        kotlin.jvm.internal.k.e(this$0, "this$0");
        kotlin.jvm.internal.k.e(operation, "$operation");
        this$0.f4515b.remove(operation);
        this$0.f4516c.remove(operation);
    }

    private final c l(Fragment fragment) {
        Object obj;
        boolean z9;
        Iterator<T> it = this.f4515b.iterator();
        while (true) {
            if (!it.hasNext()) {
                obj = null;
                break;
            }
            obj = it.next();
            c cVar = (c) obj;
            if (!kotlin.jvm.internal.k.a(cVar.h(), fragment) || cVar.j()) {
                z9 = false;
                continue;
            } else {
                z9 = true;
                continue;
            }
            if (z9) {
                break;
            }
        }
        return (c) obj;
    }

    private final c m(Fragment fragment) {
        Object obj;
        boolean z9;
        Iterator<T> it = this.f4516c.iterator();
        while (true) {
            if (!it.hasNext()) {
                obj = null;
                break;
            }
            obj = it.next();
            c cVar = (c) obj;
            if (!kotlin.jvm.internal.k.a(cVar.h(), fragment) || cVar.j()) {
                z9 = false;
                continue;
            } else {
                z9 = true;
                continue;
            }
            if (z9) {
                break;
            }
        }
        return (c) obj;
    }

    public static final w0 r(ViewGroup viewGroup, f0 f0Var) {
        return f4513f.a(viewGroup, f0Var);
    }

    public static final w0 s(ViewGroup viewGroup, y0 y0Var) {
        return f4513f.b(viewGroup, y0Var);
    }

    private final void u() {
        for (c cVar : this.f4515b) {
            if (cVar.i() == c.a.ADDING) {
                View N1 = cVar.h().N1();
                kotlin.jvm.internal.k.d(N1, "fragment.requireView()");
                cVar.m(c.b.Companion.b(N1.getVisibility()), c.a.NONE);
            }
        }
    }

    public final void f(c.b finalState, m0 fragmentStateManager) {
        kotlin.jvm.internal.k.e(finalState, "finalState");
        kotlin.jvm.internal.k.e(fragmentStateManager, "fragmentStateManager");
        if (f0.J0(2)) {
            Log.v("FragmentManager", "SpecialEffectsController: Enqueuing add operation for fragment " + fragmentStateManager.k());
        }
        c(finalState, c.a.ADDING, fragmentStateManager);
    }

    public final void g(m0 fragmentStateManager) {
        kotlin.jvm.internal.k.e(fragmentStateManager, "fragmentStateManager");
        if (f0.J0(2)) {
            Log.v("FragmentManager", "SpecialEffectsController: Enqueuing hide operation for fragment " + fragmentStateManager.k());
        }
        c(c.b.GONE, c.a.NONE, fragmentStateManager);
    }

    public final void h(m0 fragmentStateManager) {
        kotlin.jvm.internal.k.e(fragmentStateManager, "fragmentStateManager");
        if (f0.J0(2)) {
            Log.v("FragmentManager", "SpecialEffectsController: Enqueuing remove operation for fragment " + fragmentStateManager.k());
        }
        c(c.b.REMOVED, c.a.REMOVING, fragmentStateManager);
    }

    public final void i(m0 fragmentStateManager) {
        kotlin.jvm.internal.k.e(fragmentStateManager, "fragmentStateManager");
        if (f0.J0(2)) {
            Log.v("FragmentManager", "SpecialEffectsController: Enqueuing show operation for fragment " + fragmentStateManager.k());
        }
        c(c.b.VISIBLE, c.a.NONE, fragmentStateManager);
    }

    public abstract void j(List<c> list, boolean z9);

    public final void k() {
        List<c> H;
        List<c> H2;
        if (this.f4518e) {
            return;
        }
        if (!androidx.core.view.v0.U(this.f4514a)) {
            n();
            this.f4517d = false;
            return;
        }
        synchronized (this.f4515b) {
            if (!this.f4515b.isEmpty()) {
                H = p7.v.H(this.f4516c);
                this.f4516c.clear();
                for (c cVar : H) {
                    if (f0.J0(2)) {
                        Log.v("FragmentManager", "SpecialEffectsController: Cancelling operation " + cVar);
                    }
                    cVar.d();
                    if (!cVar.k()) {
                        this.f4516c.add(cVar);
                    }
                }
                u();
                H2 = p7.v.H(this.f4515b);
                this.f4515b.clear();
                this.f4516c.addAll(H2);
                if (f0.J0(2)) {
                    Log.v("FragmentManager", "SpecialEffectsController: Executing pending operations");
                }
                for (c cVar2 : H2) {
                    cVar2.n();
                }
                j(H2, this.f4517d);
                this.f4517d = false;
                if (f0.J0(2)) {
                    Log.v("FragmentManager", "SpecialEffectsController: Finished executing pending operations");
                }
            }
            o7.r rVar = o7.r.f12379a;
        }
    }

    public final void n() {
        List<c> H;
        List<c> H2;
        if (f0.J0(2)) {
            Log.v("FragmentManager", "SpecialEffectsController: Forcing all operations to complete");
        }
        boolean U = androidx.core.view.v0.U(this.f4514a);
        synchronized (this.f4515b) {
            u();
            for (c cVar : this.f4515b) {
                cVar.n();
            }
            H = p7.v.H(this.f4516c);
            for (c cVar2 : H) {
                if (f0.J0(2)) {
                    Log.v("FragmentManager", "SpecialEffectsController: " + (U ? "" : "Container " + this.f4514a + " is not attached to window. ") + "Cancelling running operation " + cVar2);
                }
                cVar2.d();
            }
            H2 = p7.v.H(this.f4515b);
            for (c cVar3 : H2) {
                if (f0.J0(2)) {
                    Log.v("FragmentManager", "SpecialEffectsController: " + (U ? "" : "Container " + this.f4514a + " is not attached to window. ") + "Cancelling pending operation " + cVar3);
                }
                cVar3.d();
            }
            o7.r rVar = o7.r.f12379a;
        }
    }

    public final void o() {
        if (this.f4518e) {
            if (f0.J0(2)) {
                Log.v("FragmentManager", "SpecialEffectsController: Forcing postponed operations");
            }
            this.f4518e = false;
            k();
        }
    }

    public final c.a p(m0 fragmentStateManager) {
        kotlin.jvm.internal.k.e(fragmentStateManager, "fragmentStateManager");
        Fragment k10 = fragmentStateManager.k();
        kotlin.jvm.internal.k.d(k10, "fragmentStateManager.fragment");
        c l10 = l(k10);
        c.a i10 = l10 != null ? l10.i() : null;
        c m10 = m(k10);
        c.a i11 = m10 != null ? m10.i() : null;
        int i12 = i10 == null ? -1 : d.f4529a[i10.ordinal()];
        return (i12 == -1 || i12 == 1) ? i11 : i10;
    }

    public final ViewGroup q() {
        return this.f4514a;
    }

    public final void t() {
        c cVar;
        boolean z9;
        synchronized (this.f4515b) {
            u();
            List<c> list = this.f4515b;
            ListIterator<c> listIterator = list.listIterator(list.size());
            while (true) {
                if (!listIterator.hasPrevious()) {
                    cVar = null;
                    break;
                }
                cVar = listIterator.previous();
                c cVar2 = cVar;
                c.b.a aVar = c.b.Companion;
                View view = cVar2.h().M;
                kotlin.jvm.internal.k.d(view, "operation.fragment.mView");
                c.b a10 = aVar.a(view);
                c.b g10 = cVar2.g();
                c.b bVar = c.b.VISIBLE;
                if (g10 != bVar || a10 == bVar) {
                    z9 = false;
                    continue;
                } else {
                    z9 = true;
                    continue;
                }
                if (z9) {
                    break;
                }
            }
            c cVar3 = cVar;
            Fragment h10 = cVar3 != null ? cVar3.h() : null;
            this.f4518e = h10 != null ? h10.A0() : false;
            o7.r rVar = o7.r.f12379a;
        }
    }

    public final void v(boolean z9) {
        this.f4517d = z9;
    }
}
