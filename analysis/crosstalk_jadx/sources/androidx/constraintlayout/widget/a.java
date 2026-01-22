package androidx.constraintlayout.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
/* loaded from: classes.dex */
public class a extends c {

    /* renamed from: m  reason: collision with root package name */
    private int f2732m;

    /* renamed from: n  reason: collision with root package name */
    private int f2733n;

    /* renamed from: o  reason: collision with root package name */
    private p0.a f2734o;

    public a(Context context) {
        super(context);
        super.setVisibility(8);
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x0019, code lost:
        if (r6 == 6) goto L5;
     */
    /* JADX WARN: Code restructure failed: missing block: B:7:0x000f, code lost:
        if (r6 == 6) goto L13;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void o(p0.e eVar, int i10, boolean z9) {
        this.f2733n = i10;
        if (z9) {
            int i11 = this.f2732m;
            if (i11 != 5) {
            }
            this.f2733n = 1;
        } else {
            int i12 = this.f2732m;
            if (i12 != 5) {
            }
            this.f2733n = 0;
        }
        if (eVar instanceof p0.a) {
            ((p0.a) eVar).P0(this.f2733n);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.constraintlayout.widget.c
    public void g(AttributeSet attributeSet) {
        super.g(attributeSet);
        this.f2734o = new p0.a();
        if (attributeSet != null) {
            TypedArray obtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, k.f2858a1);
            int indexCount = obtainStyledAttributes.getIndexCount();
            for (int i10 = 0; i10 < indexCount; i10++) {
                int index = obtainStyledAttributes.getIndex(i10);
                if (index == k.f2970q1) {
                    setType(obtainStyledAttributes.getInt(index, 0));
                } else if (index == k.f2963p1) {
                    this.f2734o.O0(obtainStyledAttributes.getBoolean(index, true));
                } else if (index == k.f2977r1) {
                    this.f2734o.Q0(obtainStyledAttributes.getDimensionPixelSize(index, 0));
                }
            }
        }
        this.f2746h = this.f2734o;
        m();
    }

    public int getMargin() {
        return this.f2734o.M0();
    }

    public int getType() {
        return this.f2732m;
    }

    @Override // androidx.constraintlayout.widget.c
    public void h(p0.e eVar, boolean z9) {
        o(eVar, this.f2732m, z9);
    }

    public boolean n() {
        return this.f2734o.K0();
    }

    public void setAllowsGoneWidget(boolean z9) {
        this.f2734o.O0(z9);
    }

    public void setDpMargin(int i10) {
        p0.a aVar = this.f2734o;
        aVar.Q0((int) ((i10 * getResources().getDisplayMetrics().density) + 0.5f));
    }

    public void setMargin(int i10) {
        this.f2734o.Q0(i10);
    }

    public void setType(int i10) {
        this.f2732m = i10;
    }
}
