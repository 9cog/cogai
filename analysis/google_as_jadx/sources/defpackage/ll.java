package defpackage;

import android.os.Bundle;
import android.support.v7.widget.RecyclerView;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import java.util.Map;
import java.util.WeakHashMap;
/* compiled from: PG */
/* renamed from: ll  reason: default package */
/* loaded from: classes.dex */
public final class ll extends vu {
    final lm a;
    public final Map b = new WeakHashMap();

    public ll(lm lmVar) {
        this.a = lmVar;
    }

    @Override // defpackage.vu
    public final xt a(View view) {
        vu vuVar = (vu) this.b.get(view);
        if (vuVar != null) {
            return vuVar.a(view);
        }
        return super.a(view);
    }

    @Override // defpackage.vu
    public final void b(View view, AccessibilityEvent accessibilityEvent) {
        vu vuVar = (vu) this.b.get(view);
        if (vuVar != null) {
            vuVar.b(view, accessibilityEvent);
        } else {
            super.b(view, accessibilityEvent);
        }
    }

    @Override // defpackage.vu
    public final void c(View view, xq xqVar) {
        kw kwVar;
        if (!this.a.k() && (kwVar = this.a.a.n) != null) {
            kwVar.aI(view, xqVar);
            vu vuVar = (vu) this.b.get(view);
            if (vuVar != null) {
                vuVar.c(view, xqVar);
                return;
            } else {
                super.c(view, xqVar);
                return;
            }
        }
        super.c(view, xqVar);
    }

    @Override // defpackage.vu
    public final void d(View view, AccessibilityEvent accessibilityEvent) {
        vu vuVar = (vu) this.b.get(view);
        if (vuVar != null) {
            vuVar.d(view, accessibilityEvent);
        } else {
            super.d(view, accessibilityEvent);
        }
    }

    @Override // defpackage.vu
    public final void e(View view, int i) {
        vu vuVar = (vu) this.b.get(view);
        if (vuVar != null) {
            vuVar.e(view, i);
        } else {
            super.e(view, i);
        }
    }

    @Override // defpackage.vu
    public final void f(View view, AccessibilityEvent accessibilityEvent) {
        vu vuVar = (vu) this.b.get(view);
        if (vuVar != null) {
            vuVar.f(view, accessibilityEvent);
        } else {
            super.f(view, accessibilityEvent);
        }
    }

    @Override // defpackage.vu
    public final boolean g(View view, AccessibilityEvent accessibilityEvent) {
        vu vuVar = (vu) this.b.get(view);
        if (vuVar != null) {
            return vuVar.g(view, accessibilityEvent);
        }
        return super.g(view, accessibilityEvent);
    }

    @Override // defpackage.vu
    public final boolean h(ViewGroup viewGroup, View view, AccessibilityEvent accessibilityEvent) {
        vu vuVar = (vu) this.b.get(viewGroup);
        if (vuVar != null) {
            return vuVar.h(viewGroup, view, accessibilityEvent);
        }
        return super.h(viewGroup, view, accessibilityEvent);
    }

    @Override // defpackage.vu
    public final boolean i(View view, int i, Bundle bundle) {
        if (!this.a.k() && this.a.a.n != null) {
            vu vuVar = (vu) this.b.get(view);
            if (vuVar != null) {
                if (vuVar.i(view, i, bundle)) {
                    return true;
                }
            } else if (super.i(view, i, bundle)) {
                return true;
            }
            RecyclerView recyclerView = this.a.a.n.s;
            la laVar = recyclerView.e;
            lh lhVar = recyclerView.K;
            return false;
        }
        return super.i(view, i, bundle);
    }
}
