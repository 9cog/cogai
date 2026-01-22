package defpackage;

import android.view.ViewGroup;
/* compiled from: PG */
@Deprecated
/* renamed from: bj  reason: default package */
/* loaded from: classes.dex */
public abstract class bj extends alk {
    public final bd a;
    public bp b = null;
    public ac c = null;
    private boolean d;

    @Deprecated
    public bj(bd bdVar) {
        this.a = bdVar;
    }

    public static String a(int i, long j) {
        return "android:switcher:" + i + ":" + j;
    }

    @Override // defpackage.alk
    public final void b(ViewGroup viewGroup) {
        if (viewGroup.getId() != -1) {
            return;
        }
        throw new IllegalStateException(a.al(this, "ViewPager with adapter ", " requires a view id"));
    }

    @Override // defpackage.alk
    public final void c(Object obj) {
        if (this.b == null) {
            this.b = new d(this.a);
        }
        bp bpVar = this.b;
        ac acVar = (ac) obj;
        bd bdVar = acVar.A;
        if (bdVar != null && bdVar != ((d) bpVar).a) {
            throw new IllegalStateException("Cannot detach Fragment attached to a different FragmentManager. Fragment " + acVar.toString() + " is already attached to a FragmentManager.");
        }
        bpVar.m(new bo(6, acVar));
        if (acVar.equals(this.c)) {
            this.c = null;
        }
    }

    @Override // defpackage.alk
    public final void d() {
        bp bpVar = this.b;
        if (bpVar != null) {
            if (!this.d) {
                try {
                    this.d = true;
                    bpVar.d();
                } finally {
                    this.d = false;
                }
            }
            this.b = null;
        }
    }
}
