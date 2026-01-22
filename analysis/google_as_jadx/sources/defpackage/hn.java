package defpackage;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.widget.SeekBar;
import com.google.android.as.R;
/* compiled from: PG */
/* renamed from: hn  reason: default package */
/* loaded from: classes.dex */
final class hn extends hj {
    public final SeekBar b;
    public Drawable c;
    private ColorStateList d;
    private PorterDuff.Mode e;
    private boolean f;
    private boolean g;

    public hn(SeekBar seekBar) {
        super(seekBar);
        this.d = null;
        this.e = null;
        this.f = false;
        this.g = false;
        this.b = seekBar;
    }

    private final void c() {
        Drawable drawable = this.c;
        if (drawable != null) {
            if (this.f || this.g) {
                Drawable mutate = drawable.mutate();
                this.c = mutate;
                if (this.f) {
                    mutate.setTintList(this.d);
                }
                if (this.g) {
                    this.c.setTintMode(this.e);
                }
                if (this.c.isStateful()) {
                    this.c.setState(this.b.getDrawableState());
                }
            }
        }
    }

    @Override // defpackage.hj
    public final void b(AttributeSet attributeSet, int i) {
        super.b(attributeSet, R.attr.seekBarStyle);
        iru t = iru.t(this.b.getContext(), attributeSet, ed.g, R.attr.seekBarStyle, 0);
        Object obj = t.a;
        SeekBar seekBar = this.b;
        Context context = seekBar.getContext();
        int[] iArr = ed.g;
        int i2 = wt.a;
        wr.b(seekBar, context, iArr, attributeSet, (TypedArray) obj, R.attr.seekBarStyle, 0);
        Drawable l = t.l(0);
        if (l != null) {
            this.b.setThumb(l);
        }
        Drawable k = t.k(1);
        Drawable drawable = this.c;
        if (drawable != null) {
            drawable.setCallback(null);
        }
        this.c = k;
        if (k != null) {
            k.setCallback(this.b);
            k.setLayoutDirection(this.b.getLayoutDirection());
            if (k.isStateful()) {
                k.setState(this.b.getDrawableState());
            }
            c();
        }
        this.b.invalidate();
        if (t.q(3)) {
            int f = t.f(3, -1);
            PorterDuff.Mode mode = this.e;
            Rect rect = ja.a;
            this.e = a.f(f, mode);
            this.g = true;
        }
        if (t.q(2)) {
            this.d = t.j(2);
            this.f = true;
        }
        t.o();
        c();
    }
}
