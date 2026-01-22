package defpackage;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.widget.CompoundButton;
/* compiled from: PG */
/* renamed from: hc  reason: default package */
/* loaded from: classes.dex */
public final class hc {
    public PorterDuff.Mode a = null;
    public boolean b = false;
    public boolean c = false;
    private final CompoundButton d;
    private boolean e;

    public hc(CompoundButton compoundButton) {
        this.d = compoundButton;
    }

    public final void a() {
        Drawable buttonDrawable = this.d.getButtonDrawable();
        if (buttonDrawable != null) {
            if (this.b || this.c) {
                Drawable mutate = buttonDrawable.mutate();
                if (this.b) {
                    mutate.setTintList(null);
                }
                if (this.c) {
                    mutate.setTintMode(this.a);
                }
                if (mutate.isStateful()) {
                    mutate.setState(this.d.getDrawableState());
                }
                this.d.setButtonDrawable(mutate);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x005d A[Catch: all -> 0x0082, TryCatch #0 {all -> 0x0082, blocks: (B:3:0x0023, B:5:0x0029, B:7:0x002f, B:14:0x0056, B:16:0x005d, B:17:0x0066, B:19:0x006d, B:9:0x003d, B:11:0x0043, B:13:0x0049), top: B:26:0x0023 }] */
    /* JADX WARN: Removed duplicated region for block: B:19:0x006d A[Catch: all -> 0x0082, TRY_LEAVE, TryCatch #0 {all -> 0x0082, blocks: (B:3:0x0023, B:5:0x0029, B:7:0x002f, B:14:0x0056, B:16:0x005d, B:17:0x0066, B:19:0x006d, B:9:0x003d, B:11:0x0043, B:13:0x0049), top: B:26:0x0023 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(AttributeSet attributeSet, int i) {
        int i2;
        int i3;
        iru t = iru.t(this.d.getContext(), attributeSet, ed.m, i, 0);
        Object obj = t.a;
        CompoundButton compoundButton = this.d;
        Context context = compoundButton.getContext();
        int[] iArr = ed.m;
        int i4 = wt.a;
        wr.b(compoundButton, context, iArr, attributeSet, (TypedArray) obj, i, 0);
        try {
            if (t.q(1) && (i3 = t.i(1, 0)) != 0) {
                try {
                    CompoundButton compoundButton2 = this.d;
                    compoundButton2.setButtonDrawable(a.T(compoundButton2.getContext(), i3));
                } catch (Resources.NotFoundException unused) {
                }
                if (t.q(2)) {
                    this.d.setButtonTintList(t.j(2));
                }
                if (t.q(3)) {
                    CompoundButton compoundButton3 = this.d;
                    int f = t.f(3, -1);
                    Rect rect = ja.a;
                    compoundButton3.setButtonTintMode(a.f(f, null));
                }
            }
            if (t.q(0) && (i2 = t.i(0, 0)) != 0) {
                CompoundButton compoundButton4 = this.d;
                compoundButton4.setButtonDrawable(a.T(compoundButton4.getContext(), i2));
            }
            if (t.q(2)) {
            }
            if (t.q(3)) {
            }
        } finally {
            t.o();
        }
    }

    public final void c() {
        if (this.e) {
            this.e = false;
            return;
        }
        this.e = true;
        a();
    }
}
