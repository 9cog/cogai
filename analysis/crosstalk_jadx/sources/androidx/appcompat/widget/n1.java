package androidx.appcompat.widget;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AbsListView;
import android.widget.AdapterView;
import android.widget.ListAdapter;
import android.widget.ListView;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public class n1 extends ListView {

    /* renamed from: e  reason: collision with root package name */
    private final Rect f1232e;

    /* renamed from: f  reason: collision with root package name */
    private int f1233f;

    /* renamed from: g  reason: collision with root package name */
    private int f1234g;

    /* renamed from: h  reason: collision with root package name */
    private int f1235h;

    /* renamed from: i  reason: collision with root package name */
    private int f1236i;

    /* renamed from: j  reason: collision with root package name */
    private int f1237j;

    /* renamed from: k  reason: collision with root package name */
    private d f1238k;

    /* renamed from: l  reason: collision with root package name */
    private boolean f1239l;

    /* renamed from: m  reason: collision with root package name */
    private boolean f1240m;

    /* renamed from: n  reason: collision with root package name */
    private boolean f1241n;

    /* renamed from: o  reason: collision with root package name */
    private androidx.core.view.y2 f1242o;

    /* renamed from: p  reason: collision with root package name */
    private androidx.core.widget.i f1243p;

    /* renamed from: q  reason: collision with root package name */
    f f1244q;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static class a {
        static void a(View view, float f10, float f11) {
            view.drawableHotspotChanged(f10, f11);
        }
    }

    /* loaded from: classes.dex */
    static class b {

        /* renamed from: a  reason: collision with root package name */
        private static Method f1245a;

        /* renamed from: b  reason: collision with root package name */
        private static Method f1246b;

        /* renamed from: c  reason: collision with root package name */
        private static Method f1247c;

        /* renamed from: d  reason: collision with root package name */
        private static boolean f1248d;

        static {
            try {
                Class cls = Integer.TYPE;
                Class cls2 = Float.TYPE;
                Method declaredMethod = AbsListView.class.getDeclaredMethod("positionSelector", cls, View.class, Boolean.TYPE, cls2, cls2);
                f1245a = declaredMethod;
                declaredMethod.setAccessible(true);
                Method declaredMethod2 = AdapterView.class.getDeclaredMethod("setSelectedPositionInt", cls);
                f1246b = declaredMethod2;
                declaredMethod2.setAccessible(true);
                Method declaredMethod3 = AdapterView.class.getDeclaredMethod("setNextSelectedPositionInt", cls);
                f1247c = declaredMethod3;
                declaredMethod3.setAccessible(true);
                f1248d = true;
            } catch (NoSuchMethodException e10) {
                e10.printStackTrace();
            }
        }

        static boolean a() {
            return f1248d;
        }

        @SuppressLint({"BanUncheckedReflection"})
        static void b(n1 n1Var, int i10, View view) {
            try {
                f1245a.invoke(n1Var, Integer.valueOf(i10), view, Boolean.FALSE, -1, -1);
                f1246b.invoke(n1Var, Integer.valueOf(i10));
                f1247c.invoke(n1Var, Integer.valueOf(i10));
            } catch (IllegalAccessException | InvocationTargetException e10) {
                e10.printStackTrace();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static class c {
        static boolean a(AbsListView absListView) {
            return absListView.isSelectedChildViewEnabled();
        }

        static void b(AbsListView absListView, boolean z9) {
            absListView.setSelectedChildViewEnabled(z9);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static class d extends j.c {

        /* renamed from: f  reason: collision with root package name */
        private boolean f1249f;

        d(Drawable drawable) {
            super(drawable);
            this.f1249f = true;
        }

        void b(boolean z9) {
            this.f1249f = z9;
        }

        @Override // j.c, android.graphics.drawable.Drawable
        public void draw(Canvas canvas) {
            if (this.f1249f) {
                super.draw(canvas);
            }
        }

        @Override // j.c, android.graphics.drawable.Drawable
        public void setHotspot(float f10, float f11) {
            if (this.f1249f) {
                super.setHotspot(f10, f11);
            }
        }

        @Override // j.c, android.graphics.drawable.Drawable
        public void setHotspotBounds(int i10, int i11, int i12, int i13) {
            if (this.f1249f) {
                super.setHotspotBounds(i10, i11, i12, i13);
            }
        }

        @Override // j.c, android.graphics.drawable.Drawable
        public boolean setState(int[] iArr) {
            if (this.f1249f) {
                return super.setState(iArr);
            }
            return false;
        }

        @Override // j.c, android.graphics.drawable.Drawable
        public boolean setVisible(boolean z9, boolean z10) {
            if (this.f1249f) {
                return super.setVisible(z9, z10);
            }
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static class e {

        /* renamed from: a  reason: collision with root package name */
        private static final Field f1250a;

        static {
            Field field = null;
            try {
                field = AbsListView.class.getDeclaredField("mIsChildViewEnabled");
                field.setAccessible(true);
            } catch (NoSuchFieldException e10) {
                e10.printStackTrace();
            }
            f1250a = field;
        }

        static boolean a(AbsListView absListView) {
            Field field = f1250a;
            if (field != null) {
                try {
                    return field.getBoolean(absListView);
                } catch (IllegalAccessException e10) {
                    e10.printStackTrace();
                    return false;
                }
            }
            return false;
        }

        static void b(AbsListView absListView, boolean z9) {
            Field field = f1250a;
            if (field != null) {
                try {
                    field.set(absListView, Boolean.valueOf(z9));
                } catch (IllegalAccessException e10) {
                    e10.printStackTrace();
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public class f implements Runnable {
        f() {
        }

        public void a() {
            n1 n1Var = n1.this;
            n1Var.f1244q = null;
            n1Var.removeCallbacks(this);
        }

        public void b() {
            n1.this.post(this);
        }

        @Override // java.lang.Runnable
        public void run() {
            n1 n1Var = n1.this;
            n1Var.f1244q = null;
            n1Var.drawableStateChanged();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public n1(Context context, boolean z9) {
        super(context, null, h.a.A);
        this.f1232e = new Rect();
        this.f1233f = 0;
        this.f1234g = 0;
        this.f1235h = 0;
        this.f1236i = 0;
        this.f1240m = z9;
        setCacheColorHint(0);
    }

    private void a() {
        this.f1241n = false;
        setPressed(false);
        drawableStateChanged();
        View childAt = getChildAt(this.f1237j - getFirstVisiblePosition());
        if (childAt != null) {
            childAt.setPressed(false);
        }
        androidx.core.view.y2 y2Var = this.f1242o;
        if (y2Var != null) {
            y2Var.c();
            this.f1242o = null;
        }
    }

    private void b(View view, int i10) {
        performItemClick(view, i10, getItemIdAtPosition(i10));
    }

    private void c(Canvas canvas) {
        Drawable selector;
        if (this.f1232e.isEmpty() || (selector = getSelector()) == null) {
            return;
        }
        selector.setBounds(this.f1232e);
        selector.draw(canvas);
    }

    private void f(int i10, View view) {
        Rect rect = this.f1232e;
        rect.set(view.getLeft(), view.getTop(), view.getRight(), view.getBottom());
        rect.left -= this.f1233f;
        rect.top -= this.f1234g;
        rect.right += this.f1235h;
        rect.bottom += this.f1236i;
        boolean j10 = j();
        if (view.isEnabled() != j10) {
            k(!j10);
            if (i10 != -1) {
                refreshDrawableState();
            }
        }
    }

    private void g(int i10, View view) {
        Drawable selector = getSelector();
        boolean z9 = (selector == null || i10 == -1) ? false : true;
        if (z9) {
            selector.setVisible(false, false);
        }
        f(i10, view);
        if (z9) {
            Rect rect = this.f1232e;
            float exactCenterX = rect.exactCenterX();
            float exactCenterY = rect.exactCenterY();
            selector.setVisible(getVisibility() == 0, false);
            androidx.core.graphics.drawable.a.k(selector, exactCenterX, exactCenterY);
        }
    }

    private void h(int i10, View view, float f10, float f11) {
        g(i10, view);
        Drawable selector = getSelector();
        if (selector == null || i10 == -1) {
            return;
        }
        androidx.core.graphics.drawable.a.k(selector, f10, f11);
    }

    private void i(View view, int i10, float f10, float f11) {
        View childAt;
        this.f1241n = true;
        a.a(this, f10, f11);
        if (!isPressed()) {
            setPressed(true);
        }
        layoutChildren();
        int i11 = this.f1237j;
        if (i11 != -1 && (childAt = getChildAt(i11 - getFirstVisiblePosition())) != null && childAt != view && childAt.isPressed()) {
            childAt.setPressed(false);
        }
        this.f1237j = i10;
        a.a(view, f10 - view.getLeft(), f11 - view.getTop());
        if (!view.isPressed()) {
            view.setPressed(true);
        }
        h(i10, view, f10, f11);
        setSelectorEnabled(false);
        refreshDrawableState();
    }

    private boolean j() {
        return androidx.core.os.a.b() ? c.a(this) : e.a(this);
    }

    private void k(boolean z9) {
        if (androidx.core.os.a.b()) {
            c.b(this, z9);
        } else {
            e.b(this, z9);
        }
    }

    private boolean l() {
        return this.f1241n;
    }

    private void m() {
        Drawable selector = getSelector();
        if (selector != null && l() && isPressed()) {
            selector.setState(getDrawableState());
        }
    }

    private void setSelectorEnabled(boolean z9) {
        d dVar = this.f1238k;
        if (dVar != null) {
            dVar.b(z9);
        }
    }

    public int d(int i10, int i11, int i12, int i13, int i14) {
        int listPaddingTop = getListPaddingTop();
        int listPaddingBottom = getListPaddingBottom();
        int dividerHeight = getDividerHeight();
        Drawable divider = getDivider();
        ListAdapter adapter = getAdapter();
        int i15 = listPaddingTop + listPaddingBottom;
        if (adapter == null) {
            return i15;
        }
        dividerHeight = (dividerHeight <= 0 || divider == null) ? 0 : 0;
        int count = adapter.getCount();
        View view = null;
        int i16 = 0;
        int i17 = 0;
        int i18 = 0;
        while (i16 < count) {
            int itemViewType = adapter.getItemViewType(i16);
            if (itemViewType != i17) {
                view = null;
                i17 = itemViewType;
            }
            view = adapter.getView(i16, view, this);
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            if (layoutParams == null) {
                layoutParams = generateDefaultLayoutParams();
                view.setLayoutParams(layoutParams);
            }
            int i19 = layoutParams.height;
            view.measure(i10, i19 > 0 ? View.MeasureSpec.makeMeasureSpec(i19, 1073741824) : View.MeasureSpec.makeMeasureSpec(0, 0));
            view.forceLayout();
            if (i16 > 0) {
                i15 += dividerHeight;
            }
            i15 += view.getMeasuredHeight();
            if (i15 >= i13) {
                return (i14 < 0 || i16 <= i14 || i18 <= 0 || i15 == i13) ? i13 : i18;
            }
            if (i14 >= 0 && i16 >= i14) {
                i18 = i15;
            }
            i16++;
        }
        return i15;
    }

    @Override // android.widget.ListView, android.widget.AbsListView, android.view.ViewGroup, android.view.View
    protected void dispatchDraw(Canvas canvas) {
        c(canvas);
        super.dispatchDraw(canvas);
    }

    @Override // android.widget.AbsListView, android.view.ViewGroup, android.view.View
    protected void drawableStateChanged() {
        if (this.f1244q != null) {
            return;
        }
        super.drawableStateChanged();
        setSelectorEnabled(true);
        m();
    }

    /* JADX WARN: Code restructure failed: missing block: B:7:0x000c, code lost:
        if (r0 != 3) goto L7;
     */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0048 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:25:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0065  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean e(MotionEvent motionEvent, int i10) {
        boolean z9;
        boolean z10;
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 1) {
            z9 = false;
        } else if (actionMasked == 2) {
            z9 = true;
        }
        int findPointerIndex = motionEvent.findPointerIndex(i10);
        if (findPointerIndex >= 0) {
            int x9 = (int) motionEvent.getX(findPointerIndex);
            int y9 = (int) motionEvent.getY(findPointerIndex);
            int pointToPosition = pointToPosition(x9, y9);
            if (pointToPosition != -1) {
                View childAt = getChildAt(pointToPosition - getFirstVisiblePosition());
                i(childAt, pointToPosition, x9, y9);
                if (actionMasked == 1) {
                    b(childAt, pointToPosition);
                }
                z10 = false;
                z9 = true;
                if (z9) {
                }
                a();
                if (z9) {
                }
                return z9;
            }
            z10 = true;
            if (z9 || z10) {
                a();
            }
            if (z9) {
                if (this.f1243p == null) {
                    this.f1243p = new androidx.core.widget.i(this);
                }
                this.f1243p.m(true);
                this.f1243p.onTouch(this, motionEvent);
            } else {
                androidx.core.widget.i iVar = this.f1243p;
                if (iVar != null) {
                    iVar.m(false);
                }
            }
            return z9;
        }
        z10 = false;
        z9 = false;
        if (z9) {
        }
        a();
        if (z9) {
        }
        return z9;
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean hasFocus() {
        return this.f1240m || super.hasFocus();
    }

    @Override // android.view.View
    public boolean hasWindowFocus() {
        return this.f1240m || super.hasWindowFocus();
    }

    @Override // android.view.View
    public boolean isFocused() {
        return this.f1240m || super.isFocused();
    }

    @Override // android.view.View
    public boolean isInTouchMode() {
        return (this.f1240m && this.f1239l) || super.isInTouchMode();
    }

    @Override // android.widget.ListView, android.widget.AbsListView, android.widget.AdapterView, android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        this.f1244q = null;
        super.onDetachedFromWindow();
    }

    @Override // android.view.View
    public boolean onHoverEvent(MotionEvent motionEvent) {
        int i10 = Build.VERSION.SDK_INT;
        if (i10 < 26) {
            return super.onHoverEvent(motionEvent);
        }
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 10 && this.f1244q == null) {
            f fVar = new f();
            this.f1244q = fVar;
            fVar.b();
        }
        boolean onHoverEvent = super.onHoverEvent(motionEvent);
        if (actionMasked == 9 || actionMasked == 7) {
            int pointToPosition = pointToPosition((int) motionEvent.getX(), (int) motionEvent.getY());
            if (pointToPosition != -1 && pointToPosition != getSelectedItemPosition()) {
                View childAt = getChildAt(pointToPosition - getFirstVisiblePosition());
                if (childAt.isEnabled()) {
                    requestFocus();
                    if (i10 < 30 || !b.a()) {
                        setSelectionFromTop(pointToPosition, childAt.getTop() - getTop());
                    } else {
                        b.b(this, pointToPosition, childAt);
                    }
                }
                m();
            }
        } else {
            setSelection(-1);
        }
        return onHoverEvent;
    }

    @Override // android.widget.AbsListView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            this.f1237j = pointToPosition((int) motionEvent.getX(), (int) motionEvent.getY());
        }
        f fVar = this.f1244q;
        if (fVar != null) {
            fVar.a();
        }
        return super.onTouchEvent(motionEvent);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void setListSelectionHidden(boolean z9) {
        this.f1239l = z9;
    }

    @Override // android.widget.AbsListView
    public void setSelector(Drawable drawable) {
        d dVar = drawable != null ? new d(drawable) : null;
        this.f1238k = dVar;
        super.setSelector(dVar);
        Rect rect = new Rect();
        if (drawable != null) {
            drawable.getPadding(rect);
        }
        this.f1233f = rect.left;
        this.f1234g = rect.top;
        this.f1235h = rect.right;
        this.f1236i = rect.bottom;
    }
}
