package defpackage;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.widget.CheckedTextView;
import com.google.android.as.R;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PG */
/* renamed from: hb  reason: default package */
/* loaded from: classes.dex */
public final class hb {
    public boolean a;
    private final CheckedTextView b;

    public hb(CheckedTextView checkedTextView) {
        this.b = checkedTextView;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void a() {
        this.b.getCheckMarkDrawable();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0062 A[Catch: all -> 0x0087, TryCatch #0 {all -> 0x0087, blocks: (B:3:0x0028, B:5:0x002e, B:7:0x0034, B:14:0x005b, B:16:0x0062, B:17:0x006b, B:19:0x0072, B:9:0x0042, B:11:0x0048, B:13:0x004e), top: B:26:0x0028 }] */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0072 A[Catch: all -> 0x0087, TRY_LEAVE, TryCatch #0 {all -> 0x0087, blocks: (B:3:0x0028, B:5:0x002e, B:7:0x0034, B:14:0x005b, B:16:0x0062, B:17:0x006b, B:19:0x0072, B:9:0x0042, B:11:0x0048, B:13:0x004e), top: B:26:0x0028 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(AttributeSet attributeSet) {
        int i;
        int i2;
        iru t = iru.t(this.b.getContext(), attributeSet, ed.l, R.attr.checkedTextViewStyle, 0);
        Object obj = t.a;
        CheckedTextView checkedTextView = this.b;
        Context context = checkedTextView.getContext();
        int[] iArr = ed.l;
        int i3 = wt.a;
        wr.b(checkedTextView, context, iArr, attributeSet, (TypedArray) obj, R.attr.checkedTextViewStyle, 0);
        try {
            if (t.q(1) && (i2 = t.i(1, 0)) != 0) {
                try {
                    CheckedTextView checkedTextView2 = this.b;
                    checkedTextView2.setCheckMarkDrawable(a.T(checkedTextView2.getContext(), i2));
                } catch (Resources.NotFoundException unused) {
                }
                if (t.q(2)) {
                    this.b.setCheckMarkTintList(t.j(2));
                }
                if (t.q(3)) {
                    CheckedTextView checkedTextView3 = this.b;
                    int f = t.f(3, -1);
                    Rect rect = ja.a;
                    checkedTextView3.setCheckMarkTintMode(a.f(f, null));
                }
            }
            if (t.q(0) && (i = t.i(0, 0)) != 0) {
                CheckedTextView checkedTextView4 = this.b;
                checkedTextView4.setCheckMarkDrawable(a.T(checkedTextView4.getContext(), i));
            }
            if (t.q(2)) {
            }
            if (t.q(3)) {
            }
        } finally {
            t.o();
        }
    }
}
