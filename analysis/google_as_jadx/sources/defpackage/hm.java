package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.widget.SeekBar;
import com.google.android.as.R;
/* compiled from: PG */
/* renamed from: hm  reason: default package */
/* loaded from: classes.dex */
public final class hm extends SeekBar {
    private final hn a;

    public hm(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, R.attr.seekBarStyle);
        ly.d(this, getContext());
        hn hnVar = new hn(this);
        this.a = hnVar;
        hnVar.b(attributeSet, R.attr.seekBarStyle);
    }

    @Override // android.widget.AbsSeekBar, android.widget.ProgressBar, android.view.View
    protected final void drawableStateChanged() {
        super.drawableStateChanged();
        hn hnVar = this.a;
        Drawable drawable = hnVar.c;
        if (drawable != null && drawable.isStateful() && drawable.setState(hnVar.b.getDrawableState())) {
            hnVar.b.invalidateDrawable(drawable);
        }
    }

    @Override // android.widget.AbsSeekBar, android.widget.ProgressBar, android.view.View
    public final void jumpDrawablesToCurrentState() {
        super.jumpDrawablesToCurrentState();
        Drawable drawable = this.a.c;
        if (drawable != null) {
            drawable.jumpToCurrentState();
        }
    }

    @Override // android.widget.AbsSeekBar, android.widget.ProgressBar, android.view.View
    protected final synchronized void onDraw(Canvas canvas) {
        int i;
        super.onDraw(canvas);
        hn hnVar = this.a;
        if (hnVar.c != null) {
            int max = hnVar.b.getMax();
            int i2 = 1;
            if (max > 1) {
                int intrinsicWidth = hnVar.c.getIntrinsicWidth();
                int intrinsicHeight = hnVar.c.getIntrinsicHeight();
                if (intrinsicWidth >= 0) {
                    i = intrinsicWidth >> 1;
                } else {
                    i = 1;
                }
                if (intrinsicHeight >= 0) {
                    i2 = intrinsicHeight >> 1;
                }
                hnVar.c.setBounds(-i, -i2, i, i2);
                int width = (hnVar.b.getWidth() - hnVar.b.getPaddingLeft()) - hnVar.b.getPaddingRight();
                int save = canvas.save();
                canvas.translate(hnVar.b.getPaddingLeft(), hnVar.b.getHeight() / 2);
                for (int i3 = 0; i3 <= max; i3++) {
                    hnVar.c.draw(canvas);
                    canvas.translate(width / max, 0.0f);
                }
                canvas.restoreToCount(save);
            }
        }
    }
}
