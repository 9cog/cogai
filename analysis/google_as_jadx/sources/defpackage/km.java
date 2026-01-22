package defpackage;

import android.support.v7.widget.RecyclerView;
import android.view.View;
import android.view.ViewPropertyAnimator;
import java.util.ArrayList;
/* compiled from: PG */
/* renamed from: km  reason: default package */
/* loaded from: classes.dex */
public final class km implements Runnable {
    final /* synthetic */ RecyclerView a;
    private final /* synthetic */ int b;

    public km(RecyclerView recyclerView, int i) {
        this.b = i;
        this.a = recyclerView;
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean z;
        long j;
        long j2;
        if (this.b != 0) {
            RecyclerView recyclerView = this.a;
            if (recyclerView.u && !recyclerView.isLayoutRequested()) {
                RecyclerView recyclerView2 = this.a;
                if (!recyclerView2.s) {
                    recyclerView2.requestLayout();
                    return;
                } else if (recyclerView2.w) {
                    recyclerView2.v = true;
                    return;
                } else {
                    recyclerView2.v();
                    return;
                }
            }
            return;
        }
        kt ktVar = this.a.E;
        if (ktVar != null) {
            boolean isEmpty = ktVar.b.isEmpty();
            boolean z2 = !isEmpty;
            boolean isEmpty2 = ktVar.d.isEmpty();
            boolean isEmpty3 = ktVar.e.isEmpty();
            boolean z3 = !isEmpty3;
            boolean isEmpty4 = ktVar.c.isEmpty();
            if (isEmpty && isEmpty2 && isEmpty4) {
                if (!isEmpty3) {
                    z3 = true;
                }
            }
            ArrayList arrayList = ktVar.b;
            int size = arrayList.size();
            int i = 0;
            while (true) {
                j = 120;
                if (i >= size) {
                    break;
                }
                lk lkVar = (lk) arrayList.get(i);
                View view = lkVar.a;
                ViewPropertyAnimator animate = view.animate();
                ktVar.k.add(lkVar);
                animate.setDuration(120L).alpha(0.0f).setListener(new is(ktVar, lkVar, animate, view)).start();
                i++;
            }
            ktVar.b.clear();
            if (!isEmpty2) {
                ArrayList arrayList2 = new ArrayList();
                arrayList2.addAll(ktVar.d);
                ktVar.g.add(arrayList2);
                ktVar.d.clear();
                ir irVar = new ir(ktVar, arrayList2, 1);
                if (!isEmpty) {
                    View view2 = ((iy) arrayList2.get(0)).a.a;
                    int i2 = wt.a;
                    view2.postOnAnimationDelayed(irVar, 120L);
                } else {
                    irVar.run();
                }
            }
            if (z3) {
                ArrayList arrayList3 = new ArrayList();
                arrayList3.addAll(ktVar.e);
                ktVar.h.add(arrayList3);
                ktVar.e.clear();
                ir irVar2 = new ir(ktVar, arrayList3, 0);
                if (!isEmpty) {
                    View view3 = ((ix) arrayList3.get(0)).a.a;
                    int i3 = wt.a;
                    view3.postOnAnimationDelayed(irVar2, 120L);
                } else {
                    irVar2.run();
                }
            }
            if (!isEmpty4) {
                ArrayList arrayList4 = new ArrayList();
                arrayList4.addAll(ktVar.c);
                ktVar.f.add(arrayList4);
                ktVar.c.clear();
                ir irVar3 = new ir(ktVar, arrayList4, 2);
                if (isEmpty && isEmpty2 && !z3) {
                    irVar3.run();
                } else {
                    long j3 = 0;
                    if (true != z2) {
                        j = 0;
                    }
                    if (!isEmpty2) {
                        j2 = 250;
                    } else {
                        j2 = 0;
                    }
                    if (z3) {
                        j3 = 250;
                    }
                    long max = j + Math.max(j2, j3);
                    z = false;
                    View view4 = ((lk) arrayList4.get(0)).a;
                    int i4 = wt.a;
                    view4.postOnAnimationDelayed(irVar3, max);
                    this.a.O = z;
                }
            }
        }
        z = false;
        this.a.O = z;
    }
}
