package defpackage;

import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import com.google.android.material.internal.CheckableImageButton;
/* compiled from: PG */
/* renamed from: kkp  reason: default package */
/* loaded from: classes.dex */
public final class kkp extends vu {
    final /* synthetic */ CheckableImageButton a;

    public kkp(CheckableImageButton checkableImageButton) {
        this.a = checkableImageButton;
    }

    @Override // defpackage.vu
    public final void b(View view, AccessibilityEvent accessibilityEvent) {
        super.b(view, accessibilityEvent);
        accessibilityEvent.setChecked(this.a.a);
    }

    @Override // defpackage.vu
    public final void c(View view, xq xqVar) {
        super.c(view, xqVar);
        xqVar.n(this.a.b);
        xqVar.a.setChecked(this.a.a);
    }
}
