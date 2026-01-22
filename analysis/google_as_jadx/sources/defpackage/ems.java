package defpackage;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.support.v7.widget.RecyclerView;
import android.view.View;
/* compiled from: PG */
/* renamed from: ems  reason: default package */
/* loaded from: classes.dex */
public final class ems extends kr {
    private static final int[] a = {16843284};
    private final Drawable b;
    private final Rect c = new Rect();

    public ems(Context context) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(a);
        ogo.d(obtainStyledAttributes, "obtainStyledAttributes(...)");
        this.b = obtainStyledAttributes.getDrawable(0);
        obtainStyledAttributes.recycle();
    }

    public static final ems k(Context context) {
        ogo.e(context, "context");
        return new ems(context);
    }

    @Override // defpackage.kr
    public final void a(Canvas canvas, RecyclerView recyclerView, lh lhVar) {
        int width;
        int i;
        ogo.e(canvas, "canvas");
        ogo.e(lhVar, "state");
        Drawable drawable = this.b;
        if (drawable == null) {
            return;
        }
        canvas.save();
        if (recyclerView.i) {
            i = recyclerView.getPaddingLeft();
            width = recyclerView.getWidth() - recyclerView.getPaddingRight();
            canvas.clipRect(i, recyclerView.getPaddingTop(), width, recyclerView.getHeight() - recyclerView.getPaddingBottom());
        } else {
            width = recyclerView.getWidth();
            i = 0;
        }
        int childCount = recyclerView.getChildCount() - 1;
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = recyclerView.getChildAt(i2);
            RecyclerView.G(childAt, this.c);
            int round = this.c.bottom + Math.round(childAt.getTranslationY());
            drawable.setBounds(i, round - drawable.getIntrinsicHeight(), width, round);
            drawable.draw(canvas);
        }
        canvas.restore();
    }
}
