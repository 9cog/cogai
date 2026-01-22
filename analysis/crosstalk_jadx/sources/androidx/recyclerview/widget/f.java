package androidx.recyclerview.widget;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
/* loaded from: classes.dex */
class f {

    /* renamed from: b  reason: collision with root package name */
    int f5108b;

    /* renamed from: c  reason: collision with root package name */
    int f5109c;

    /* renamed from: d  reason: collision with root package name */
    int f5110d;

    /* renamed from: e  reason: collision with root package name */
    int f5111e;

    /* renamed from: h  reason: collision with root package name */
    boolean f5114h;

    /* renamed from: i  reason: collision with root package name */
    boolean f5115i;

    /* renamed from: a  reason: collision with root package name */
    boolean f5107a = true;

    /* renamed from: f  reason: collision with root package name */
    int f5112f = 0;

    /* renamed from: g  reason: collision with root package name */
    int f5113g = 0;

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean a(RecyclerView.a0 a0Var) {
        int i10 = this.f5109c;
        return i10 >= 0 && i10 < a0Var.b();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public View b(RecyclerView.v vVar) {
        View o10 = vVar.o(this.f5109c);
        this.f5109c += this.f5110d;
        return o10;
    }

    public String toString() {
        return "LayoutState{mAvailable=" + this.f5108b + ", mCurrentPosition=" + this.f5109c + ", mItemDirection=" + this.f5110d + ", mLayoutDirection=" + this.f5111e + ", mStartLine=" + this.f5112f + ", mEndLine=" + this.f5113g + '}';
    }
}
