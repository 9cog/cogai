package androidx.recyclerview.widget;

import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import androidx.core.view.v0;
import java.util.Map;
import java.util.WeakHashMap;
import x0.r;
/* loaded from: classes.dex */
public class k extends androidx.core.view.a {

    /* renamed from: d  reason: collision with root package name */
    final RecyclerView f5131d;

    /* renamed from: e  reason: collision with root package name */
    private final a f5132e;

    /* loaded from: classes.dex */
    public static class a extends androidx.core.view.a {

        /* renamed from: d  reason: collision with root package name */
        final k f5133d;

        /* renamed from: e  reason: collision with root package name */
        private Map<View, androidx.core.view.a> f5134e = new WeakHashMap();

        public a(k kVar) {
            this.f5133d = kVar;
        }

        @Override // androidx.core.view.a
        public boolean a(View view, AccessibilityEvent accessibilityEvent) {
            androidx.core.view.a aVar = this.f5134e.get(view);
            return aVar != null ? aVar.a(view, accessibilityEvent) : super.a(view, accessibilityEvent);
        }

        @Override // androidx.core.view.a
        public r b(View view) {
            androidx.core.view.a aVar = this.f5134e.get(view);
            return aVar != null ? aVar.b(view) : super.b(view);
        }

        @Override // androidx.core.view.a
        public void f(View view, AccessibilityEvent accessibilityEvent) {
            androidx.core.view.a aVar = this.f5134e.get(view);
            if (aVar != null) {
                aVar.f(view, accessibilityEvent);
            } else {
                super.f(view, accessibilityEvent);
            }
        }

        @Override // androidx.core.view.a
        public void g(View view, x0.n nVar) {
            if (!this.f5133d.o() && this.f5133d.f5131d.getLayoutManager() != null) {
                this.f5133d.f5131d.getLayoutManager().U0(view, nVar);
                androidx.core.view.a aVar = this.f5134e.get(view);
                if (aVar != null) {
                    aVar.g(view, nVar);
                    return;
                }
            }
            super.g(view, nVar);
        }

        @Override // androidx.core.view.a
        public void h(View view, AccessibilityEvent accessibilityEvent) {
            androidx.core.view.a aVar = this.f5134e.get(view);
            if (aVar != null) {
                aVar.h(view, accessibilityEvent);
            } else {
                super.h(view, accessibilityEvent);
            }
        }

        @Override // androidx.core.view.a
        public boolean i(ViewGroup viewGroup, View view, AccessibilityEvent accessibilityEvent) {
            androidx.core.view.a aVar = this.f5134e.get(viewGroup);
            return aVar != null ? aVar.i(viewGroup, view, accessibilityEvent) : super.i(viewGroup, view, accessibilityEvent);
        }

        @Override // androidx.core.view.a
        public boolean j(View view, int i10, Bundle bundle) {
            if (this.f5133d.o() || this.f5133d.f5131d.getLayoutManager() == null) {
                return super.j(view, i10, bundle);
            }
            androidx.core.view.a aVar = this.f5134e.get(view);
            if (aVar != null) {
                if (aVar.j(view, i10, bundle)) {
                    return true;
                }
            } else if (super.j(view, i10, bundle)) {
                return true;
            }
            return this.f5133d.f5131d.getLayoutManager().o1(view, i10, bundle);
        }

        @Override // androidx.core.view.a
        public void l(View view, int i10) {
            androidx.core.view.a aVar = this.f5134e.get(view);
            if (aVar != null) {
                aVar.l(view, i10);
            } else {
                super.l(view, i10);
            }
        }

        @Override // androidx.core.view.a
        public void m(View view, AccessibilityEvent accessibilityEvent) {
            androidx.core.view.a aVar = this.f5134e.get(view);
            if (aVar != null) {
                aVar.m(view, accessibilityEvent);
            } else {
                super.m(view, accessibilityEvent);
            }
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public androidx.core.view.a n(View view) {
            return this.f5134e.remove(view);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public void o(View view) {
            androidx.core.view.a n10 = v0.n(view);
            if (n10 == null || n10 == this) {
                return;
            }
            this.f5134e.put(view, n10);
        }
    }

    public k(RecyclerView recyclerView) {
        this.f5131d = recyclerView;
        androidx.core.view.a n10 = n();
        this.f5132e = (n10 == null || !(n10 instanceof a)) ? new a(this) : (a) n10;
    }

    @Override // androidx.core.view.a
    public void f(View view, AccessibilityEvent accessibilityEvent) {
        super.f(view, accessibilityEvent);
        if (!(view instanceof RecyclerView) || o()) {
            return;
        }
        RecyclerView recyclerView = (RecyclerView) view;
        if (recyclerView.getLayoutManager() != null) {
            recyclerView.getLayoutManager().Q0(accessibilityEvent);
        }
    }

    @Override // androidx.core.view.a
    public void g(View view, x0.n nVar) {
        super.g(view, nVar);
        if (o() || this.f5131d.getLayoutManager() == null) {
            return;
        }
        this.f5131d.getLayoutManager().T0(nVar);
    }

    @Override // androidx.core.view.a
    public boolean j(View view, int i10, Bundle bundle) {
        if (super.j(view, i10, bundle)) {
            return true;
        }
        if (o() || this.f5131d.getLayoutManager() == null) {
            return false;
        }
        return this.f5131d.getLayoutManager().m1(i10, bundle);
    }

    public androidx.core.view.a n() {
        return this.f5132e;
    }

    boolean o() {
        return this.f5131d.l0();
    }
}
