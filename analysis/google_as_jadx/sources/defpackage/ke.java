package defpackage;

import android.content.Context;
import android.content.res.TypedArray;
import android.database.DataSetObserver;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.PopupWindow;
/* compiled from: PG */
/* renamed from: ke  reason: default package */
/* loaded from: classes.dex */
public class ke implements fw {
    private Context a;
    private ListAdapter b;
    private int c;
    private int d;
    public je e;
    public int f;
    public int g;
    public boolean h;
    public boolean i;
    public int j;
    int k;
    public View l;
    public AdapterView.OnItemClickListener m;
    public AdapterView.OnItemSelectedListener n;
    final kd o;
    final Handler p;
    public boolean q;
    public PopupWindow r;
    private int s;
    private boolean t;
    private DataSetObserver u;
    private final kc v;
    private final kb w;
    private final Rect x;
    private Rect y;
    private final kd z;

    public ke(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, null);
    }

    public final int a() {
        return this.g;
    }

    @Override // defpackage.fw
    public final ListView aL() {
        return this.e;
    }

    public final int b() {
        if (!this.t) {
            return 0;
        }
        return this.d;
    }

    public final Drawable c() {
        return this.r.getBackground();
    }

    public void e(ListAdapter listAdapter) {
        DataSetObserver dataSetObserver = this.u;
        if (dataSetObserver == null) {
            this.u = new ka(this);
        } else {
            ListAdapter listAdapter2 = this.b;
            if (listAdapter2 != null) {
                listAdapter2.unregisterDataSetObserver(dataSetObserver);
            }
        }
        this.b = listAdapter;
        if (listAdapter != null) {
            listAdapter.registerDataSetObserver(this.u);
        }
        je jeVar = this.e;
        if (jeVar != null) {
            jeVar.setAdapter(this.b);
        }
    }

    public final void f(Drawable drawable) {
        this.r.setBackgroundDrawable(drawable);
    }

    public final void g(int i) {
        this.g = i;
    }

    public final void j(int i) {
        this.d = i;
        this.t = true;
    }

    @Override // defpackage.fw
    public final void k() {
        this.r.dismiss();
        this.r.setContentView(null);
        this.e = null;
        this.p.removeCallbacks(this.o);
    }

    public final int o() {
        if (!u()) {
            return -1;
        }
        return this.e.getSelectedItemPosition();
    }

    public je p(Context context, boolean z) {
        return new je(context, z);
    }

    public final void q() {
        je jeVar = this.e;
        if (jeVar != null) {
            jeVar.a = true;
            jeVar.requestLayout();
        }
    }

    public final void r(int i) {
        Drawable background = this.r.getBackground();
        if (background != null) {
            background.getPadding(this.x);
            Rect rect = this.x;
            this.f = rect.left + rect.right + i;
            return;
        }
        this.f = i;
    }

    @Override // defpackage.fw
    public final void s() {
        int i;
        boolean z;
        int i2;
        int i3;
        int i4;
        int makeMeasureSpec;
        if (this.e == null) {
            je p = p(this.a, !this.q);
            this.e = p;
            p.setAdapter(this.b);
            this.e.setOnItemClickListener(this.m);
            this.e.setFocusable(true);
            this.e.setFocusableInTouchMode(true);
            this.e.setOnItemSelectedListener(new jz(this));
            this.e.setOnScrollListener(this.w);
            AdapterView.OnItemSelectedListener onItemSelectedListener = this.n;
            if (onItemSelectedListener != null) {
                this.e.setOnItemSelectedListener(onItemSelectedListener);
            }
            this.r.setContentView(this.e);
        } else {
            ViewGroup viewGroup = (ViewGroup) this.r.getContentView();
        }
        Drawable background = this.r.getBackground();
        int i5 = 0;
        if (background != null) {
            background.getPadding(this.x);
            Rect rect = this.x;
            i = rect.top + rect.bottom;
            if (!this.t) {
                this.d = -this.x.top;
            }
        } else {
            this.x.setEmpty();
            i = 0;
        }
        if (this.r.getInputMethodMode() == 2) {
            z = true;
        } else {
            z = false;
        }
        int maxAvailableHeight = this.r.getMaxAvailableHeight(this.l, this.d, z);
        if (this.c != -1) {
            int i6 = this.f;
            if (i6 != -2) {
                if (i6 != -1) {
                    makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i6, 1073741824);
                } else {
                    int i7 = this.a.getResources().getDisplayMetrics().widthPixels;
                    Rect rect2 = this.x;
                    makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i7 - (rect2.left + rect2.right), 1073741824);
                }
            } else {
                int i8 = this.a.getResources().getDisplayMetrics().widthPixels;
                Rect rect3 = this.x;
                makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i8 - (rect3.left + rect3.right), Integer.MIN_VALUE);
            }
            maxAvailableHeight = this.e.b(makeMeasureSpec, maxAvailableHeight);
            if (maxAvailableHeight > 0) {
                i += this.e.getPaddingTop() + this.e.getPaddingBottom();
            } else {
                i = 0;
            }
        }
        boolean w = w();
        this.r.setWindowLayoutType(this.s);
        int i9 = maxAvailableHeight + i;
        if (this.r.isShowing()) {
            if (this.l.isAttachedToWindow()) {
                int i10 = this.f;
                if (i10 == -1) {
                    i10 = -1;
                } else if (i10 == -2) {
                    i10 = this.l.getWidth();
                }
                int i11 = this.c;
                if (i11 == -1) {
                    if (true != w) {
                        i9 = -1;
                    }
                    if (w) {
                        PopupWindow popupWindow = this.r;
                        if (this.f == -1) {
                            i4 = -1;
                        } else {
                            i4 = 0;
                        }
                        popupWindow.setWidth(i4);
                        this.r.setHeight(0);
                    } else {
                        PopupWindow popupWindow2 = this.r;
                        if (this.f == -1) {
                            i5 = -1;
                        }
                        popupWindow2.setWidth(i5);
                        this.r.setHeight(-1);
                    }
                } else if (i11 != -2) {
                    i9 = i11;
                }
                this.r.setOutsideTouchable(true);
                PopupWindow popupWindow3 = this.r;
                View view = this.l;
                int i12 = this.g;
                int i13 = this.d;
                if (i10 < 0) {
                    i2 = -1;
                } else {
                    i2 = i10;
                }
                if (i9 < 0) {
                    i3 = -1;
                } else {
                    i3 = i9;
                }
                popupWindow3.update(view, i12, i13, i2, i3);
                return;
            }
            return;
        }
        int i14 = this.f;
        if (i14 == -1) {
            i14 = -1;
        } else if (i14 == -2) {
            i14 = this.l.getWidth();
        }
        int i15 = this.c;
        if (i15 == -1) {
            i9 = -1;
        } else if (i15 != -2) {
            i9 = i15;
        }
        this.r.setWidth(i14);
        this.r.setHeight(i9);
        this.r.setIsClippedToScreen(true);
        this.r.setOutsideTouchable(true);
        this.r.setTouchInterceptor(this.v);
        if (this.i) {
            this.r.setOverlapAnchor(this.h);
        }
        this.r.setEpicenterBounds(this.y);
        this.r.showAsDropDown(this.l, this.g, this.d, this.j);
        this.e.setSelection(-1);
        if (!this.q || this.e.isInTouchMode()) {
            q();
        }
        if (!this.q) {
            this.p.post(this.z);
        }
    }

    public final void t(Rect rect) {
        Rect rect2;
        if (rect != null) {
            rect2 = new Rect(rect);
        } else {
            rect2 = null;
        }
        this.y = rect2;
    }

    @Override // defpackage.fw
    public final boolean u() {
        return this.r.isShowing();
    }

    public final void v(PopupWindow.OnDismissListener onDismissListener) {
        this.r.setOnDismissListener(onDismissListener);
    }

    public final boolean w() {
        if (this.r.getInputMethodMode() == 2) {
            return true;
        }
        return false;
    }

    public final void x() {
        this.r.setInputMethodMode(2);
    }

    public final void y() {
        this.q = true;
        this.r.setFocusable(true);
    }

    public ke(Context context, AttributeSet attributeSet, int i, byte[] bArr) {
        this.c = -2;
        this.f = -2;
        this.s = 1002;
        this.j = 0;
        this.k = Integer.MAX_VALUE;
        this.o = new kd(this, 0);
        this.v = new kc(this);
        this.w = new kb(this);
        this.z = new kd(this, 1);
        this.x = new Rect();
        this.a = context;
        this.p = new Handler(context.getMainLooper());
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, ed.o, i, 0);
        this.g = obtainStyledAttributes.getDimensionPixelOffset(0, 0);
        int dimensionPixelOffset = obtainStyledAttributes.getDimensionPixelOffset(1, 0);
        this.d = dimensionPixelOffset;
        if (dimensionPixelOffset != 0) {
            this.t = true;
        }
        obtainStyledAttributes.recycle();
        hi hiVar = new hi(context, attributeSet, i);
        this.r = hiVar;
        hiVar.setInputMethodMode(1);
    }
}
