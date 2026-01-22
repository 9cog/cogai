package com.google.android.material.datepicker;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.View;
import android.widget.GridView;
import android.widget.ListAdapter;
import androidx.core.view.v0;
import java.util.Calendar;
import java.util.Iterator;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public final class MaterialCalendarGridView extends GridView {

    /* renamed from: e  reason: collision with root package name */
    private final Calendar f7426e;

    /* renamed from: f  reason: collision with root package name */
    private final boolean f7427f;

    /* loaded from: classes.dex */
    class a extends androidx.core.view.a {
        a() {
        }

        @Override // androidx.core.view.a
        public void g(View view, x0.n nVar) {
            super.g(view, nVar);
            nVar.l0(null);
        }
    }

    public MaterialCalendarGridView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public MaterialCalendarGridView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f7426e = u.k();
        if (k.G2(getContext())) {
            setNextFocusLeftId(x3.f.cancel_button);
            setNextFocusRightId(x3.f.confirm_button);
        }
        this.f7427f = k.I2(getContext());
        v0.r0(this, new a());
    }

    private void a(int i10, Rect rect) {
        int b10;
        if (i10 == 33) {
            b10 = getAdapter2().m();
        } else if (i10 != 130) {
            super.onFocusChanged(true, i10, rect);
            return;
        } else {
            b10 = getAdapter2().b();
        }
        setSelection(b10);
    }

    private View c(int i10) {
        return getChildAt(i10 - getFirstVisiblePosition());
    }

    private static int d(View view) {
        return view.getLeft() + (view.getWidth() / 2);
    }

    private static boolean e(Long l10, Long l11, Long l12, Long l13) {
        return l10 == null || l11 == null || l12 == null || l13 == null || l12.longValue() > l11.longValue() || l13.longValue() < l10.longValue();
    }

    @Override // android.widget.GridView, android.widget.AdapterView
    /* renamed from: b */
    public o getAdapter2() {
        return (o) super.getAdapter();
    }

    @Override // android.widget.AbsListView, android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        getAdapter2().notifyDataSetChanged();
    }

    @Override // android.view.View
    protected final void onDraw(Canvas canvas) {
        int a10;
        int d10;
        int a11;
        int d11;
        int i10;
        int i11;
        int right;
        int right2;
        MaterialCalendarGridView materialCalendarGridView = this;
        super.onDraw(canvas);
        o adapter2 = getAdapter2();
        d<?> dVar = adapter2.f7525f;
        c cVar = adapter2.f7527h;
        int max = Math.max(adapter2.b(), getFirstVisiblePosition());
        int min = Math.min(adapter2.m(), getLastVisiblePosition());
        Long item = adapter2.getItem(max);
        Long item2 = adapter2.getItem(min);
        Iterator<w0.d<Long, Long>> it = dVar.i().iterator();
        while (it.hasNext()) {
            w0.d<Long, Long> next = it.next();
            Long l10 = next.f15826a;
            if (l10 == null) {
                materialCalendarGridView = this;
            } else if (next.f15827b != null) {
                long longValue = l10.longValue();
                long longValue2 = next.f15827b.longValue();
                if (!e(item, item2, Long.valueOf(longValue), Long.valueOf(longValue2))) {
                    boolean g10 = com.google.android.material.internal.s.g(this);
                    if (longValue < item.longValue()) {
                        if (adapter2.h(max)) {
                            right2 = 0;
                        } else {
                            View c10 = materialCalendarGridView.c(max - 1);
                            right2 = !g10 ? c10.getRight() : c10.getLeft();
                        }
                        d10 = right2;
                        a10 = max;
                    } else {
                        materialCalendarGridView.f7426e.setTimeInMillis(longValue);
                        a10 = adapter2.a(materialCalendarGridView.f7426e.get(5));
                        d10 = d(materialCalendarGridView.c(a10));
                    }
                    if (longValue2 > item2.longValue()) {
                        if (adapter2.i(min)) {
                            right = getWidth();
                        } else {
                            View c11 = materialCalendarGridView.c(min);
                            right = !g10 ? c11.getRight() : c11.getLeft();
                        }
                        d11 = right;
                        a11 = min;
                    } else {
                        materialCalendarGridView.f7426e.setTimeInMillis(longValue2);
                        a11 = adapter2.a(materialCalendarGridView.f7426e.get(5));
                        d11 = d(materialCalendarGridView.c(a11));
                    }
                    int itemId = (int) adapter2.getItemId(a10);
                    int i12 = max;
                    int i13 = min;
                    int itemId2 = (int) adapter2.getItemId(a11);
                    while (itemId <= itemId2) {
                        int numColumns = getNumColumns() * itemId;
                        o oVar = adapter2;
                        int numColumns2 = (numColumns + getNumColumns()) - 1;
                        View c12 = materialCalendarGridView.c(numColumns);
                        int top = c12.getTop() + cVar.f7449a.c();
                        Iterator<w0.d<Long, Long>> it2 = it;
                        int bottom = c12.getBottom() - cVar.f7449a.b();
                        if (g10) {
                            int i14 = a11 > numColumns2 ? 0 : d11;
                            int width = numColumns > a10 ? getWidth() : d10;
                            i10 = i14;
                            i11 = width;
                        } else {
                            i10 = numColumns > a10 ? 0 : d10;
                            i11 = a11 > numColumns2 ? getWidth() : d11;
                        }
                        canvas.drawRect(i10, top, i11, bottom, cVar.f7456h);
                        itemId++;
                        materialCalendarGridView = this;
                        itemId2 = itemId2;
                        adapter2 = oVar;
                        it = it2;
                    }
                    materialCalendarGridView = this;
                    max = i12;
                    min = i13;
                }
            }
        }
    }

    @Override // android.widget.GridView, android.widget.AbsListView, android.view.View
    protected void onFocusChanged(boolean z9, int i10, Rect rect) {
        if (z9) {
            a(i10, rect);
        } else {
            super.onFocusChanged(false, i10, rect);
        }
    }

    @Override // android.widget.GridView, android.widget.AbsListView, android.view.View, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i10, KeyEvent keyEvent) {
        if (super.onKeyDown(i10, keyEvent)) {
            if (getSelectedItemPosition() == -1 || getSelectedItemPosition() >= getAdapter2().b()) {
                return true;
            }
            if (19 == i10) {
                setSelection(getAdapter2().b());
                return true;
            }
            return false;
        }
        return false;
    }

    @Override // android.widget.GridView, android.widget.AbsListView, android.view.View
    public void onMeasure(int i10, int i11) {
        if (!this.f7427f) {
            super.onMeasure(i10, i11);
            return;
        }
        super.onMeasure(i10, View.MeasureSpec.makeMeasureSpec(16777215, Integer.MIN_VALUE));
        getLayoutParams().height = getMeasuredHeight();
    }

    @Override // android.widget.AdapterView
    public final void setAdapter(ListAdapter listAdapter) {
        if (!(listAdapter instanceof o)) {
            throw new IllegalArgumentException(String.format("%1$s must have its Adapter set to a %2$s", MaterialCalendarGridView.class.getCanonicalName(), o.class.getCanonicalName()));
        }
        super.setAdapter(listAdapter);
    }

    @Override // android.widget.GridView, android.widget.AdapterView
    public void setSelection(int i10) {
        if (i10 < getAdapter2().b()) {
            i10 = getAdapter2().b();
        }
        super.setSelection(i10);
    }
}
