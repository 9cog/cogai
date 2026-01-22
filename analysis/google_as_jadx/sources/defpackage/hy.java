package defpackage;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.ArrayAdapter;
import android.widget.Spinner;
import android.widget.SpinnerAdapter;
import com.google.android.as.R;
/* compiled from: PG */
/* renamed from: hy  reason: default package */
/* loaded from: classes.dex */
public final class hy extends Spinner {
    private static final int[] e = {16843505};
    public final Context a;
    public hx b;
    int c;
    final Rect d;
    private final gy f;
    private jl g;
    private SpinnerAdapter h;
    private final boolean i;

    /* JADX WARN: Not initialized variable reg: 5, insn: 0x00d5: MOVE  (r4 I:??[OBJECT, ARRAY]) = (r5 I:??[OBJECT, ARRAY]), block:B:39:0x00d5 */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00af  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00c9  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00d8  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public hy(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, R.attr.spinnerStyle);
        Exception e2;
        TypedArray typedArray;
        TypedArray typedArray2;
        CharSequence[] textArray;
        SpinnerAdapter spinnerAdapter;
        int i;
        this.d = new Rect();
        ly.d(this, getContext());
        iru t = iru.t(context, attributeSet, ed.u, R.attr.spinnerStyle, 0);
        this.f = new gy(this);
        int i2 = t.i(4, 0);
        if (i2 != 0) {
            this.a = new os(context, i2);
        } else {
            this.a = context;
        }
        TypedArray typedArray3 = null;
        try {
            try {
                typedArray = context.obtainStyledAttributes(attributeSet, e, R.attr.spinnerStyle, 0);
                try {
                    if (typedArray.hasValue(0)) {
                        i = typedArray.getInt(0, 0);
                    } else {
                        i = -1;
                    }
                    if (typedArray != null) {
                        typedArray.recycle();
                    }
                    if (i != 0) {
                        if (i == 1) {
                            hu huVar = new hu(this, this.a, attributeSet);
                            iru t2 = iru.t(this.a, attributeSet, ed.u, R.attr.spinnerStyle, 0);
                            this.c = t2.h(3, -2);
                            huVar.f(t2.k(1));
                            huVar.a = t.n(2);
                            t2.o();
                            this.b = huVar;
                            this.g = new ho(this, this, huVar);
                        }
                    } else {
                        hp hpVar = new hp(this);
                        this.b = hpVar;
                        hpVar.i(t.n(2));
                    }
                } catch (Exception e3) {
                    e2 = e3;
                    Log.i("AppCompatSpinner", "Could not read android:spinnerMode", e2);
                    if (typedArray != null) {
                        typedArray.recycle();
                    }
                    textArray = ((TypedArray) t.a).getTextArray(0);
                    if (textArray != null) {
                    }
                    t.o();
                    this.i = true;
                    spinnerAdapter = this.h;
                    if (spinnerAdapter != null) {
                    }
                    this.f.b(attributeSet, R.attr.spinnerStyle);
                }
            } catch (Throwable th) {
                th = th;
                typedArray3 = typedArray2;
                if (typedArray3 != null) {
                    typedArray3.recycle();
                }
                throw th;
            }
        } catch (Exception e4) {
            e2 = e4;
            typedArray = null;
        } catch (Throwable th2) {
            th = th2;
            if (typedArray3 != null) {
            }
            throw th;
        }
        textArray = ((TypedArray) t.a).getTextArray(0);
        if (textArray != null) {
            ArrayAdapter arrayAdapter = new ArrayAdapter(context, 17367048, textArray);
            arrayAdapter.setDropDownViewResource(R.layout.support_simple_spinner_dropdown_item);
            setAdapter((SpinnerAdapter) arrayAdapter);
        }
        t.o();
        this.i = true;
        spinnerAdapter = this.h;
        if (spinnerAdapter != null) {
            setAdapter(spinnerAdapter);
            this.h = null;
        }
        this.f.b(attributeSet, R.attr.spinnerStyle);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final int a(SpinnerAdapter spinnerAdapter, Drawable drawable) {
        int i;
        int i2 = 0;
        if (spinnerAdapter == null) {
            return 0;
        }
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(getMeasuredWidth(), 0);
        int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), 0);
        int max = Math.max(0, getSelectedItemPosition());
        int min = Math.min(spinnerAdapter.getCount(), max + 15);
        int max2 = Math.max(0, max - (15 - (min - max)));
        View view = null;
        int i3 = 0;
        while (max2 < min) {
            int itemViewType = spinnerAdapter.getItemViewType(max2);
            if (itemViewType != i2) {
                i = itemViewType;
            } else {
                i = i2;
            }
            if (itemViewType != i2) {
                view = null;
            }
            view = spinnerAdapter.getView(max2, view, this);
            if (view.getLayoutParams() == null) {
                view.setLayoutParams(new ViewGroup.LayoutParams(-2, -2));
            }
            view.measure(makeMeasureSpec, makeMeasureSpec2);
            i3 = Math.max(i3, view.getMeasuredWidth());
            max2++;
            i2 = i;
        }
        if (drawable != null) {
            drawable.getPadding(this.d);
            Rect rect = this.d;
            return i3 + rect.left + rect.right;
        }
        return i3;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void b() {
        this.b.l(getTextDirection(), getTextAlignment());
    }

    @Override // android.view.ViewGroup, android.view.View
    protected final void drawableStateChanged() {
        super.drawableStateChanged();
        gy gyVar = this.f;
        if (gyVar != null) {
            gyVar.a();
        }
    }

    @Override // android.widget.Spinner
    public final int getDropDownHorizontalOffset() {
        hx hxVar = this.b;
        if (hxVar != null) {
            return hxVar.a();
        }
        return super.getDropDownHorizontalOffset();
    }

    @Override // android.widget.Spinner
    public final int getDropDownVerticalOffset() {
        hx hxVar = this.b;
        if (hxVar != null) {
            return hxVar.b();
        }
        return super.getDropDownVerticalOffset();
    }

    @Override // android.widget.Spinner
    public final int getDropDownWidth() {
        if (this.b != null) {
            return this.c;
        }
        return super.getDropDownWidth();
    }

    @Override // android.widget.Spinner
    public final Drawable getPopupBackground() {
        hx hxVar = this.b;
        if (hxVar != null) {
            return hxVar.c();
        }
        return super.getPopupBackground();
    }

    @Override // android.widget.Spinner
    public final Context getPopupContext() {
        return this.a;
    }

    @Override // android.widget.Spinner
    public final CharSequence getPrompt() {
        hx hxVar = this.b;
        if (hxVar != null) {
            return hxVar.d();
        }
        return super.getPrompt();
    }

    @Override // android.widget.Spinner, android.widget.AdapterView, android.view.ViewGroup, android.view.View
    protected final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        hx hxVar = this.b;
        if (hxVar != null && hxVar.u()) {
            this.b.k();
        }
    }

    @Override // android.widget.Spinner, android.widget.AbsSpinner, android.view.View
    protected final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        if (this.b != null && View.MeasureSpec.getMode(i) == Integer.MIN_VALUE) {
            setMeasuredDimension(Math.min(Math.max(getMeasuredWidth(), a(getAdapter(), getBackground())), View.MeasureSpec.getSize(i)), getMeasuredHeight());
        }
    }

    @Override // android.widget.Spinner, android.widget.AbsSpinner, android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        ViewTreeObserver viewTreeObserver;
        hw hwVar = (hw) parcelable;
        super.onRestoreInstanceState(hwVar.getSuperState());
        if (hwVar.a && (viewTreeObserver = getViewTreeObserver()) != null) {
            viewTreeObserver.addOnGlobalLayoutListener(new hs(this, 1));
        }
    }

    @Override // android.widget.Spinner, android.widget.AbsSpinner, android.view.View
    public final Parcelable onSaveInstanceState() {
        hw hwVar = new hw(super.onSaveInstanceState());
        hx hxVar = this.b;
        boolean z = false;
        if (hxVar != null && hxVar.u()) {
            z = true;
        }
        hwVar.a = z;
        return hwVar;
    }

    @Override // android.widget.Spinner, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        jl jlVar = this.g;
        if (jlVar != null && jlVar.onTouch(this, motionEvent)) {
            return true;
        }
        return super.onTouchEvent(motionEvent);
    }

    @Override // android.widget.Spinner, android.view.View
    public final boolean performClick() {
        hx hxVar = this.b;
        if (hxVar != null) {
            if (!hxVar.u()) {
                b();
                return true;
            }
            return true;
        }
        return super.performClick();
    }

    @Override // android.view.View
    public final void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        gy gyVar = this.f;
        if (gyVar != null) {
            gyVar.e();
        }
    }

    @Override // android.view.View
    public final void setBackgroundResource(int i) {
        super.setBackgroundResource(i);
        gy gyVar = this.f;
        if (gyVar != null) {
            gyVar.c(i);
        }
    }

    @Override // android.widget.Spinner
    public final void setDropDownHorizontalOffset(int i) {
        hx hxVar = this.b;
        if (hxVar != null) {
            hxVar.h(i);
            this.b.g(i);
            return;
        }
        super.setDropDownHorizontalOffset(i);
    }

    @Override // android.widget.Spinner
    public final void setDropDownVerticalOffset(int i) {
        hx hxVar = this.b;
        if (hxVar != null) {
            hxVar.j(i);
        } else {
            super.setDropDownVerticalOffset(i);
        }
    }

    @Override // android.widget.Spinner
    public final void setDropDownWidth(int i) {
        if (this.b != null) {
            this.c = i;
        } else {
            super.setDropDownWidth(i);
        }
    }

    @Override // android.widget.Spinner
    public final void setPopupBackgroundDrawable(Drawable drawable) {
        hx hxVar = this.b;
        if (hxVar != null) {
            hxVar.f(drawable);
        } else {
            super.setPopupBackgroundDrawable(drawable);
        }
    }

    @Override // android.widget.Spinner
    public final void setPopupBackgroundResource(int i) {
        setPopupBackgroundDrawable(a.T(this.a, i));
    }

    @Override // android.widget.Spinner
    public final void setPrompt(CharSequence charSequence) {
        hx hxVar = this.b;
        if (hxVar != null) {
            hxVar.i(charSequence);
        } else {
            super.setPrompt(charSequence);
        }
    }

    @Override // android.widget.AdapterView
    public final void setAdapter(SpinnerAdapter spinnerAdapter) {
        if (!this.i) {
            this.h = spinnerAdapter;
            return;
        }
        super.setAdapter(spinnerAdapter);
        if (this.b != null) {
            Context context = this.a;
            if (context == null) {
                context = getContext();
            }
            this.b.e(new hq(spinnerAdapter, context.getTheme()));
        }
    }
}
