package androidx.lifecycle;

import android.annotation.SuppressLint;
import androidx.lifecycle.g;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
/* loaded from: classes.dex */
public class m extends g {

    /* renamed from: j  reason: collision with root package name */
    public static final a f4622j = new a(null);

    /* renamed from: b  reason: collision with root package name */
    private final boolean f4623b;

    /* renamed from: c  reason: collision with root package name */
    private m.a<k, b> f4624c;

    /* renamed from: d  reason: collision with root package name */
    private g.b f4625d;

    /* renamed from: e  reason: collision with root package name */
    private final WeakReference<l> f4626e;

    /* renamed from: f  reason: collision with root package name */
    private int f4627f;

    /* renamed from: g  reason: collision with root package name */
    private boolean f4628g;

    /* renamed from: h  reason: collision with root package name */
    private boolean f4629h;

    /* renamed from: i  reason: collision with root package name */
    private ArrayList<g.b> f4630i;

    /* loaded from: classes.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(kotlin.jvm.internal.g gVar) {
            this();
        }

        public final g.b a(g.b state1, g.b bVar) {
            kotlin.jvm.internal.k.e(state1, "state1");
            return (bVar == null || bVar.compareTo(state1) >= 0) ? state1 : bVar;
        }
    }

    /* loaded from: classes.dex */
    public static final class b {

        /* renamed from: a  reason: collision with root package name */
        private g.b f4631a;

        /* renamed from: b  reason: collision with root package name */
        private j f4632b;

        public b(k kVar, g.b initialState) {
            kotlin.jvm.internal.k.e(initialState, "initialState");
            kotlin.jvm.internal.k.b(kVar);
            this.f4632b = o.f(kVar);
            this.f4631a = initialState;
        }

        public final void a(l lVar, g.a event) {
            kotlin.jvm.internal.k.e(event, "event");
            g.b k10 = event.k();
            this.f4631a = m.f4622j.a(this.f4631a, k10);
            j jVar = this.f4632b;
            kotlin.jvm.internal.k.b(lVar);
            jVar.g(lVar, event);
            this.f4631a = k10;
        }

        public final g.b b() {
            return this.f4631a;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public m(l provider) {
        this(provider, true);
        kotlin.jvm.internal.k.e(provider, "provider");
    }

    private m(l lVar, boolean z9) {
        this.f4623b = z9;
        this.f4624c = new m.a<>();
        this.f4625d = g.b.INITIALIZED;
        this.f4630i = new ArrayList<>();
        this.f4626e = new WeakReference<>(lVar);
    }

    private final void d(l lVar) {
        Iterator<Map.Entry<k, b>> descendingIterator = this.f4624c.descendingIterator();
        kotlin.jvm.internal.k.d(descendingIterator, "observerMap.descendingIterator()");
        while (descendingIterator.hasNext() && !this.f4629h) {
            Map.Entry<k, b> next = descendingIterator.next();
            kotlin.jvm.internal.k.d(next, "next()");
            k key = next.getKey();
            b value = next.getValue();
            while (value.b().compareTo(this.f4625d) > 0 && !this.f4629h && this.f4624c.contains(key)) {
                g.a a10 = g.a.Companion.a(value.b());
                if (a10 == null) {
                    throw new IllegalStateException("no event down from " + value.b());
                }
                l(a10.k());
                value.a(lVar, a10);
                k();
            }
        }
    }

    private final g.b e(k kVar) {
        b value;
        Map.Entry<k, b> x9 = this.f4624c.x(kVar);
        g.b bVar = null;
        g.b b10 = (x9 == null || (value = x9.getValue()) == null) ? null : value.b();
        if (!this.f4630i.isEmpty()) {
            ArrayList<g.b> arrayList = this.f4630i;
            bVar = arrayList.get(arrayList.size() - 1);
        }
        a aVar = f4622j;
        return aVar.a(aVar.a(this.f4625d, b10), bVar);
    }

    @SuppressLint({"RestrictedApi"})
    private final void f(String str) {
        if (!this.f4623b || l.c.f().b()) {
            return;
        }
        throw new IllegalStateException(("Method " + str + " must be called on the main thread").toString());
    }

    private final void g(l lVar) {
        m.b<k, b>.d o10 = this.f4624c.o();
        kotlin.jvm.internal.k.d(o10, "observerMap.iteratorWithAdditions()");
        while (o10.hasNext() && !this.f4629h) {
            Map.Entry next = o10.next();
            k kVar = (k) next.getKey();
            b bVar = (b) next.getValue();
            while (bVar.b().compareTo(this.f4625d) < 0 && !this.f4629h && this.f4624c.contains(kVar)) {
                l(bVar.b());
                g.a b10 = g.a.Companion.b(bVar.b());
                if (b10 == null) {
                    throw new IllegalStateException("no event up from " + bVar.b());
                }
                bVar.a(lVar, b10);
                k();
            }
        }
    }

    private final boolean i() {
        if (this.f4624c.size() == 0) {
            return true;
        }
        Map.Entry<k, b> g10 = this.f4624c.g();
        kotlin.jvm.internal.k.b(g10);
        g.b b10 = g10.getValue().b();
        Map.Entry<k, b> s9 = this.f4624c.s();
        kotlin.jvm.internal.k.b(s9);
        g.b b11 = s9.getValue().b();
        return b10 == b11 && this.f4625d == b11;
    }

    private final void j(g.b bVar) {
        g.b bVar2 = this.f4625d;
        if (bVar2 == bVar) {
            return;
        }
        if (!((bVar2 == g.b.INITIALIZED && bVar == g.b.DESTROYED) ? false : true)) {
            throw new IllegalStateException(("no event down from " + this.f4625d + " in component " + this.f4626e.get()).toString());
        }
        this.f4625d = bVar;
        if (this.f4628g || this.f4627f != 0) {
            this.f4629h = true;
            return;
        }
        this.f4628g = true;
        n();
        this.f4628g = false;
        if (this.f4625d == g.b.DESTROYED) {
            this.f4624c = new m.a<>();
        }
    }

    private final void k() {
        ArrayList<g.b> arrayList = this.f4630i;
        arrayList.remove(arrayList.size() - 1);
    }

    private final void l(g.b bVar) {
        this.f4630i.add(bVar);
    }

    private final void n() {
        l lVar = this.f4626e.get();
        if (lVar == null) {
            throw new IllegalStateException("LifecycleOwner of this LifecycleRegistry is already garbage collected. It is too late to change lifecycle state.");
        }
        while (true) {
            boolean i10 = i();
            this.f4629h = false;
            if (i10) {
                return;
            }
            g.b bVar = this.f4625d;
            Map.Entry<k, b> g10 = this.f4624c.g();
            kotlin.jvm.internal.k.b(g10);
            if (bVar.compareTo(g10.getValue().b()) < 0) {
                d(lVar);
            }
            Map.Entry<k, b> s9 = this.f4624c.s();
            if (!this.f4629h && s9 != null && this.f4625d.compareTo(s9.getValue().b()) > 0) {
                g(lVar);
            }
        }
    }

    @Override // androidx.lifecycle.g
    public void a(k observer) {
        l lVar;
        kotlin.jvm.internal.k.e(observer, "observer");
        f("addObserver");
        g.b bVar = this.f4625d;
        g.b bVar2 = g.b.DESTROYED;
        if (bVar != bVar2) {
            bVar2 = g.b.INITIALIZED;
        }
        b bVar3 = new b(observer, bVar2);
        if (this.f4624c.v(observer, bVar3) == null && (lVar = this.f4626e.get()) != null) {
            boolean z9 = this.f4627f != 0 || this.f4628g;
            g.b e10 = e(observer);
            this.f4627f++;
            while (bVar3.b().compareTo(e10) < 0 && this.f4624c.contains(observer)) {
                l(bVar3.b());
                g.a b10 = g.a.Companion.b(bVar3.b());
                if (b10 == null) {
                    throw new IllegalStateException("no event up from " + bVar3.b());
                }
                bVar3.a(lVar, b10);
                k();
                e10 = e(observer);
            }
            if (!z9) {
                n();
            }
            this.f4627f--;
        }
    }

    @Override // androidx.lifecycle.g
    public g.b b() {
        return this.f4625d;
    }

    @Override // androidx.lifecycle.g
    public void c(k observer) {
        kotlin.jvm.internal.k.e(observer, "observer");
        f("removeObserver");
        this.f4624c.w(observer);
    }

    public void h(g.a event) {
        kotlin.jvm.internal.k.e(event, "event");
        f("handleLifecycleEvent");
        j(event.k());
    }

    public void m(g.b state) {
        kotlin.jvm.internal.k.e(state, "state");
        f("setCurrentState");
        j(state);
    }
}
