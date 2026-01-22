package androidx.camera.core.impl;

import androidx.camera.core.impl.h2;
import androidx.camera.core.impl.s2;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
/* loaded from: classes.dex */
public final class s2 {

    /* renamed from: a  reason: collision with root package name */
    private final String f2399a;

    /* renamed from: b  reason: collision with root package name */
    private final Map<String, b> f2400b = new LinkedHashMap();

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public interface a {
        boolean a(b bVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static final class b {

        /* renamed from: a  reason: collision with root package name */
        private final h2 f2401a;

        /* renamed from: b  reason: collision with root package name */
        private final u2<?> f2402b;

        /* renamed from: c  reason: collision with root package name */
        private boolean f2403c = false;

        /* renamed from: d  reason: collision with root package name */
        private boolean f2404d = false;

        b(h2 h2Var, u2<?> u2Var) {
            this.f2401a = h2Var;
            this.f2402b = u2Var;
        }

        boolean a() {
            return this.f2404d;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public boolean b() {
            return this.f2403c;
        }

        h2 c() {
            return this.f2401a;
        }

        u2<?> d() {
            return this.f2402b;
        }

        void e(boolean z9) {
            this.f2404d = z9;
        }

        void f(boolean z9) {
            this.f2403c = z9;
        }
    }

    public s2(String str) {
        this.f2399a = str;
    }

    private b i(String str, h2 h2Var, u2<?> u2Var) {
        b bVar = this.f2400b.get(str);
        if (bVar == null) {
            b bVar2 = new b(h2Var, u2Var);
            this.f2400b.put(str, bVar2);
            return bVar2;
        }
        return bVar;
    }

    private Collection<h2> j(a aVar) {
        ArrayList arrayList = new ArrayList();
        for (Map.Entry<String, b> entry : this.f2400b.entrySet()) {
            if (aVar == null || aVar.a(entry.getValue())) {
                arrayList.add(entry.getValue().c());
            }
        }
        return arrayList;
    }

    private Collection<u2<?>> k(a aVar) {
        ArrayList arrayList = new ArrayList();
        for (Map.Entry<String, b> entry : this.f2400b.entrySet()) {
            if (aVar == null || aVar.a(entry.getValue())) {
                arrayList.add(entry.getValue().d());
            }
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean m(b bVar) {
        return bVar.a() && bVar.b();
    }

    public h2.g d() {
        h2.g gVar = new h2.g();
        ArrayList arrayList = new ArrayList();
        for (Map.Entry<String, b> entry : this.f2400b.entrySet()) {
            b value = entry.getValue();
            if (value.a() && value.b()) {
                gVar.a(value.c());
                arrayList.add(entry.getKey());
            }
        }
        x.r0.a("UseCaseAttachState", "Active and attached use case: " + arrayList + " for camera: " + this.f2399a);
        return gVar;
    }

    public Collection<h2> e() {
        return Collections.unmodifiableCollection(j(new a() { // from class: androidx.camera.core.impl.r2
            @Override // androidx.camera.core.impl.s2.a
            public final boolean a(s2.b bVar) {
                boolean m10;
                m10 = s2.m(bVar);
                return m10;
            }
        }));
    }

    public h2.g f() {
        h2.g gVar = new h2.g();
        ArrayList arrayList = new ArrayList();
        for (Map.Entry<String, b> entry : this.f2400b.entrySet()) {
            b value = entry.getValue();
            if (value.b()) {
                gVar.a(value.c());
                arrayList.add(entry.getKey());
            }
        }
        x.r0.a("UseCaseAttachState", "All use case: " + arrayList + " for camera: " + this.f2399a);
        return gVar;
    }

    public Collection<h2> g() {
        return Collections.unmodifiableCollection(j(new a() { // from class: androidx.camera.core.impl.p2
            @Override // androidx.camera.core.impl.s2.a
            public final boolean a(s2.b bVar) {
                boolean b10;
                b10 = bVar.b();
                return b10;
            }
        }));
    }

    public Collection<u2<?>> h() {
        return Collections.unmodifiableCollection(k(new a() { // from class: androidx.camera.core.impl.q2
            @Override // androidx.camera.core.impl.s2.a
            public final boolean a(s2.b bVar) {
                boolean b10;
                b10 = bVar.b();
                return b10;
            }
        }));
    }

    public boolean l(String str) {
        if (this.f2400b.containsKey(str)) {
            return this.f2400b.get(str).b();
        }
        return false;
    }

    public void p(String str) {
        this.f2400b.remove(str);
    }

    public void q(String str, h2 h2Var, u2<?> u2Var) {
        i(str, h2Var, u2Var).e(true);
    }

    public void r(String str, h2 h2Var, u2<?> u2Var) {
        i(str, h2Var, u2Var).f(true);
    }

    public void s(String str) {
        if (this.f2400b.containsKey(str)) {
            b bVar = this.f2400b.get(str);
            bVar.f(false);
            if (bVar.a()) {
                return;
            }
            this.f2400b.remove(str);
        }
    }

    public void t(String str) {
        if (this.f2400b.containsKey(str)) {
            b bVar = this.f2400b.get(str);
            bVar.e(false);
            if (bVar.b()) {
                return;
            }
            this.f2400b.remove(str);
        }
    }

    public void u(String str, h2 h2Var, u2<?> u2Var) {
        if (this.f2400b.containsKey(str)) {
            b bVar = new b(h2Var, u2Var);
            b bVar2 = this.f2400b.get(str);
            bVar.f(bVar2.b());
            bVar.e(bVar2.a());
            this.f2400b.put(str, bVar);
        }
    }
}
