package x0;

import android.os.Bundle;
import android.text.style.ClickableSpan;
import android.view.View;
/* loaded from: classes.dex */
public final class a extends ClickableSpan {

    /* renamed from: e  reason: collision with root package name */
    private final int f16067e;

    /* renamed from: f  reason: collision with root package name */
    private final n f16068f;

    /* renamed from: g  reason: collision with root package name */
    private final int f16069g;

    public a(int i10, n nVar, int i11) {
        this.f16067e = i10;
        this.f16068f = nVar;
        this.f16069g = i11;
    }

    @Override // android.text.style.ClickableSpan
    public void onClick(View view) {
        Bundle bundle = new Bundle();
        bundle.putInt("ACCESSIBILITY_CLICKABLE_SPAN_ID", this.f16067e);
        this.f16068f.a0(this.f16069g, bundle);
    }
}
