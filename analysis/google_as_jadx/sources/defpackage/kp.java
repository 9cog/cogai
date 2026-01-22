package defpackage;

import android.os.Trace;
import android.support.v7.widget.RecyclerView;
import android.view.ViewGroup;
/* compiled from: PG */
/* renamed from: kp  reason: default package */
/* loaded from: classes.dex */
public abstract class kp {
    public final kq a = new kq();
    public boolean b = false;
    public int c = 1;

    public int aZ(kp kpVar, lk lkVar, int i) {
        if (kpVar == this) {
            return i;
        }
        return -1;
    }

    public abstract int b();

    public int ba(int i) {
        return 0;
    }

    public long bb(int i) {
        return -1L;
    }

    public abstract lk e(ViewGroup viewGroup, int i);

    public abstract void h(lk lkVar, int i);

    public final void n(lk lkVar, int i) {
        boolean z;
        if (lkVar.r == null) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            lkVar.c = i;
            if (this.b) {
                lkVar.e = bb(i);
            }
            lkVar.m(1, 519);
            if (Trace.isEnabled()) {
                Trace.beginSection(String.format("RV onBindViewHolder type=0x%X", Integer.valueOf(lkVar.f)));
            }
        }
        lkVar.r = this;
        int i2 = RecyclerView.W;
        lkVar.d();
        h(lkVar, i);
        if (z) {
            lkVar.h();
            ViewGroup.LayoutParams layoutParams = lkVar.a.getLayoutParams();
            if (layoutParams instanceof kx) {
                ((kx) layoutParams).e = true;
            }
            Trace.endSection();
        }
    }

    public final void o() {
        this.a.a();
    }

    public final void p(int i) {
        this.a.f(i);
    }

    public final void q(int i, int i2) {
        this.a.b(i, i2);
    }

    public final void r(int i, int i2) {
        this.a.c(i, i2);
    }

    public final void s(boolean z) {
        if (!this.a.e()) {
            this.b = z;
            return;
        }
        throw new IllegalStateException("Cannot change whether this adapter has stable IDs while the adapter has registered observers.");
    }

    public final boolean t() {
        int i = this.c;
        int i2 = i - 1;
        if (i != 0) {
            if (i2 != 1) {
                if (i2 == 2) {
                    return false;
                }
                return true;
            } else if (b() <= 0) {
                return false;
            } else {
                return true;
            }
        }
        throw null;
    }

    public final void u(kr krVar) {
        this.a.registerObserver(krVar);
    }

    public void aX(lk lkVar) {
    }

    public void bc(RecyclerView recyclerView) {
    }

    public void bd(RecyclerView recyclerView) {
    }

    public void be(lk lkVar) {
    }

    public void bf(lk lkVar) {
    }

    public void m(lk lkVar) {
    }
}
