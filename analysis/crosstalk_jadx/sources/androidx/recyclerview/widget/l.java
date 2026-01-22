package androidx.recyclerview.widget;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
/* loaded from: classes.dex */
class l {
    /* JADX INFO: Access modifiers changed from: package-private */
    public static int a(RecyclerView.a0 a0Var, i iVar, View view, View view2, RecyclerView.o oVar, boolean z9) {
        if (oVar.O() == 0 || a0Var.b() == 0 || view == null || view2 == null) {
            return 0;
        }
        if (z9) {
            return Math.min(iVar.n(), iVar.d(view2) - iVar.g(view));
        }
        return Math.abs(oVar.n0(view) - oVar.n0(view2)) + 1;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int b(RecyclerView.a0 a0Var, i iVar, View view, View view2, RecyclerView.o oVar, boolean z9, boolean z10) {
        if (oVar.O() == 0 || a0Var.b() == 0 || view == null || view2 == null) {
            return 0;
        }
        int max = z10 ? Math.max(0, (a0Var.b() - Math.max(oVar.n0(view), oVar.n0(view2))) - 1) : Math.max(0, Math.min(oVar.n0(view), oVar.n0(view2)));
        if (z9) {
            return Math.round((max * (Math.abs(iVar.d(view2) - iVar.g(view)) / (Math.abs(oVar.n0(view) - oVar.n0(view2)) + 1))) + (iVar.m() - iVar.g(view)));
        }
        return max;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int c(RecyclerView.a0 a0Var, i iVar, View view, View view2, RecyclerView.o oVar, boolean z9) {
        if (oVar.O() == 0 || a0Var.b() == 0 || view == null || view2 == null) {
            return 0;
        }
        if (z9) {
            return (int) (((iVar.d(view2) - iVar.g(view)) / (Math.abs(oVar.n0(view) - oVar.n0(view2)) + 1)) * a0Var.b());
        }
        return a0Var.b();
    }
}
