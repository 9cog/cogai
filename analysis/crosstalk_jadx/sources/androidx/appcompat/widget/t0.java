package androidx.appcompat.widget;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.database.DataSetObserver;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.PopupWindow;
import android.widget.Spinner;
import android.widget.SpinnerAdapter;
import android.widget.ThemedSpinnerAdapter;
import androidx.appcompat.app.c;
/* loaded from: classes.dex */
public class t0 extends Spinner {
    @SuppressLint({"ResourceType"})

    /* renamed from: m  reason: collision with root package name */
    private static final int[] f1357m = {16843505};

    /* renamed from: e  reason: collision with root package name */
    private final androidx.appcompat.widget.e f1358e;

    /* renamed from: f  reason: collision with root package name */
    private final Context f1359f;

    /* renamed from: g  reason: collision with root package name */
    private p1 f1360g;

    /* renamed from: h  reason: collision with root package name */
    private SpinnerAdapter f1361h;

    /* renamed from: i  reason: collision with root package name */
    private final boolean f1362i;

    /* renamed from: j  reason: collision with root package name */
    private j f1363j;

    /* renamed from: k  reason: collision with root package name */
    int f1364k;

    /* renamed from: l  reason: collision with root package name */
    final Rect f1365l;

    /* loaded from: classes.dex */
    class a extends p1 {

        /* renamed from: n  reason: collision with root package name */
        final /* synthetic */ h f1366n;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(View view, h hVar) {
            super(view);
            this.f1366n = hVar;
        }

        @Override // androidx.appcompat.widget.p1
        public androidx.appcompat.view.menu.p b() {
            return this.f1366n;
        }

        @Override // androidx.appcompat.widget.p1
        @SuppressLint({"SyntheticAccessor"})
        public boolean c() {
            if (t0.this.getInternalPopup().c()) {
                return true;
            }
            t0.this.b();
            return true;
        }
    }

    /* loaded from: classes.dex */
    class b implements ViewTreeObserver.OnGlobalLayoutListener {
        b() {
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            if (!t0.this.getInternalPopup().c()) {
                t0.this.b();
            }
            ViewTreeObserver viewTreeObserver = t0.this.getViewTreeObserver();
            if (viewTreeObserver != null) {
                c.a(viewTreeObserver, this);
            }
        }
    }

    /* loaded from: classes.dex */
    private static final class c {
        static void a(ViewTreeObserver viewTreeObserver, ViewTreeObserver.OnGlobalLayoutListener onGlobalLayoutListener) {
            viewTreeObserver.removeOnGlobalLayoutListener(onGlobalLayoutListener);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static final class d {
        static int a(View view) {
            return view.getTextAlignment();
        }

        static int b(View view) {
            return view.getTextDirection();
        }

        static void c(View view, int i10) {
            view.setTextAlignment(i10);
        }

        static void d(View view, int i10) {
            view.setTextDirection(i10);
        }
    }

    /* loaded from: classes.dex */
    private static final class e {
        static void a(ThemedSpinnerAdapter themedSpinnerAdapter, Resources.Theme theme) {
            if (w0.c.a(themedSpinnerAdapter.getDropDownViewTheme(), theme)) {
                return;
            }
            themedSpinnerAdapter.setDropDownViewTheme(theme);
        }
    }

    /* loaded from: classes.dex */
    class f implements j, DialogInterface.OnClickListener {

        /* renamed from: e  reason: collision with root package name */
        androidx.appcompat.app.c f1369e;

        /* renamed from: f  reason: collision with root package name */
        private ListAdapter f1370f;

        /* renamed from: g  reason: collision with root package name */
        private CharSequence f1371g;

        f() {
        }

        @Override // androidx.appcompat.widget.t0.j
        public void b(Drawable drawable) {
            Log.e("AppCompatSpinner", "Cannot set popup background for MODE_DIALOG, ignoring");
        }

        @Override // androidx.appcompat.widget.t0.j
        public boolean c() {
            androidx.appcompat.app.c cVar = this.f1369e;
            if (cVar != null) {
                return cVar.isShowing();
            }
            return false;
        }

        @Override // androidx.appcompat.widget.t0.j
        public int d() {
            return 0;
        }

        @Override // androidx.appcompat.widget.t0.j
        public void dismiss() {
            androidx.appcompat.app.c cVar = this.f1369e;
            if (cVar != null) {
                cVar.dismiss();
                this.f1369e = null;
            }
        }

        @Override // androidx.appcompat.widget.t0.j
        public void f(int i10) {
            Log.e("AppCompatSpinner", "Cannot set horizontal offset for MODE_DIALOG, ignoring");
        }

        @Override // androidx.appcompat.widget.t0.j
        public CharSequence g() {
            return this.f1371g;
        }

        @Override // androidx.appcompat.widget.t0.j
        public Drawable i() {
            return null;
        }

        @Override // androidx.appcompat.widget.t0.j
        public void k(CharSequence charSequence) {
            this.f1371g = charSequence;
        }

        @Override // androidx.appcompat.widget.t0.j
        public void l(int i10) {
            Log.e("AppCompatSpinner", "Cannot set vertical offset for MODE_DIALOG, ignoring");
        }

        @Override // androidx.appcompat.widget.t0.j
        public void m(int i10) {
            Log.e("AppCompatSpinner", "Cannot set horizontal (original) offset for MODE_DIALOG, ignoring");
        }

        @Override // androidx.appcompat.widget.t0.j
        public void n(int i10, int i11) {
            if (this.f1370f == null) {
                return;
            }
            c.a aVar = new c.a(t0.this.getPopupContext());
            CharSequence charSequence = this.f1371g;
            if (charSequence != null) {
                aVar.n(charSequence);
            }
            androidx.appcompat.app.c a10 = aVar.m(this.f1370f, t0.this.getSelectedItemPosition(), this).a();
            this.f1369e = a10;
            ListView i12 = a10.i();
            d.d(i12, i10);
            d.c(i12, i11);
            this.f1369e.show();
        }

        @Override // androidx.appcompat.widget.t0.j
        public int o() {
            return 0;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i10) {
            t0.this.setSelection(i10);
            if (t0.this.getOnItemClickListener() != null) {
                t0.this.performItemClick(null, i10, this.f1370f.getItemId(i10));
            }
            dismiss();
        }

        @Override // androidx.appcompat.widget.t0.j
        public void p(ListAdapter listAdapter) {
            this.f1370f = listAdapter;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static class g implements ListAdapter, SpinnerAdapter {

        /* renamed from: e  reason: collision with root package name */
        private SpinnerAdapter f1373e;

        /* renamed from: f  reason: collision with root package name */
        private ListAdapter f1374f;

        public g(SpinnerAdapter spinnerAdapter, Resources.Theme theme) {
            this.f1373e = spinnerAdapter;
            if (spinnerAdapter instanceof ListAdapter) {
                this.f1374f = (ListAdapter) spinnerAdapter;
            }
            if (theme != null) {
                if (Build.VERSION.SDK_INT >= 23 && (spinnerAdapter instanceof ThemedSpinnerAdapter)) {
                    e.a((ThemedSpinnerAdapter) spinnerAdapter, theme);
                } else if (spinnerAdapter instanceof h2) {
                    h2 h2Var = (h2) spinnerAdapter;
                    if (h2Var.getDropDownViewTheme() == null) {
                        h2Var.setDropDownViewTheme(theme);
                    }
                }
            }
        }

        @Override // android.widget.ListAdapter
        public boolean areAllItemsEnabled() {
            ListAdapter listAdapter = this.f1374f;
            if (listAdapter != null) {
                return listAdapter.areAllItemsEnabled();
            }
            return true;
        }

        @Override // android.widget.Adapter
        public int getCount() {
            SpinnerAdapter spinnerAdapter = this.f1373e;
            if (spinnerAdapter == null) {
                return 0;
            }
            return spinnerAdapter.getCount();
        }

        @Override // android.widget.SpinnerAdapter
        public View getDropDownView(int i10, View view, ViewGroup viewGroup) {
            SpinnerAdapter spinnerAdapter = this.f1373e;
            if (spinnerAdapter == null) {
                return null;
            }
            return spinnerAdapter.getDropDownView(i10, view, viewGroup);
        }

        @Override // android.widget.Adapter
        public Object getItem(int i10) {
            SpinnerAdapter spinnerAdapter = this.f1373e;
            if (spinnerAdapter == null) {
                return null;
            }
            return spinnerAdapter.getItem(i10);
        }

        @Override // android.widget.Adapter
        public long getItemId(int i10) {
            SpinnerAdapter spinnerAdapter = this.f1373e;
            if (spinnerAdapter == null) {
                return -1L;
            }
            return spinnerAdapter.getItemId(i10);
        }

        @Override // android.widget.Adapter
        public int getItemViewType(int i10) {
            return 0;
        }

        @Override // android.widget.Adapter
        public View getView(int i10, View view, ViewGroup viewGroup) {
            return getDropDownView(i10, view, viewGroup);
        }

        @Override // android.widget.Adapter
        public int getViewTypeCount() {
            return 1;
        }

        @Override // android.widget.Adapter
        public boolean hasStableIds() {
            SpinnerAdapter spinnerAdapter = this.f1373e;
            return spinnerAdapter != null && spinnerAdapter.hasStableIds();
        }

        @Override // android.widget.Adapter
        public boolean isEmpty() {
            return getCount() == 0;
        }

        @Override // android.widget.ListAdapter
        public boolean isEnabled(int i10) {
            ListAdapter listAdapter = this.f1374f;
            if (listAdapter != null) {
                return listAdapter.isEnabled(i10);
            }
            return true;
        }

        @Override // android.widget.Adapter
        public void registerDataSetObserver(DataSetObserver dataSetObserver) {
            SpinnerAdapter spinnerAdapter = this.f1373e;
            if (spinnerAdapter != null) {
                spinnerAdapter.registerDataSetObserver(dataSetObserver);
            }
        }

        @Override // android.widget.Adapter
        public void unregisterDataSetObserver(DataSetObserver dataSetObserver) {
            SpinnerAdapter spinnerAdapter = this.f1373e;
            if (spinnerAdapter != null) {
                spinnerAdapter.unregisterDataSetObserver(dataSetObserver);
            }
        }
    }

    /* loaded from: classes.dex */
    class h extends r1 implements j {
        private CharSequence N;
        ListAdapter O;
        private final Rect P;
        private int Q;

        /* loaded from: classes.dex */
        class a implements AdapterView.OnItemClickListener {

            /* renamed from: e  reason: collision with root package name */
            final /* synthetic */ t0 f1375e;

            a(t0 t0Var) {
                this.f1375e = t0Var;
            }

            @Override // android.widget.AdapterView.OnItemClickListener
            public void onItemClick(AdapterView<?> adapterView, View view, int i10, long j10) {
                t0.this.setSelection(i10);
                if (t0.this.getOnItemClickListener() != null) {
                    h hVar = h.this;
                    t0.this.performItemClick(view, i10, hVar.O.getItemId(i10));
                }
                h.this.dismiss();
            }
        }

        /* loaded from: classes.dex */
        class b implements ViewTreeObserver.OnGlobalLayoutListener {
            b() {
            }

            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public void onGlobalLayout() {
                h hVar = h.this;
                if (!hVar.V(t0.this)) {
                    h.this.dismiss();
                    return;
                }
                h.this.T();
                h.super.a();
            }
        }

        /* loaded from: classes.dex */
        class c implements PopupWindow.OnDismissListener {

            /* renamed from: e  reason: collision with root package name */
            final /* synthetic */ ViewTreeObserver.OnGlobalLayoutListener f1378e;

            c(ViewTreeObserver.OnGlobalLayoutListener onGlobalLayoutListener) {
                this.f1378e = onGlobalLayoutListener;
            }

            @Override // android.widget.PopupWindow.OnDismissListener
            public void onDismiss() {
                ViewTreeObserver viewTreeObserver = t0.this.getViewTreeObserver();
                if (viewTreeObserver != null) {
                    viewTreeObserver.removeGlobalOnLayoutListener(this.f1378e);
                }
            }
        }

        public h(Context context, AttributeSet attributeSet, int i10) {
            super(context, attributeSet, i10);
            this.P = new Rect();
            D(t0.this);
            J(true);
            P(0);
            L(new a(t0.this));
        }

        /* JADX WARN: Removed duplicated region for block: B:23:0x008d  */
        /* JADX WARN: Removed duplicated region for block: B:24:0x009a  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        void T() {
            int i10;
            Drawable i11 = i();
            int i12 = 0;
            if (i11 != null) {
                i11.getPadding(t0.this.f1365l);
                i12 = x2.b(t0.this) ? t0.this.f1365l.right : -t0.this.f1365l.left;
            } else {
                Rect rect = t0.this.f1365l;
                rect.right = 0;
                rect.left = 0;
            }
            int paddingLeft = t0.this.getPaddingLeft();
            int paddingRight = t0.this.getPaddingRight();
            int width = t0.this.getWidth();
            t0 t0Var = t0.this;
            int i13 = t0Var.f1364k;
            if (i13 == -2) {
                int a10 = t0Var.a((SpinnerAdapter) this.O, i());
                int i14 = t0.this.getContext().getResources().getDisplayMetrics().widthPixels;
                Rect rect2 = t0.this.f1365l;
                int i15 = (i14 - rect2.left) - rect2.right;
                if (a10 > i15) {
                    a10 = i15;
                }
                i10 = Math.max(a10, (width - paddingLeft) - paddingRight);
            } else if (i13 != -1) {
                F(i13);
                f(!x2.b(t0.this) ? i12 + (((width - paddingRight) - z()) - U()) : i12 + paddingLeft + U());
            } else {
                i10 = (width - paddingLeft) - paddingRight;
            }
            F(i10);
            f(!x2.b(t0.this) ? i12 + (((width - paddingRight) - z()) - U()) : i12 + paddingLeft + U());
        }

        public int U() {
            return this.Q;
        }

        boolean V(View view) {
            return androidx.core.view.v0.U(view) && view.getGlobalVisibleRect(this.P);
        }

        @Override // androidx.appcompat.widget.t0.j
        public CharSequence g() {
            return this.N;
        }

        @Override // androidx.appcompat.widget.t0.j
        public void k(CharSequence charSequence) {
            this.N = charSequence;
        }

        @Override // androidx.appcompat.widget.t0.j
        public void m(int i10) {
            this.Q = i10;
        }

        @Override // androidx.appcompat.widget.t0.j
        public void n(int i10, int i11) {
            ViewTreeObserver viewTreeObserver;
            boolean c10 = c();
            T();
            I(2);
            super.a();
            ListView j10 = j();
            j10.setChoiceMode(1);
            d.d(j10, i10);
            d.c(j10, i11);
            Q(t0.this.getSelectedItemPosition());
            if (c10 || (viewTreeObserver = t0.this.getViewTreeObserver()) == null) {
                return;
            }
            b bVar = new b();
            viewTreeObserver.addOnGlobalLayoutListener(bVar);
            K(new c(bVar));
        }

        @Override // androidx.appcompat.widget.r1, androidx.appcompat.widget.t0.j
        public void p(ListAdapter listAdapter) {
            super.p(listAdapter);
            this.O = listAdapter;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static class i extends View.BaseSavedState {
        public static final Parcelable.Creator<i> CREATOR = new a();

        /* renamed from: e  reason: collision with root package name */
        boolean f1380e;

        /* loaded from: classes.dex */
        class a implements Parcelable.Creator<i> {
            a() {
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: a */
            public i createFromParcel(Parcel parcel) {
                return new i(parcel);
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: b */
            public i[] newArray(int i10) {
                return new i[i10];
            }
        }

        i(Parcel parcel) {
            super(parcel);
            this.f1380e = parcel.readByte() != 0;
        }

        i(Parcelable parcelable) {
            super(parcelable);
        }

        @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i10) {
            super.writeToParcel(parcel, i10);
            parcel.writeByte(this.f1380e ? (byte) 1 : (byte) 0);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public interface j {
        void b(Drawable drawable);

        boolean c();

        int d();

        void dismiss();

        void f(int i10);

        CharSequence g();

        Drawable i();

        void k(CharSequence charSequence);

        void l(int i10);

        void m(int i10);

        void n(int i10, int i11);

        int o();

        void p(ListAdapter listAdapter);
    }

    public t0(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, h.a.K);
    }

    public t0(Context context, AttributeSet attributeSet, int i10) {
        this(context, attributeSet, i10, -1);
    }

    public t0(Context context, AttributeSet attributeSet, int i10, int i11) {
        this(context, attributeSet, i10, i11, null);
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x005e, code lost:
        if (r11 == null) goto L8;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:33:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00a6  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00be  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00d7  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x003d A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r11v10 */
    /* JADX WARN: Type inference failed for: r11v11 */
    /* JADX WARN: Type inference failed for: r11v12 */
    /* JADX WARN: Type inference failed for: r11v3 */
    /* JADX WARN: Type inference failed for: r11v4 */
    /* JADX WARN: Type inference failed for: r11v7, types: [android.content.res.TypedArray] */
    /* JADX WARN: Type inference failed for: r6v0, types: [androidx.appcompat.widget.t0, android.view.View] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public t0(Context context, AttributeSet attributeSet, int i10, int i11, Resources.Theme theme) {
        super(context, attributeSet, i10);
        androidx.appcompat.view.d dVar;
        ?? r11;
        TypedArray typedArray;
        TypedArray typedArray2;
        CharSequence[] q10;
        SpinnerAdapter spinnerAdapter;
        this.f1365l = new Rect();
        g2.a(this, getContext());
        l2 v9 = l2.v(context, attributeSet, h.j.f9372x2, i10, 0);
        this.f1358e = new androidx.appcompat.widget.e(this);
        try {
            if (theme != null) {
                dVar = new androidx.appcompat.view.d(context, theme);
            } else {
                int n10 = v9.n(h.j.C2, 0);
                if (n10 == 0) {
                    this.f1359f = context;
                    r11 = -1;
                    typedArray = null;
                    if (i11 == -1) {
                        try {
                            typedArray2 = context.obtainStyledAttributes(attributeSet, f1357m, i10, 0);
                            try {
                                boolean hasValue = typedArray2.hasValue(0);
                                r11 = typedArray2;
                                if (hasValue) {
                                    i11 = typedArray2.getInt(0, 0);
                                    r11 = typedArray2;
                                }
                            } catch (Exception e10) {
                                e = e10;
                                Log.i("AppCompatSpinner", "Could not read android:spinnerMode", e);
                                r11 = typedArray2;
                            }
                        } catch (Exception e11) {
                            e = e11;
                            typedArray2 = null;
                        } catch (Throwable th) {
                            th = th;
                            if (typedArray != null) {
                                typedArray.recycle();
                            }
                            throw th;
                        }
                        r11.recycle();
                    }
                    if (i11 != 0) {
                        f fVar = new f();
                        this.f1363j = fVar;
                        fVar.k(v9.o(h.j.A2));
                    } else if (i11 == 1) {
                        h hVar = new h(this.f1359f, attributeSet, i10);
                        l2 v10 = l2.v(this.f1359f, attributeSet, h.j.f9372x2, i10, 0);
                        this.f1364k = v10.m(h.j.B2, -2);
                        hVar.b(v10.g(h.j.f9382z2));
                        hVar.k(v9.o(h.j.A2));
                        v10.w();
                        this.f1363j = hVar;
                        this.f1360g = new a(this, hVar);
                    }
                    q10 = v9.q(h.j.f9377y2);
                    if (q10 != null) {
                        ArrayAdapter arrayAdapter = new ArrayAdapter(context, 17367048, q10);
                        arrayAdapter.setDropDownViewResource(h.g.f9236t);
                        setAdapter(arrayAdapter);
                    }
                    v9.w();
                    this.f1362i = true;
                    spinnerAdapter = this.f1361h;
                    if (spinnerAdapter != null) {
                        setAdapter(spinnerAdapter);
                        this.f1361h = null;
                    }
                    this.f1358e.e(attributeSet, i10);
                    return;
                }
                dVar = new androidx.appcompat.view.d(context, n10);
            }
            if (i11 == -1) {
            }
            if (i11 != 0) {
            }
            q10 = v9.q(h.j.f9377y2);
            if (q10 != null) {
            }
            v9.w();
            this.f1362i = true;
            spinnerAdapter = this.f1361h;
            if (spinnerAdapter != null) {
            }
            this.f1358e.e(attributeSet, i10);
            return;
        } catch (Throwable th2) {
            th = th2;
            typedArray = r11;
        }
        this.f1359f = dVar;
        r11 = -1;
        typedArray = null;
    }

    int a(SpinnerAdapter spinnerAdapter, Drawable drawable) {
        int i10 = 0;
        if (spinnerAdapter == null) {
            return 0;
        }
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(getMeasuredWidth(), 0);
        int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), 0);
        int max = Math.max(0, getSelectedItemPosition());
        int min = Math.min(spinnerAdapter.getCount(), max + 15);
        View view = null;
        int i11 = 0;
        for (int max2 = Math.max(0, max - (15 - (min - max))); max2 < min; max2++) {
            int itemViewType = spinnerAdapter.getItemViewType(max2);
            if (itemViewType != i10) {
                view = null;
                i10 = itemViewType;
            }
            view = spinnerAdapter.getView(max2, view, this);
            if (view.getLayoutParams() == null) {
                view.setLayoutParams(new ViewGroup.LayoutParams(-2, -2));
            }
            view.measure(makeMeasureSpec, makeMeasureSpec2);
            i11 = Math.max(i11, view.getMeasuredWidth());
        }
        if (drawable != null) {
            drawable.getPadding(this.f1365l);
            Rect rect = this.f1365l;
            return i11 + rect.left + rect.right;
        }
        return i11;
    }

    void b() {
        this.f1363j.n(d.b(this), d.a(this));
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void drawableStateChanged() {
        super.drawableStateChanged();
        androidx.appcompat.widget.e eVar = this.f1358e;
        if (eVar != null) {
            eVar.b();
        }
    }

    @Override // android.widget.Spinner
    public int getDropDownHorizontalOffset() {
        j jVar = this.f1363j;
        return jVar != null ? jVar.d() : super.getDropDownHorizontalOffset();
    }

    @Override // android.widget.Spinner
    public int getDropDownVerticalOffset() {
        j jVar = this.f1363j;
        return jVar != null ? jVar.o() : super.getDropDownVerticalOffset();
    }

    @Override // android.widget.Spinner
    public int getDropDownWidth() {
        return this.f1363j != null ? this.f1364k : super.getDropDownWidth();
    }

    final j getInternalPopup() {
        return this.f1363j;
    }

    @Override // android.widget.Spinner
    public Drawable getPopupBackground() {
        j jVar = this.f1363j;
        return jVar != null ? jVar.i() : super.getPopupBackground();
    }

    @Override // android.widget.Spinner
    public Context getPopupContext() {
        return this.f1359f;
    }

    @Override // android.widget.Spinner
    public CharSequence getPrompt() {
        j jVar = this.f1363j;
        return jVar != null ? jVar.g() : super.getPrompt();
    }

    public ColorStateList getSupportBackgroundTintList() {
        androidx.appcompat.widget.e eVar = this.f1358e;
        if (eVar != null) {
            return eVar.c();
        }
        return null;
    }

    public PorterDuff.Mode getSupportBackgroundTintMode() {
        androidx.appcompat.widget.e eVar = this.f1358e;
        if (eVar != null) {
            return eVar.d();
        }
        return null;
    }

    @Override // android.widget.Spinner, android.widget.AdapterView, android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        j jVar = this.f1363j;
        if (jVar == null || !jVar.c()) {
            return;
        }
        this.f1363j.dismiss();
    }

    @Override // android.widget.Spinner, android.widget.AbsSpinner, android.view.View
    protected void onMeasure(int i10, int i11) {
        super.onMeasure(i10, i11);
        if (this.f1363j == null || View.MeasureSpec.getMode(i10) != Integer.MIN_VALUE) {
            return;
        }
        setMeasuredDimension(Math.min(Math.max(getMeasuredWidth(), a(getAdapter(), getBackground())), View.MeasureSpec.getSize(i10)), getMeasuredHeight());
    }

    @Override // android.widget.Spinner, android.widget.AbsSpinner, android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        ViewTreeObserver viewTreeObserver;
        i iVar = (i) parcelable;
        super.onRestoreInstanceState(iVar.getSuperState());
        if (!iVar.f1380e || (viewTreeObserver = getViewTreeObserver()) == null) {
            return;
        }
        viewTreeObserver.addOnGlobalLayoutListener(new b());
    }

    @Override // android.widget.Spinner, android.widget.AbsSpinner, android.view.View
    public Parcelable onSaveInstanceState() {
        i iVar = new i(super.onSaveInstanceState());
        j jVar = this.f1363j;
        iVar.f1380e = jVar != null && jVar.c();
        return iVar;
    }

    @Override // android.widget.Spinner, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        p1 p1Var = this.f1360g;
        if (p1Var == null || !p1Var.onTouch(this, motionEvent)) {
            return super.onTouchEvent(motionEvent);
        }
        return true;
    }

    @Override // android.widget.Spinner, android.view.View
    public boolean performClick() {
        j jVar = this.f1363j;
        if (jVar != null) {
            if (jVar.c()) {
                return true;
            }
            b();
            return true;
        }
        return super.performClick();
    }

    @Override // android.widget.AdapterView
    public void setAdapter(SpinnerAdapter spinnerAdapter) {
        if (!this.f1362i) {
            this.f1361h = spinnerAdapter;
            return;
        }
        super.setAdapter(spinnerAdapter);
        if (this.f1363j != null) {
            Context context = this.f1359f;
            if (context == null) {
                context = getContext();
            }
            this.f1363j.p(new g(spinnerAdapter, context.getTheme()));
        }
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        androidx.appcompat.widget.e eVar = this.f1358e;
        if (eVar != null) {
            eVar.f(drawable);
        }
    }

    @Override // android.view.View
    public void setBackgroundResource(int i10) {
        super.setBackgroundResource(i10);
        androidx.appcompat.widget.e eVar = this.f1358e;
        if (eVar != null) {
            eVar.g(i10);
        }
    }

    @Override // android.widget.Spinner
    public void setDropDownHorizontalOffset(int i10) {
        j jVar = this.f1363j;
        if (jVar == null) {
            super.setDropDownHorizontalOffset(i10);
            return;
        }
        jVar.m(i10);
        this.f1363j.f(i10);
    }

    @Override // android.widget.Spinner
    public void setDropDownVerticalOffset(int i10) {
        j jVar = this.f1363j;
        if (jVar != null) {
            jVar.l(i10);
        } else {
            super.setDropDownVerticalOffset(i10);
        }
    }

    @Override // android.widget.Spinner
    public void setDropDownWidth(int i10) {
        if (this.f1363j != null) {
            this.f1364k = i10;
        } else {
            super.setDropDownWidth(i10);
        }
    }

    @Override // android.widget.Spinner
    public void setPopupBackgroundDrawable(Drawable drawable) {
        j jVar = this.f1363j;
        if (jVar != null) {
            jVar.b(drawable);
        } else {
            super.setPopupBackgroundDrawable(drawable);
        }
    }

    @Override // android.widget.Spinner
    public void setPopupBackgroundResource(int i10) {
        setPopupBackgroundDrawable(i.a.b(getPopupContext(), i10));
    }

    @Override // android.widget.Spinner
    public void setPrompt(CharSequence charSequence) {
        j jVar = this.f1363j;
        if (jVar != null) {
            jVar.k(charSequence);
        } else {
            super.setPrompt(charSequence);
        }
    }

    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        androidx.appcompat.widget.e eVar = this.f1358e;
        if (eVar != null) {
            eVar.i(colorStateList);
        }
    }

    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        androidx.appcompat.widget.e eVar = this.f1358e;
        if (eVar != null) {
            eVar.j(mode);
        }
    }
}
