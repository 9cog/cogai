package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.widget.CompoundButton;
/* loaded from: classes.dex */
class j {

    /* renamed from: a  reason: collision with root package name */
    private final CompoundButton f1184a;

    /* renamed from: b  reason: collision with root package name */
    private ColorStateList f1185b = null;

    /* renamed from: c  reason: collision with root package name */
    private PorterDuff.Mode f1186c = null;

    /* renamed from: d  reason: collision with root package name */
    private boolean f1187d = false;

    /* renamed from: e  reason: collision with root package name */
    private boolean f1188e = false;

    /* renamed from: f  reason: collision with root package name */
    private boolean f1189f;

    /* JADX INFO: Access modifiers changed from: package-private */
    public j(CompoundButton compoundButton) {
        this.f1184a = compoundButton;
    }

    void a() {
        Drawable a10 = androidx.core.widget.c.a(this.f1184a);
        if (a10 != null) {
            if (this.f1187d || this.f1188e) {
                Drawable mutate = androidx.core.graphics.drawable.a.r(a10).mutate();
                if (this.f1187d) {
                    androidx.core.graphics.drawable.a.o(mutate, this.f1185b);
                }
                if (this.f1188e) {
                    androidx.core.graphics.drawable.a.p(mutate, this.f1186c);
                }
                if (mutate.isStateful()) {
                    mutate.setState(this.f1184a.getDrawableState());
                }
                this.f1184a.setButtonDrawable(mutate);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int b(int i10) {
        return i10;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public ColorStateList c() {
        return this.f1185b;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public PorterDuff.Mode d() {
        return this.f1186c;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Removed duplicated region for block: B:12:0x003e A[Catch: all -> 0x0085, TRY_ENTER, TryCatch #1 {all -> 0x0085, blocks: (B:3:0x001d, B:5:0x0025, B:7:0x002b, B:12:0x003e, B:14:0x0046, B:16:0x004c, B:17:0x0059, B:19:0x0061, B:20:0x006a, B:22:0x0072), top: B:30:0x001d }] */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0061 A[Catch: all -> 0x0085, TryCatch #1 {all -> 0x0085, blocks: (B:3:0x001d, B:5:0x0025, B:7:0x002b, B:12:0x003e, B:14:0x0046, B:16:0x004c, B:17:0x0059, B:19:0x0061, B:20:0x006a, B:22:0x0072), top: B:30:0x001d }] */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0072 A[Catch: all -> 0x0085, TRY_LEAVE, TryCatch #1 {all -> 0x0085, blocks: (B:3:0x001d, B:5:0x0025, B:7:0x002b, B:12:0x003e, B:14:0x0046, B:16:0x004c, B:17:0x0059, B:19:0x0061, B:20:0x006a, B:22:0x0072), top: B:30:0x001d }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void e(AttributeSet attributeSet, int i10) {
        boolean z9;
        int i11;
        int i12;
        int n10;
        int n11;
        Context context = this.f1184a.getContext();
        int[] iArr = h.j.U0;
        l2 v9 = l2.v(context, attributeSet, iArr, i10, 0);
        CompoundButton compoundButton = this.f1184a;
        androidx.core.view.v0.p0(compoundButton, compoundButton.getContext(), iArr, attributeSet, v9.r(), i10, 0);
        try {
            int i13 = h.j.W0;
            if (v9.s(i13) && (n11 = v9.n(i13, 0)) != 0) {
                try {
                    CompoundButton compoundButton2 = this.f1184a;
                    compoundButton2.setButtonDrawable(i.a.b(compoundButton2.getContext(), n11));
                    z9 = true;
                } catch (Resources.NotFoundException unused) {
                }
                if (!z9) {
                    int i14 = h.j.V0;
                    if (v9.s(i14) && (n10 = v9.n(i14, 0)) != 0) {
                        CompoundButton compoundButton3 = this.f1184a;
                        compoundButton3.setButtonDrawable(i.a.b(compoundButton3.getContext(), n10));
                    }
                }
                i11 = h.j.X0;
                if (v9.s(i11)) {
                    androidx.core.widget.c.d(this.f1184a, v9.c(i11));
                }
                i12 = h.j.Y0;
                if (v9.s(i12)) {
                    androidx.core.widget.c.e(this.f1184a, m1.d(v9.k(i12, -1), null));
                }
            }
            z9 = false;
            if (!z9) {
            }
            i11 = h.j.X0;
            if (v9.s(i11)) {
            }
            i12 = h.j.Y0;
            if (v9.s(i12)) {
            }
        } finally {
            v9.w();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void f() {
        if (this.f1189f) {
            this.f1189f = false;
            return;
        }
        this.f1189f = true;
        a();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void g(ColorStateList colorStateList) {
        this.f1185b = colorStateList;
        this.f1187d = true;
        a();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void h(PorterDuff.Mode mode) {
        this.f1186c = mode;
        this.f1188e = true;
        a();
    }
}
