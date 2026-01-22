package defpackage;

import android.support.v7.widget.RecyclerView;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.List;
/* compiled from: PG */
/* renamed from: ik  reason: default package */
/* loaded from: classes.dex */
public final class ik {
    public View d;
    public final pac e;
    public int c = 0;
    public final ij a = new ij();
    public final List b = new ArrayList();

    public ik(pac pacVar) {
        this.e = pacVar;
    }

    public final int a() {
        return this.e.H() - this.b.size();
    }

    public final int b(int i) {
        if (i < 0) {
            return -1;
        }
        int H = this.e.H();
        int i2 = i;
        while (i2 < H) {
            int a = i - (i2 - this.a.a(i2));
            if (a == 0) {
                while (this.a.f(i2)) {
                    i2++;
                }
                return i2;
            }
            i2 += a;
        }
        return -1;
    }

    public final int c() {
        return this.e.H();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final int d(View view) {
        int I = this.e.I(view);
        if (I == -1 || this.a.f(I)) {
            return -1;
        }
        return I - this.a.a(I);
    }

    public final View e(int i) {
        return this.e.J(b(i));
    }

    public final View f(int i) {
        return this.e.J(i);
    }

    public final void g(View view, int i, boolean z) {
        int b;
        if (i < 0) {
            b = this.e.H();
        } else {
            b = b(0);
        }
        this.a.c(b, z);
        if (z) {
            j(view);
        }
        pac pacVar = this.e;
        ((RecyclerView) pacVar.a).addView(view, b);
        lk g = RecyclerView.g(view);
        kp kpVar = ((RecyclerView) pacVar.a).m;
        if (kpVar != null && g != null) {
            kpVar.be(g);
        }
    }

    public final void h(View view, int i, ViewGroup.LayoutParams layoutParams, boolean z) {
        int b;
        if (i < 0) {
            b = this.e.H();
        } else {
            b = b(i);
        }
        this.a.c(b, z);
        if (z) {
            j(view);
        }
        pac pacVar = this.e;
        lk g = RecyclerView.g(view);
        if (g != null) {
            if (!g.x() && !g.A()) {
                throw new IllegalArgumentException("Called attach on a child which is not detached: " + g + ((RecyclerView) pacVar.a).j());
            }
            g.j();
        }
        ((RecyclerView) pacVar.a).attachViewToParent(view, b, layoutParams);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void i(int i) {
        ij ijVar = this.a;
        int b = b(i);
        ijVar.g(b);
        pac pacVar = this.e;
        View J = pacVar.J(b);
        if (J != null) {
            lk g = RecyclerView.g(J);
            if (g != null) {
                if (g.x() && !g.A()) {
                    throw new IllegalArgumentException("called detach on an already detached child " + g + ((RecyclerView) pacVar.a).j());
                }
                g.f(256);
            }
        } else {
            int i2 = RecyclerView.W;
        }
        ((RecyclerView) pacVar.a).detachViewFromParent(b);
    }

    public final void j(View view) {
        this.b.add(view);
        lk g = RecyclerView.g(view);
        if (g != null) {
            pac pacVar = this.e;
            int i = g.p;
            if (i != -1) {
                g.o = i;
            } else {
                g.o = g.a.getImportantForAccessibility();
            }
            ((RecyclerView) pacVar.a).al(g, 4);
        }
    }

    public final boolean k(View view) {
        return this.b.contains(view);
    }

    public final void l(View view) {
        if (this.b.remove(view)) {
            this.e.K(view);
        }
    }

    public final String toString() {
        return this.a.toString() + ", hidden list:" + this.b.size();
    }
}
