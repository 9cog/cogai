package defpackage;

import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.support.v7.widget.RecyclerView;
import android.view.View;
import java.util.ArrayList;
import java.util.List;
/* compiled from: PG */
/* renamed from: kt  reason: default package */
/* loaded from: classes.dex */
public final class kt {
    private static TimeInterpolator o;
    boolean a;
    public ArrayList b;
    public ArrayList c;
    public ArrayList d;
    public ArrayList e;
    ArrayList f;
    ArrayList g;
    ArrayList h;
    ArrayList i;
    ArrayList j;
    ArrayList k;
    ArrayList l;
    public pac m;
    private final ArrayList n;

    public kt(byte[] bArr) {
        this.m = null;
        this.n = new ArrayList();
        this.a = true;
        this.b = new ArrayList();
        this.c = new ArrayList();
        this.d = new ArrayList();
        this.e = new ArrayList();
        this.f = new ArrayList();
        this.g = new ArrayList();
        this.h = new ArrayList();
        this.i = new ArrayList();
        this.j = new ArrayList();
        this.k = new ArrayList();
        this.l = new ArrayList();
    }

    public static void i(List list) {
        int size = list.size();
        while (true) {
            size--;
            if (size >= 0) {
                ((lk) list.get(size)).a.animate().cancel();
            } else {
                return;
            }
        }
    }

    public static void j(lk lkVar) {
        int i = lkVar.j;
        if (!lkVar.t() && (i & 4) == 0) {
            int i2 = lkVar.d;
            lkVar.a();
        }
    }

    public static final amq k(lk lkVar) {
        amq amqVar = new amq(null);
        amqVar.g(lkVar);
        return amqVar;
    }

    private final void m(List list, lk lkVar) {
        int size = list.size();
        while (true) {
            size--;
            if (size >= 0) {
                ix ixVar = (ix) list.get(size);
                if (o(ixVar, lkVar) && ixVar.a == null && ixVar.b == null) {
                    list.remove(ixVar);
                }
            } else {
                return;
            }
        }
    }

    private final void n(ix ixVar) {
        lk lkVar = ixVar.a;
        if (lkVar != null) {
            o(ixVar, lkVar);
        }
        lk lkVar2 = ixVar.b;
        if (lkVar2 != null) {
            o(ixVar, lkVar2);
        }
    }

    private final boolean o(ix ixVar, lk lkVar) {
        if (ixVar.b == lkVar) {
            ixVar.b = null;
        } else if (ixVar.a == lkVar) {
            ixVar.a = null;
        } else {
            return false;
        }
        lkVar.a.setAlpha(1.0f);
        lkVar.a.setTranslationX(0.0f);
        lkVar.a.setTranslationY(0.0f);
        a(lkVar);
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x006c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(lk lkVar) {
        pac pacVar = this.m;
        if (pacVar != null) {
            boolean z = true;
            lkVar.n(true);
            if (lkVar.h != null && lkVar.i == null) {
                lkVar.h = null;
            }
            lkVar.i = null;
            if ((lkVar.j & 16) == 0) {
                View view = lkVar.a;
                RecyclerView recyclerView = (RecyclerView) pacVar.a;
                recyclerView.Y();
                ik ikVar = recyclerView.h;
                int i = ikVar.c;
                if (i == 1) {
                    if (ikVar.d != view) {
                        throw new IllegalStateException("Cannot call removeViewIfHidden within removeView(At) for a different view");
                    }
                } else if (i != 2) {
                    try {
                        ikVar.c = 2;
                        int I = ikVar.e.I(view);
                        if (I == -1) {
                            ikVar.l(view);
                        } else if (ikVar.a.f(I)) {
                            ikVar.a.g(I);
                            ikVar.l(view);
                            ikVar.e.L(I);
                        }
                        if (z) {
                            lk g = RecyclerView.g(view);
                            recyclerView.e.m(g);
                            recyclerView.e.k(g);
                        }
                        recyclerView.Z(!z);
                        if (z && lkVar.x()) {
                            ((RecyclerView) pacVar.a).removeDetachedView(lkVar.a, false);
                            return;
                        }
                    } finally {
                        ikVar.c = 0;
                    }
                } else {
                    throw new IllegalStateException("Cannot call removeViewIfHidden within removeViewIfHidden");
                }
                z = false;
                if (z) {
                }
                recyclerView.Z(!z);
                if (z) {
                }
            }
        }
    }

    public final void b() {
        int size = this.n.size();
        for (int i = 0; i < size; i++) {
            ((ks) this.n.get(i)).a();
        }
        this.n.clear();
    }

    public final void c() {
        if (!h()) {
            b();
        }
    }

    public final void d(lk lkVar) {
        View view = lkVar.a;
        view.animate().cancel();
        int size = this.d.size();
        while (true) {
            size--;
            if (size < 0) {
                break;
            } else if (((iy) this.d.get(size)).a == lkVar) {
                view.setTranslationY(0.0f);
                view.setTranslationX(0.0f);
                a(lkVar);
                this.d.remove(size);
            }
        }
        m(this.e, lkVar);
        if (this.b.remove(lkVar)) {
            view.setAlpha(1.0f);
            a(lkVar);
        }
        if (this.c.remove(lkVar)) {
            view.setAlpha(1.0f);
            a(lkVar);
        }
        int size2 = this.h.size();
        while (true) {
            size2--;
            if (size2 < 0) {
                break;
            }
            ArrayList arrayList = (ArrayList) this.h.get(size2);
            m(arrayList, lkVar);
            if (arrayList.isEmpty()) {
                this.h.remove(size2);
            }
        }
        int size3 = this.g.size();
        while (true) {
            size3--;
            if (size3 < 0) {
                break;
            }
            ArrayList arrayList2 = (ArrayList) this.g.get(size3);
            int size4 = arrayList2.size();
            while (true) {
                size4--;
                if (size4 < 0) {
                    break;
                } else if (((iy) arrayList2.get(size4)).a == lkVar) {
                    view.setTranslationY(0.0f);
                    view.setTranslationX(0.0f);
                    a(lkVar);
                    arrayList2.remove(size4);
                    if (arrayList2.isEmpty()) {
                        this.g.remove(size3);
                    }
                }
            }
        }
        int size5 = this.f.size();
        while (true) {
            size5--;
            if (size5 >= 0) {
                ArrayList arrayList3 = (ArrayList) this.f.get(size5);
                if (arrayList3.remove(lkVar)) {
                    view.setAlpha(1.0f);
                    a(lkVar);
                    if (arrayList3.isEmpty()) {
                        this.f.remove(size5);
                    }
                }
            } else {
                this.k.remove(lkVar);
                this.i.remove(lkVar);
                this.l.remove(lkVar);
                this.j.remove(lkVar);
                c();
                return;
            }
        }
    }

    public final void e() {
        int size = this.d.size();
        while (true) {
            size--;
            if (size < 0) {
                break;
            }
            iy iyVar = (iy) this.d.get(size);
            View view = iyVar.a.a;
            view.setTranslationY(0.0f);
            view.setTranslationX(0.0f);
            a(iyVar.a);
            this.d.remove(size);
        }
        int size2 = this.b.size();
        while (true) {
            size2--;
            if (size2 < 0) {
                break;
            }
            a((lk) this.b.get(size2));
            this.b.remove(size2);
        }
        int size3 = this.c.size();
        while (true) {
            size3--;
            if (size3 < 0) {
                break;
            }
            lk lkVar = (lk) this.c.get(size3);
            lkVar.a.setAlpha(1.0f);
            a(lkVar);
            this.c.remove(size3);
        }
        int size4 = this.e.size();
        while (true) {
            size4--;
            if (size4 < 0) {
                break;
            }
            n((ix) this.e.get(size4));
        }
        this.e.clear();
        if (!h()) {
            return;
        }
        int size5 = this.g.size();
        while (true) {
            size5--;
            if (size5 < 0) {
                break;
            }
            ArrayList arrayList = (ArrayList) this.g.get(size5);
            int size6 = arrayList.size();
            while (true) {
                size6--;
                if (size6 >= 0) {
                    iy iyVar2 = (iy) arrayList.get(size6);
                    View view2 = iyVar2.a.a;
                    view2.setTranslationY(0.0f);
                    view2.setTranslationX(0.0f);
                    a(iyVar2.a);
                    arrayList.remove(size6);
                    if (arrayList.isEmpty()) {
                        this.g.remove(arrayList);
                    }
                }
            }
        }
        int size7 = this.f.size();
        while (true) {
            size7--;
            if (size7 < 0) {
                break;
            }
            ArrayList arrayList2 = (ArrayList) this.f.get(size7);
            int size8 = arrayList2.size();
            while (true) {
                size8--;
                if (size8 >= 0) {
                    lk lkVar2 = (lk) arrayList2.get(size8);
                    lkVar2.a.setAlpha(1.0f);
                    a(lkVar2);
                    arrayList2.remove(size8);
                    if (arrayList2.isEmpty()) {
                        this.f.remove(arrayList2);
                    }
                }
            }
        }
        int size9 = this.h.size();
        while (true) {
            size9--;
            if (size9 >= 0) {
                ArrayList arrayList3 = (ArrayList) this.h.get(size9);
                int size10 = arrayList3.size();
                while (true) {
                    size10--;
                    if (size10 >= 0) {
                        n((ix) arrayList3.get(size10));
                        if (arrayList3.isEmpty()) {
                            this.h.remove(arrayList3);
                        }
                    }
                }
            } else {
                i(this.k);
                i(this.j);
                i(this.i);
                i(this.l);
                b();
                return;
            }
        }
    }

    public final void f(lk lkVar) {
        if (o == null) {
            o = new ValueAnimator().getInterpolator();
        }
        lkVar.a.animate().setInterpolator(o);
        d(lkVar);
    }

    public final boolean g(lk lkVar, int i, int i2, int i3, int i4) {
        View view = lkVar.a;
        f(lkVar);
        int translationX = i + ((int) view.getTranslationX());
        int i5 = i3 - translationX;
        int translationY = i2 + ((int) lkVar.a.getTranslationY());
        int i6 = i4 - translationY;
        if (i5 == 0) {
            i5 = 0;
            if (i6 == 0) {
                a(lkVar);
                return false;
            }
        }
        if (i5 != 0) {
            view.setTranslationX(-i5);
        }
        if (i6 != 0) {
            view.setTranslationY(-i6);
        }
        this.d.add(new iy(lkVar, translationX, translationY, i3, i4));
        return true;
    }

    public final boolean h() {
        if (this.c.isEmpty() && this.e.isEmpty() && this.d.isEmpty() && this.b.isEmpty() && this.j.isEmpty() && this.k.isEmpty() && this.i.isEmpty() && this.l.isEmpty() && this.g.isEmpty() && this.f.isEmpty() && this.h.isEmpty()) {
            return false;
        }
        return true;
    }

    public final boolean l(lk lkVar, lk lkVar2, amq amqVar, amq amqVar2) {
        int i;
        int i2;
        int i3 = amqVar.b;
        int i4 = amqVar.a;
        if (lkVar2.A()) {
            int i5 = amqVar.b;
            i2 = amqVar.a;
            i = i5;
        } else {
            i = amqVar2.b;
            i2 = amqVar2.a;
        }
        if (lkVar == lkVar2) {
            return g(lkVar, i3, i4, i, i2);
        }
        float translationX = lkVar.a.getTranslationX();
        float translationY = lkVar.a.getTranslationY();
        float alpha = lkVar.a.getAlpha();
        f(lkVar);
        float f = (i - i3) - translationX;
        float f2 = (i2 - i4) - translationY;
        lkVar.a.setTranslationX(translationX);
        lkVar.a.setTranslationY(translationY);
        lkVar.a.setAlpha(alpha);
        if (lkVar2 != null) {
            f(lkVar2);
            lkVar2.a.setTranslationX(-((int) f));
            lkVar2.a.setTranslationY(-((int) f2));
            lkVar2.a.setAlpha(0.0f);
        }
        this.e.add(new ix(lkVar, lkVar2, i3, i4, i, i2));
        return true;
    }

    public kt() {
        this.m = null;
        this.n = new ArrayList();
    }
}
