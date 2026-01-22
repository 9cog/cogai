package defpackage;

import android.view.View;
import android.view.ViewPropertyAnimator;
import java.util.ArrayList;
/* compiled from: PG */
/* renamed from: ir  reason: default package */
/* loaded from: classes.dex */
final class ir implements Runnable {
    final /* synthetic */ ArrayList a;
    final /* synthetic */ kt b;
    private final /* synthetic */ int c;

    public ir(kt ktVar, ArrayList arrayList, int i) {
        this.c = i;
        this.b = ktVar;
        this.a = arrayList;
    }

    @Override // java.lang.Runnable
    public final void run() {
        View view;
        int i = this.c;
        int i2 = 0;
        float f = 0.0f;
        if (i != 0) {
            if (i != 1) {
                ArrayList arrayList = this.a;
                int size = arrayList.size();
                while (i2 < size) {
                    lk lkVar = (lk) arrayList.get(i2);
                    kt ktVar = this.b;
                    View view2 = lkVar.a;
                    ViewPropertyAnimator animate = view2.animate();
                    ktVar.i.add(lkVar);
                    animate.alpha(1.0f).setDuration(120L).setListener(new it(ktVar, lkVar, view2, animate)).start();
                    i2++;
                }
                this.a.clear();
                this.b.f.remove(this.a);
                return;
            }
            ArrayList arrayList2 = this.a;
            int size2 = arrayList2.size();
            while (i2 < size2) {
                iy iyVar = (iy) arrayList2.get(i2);
                kt ktVar2 = this.b;
                lk lkVar2 = iyVar.a;
                int i3 = iyVar.b;
                int i4 = iyVar.c;
                int i5 = iyVar.d;
                int i6 = iyVar.e;
                View view3 = lkVar2.a;
                int i7 = i5 - i3;
                int i8 = i6 - i4;
                if (i7 != 0) {
                    view3.animate().translationX(f);
                }
                if (i8 != 0) {
                    view3.animate().translationY(f);
                }
                ViewPropertyAnimator animate2 = view3.animate();
                ktVar2.j.add(lkVar2);
                animate2.setDuration(250L).setListener(new iu(ktVar2, lkVar2, i7, view3, i8, animate2)).start();
                i2++;
                f = 0.0f;
            }
            this.a.clear();
            this.b.g.remove(this.a);
            return;
        }
        ArrayList arrayList3 = this.a;
        int size3 = arrayList3.size();
        while (i2 < size3) {
            ix ixVar = (ix) arrayList3.get(i2);
            kt ktVar3 = this.b;
            lk lkVar3 = ixVar.a;
            View view4 = null;
            if (lkVar3 == null) {
                view = null;
            } else {
                view = lkVar3.a;
            }
            lk lkVar4 = ixVar.b;
            if (lkVar4 != null) {
                view4 = lkVar4.a;
            }
            if (view != null) {
                ViewPropertyAnimator duration = view.animate().setDuration(250L);
                ktVar3.l.add(ixVar.a);
                duration.translationX(ixVar.e - ixVar.c);
                duration.translationY(ixVar.f - ixVar.d);
                duration.alpha(0.0f).setListener(new iv(ktVar3, ixVar, duration, view)).start();
            }
            if (view4 != null) {
                ViewPropertyAnimator animate3 = view4.animate();
                ktVar3.l.add(ixVar.b);
                animate3.translationX(0.0f).translationY(0.0f).setDuration(250L).alpha(1.0f).setListener(new iw(ktVar3, ixVar, animate3, view4)).start();
            }
            i2++;
        }
        this.a.clear();
        this.b.h.remove(this.a);
    }
}
