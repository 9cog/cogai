package defpackage;

import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.Gravity;
import android.view.View;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import java.util.List;
/* compiled from: PG */
/* renamed from: khz  reason: default package */
/* loaded from: classes.dex */
public abstract class khz extends kib {
    public final Rect a;
    final Rect b;
    public int c;
    public int d;

    public khz() {
        this.a = new Rect();
        this.b = new Rect();
        this.c = 0;
    }

    @Override // defpackage.kib
    protected final void aD(CoordinatorLayout coordinatorLayout, View view, int i) {
        View ag = ag(coordinatorLayout.a(view));
        if (ag != null) {
            td tdVar = (td) view.getLayoutParams();
            Rect rect = this.a;
            rect.set(coordinatorLayout.getPaddingLeft() + tdVar.leftMargin, ag.getBottom() + tdVar.topMargin, (coordinatorLayout.getWidth() - coordinatorLayout.getPaddingRight()) - tdVar.rightMargin, ((coordinatorLayout.getHeight() + ag.getBottom()) - coordinatorLayout.getPaddingBottom()) - tdVar.bottomMargin);
            xn xnVar = coordinatorLayout.e;
            if (xnVar != null && coordinatorLayout.getFitsSystemWindows() && !view.getFitsSystemWindows()) {
                rect.left += xnVar.b();
                rect.right -= xnVar.c();
            }
            Rect rect2 = this.b;
            int i2 = tdVar.c;
            if (i2 == 0) {
                i2 = 8388659;
            }
            Gravity.apply(i2, view.getMeasuredWidth(), view.getMeasuredHeight(), rect, rect2, i);
            int ai = ai(ag);
            view.layout(rect2.left, rect2.top - ai, rect2.right, rect2.bottom - ai);
            this.c = rect2.top - ag.getBottom();
            return;
        }
        coordinatorLayout.j(view, i);
        this.c = 0;
    }

    public float ae(View view) {
        throw null;
    }

    public int af(View view) {
        throw null;
    }

    public abstract View ag(List list);

    public final int ai(View view) {
        if (this.d == 0) {
            return 0;
        }
        float ae = ae(view);
        int i = this.d;
        return ta.D((int) (ae * i), 0, i);
    }

    public boolean ak() {
        return false;
    }

    public khz(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.a = new Rect();
        this.b = new Rect();
        this.c = 0;
    }
}
