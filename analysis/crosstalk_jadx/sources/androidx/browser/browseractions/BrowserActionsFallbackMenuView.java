package androidx.browser.browseractions;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.LinearLayout;
import o.a;
@Deprecated
/* loaded from: classes.dex */
public class BrowserActionsFallbackMenuView extends LinearLayout {

    /* renamed from: e  reason: collision with root package name */
    private final int f1526e;

    /* renamed from: f  reason: collision with root package name */
    private final int f1527f;

    public BrowserActionsFallbackMenuView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f1526e = getResources().getDimensionPixelOffset(a.f12184b);
        this.f1527f = getResources().getDimensionPixelOffset(a.f12183a);
    }

    @Override // android.widget.LinearLayout, android.view.View
    protected void onMeasure(int i10, int i11) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(Math.min(getResources().getDisplayMetrics().widthPixels - (this.f1526e * 2), this.f1527f), 1073741824), i11);
    }
}
