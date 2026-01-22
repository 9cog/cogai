package defpackage;

import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.support.v7.widget.RecyclerView;
import android.view.View;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PG */
/* renamed from: aej  reason: default package */
/* loaded from: classes.dex */
public final class aej extends kr {
    public Drawable a;
    public int b;
    public boolean c = true;
    final /* synthetic */ aen d;

    public aej(aen aenVar) {
        this.d = aenVar;
    }

    private final boolean k(View view, RecyclerView recyclerView) {
        lk f = recyclerView.f(view);
        if (!(f instanceof afc) || !((afc) f).v) {
            return false;
        }
        boolean z = this.c;
        int indexOfChild = recyclerView.indexOfChild(view);
        if (indexOfChild < recyclerView.getChildCount() - 1) {
            z = true;
            lk f2 = recyclerView.f(recyclerView.getChildAt(indexOfChild + 1));
            if (!(f2 instanceof afc) || !((afc) f2).u) {
                return false;
            }
        }
        return z;
    }

    @Override // defpackage.kr
    public final void b(Rect rect, View view, RecyclerView recyclerView) {
        if (k(view, recyclerView)) {
            rect.bottom = this.b;
        }
    }

    @Override // defpackage.kr
    public final void j(Canvas canvas, RecyclerView recyclerView) {
        if (this.a != null) {
            int childCount = recyclerView.getChildCount();
            int width = recyclerView.getWidth();
            for (int i = 0; i < childCount; i++) {
                View childAt = recyclerView.getChildAt(i);
                if (k(childAt, recyclerView)) {
                    int y = ((int) childAt.getY()) + childAt.getHeight();
                    this.a.setBounds(0, y, width, this.b + y);
                    this.a.draw(canvas);
                }
            }
        }
    }
}
