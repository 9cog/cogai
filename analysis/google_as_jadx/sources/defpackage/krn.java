package defpackage;

import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
/* compiled from: PG */
/* renamed from: krn  reason: default package */
/* loaded from: classes.dex */
public final class krn extends kp {
    public View d;
    private final kp e;
    private final kr f;

    public krn(kp kpVar) {
        krm krmVar = new krm(this);
        this.f = krmVar;
        this.e = kpVar;
        kpVar.u(krmVar);
        s(kpVar.b);
    }

    @Override // defpackage.kp
    public final int b() {
        int b = this.e.b();
        if (this.d != null) {
            return b + 1;
        }
        return b;
    }

    @Override // defpackage.kp
    public final int ba(int i) {
        if (this.d != null) {
            i--;
        }
        if (i < 0) {
            return Integer.MAX_VALUE;
        }
        return this.e.ba(i);
    }

    @Override // defpackage.kp
    public final long bb(int i) {
        if (this.d != null) {
            i--;
        }
        if (i < 0) {
            return Long.MAX_VALUE;
        }
        return this.e.bb(i);
    }

    @Override // defpackage.kp
    public final lk e(ViewGroup viewGroup, int i) {
        if (i == Integer.MAX_VALUE) {
            FrameLayout frameLayout = new FrameLayout(viewGroup.getContext());
            frameLayout.setLayoutParams(new FrameLayout.LayoutParams(-1, -2));
            return new kro(frameLayout);
        }
        return this.e.e(viewGroup, i);
    }

    @Override // defpackage.kp
    public final void h(lk lkVar, int i) {
        View view = this.d;
        if (view != null) {
            i--;
        }
        if (lkVar instanceof kro) {
            if (view != null) {
                if (view.getParent() != null) {
                    ((ViewGroup) this.d.getParent()).removeView(this.d);
                }
                ((FrameLayout) lkVar.a).addView(this.d);
                return;
            }
            throw new IllegalStateException("HeaderViewHolder cannot find mHeader");
        }
        this.e.h(lkVar, i);
    }
}
