package androidx.appcompat.widget;

import android.annotation.SuppressLint;
import android.app.PendingIntent;
import android.app.SearchableInfo;
import android.content.ActivityNotFoundException;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.database.Cursor;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.Editable;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.text.style.ImageSpan;
import android.util.AttributeSet;
import android.util.Log;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.TouchDelegate;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.view.inputmethod.InputMethodManager;
import android.widget.AdapterView;
import android.widget.AutoCompleteTextView;
import android.widget.ImageView;
import android.widget.TextView;
import com.google.android.libraries.barhopper.RecognitionOptions;
import java.lang.reflect.Method;
import java.util.WeakHashMap;
/* loaded from: classes.dex */
public class SearchView extends q1 implements androidx.appcompat.view.c {

    /* renamed from: u0  reason: collision with root package name */
    static final o f941u0;
    final ImageView A;
    private final View B;
    private q C;
    private Rect D;
    private Rect E;
    private int[] F;
    private int[] G;
    private final ImageView H;
    private final Drawable I;
    private final int J;
    private final int K;
    private final Intent L;
    private final Intent M;
    private final CharSequence N;
    private m O;
    private l P;
    View.OnFocusChangeListener Q;
    private n R;
    private View.OnClickListener S;
    private boolean T;
    private boolean U;
    b1.a V;
    private boolean W;

    /* renamed from: a0  reason: collision with root package name */
    private CharSequence f942a0;

    /* renamed from: b0  reason: collision with root package name */
    private boolean f943b0;

    /* renamed from: c0  reason: collision with root package name */
    private boolean f944c0;

    /* renamed from: d0  reason: collision with root package name */
    private int f945d0;

    /* renamed from: e0  reason: collision with root package name */
    private boolean f946e0;

    /* renamed from: f0  reason: collision with root package name */
    private CharSequence f947f0;

    /* renamed from: g0  reason: collision with root package name */
    private CharSequence f948g0;

    /* renamed from: h0  reason: collision with root package name */
    private boolean f949h0;

    /* renamed from: i0  reason: collision with root package name */
    private int f950i0;

    /* renamed from: j0  reason: collision with root package name */
    SearchableInfo f951j0;

    /* renamed from: k0  reason: collision with root package name */
    private Bundle f952k0;

    /* renamed from: l0  reason: collision with root package name */
    private final Runnable f953l0;

    /* renamed from: m0  reason: collision with root package name */
    private Runnable f954m0;

    /* renamed from: n0  reason: collision with root package name */
    private final WeakHashMap<String, Drawable.ConstantState> f955n0;

    /* renamed from: o0  reason: collision with root package name */
    private final View.OnClickListener f956o0;

    /* renamed from: p0  reason: collision with root package name */
    View.OnKeyListener f957p0;

    /* renamed from: q0  reason: collision with root package name */
    private final TextView.OnEditorActionListener f958q0;

    /* renamed from: r0  reason: collision with root package name */
    private final AdapterView.OnItemClickListener f959r0;

    /* renamed from: s0  reason: collision with root package name */
    private final AdapterView.OnItemSelectedListener f960s0;

    /* renamed from: t  reason: collision with root package name */
    final SearchAutoComplete f961t;

    /* renamed from: t0  reason: collision with root package name */
    private TextWatcher f962t0;

    /* renamed from: u  reason: collision with root package name */
    private final View f963u;

    /* renamed from: v  reason: collision with root package name */
    private final View f964v;

    /* renamed from: w  reason: collision with root package name */
    private final View f965w;

    /* renamed from: x  reason: collision with root package name */
    final ImageView f966x;

    /* renamed from: y  reason: collision with root package name */
    final ImageView f967y;

    /* renamed from: z  reason: collision with root package name */
    final ImageView f968z;

    /* loaded from: classes.dex */
    public static class SearchAutoComplete extends androidx.appcompat.widget.d {

        /* renamed from: i  reason: collision with root package name */
        private int f969i;

        /* renamed from: j  reason: collision with root package name */
        private SearchView f970j;

        /* renamed from: k  reason: collision with root package name */
        private boolean f971k;

        /* renamed from: l  reason: collision with root package name */
        final Runnable f972l;

        /* loaded from: classes.dex */
        class a implements Runnable {
            a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                SearchAutoComplete.this.d();
            }
        }

        public SearchAutoComplete(Context context, AttributeSet attributeSet) {
            this(context, attributeSet, h.a.f9130p);
        }

        public SearchAutoComplete(Context context, AttributeSet attributeSet, int i10) {
            super(context, attributeSet, i10);
            this.f972l = new a();
            this.f969i = getThreshold();
        }

        private int getSearchViewTextMinWidthDp() {
            Configuration configuration = getResources().getConfiguration();
            int i10 = configuration.screenWidthDp;
            int i11 = configuration.screenHeightDp;
            if (i10 < 960 || i11 < 720 || configuration.orientation != 2) {
                if (i10 < 600) {
                    return (i10 < 640 || i11 < 480) ? 160 : 192;
                }
                return 192;
            }
            return RecognitionOptions.QR_CODE;
        }

        void b() {
            if (Build.VERSION.SDK_INT < 29) {
                SearchView.f941u0.c(this);
                return;
            }
            k.b(this, 1);
            if (enoughToFilter()) {
                showDropDown();
            }
        }

        boolean c() {
            return TextUtils.getTrimmedLength(getText()) == 0;
        }

        void d() {
            if (this.f971k) {
                ((InputMethodManager) getContext().getSystemService("input_method")).showSoftInput(this, 0);
                this.f971k = false;
            }
        }

        @Override // android.widget.AutoCompleteTextView
        public boolean enoughToFilter() {
            return this.f969i <= 0 || super.enoughToFilter();
        }

        @Override // androidx.appcompat.widget.d, android.widget.TextView, android.view.View
        public InputConnection onCreateInputConnection(EditorInfo editorInfo) {
            InputConnection onCreateInputConnection = super.onCreateInputConnection(editorInfo);
            if (this.f971k) {
                removeCallbacks(this.f972l);
                post(this.f972l);
            }
            return onCreateInputConnection;
        }

        @Override // android.view.View
        protected void onFinishInflate() {
            super.onFinishInflate();
            setMinWidth((int) TypedValue.applyDimension(1, getSearchViewTextMinWidthDp(), getResources().getDisplayMetrics()));
        }

        @Override // android.widget.AutoCompleteTextView, android.widget.TextView, android.view.View
        protected void onFocusChanged(boolean z9, int i10, Rect rect) {
            super.onFocusChanged(z9, i10, rect);
            this.f970j.X();
        }

        @Override // android.widget.AutoCompleteTextView, android.widget.TextView, android.view.View
        public boolean onKeyPreIme(int i10, KeyEvent keyEvent) {
            if (i10 == 4) {
                if (keyEvent.getAction() == 0 && keyEvent.getRepeatCount() == 0) {
                    KeyEvent.DispatcherState keyDispatcherState = getKeyDispatcherState();
                    if (keyDispatcherState != null) {
                        keyDispatcherState.startTracking(keyEvent, this);
                    }
                    return true;
                } else if (keyEvent.getAction() == 1) {
                    KeyEvent.DispatcherState keyDispatcherState2 = getKeyDispatcherState();
                    if (keyDispatcherState2 != null) {
                        keyDispatcherState2.handleUpEvent(keyEvent);
                    }
                    if (keyEvent.isTracking() && !keyEvent.isCanceled()) {
                        this.f970j.clearFocus();
                        setImeVisibility(false);
                        return true;
                    }
                }
            }
            return super.onKeyPreIme(i10, keyEvent);
        }

        @Override // android.widget.AutoCompleteTextView, android.widget.TextView, android.view.View
        public void onWindowFocusChanged(boolean z9) {
            super.onWindowFocusChanged(z9);
            if (z9 && this.f970j.hasFocus() && getVisibility() == 0) {
                this.f971k = true;
                if (SearchView.K(getContext())) {
                    b();
                }
            }
        }

        @Override // android.widget.AutoCompleteTextView
        public void performCompletion() {
        }

        @Override // android.widget.AutoCompleteTextView
        protected void replaceText(CharSequence charSequence) {
        }

        void setImeVisibility(boolean z9) {
            InputMethodManager inputMethodManager = (InputMethodManager) getContext().getSystemService("input_method");
            if (!z9) {
                this.f971k = false;
                removeCallbacks(this.f972l);
                inputMethodManager.hideSoftInputFromWindow(getWindowToken(), 0);
            } else if (!inputMethodManager.isActive(this)) {
                this.f971k = true;
            } else {
                this.f971k = false;
                removeCallbacks(this.f972l);
                inputMethodManager.showSoftInput(this, 0);
            }
        }

        void setSearchView(SearchView searchView) {
            this.f970j = searchView;
        }

        @Override // android.widget.AutoCompleteTextView
        public void setThreshold(int i10) {
            super.setThreshold(i10);
            this.f969i = i10;
        }
    }

    /* loaded from: classes.dex */
    class a implements TextWatcher {
        a() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
            SearchView.this.W(charSequence);
        }
    }

    /* loaded from: classes.dex */
    class b implements Runnable {
        b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            SearchView.this.d0();
        }
    }

    /* loaded from: classes.dex */
    class c implements Runnable {
        c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            b1.a aVar = SearchView.this.V;
            if (aVar instanceof f2) {
                aVar.a(null);
            }
        }
    }

    /* loaded from: classes.dex */
    class d implements View.OnFocusChangeListener {
        d() {
        }

        @Override // android.view.View.OnFocusChangeListener
        public void onFocusChange(View view, boolean z9) {
            SearchView searchView = SearchView.this;
            View.OnFocusChangeListener onFocusChangeListener = searchView.Q;
            if (onFocusChangeListener != null) {
                onFocusChangeListener.onFocusChange(searchView, z9);
            }
        }
    }

    /* loaded from: classes.dex */
    class e implements View.OnLayoutChangeListener {
        e() {
        }

        @Override // android.view.View.OnLayoutChangeListener
        public void onLayoutChange(View view, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17) {
            SearchView.this.z();
        }
    }

    /* loaded from: classes.dex */
    class f implements View.OnClickListener {
        f() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            SearchView searchView = SearchView.this;
            if (view == searchView.f966x) {
                searchView.T();
            } else if (view == searchView.f968z) {
                searchView.P();
            } else if (view == searchView.f967y) {
                searchView.U();
            } else if (view == searchView.A) {
                searchView.Y();
            } else if (view == searchView.f961t) {
                searchView.F();
            }
        }
    }

    /* loaded from: classes.dex */
    class g implements View.OnKeyListener {
        g() {
        }

        @Override // android.view.View.OnKeyListener
        public boolean onKey(View view, int i10, KeyEvent keyEvent) {
            SearchView searchView = SearchView.this;
            if (searchView.f951j0 == null) {
                return false;
            }
            if (!searchView.f961t.isPopupShowing() || SearchView.this.f961t.getListSelection() == -1) {
                if (!SearchView.this.f961t.c() && keyEvent.hasNoModifiers() && keyEvent.getAction() == 1 && i10 == 66) {
                    view.cancelLongPress();
                    SearchView searchView2 = SearchView.this;
                    searchView2.N(0, null, searchView2.f961t.getText().toString());
                    return true;
                }
                return false;
            }
            return SearchView.this.V(view, i10, keyEvent);
        }
    }

    /* loaded from: classes.dex */
    class h implements TextView.OnEditorActionListener {
        h() {
        }

        @Override // android.widget.TextView.OnEditorActionListener
        public boolean onEditorAction(TextView textView, int i10, KeyEvent keyEvent) {
            SearchView.this.U();
            return true;
        }
    }

    /* loaded from: classes.dex */
    class i implements AdapterView.OnItemClickListener {
        i() {
        }

        @Override // android.widget.AdapterView.OnItemClickListener
        public void onItemClick(AdapterView<?> adapterView, View view, int i10, long j10) {
            SearchView.this.Q(i10, 0, null);
        }
    }

    /* loaded from: classes.dex */
    class j implements AdapterView.OnItemSelectedListener {
        j() {
        }

        @Override // android.widget.AdapterView.OnItemSelectedListener
        public void onItemSelected(AdapterView<?> adapterView, View view, int i10, long j10) {
            SearchView.this.R(i10);
        }

        @Override // android.widget.AdapterView.OnItemSelectedListener
        public void onNothingSelected(AdapterView<?> adapterView) {
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static class k {
        static void a(AutoCompleteTextView autoCompleteTextView) {
            autoCompleteTextView.refreshAutoCompleteResults();
        }

        static void b(SearchAutoComplete searchAutoComplete, int i10) {
            searchAutoComplete.setInputMethodMode(i10);
        }
    }

    /* loaded from: classes.dex */
    public interface l {
        boolean onClose();
    }

    /* loaded from: classes.dex */
    public interface m {
        boolean onQueryTextChange(String str);

        boolean onQueryTextSubmit(String str);
    }

    /* loaded from: classes.dex */
    public interface n {
        boolean onSuggestionClick(int i10);

        boolean onSuggestionSelect(int i10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static class o {

        /* renamed from: a  reason: collision with root package name */
        private Method f984a;

        /* renamed from: b  reason: collision with root package name */
        private Method f985b;

        /* renamed from: c  reason: collision with root package name */
        private Method f986c;

        @SuppressLint({"DiscouragedPrivateApi", "SoonBlockedPrivateApi"})
        o() {
            this.f984a = null;
            this.f985b = null;
            this.f986c = null;
            d();
            try {
                Method declaredMethod = AutoCompleteTextView.class.getDeclaredMethod("doBeforeTextChanged", new Class[0]);
                this.f984a = declaredMethod;
                declaredMethod.setAccessible(true);
            } catch (NoSuchMethodException unused) {
            }
            try {
                Method declaredMethod2 = AutoCompleteTextView.class.getDeclaredMethod("doAfterTextChanged", new Class[0]);
                this.f985b = declaredMethod2;
                declaredMethod2.setAccessible(true);
            } catch (NoSuchMethodException unused2) {
            }
            try {
                Method method = AutoCompleteTextView.class.getMethod("ensureImeVisible", Boolean.TYPE);
                this.f986c = method;
                method.setAccessible(true);
            } catch (NoSuchMethodException unused3) {
            }
        }

        private static void d() {
            if (Build.VERSION.SDK_INT >= 29) {
                throw new UnsupportedClassVersionError("This function can only be used for API Level < 29.");
            }
        }

        void a(AutoCompleteTextView autoCompleteTextView) {
            d();
            Method method = this.f985b;
            if (method != null) {
                try {
                    method.invoke(autoCompleteTextView, new Object[0]);
                } catch (Exception unused) {
                }
            }
        }

        void b(AutoCompleteTextView autoCompleteTextView) {
            d();
            Method method = this.f984a;
            if (method != null) {
                try {
                    method.invoke(autoCompleteTextView, new Object[0]);
                } catch (Exception unused) {
                }
            }
        }

        void c(AutoCompleteTextView autoCompleteTextView) {
            d();
            Method method = this.f986c;
            if (method != null) {
                try {
                    method.invoke(autoCompleteTextView, Boolean.TRUE);
                } catch (Exception unused) {
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static class p extends c1.a {
        public static final Parcelable.Creator<p> CREATOR = new a();

        /* renamed from: g  reason: collision with root package name */
        boolean f987g;

        /* loaded from: classes.dex */
        class a implements Parcelable.ClassLoaderCreator<p> {
            a() {
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: a */
            public p createFromParcel(Parcel parcel) {
                return new p(parcel, null);
            }

            @Override // android.os.Parcelable.ClassLoaderCreator
            /* renamed from: b */
            public p createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return new p(parcel, classLoader);
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: c */
            public p[] newArray(int i10) {
                return new p[i10];
            }
        }

        public p(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            this.f987g = ((Boolean) parcel.readValue(null)).booleanValue();
        }

        p(Parcelable parcelable) {
            super(parcelable);
        }

        public String toString() {
            return "SearchView.SavedState{" + Integer.toHexString(System.identityHashCode(this)) + " isIconified=" + this.f987g + "}";
        }

        @Override // c1.a, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i10) {
            super.writeToParcel(parcel, i10);
            parcel.writeValue(Boolean.valueOf(this.f987g));
        }
    }

    /* loaded from: classes.dex */
    private static class q extends TouchDelegate {

        /* renamed from: a  reason: collision with root package name */
        private final View f988a;

        /* renamed from: b  reason: collision with root package name */
        private final Rect f989b;

        /* renamed from: c  reason: collision with root package name */
        private final Rect f990c;

        /* renamed from: d  reason: collision with root package name */
        private final Rect f991d;

        /* renamed from: e  reason: collision with root package name */
        private final int f992e;

        /* renamed from: f  reason: collision with root package name */
        private boolean f993f;

        public q(Rect rect, Rect rect2, View view) {
            super(rect, view);
            this.f992e = ViewConfiguration.get(view.getContext()).getScaledTouchSlop();
            this.f989b = new Rect();
            this.f991d = new Rect();
            this.f990c = new Rect();
            a(rect, rect2);
            this.f988a = view;
        }

        public void a(Rect rect, Rect rect2) {
            this.f989b.set(rect);
            this.f991d.set(rect);
            Rect rect3 = this.f991d;
            int i10 = this.f992e;
            rect3.inset(-i10, -i10);
            this.f990c.set(rect2);
        }

        @Override // android.view.TouchDelegate
        public boolean onTouchEvent(MotionEvent motionEvent) {
            boolean z9;
            float f10;
            int i10;
            boolean z10;
            int x9 = (int) motionEvent.getX();
            int y9 = (int) motionEvent.getY();
            int action = motionEvent.getAction();
            boolean z11 = true;
            if (action != 0) {
                if (action == 1 || action == 2) {
                    z10 = this.f993f;
                    if (z10 && !this.f991d.contains(x9, y9)) {
                        z11 = z10;
                        z9 = false;
                    }
                } else {
                    if (action == 3) {
                        z10 = this.f993f;
                        this.f993f = false;
                    }
                    z9 = true;
                    z11 = false;
                }
                z11 = z10;
                z9 = true;
            } else {
                if (this.f989b.contains(x9, y9)) {
                    this.f993f = true;
                    z9 = true;
                }
                z9 = true;
                z11 = false;
            }
            if (z11) {
                if (!z9 || this.f990c.contains(x9, y9)) {
                    Rect rect = this.f990c;
                    f10 = x9 - rect.left;
                    i10 = y9 - rect.top;
                } else {
                    f10 = this.f988a.getWidth() / 2;
                    i10 = this.f988a.getHeight() / 2;
                }
                motionEvent.setLocation(f10, i10);
                return this.f988a.dispatchTouchEvent(motionEvent);
            }
            return false;
        }
    }

    static {
        f941u0 = Build.VERSION.SDK_INT < 29 ? new o() : null;
    }

    public SearchView(Context context) {
        this(context, null);
    }

    public SearchView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, h.a.I);
    }

    public SearchView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.D = new Rect();
        this.E = new Rect();
        this.F = new int[2];
        this.G = new int[2];
        this.f953l0 = new b();
        this.f954m0 = new c();
        this.f955n0 = new WeakHashMap<>();
        f fVar = new f();
        this.f956o0 = fVar;
        this.f957p0 = new g();
        h hVar = new h();
        this.f958q0 = hVar;
        i iVar = new i();
        this.f959r0 = iVar;
        j jVar = new j();
        this.f960s0 = jVar;
        this.f962t0 = new a();
        int[] iArr = h.j.f9282f2;
        l2 v9 = l2.v(context, attributeSet, iArr, i10, 0);
        androidx.core.view.v0.p0(this, context, iArr, attributeSet, v9.r(), i10, 0);
        LayoutInflater.from(context).inflate(v9.n(h.j.f9332p2, h.g.f9234r), (ViewGroup) this, true);
        SearchAutoComplete searchAutoComplete = (SearchAutoComplete) findViewById(h.f.D);
        this.f961t = searchAutoComplete;
        searchAutoComplete.setSearchView(this);
        this.f963u = findViewById(h.f.f9216z);
        View findViewById = findViewById(h.f.C);
        this.f964v = findViewById;
        View findViewById2 = findViewById(h.f.J);
        this.f965w = findViewById2;
        ImageView imageView = (ImageView) findViewById(h.f.f9214x);
        this.f966x = imageView;
        ImageView imageView2 = (ImageView) findViewById(h.f.A);
        this.f967y = imageView2;
        ImageView imageView3 = (ImageView) findViewById(h.f.f9215y);
        this.f968z = imageView3;
        ImageView imageView4 = (ImageView) findViewById(h.f.E);
        this.A = imageView4;
        ImageView imageView5 = (ImageView) findViewById(h.f.B);
        this.H = imageView5;
        androidx.core.view.v0.v0(findViewById, v9.g(h.j.f9337q2));
        androidx.core.view.v0.v0(findViewById2, v9.g(h.j.f9357u2));
        int i11 = h.j.f9352t2;
        imageView.setImageDrawable(v9.g(i11));
        imageView2.setImageDrawable(v9.g(h.j.f9322n2));
        imageView3.setImageDrawable(v9.g(h.j.f9307k2));
        imageView4.setImageDrawable(v9.g(h.j.f9367w2));
        imageView5.setImageDrawable(v9.g(i11));
        this.I = v9.g(h.j.f9347s2);
        r2.a(imageView, getResources().getString(h.h.f9248l));
        this.J = v9.n(h.j.f9362v2, h.g.f9233q);
        this.K = v9.n(h.j.f9312l2, 0);
        imageView.setOnClickListener(fVar);
        imageView3.setOnClickListener(fVar);
        imageView2.setOnClickListener(fVar);
        imageView4.setOnClickListener(fVar);
        searchAutoComplete.setOnClickListener(fVar);
        searchAutoComplete.addTextChangedListener(this.f962t0);
        searchAutoComplete.setOnEditorActionListener(hVar);
        searchAutoComplete.setOnItemClickListener(iVar);
        searchAutoComplete.setOnItemSelectedListener(jVar);
        searchAutoComplete.setOnKeyListener(this.f957p0);
        searchAutoComplete.setOnFocusChangeListener(new d());
        setIconifiedByDefault(v9.a(h.j.f9327o2, true));
        int f10 = v9.f(h.j.f9292h2, -1);
        if (f10 != -1) {
            setMaxWidth(f10);
        }
        this.N = v9.p(h.j.f9317m2);
        this.f942a0 = v9.p(h.j.f9342r2);
        int k10 = v9.k(h.j.f9302j2, -1);
        if (k10 != -1) {
            setImeOptions(k10);
        }
        int k11 = v9.k(h.j.f9297i2, -1);
        if (k11 != -1) {
            setInputType(k11);
        }
        setFocusable(v9.a(h.j.f9287g2, true));
        v9.w();
        Intent intent = new Intent("android.speech.action.WEB_SEARCH");
        this.L = intent;
        intent.addFlags(268435456);
        intent.putExtra("android.speech.extra.LANGUAGE_MODEL", "web_search");
        Intent intent2 = new Intent("android.speech.action.RECOGNIZE_SPEECH");
        this.M = intent2;
        intent2.addFlags(268435456);
        View findViewById3 = findViewById(searchAutoComplete.getDropDownAnchor());
        this.B = findViewById3;
        if (findViewById3 != null) {
            findViewById3.addOnLayoutChangeListener(new e());
        }
        i0(this.T);
        e0();
    }

    private Intent A(String str, Uri uri, String str2, String str3, int i10, String str4) {
        Intent intent = new Intent(str);
        intent.addFlags(268435456);
        if (uri != null) {
            intent.setData(uri);
        }
        intent.putExtra("user_query", this.f948g0);
        if (str3 != null) {
            intent.putExtra("query", str3);
        }
        if (str2 != null) {
            intent.putExtra("intent_extra_data_key", str2);
        }
        Bundle bundle = this.f952k0;
        if (bundle != null) {
            intent.putExtra("app_data", bundle);
        }
        if (i10 != 0) {
            intent.putExtra("action_key", i10);
            intent.putExtra("action_msg", str4);
        }
        intent.setComponent(this.f951j0.getSearchActivity());
        return intent;
    }

    private Intent B(Cursor cursor, int i10, String str) {
        int i11;
        String n10;
        try {
            String n11 = f2.n(cursor, "suggest_intent_action");
            if (n11 == null) {
                n11 = this.f951j0.getSuggestIntentAction();
            }
            if (n11 == null) {
                n11 = "android.intent.action.SEARCH";
            }
            String str2 = n11;
            String n12 = f2.n(cursor, "suggest_intent_data");
            if (n12 == null) {
                n12 = this.f951j0.getSuggestIntentData();
            }
            if (n12 != null && (n10 = f2.n(cursor, "suggest_intent_data_id")) != null) {
                n12 = n12 + "/" + Uri.encode(n10);
            }
            return A(str2, n12 == null ? null : Uri.parse(n12), f2.n(cursor, "suggest_intent_extra_data"), f2.n(cursor, "suggest_intent_query"), i10, str);
        } catch (RuntimeException e10) {
            try {
                i11 = cursor.getPosition();
            } catch (RuntimeException unused) {
                i11 = -1;
            }
            Log.w("SearchView", "Search suggestions cursor at row " + i11 + " returned exception.", e10);
            return null;
        }
    }

    private Intent C(Intent intent, SearchableInfo searchableInfo) {
        ComponentName searchActivity = searchableInfo.getSearchActivity();
        Intent intent2 = new Intent("android.intent.action.SEARCH");
        intent2.setComponent(searchActivity);
        PendingIntent activity = PendingIntent.getActivity(getContext(), 0, intent2, 1107296256);
        Bundle bundle = new Bundle();
        Bundle bundle2 = this.f952k0;
        if (bundle2 != null) {
            bundle.putParcelable("app_data", bundle2);
        }
        Intent intent3 = new Intent(intent);
        Resources resources = getResources();
        String string = searchableInfo.getVoiceLanguageModeId() != 0 ? resources.getString(searchableInfo.getVoiceLanguageModeId()) : "free_form";
        String string2 = searchableInfo.getVoicePromptTextId() != 0 ? resources.getString(searchableInfo.getVoicePromptTextId()) : null;
        String string3 = searchableInfo.getVoiceLanguageId() != 0 ? resources.getString(searchableInfo.getVoiceLanguageId()) : null;
        int voiceMaxResults = searchableInfo.getVoiceMaxResults() != 0 ? searchableInfo.getVoiceMaxResults() : 1;
        intent3.putExtra("android.speech.extra.LANGUAGE_MODEL", string);
        intent3.putExtra("android.speech.extra.PROMPT", string2);
        intent3.putExtra("android.speech.extra.LANGUAGE", string3);
        intent3.putExtra("android.speech.extra.MAX_RESULTS", voiceMaxResults);
        intent3.putExtra("calling_package", searchActivity != null ? searchActivity.flattenToShortString() : null);
        intent3.putExtra("android.speech.extra.RESULTS_PENDINGINTENT", activity);
        intent3.putExtra("android.speech.extra.RESULTS_PENDINGINTENT_BUNDLE", bundle);
        return intent3;
    }

    private Intent D(Intent intent, SearchableInfo searchableInfo) {
        Intent intent2 = new Intent(intent);
        ComponentName searchActivity = searchableInfo.getSearchActivity();
        intent2.putExtra("calling_package", searchActivity == null ? null : searchActivity.flattenToShortString());
        return intent2;
    }

    private void E() {
        this.f961t.dismissDropDown();
    }

    private void G(View view, Rect rect) {
        view.getLocationInWindow(this.F);
        getLocationInWindow(this.G);
        int[] iArr = this.F;
        int i10 = iArr[1];
        int[] iArr2 = this.G;
        int i11 = i10 - iArr2[1];
        int i12 = iArr[0] - iArr2[0];
        rect.set(i12, i11, view.getWidth() + i12, view.getHeight() + i11);
    }

    private CharSequence H(CharSequence charSequence) {
        if (!this.T || this.I == null) {
            return charSequence;
        }
        int textSize = (int) (this.f961t.getTextSize() * 1.25d);
        this.I.setBounds(0, 0, textSize, textSize);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("   ");
        spannableStringBuilder.setSpan(new ImageSpan(this.I), 1, 2, 33);
        spannableStringBuilder.append(charSequence);
        return spannableStringBuilder;
    }

    private boolean I() {
        SearchableInfo searchableInfo = this.f951j0;
        if (searchableInfo == null || !searchableInfo.getVoiceSearchEnabled()) {
            return false;
        }
        Intent intent = null;
        if (this.f951j0.getVoiceSearchLaunchWebSearch()) {
            intent = this.L;
        } else if (this.f951j0.getVoiceSearchLaunchRecognizer()) {
            intent = this.M;
        }
        return (intent == null || getContext().getPackageManager().resolveActivity(intent, 65536) == null) ? false : true;
    }

    static boolean K(Context context) {
        return context.getResources().getConfiguration().orientation == 2;
    }

    private boolean L() {
        return (this.W || this.f946e0) && !J();
    }

    private void M(Intent intent) {
        if (intent == null) {
            return;
        }
        try {
            getContext().startActivity(intent);
        } catch (RuntimeException e10) {
            Log.e("SearchView", "Failed launch activity: " + intent, e10);
        }
    }

    private boolean O(int i10, int i11, String str) {
        Cursor b10 = this.V.b();
        if (b10 == null || !b10.moveToPosition(i10)) {
            return false;
        }
        M(B(b10, i11, str));
        return true;
    }

    private void Z() {
        post(this.f953l0);
    }

    private void a0(int i10) {
        CharSequence convertToString;
        Editable text = this.f961t.getText();
        Cursor b10 = this.V.b();
        if (b10 == null) {
            return;
        }
        if (!b10.moveToPosition(i10) || (convertToString = this.V.convertToString(b10)) == null) {
            setQuery(text);
        } else {
            setQuery(convertToString);
        }
    }

    private void c0() {
        boolean z9 = true;
        boolean z10 = !TextUtils.isEmpty(this.f961t.getText());
        if (!z10 && (!this.T || this.f949h0)) {
            z9 = false;
        }
        this.f968z.setVisibility(z9 ? 0 : 8);
        Drawable drawable = this.f968z.getDrawable();
        if (drawable != null) {
            drawable.setState(z10 ? ViewGroup.ENABLED_STATE_SET : ViewGroup.EMPTY_STATE_SET);
        }
    }

    private void e0() {
        CharSequence queryHint = getQueryHint();
        SearchAutoComplete searchAutoComplete = this.f961t;
        if (queryHint == null) {
            queryHint = "";
        }
        searchAutoComplete.setHint(H(queryHint));
    }

    private void f0() {
        this.f961t.setThreshold(this.f951j0.getSuggestThreshold());
        this.f961t.setImeOptions(this.f951j0.getImeOptions());
        int inputType = this.f951j0.getInputType();
        if ((inputType & 15) == 1) {
            inputType &= -65537;
            if (this.f951j0.getSuggestAuthority() != null) {
                inputType = inputType | 65536 | 524288;
            }
        }
        this.f961t.setInputType(inputType);
        b1.a aVar = this.V;
        if (aVar != null) {
            aVar.a(null);
        }
        if (this.f951j0.getSuggestAuthority() != null) {
            f2 f2Var = new f2(getContext(), this, this.f951j0, this.f955n0);
            this.V = f2Var;
            this.f961t.setAdapter(f2Var);
            ((f2) this.V).w(this.f943b0 ? 2 : 1);
        }
    }

    private void g0() {
        this.f965w.setVisibility((L() && (this.f967y.getVisibility() == 0 || this.A.getVisibility() == 0)) ? 0 : 8);
    }

    private int getPreferredHeight() {
        return getContext().getResources().getDimensionPixelSize(h.d.f9156g);
    }

    private int getPreferredWidth() {
        return getContext().getResources().getDimensionPixelSize(h.d.f9157h);
    }

    private void h0(boolean z9) {
        this.f967y.setVisibility((this.W && L() && hasFocus() && (z9 || !this.f946e0)) ? 0 : 8);
    }

    private void i0(boolean z9) {
        this.U = z9;
        int i10 = 0;
        int i11 = z9 ? 0 : 8;
        boolean z10 = !TextUtils.isEmpty(this.f961t.getText());
        this.f966x.setVisibility(i11);
        h0(z10);
        this.f963u.setVisibility(z9 ? 8 : 0);
        this.H.setVisibility((this.H.getDrawable() == null || this.T) ? 8 : 8);
        c0();
        j0(!z10);
        g0();
    }

    private void j0(boolean z9) {
        int i10 = 8;
        if (this.f946e0 && !J() && z9) {
            this.f967y.setVisibility(8);
            i10 = 0;
        }
        this.A.setVisibility(i10);
    }

    private void setQuery(CharSequence charSequence) {
        this.f961t.setText(charSequence);
        this.f961t.setSelection(TextUtils.isEmpty(charSequence) ? 0 : charSequence.length());
    }

    void F() {
        if (Build.VERSION.SDK_INT >= 29) {
            k.a(this.f961t);
            return;
        }
        o oVar = f941u0;
        oVar.b(this.f961t);
        oVar.a(this.f961t);
    }

    public boolean J() {
        return this.U;
    }

    void N(int i10, String str, String str2) {
        getContext().startActivity(A("android.intent.action.SEARCH", null, null, str2, i10, str));
    }

    void P() {
        if (!TextUtils.isEmpty(this.f961t.getText())) {
            this.f961t.setText("");
            this.f961t.requestFocus();
            this.f961t.setImeVisibility(true);
        } else if (this.T) {
            l lVar = this.P;
            if (lVar == null || !lVar.onClose()) {
                clearFocus();
                i0(true);
            }
        }
    }

    boolean Q(int i10, int i11, String str) {
        n nVar = this.R;
        if (nVar == null || !nVar.onSuggestionClick(i10)) {
            O(i10, 0, null);
            this.f961t.setImeVisibility(false);
            E();
            return true;
        }
        return false;
    }

    boolean R(int i10) {
        n nVar = this.R;
        if (nVar == null || !nVar.onSuggestionSelect(i10)) {
            a0(i10);
            return true;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void S(CharSequence charSequence) {
        setQuery(charSequence);
    }

    void T() {
        i0(false);
        this.f961t.requestFocus();
        this.f961t.setImeVisibility(true);
        View.OnClickListener onClickListener = this.S;
        if (onClickListener != null) {
            onClickListener.onClick(this);
        }
    }

    void U() {
        Editable text = this.f961t.getText();
        if (text == null || TextUtils.getTrimmedLength(text) <= 0) {
            return;
        }
        m mVar = this.O;
        if (mVar == null || !mVar.onQueryTextSubmit(text.toString())) {
            if (this.f951j0 != null) {
                N(0, null, text.toString());
            }
            this.f961t.setImeVisibility(false);
            E();
        }
    }

    boolean V(View view, int i10, KeyEvent keyEvent) {
        if (this.f951j0 != null && this.V != null && keyEvent.getAction() == 0 && keyEvent.hasNoModifiers()) {
            if (i10 == 66 || i10 == 84 || i10 == 61) {
                return Q(this.f961t.getListSelection(), 0, null);
            }
            if (i10 == 21 || i10 == 22) {
                this.f961t.setSelection(i10 == 21 ? 0 : this.f961t.length());
                this.f961t.setListSelection(0);
                this.f961t.clearListSelection();
                this.f961t.b();
                return true;
            } else if (i10 == 19) {
                this.f961t.getListSelection();
                return false;
            }
        }
        return false;
    }

    void W(CharSequence charSequence) {
        Editable text = this.f961t.getText();
        this.f948g0 = text;
        boolean z9 = !TextUtils.isEmpty(text);
        h0(z9);
        j0(!z9);
        c0();
        g0();
        if (this.O != null && !TextUtils.equals(charSequence, this.f947f0)) {
            this.O.onQueryTextChange(charSequence.toString());
        }
        this.f947f0 = charSequence.toString();
    }

    void X() {
        i0(J());
        Z();
        if (this.f961t.hasFocus()) {
            F();
        }
    }

    void Y() {
        Intent C;
        SearchableInfo searchableInfo = this.f951j0;
        if (searchableInfo == null) {
            return;
        }
        try {
            if (searchableInfo.getVoiceSearchLaunchWebSearch()) {
                C = D(this.L, searchableInfo);
            } else if (!searchableInfo.getVoiceSearchLaunchRecognizer()) {
                return;
            } else {
                C = C(this.M, searchableInfo);
            }
            getContext().startActivity(C);
        } catch (ActivityNotFoundException unused) {
            Log.w("SearchView", "Could not find voice search activity");
        }
    }

    public void b0(CharSequence charSequence, boolean z9) {
        this.f961t.setText(charSequence);
        if (charSequence != null) {
            SearchAutoComplete searchAutoComplete = this.f961t;
            searchAutoComplete.setSelection(searchAutoComplete.length());
            this.f948g0 = charSequence;
        }
        if (!z9 || TextUtils.isEmpty(charSequence)) {
            return;
        }
        U();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void clearFocus() {
        this.f944c0 = true;
        super.clearFocus();
        this.f961t.clearFocus();
        this.f961t.setImeVisibility(false);
        this.f944c0 = false;
    }

    void d0() {
        int[] iArr = this.f961t.hasFocus() ? ViewGroup.FOCUSED_STATE_SET : ViewGroup.EMPTY_STATE_SET;
        Drawable background = this.f964v.getBackground();
        if (background != null) {
            background.setState(iArr);
        }
        Drawable background2 = this.f965w.getBackground();
        if (background2 != null) {
            background2.setState(iArr);
        }
        invalidate();
    }

    public int getImeOptions() {
        return this.f961t.getImeOptions();
    }

    public int getInputType() {
        return this.f961t.getInputType();
    }

    public int getMaxWidth() {
        return this.f945d0;
    }

    public CharSequence getQuery() {
        return this.f961t.getText();
    }

    public CharSequence getQueryHint() {
        CharSequence charSequence = this.f942a0;
        if (charSequence != null) {
            return charSequence;
        }
        SearchableInfo searchableInfo = this.f951j0;
        return (searchableInfo == null || searchableInfo.getHintId() == 0) ? this.N : getContext().getText(this.f951j0.getHintId());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int getSuggestionCommitIconResId() {
        return this.K;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int getSuggestionRowLayout() {
        return this.J;
    }

    public b1.a getSuggestionsAdapter() {
        return this.V;
    }

    @Override // androidx.appcompat.view.c
    public void onActionViewCollapsed() {
        b0("", false);
        clearFocus();
        i0(true);
        this.f961t.setImeOptions(this.f950i0);
        this.f949h0 = false;
    }

    @Override // androidx.appcompat.view.c
    public void onActionViewExpanded() {
        if (this.f949h0) {
            return;
        }
        this.f949h0 = true;
        int imeOptions = this.f961t.getImeOptions();
        this.f950i0 = imeOptions;
        this.f961t.setImeOptions(imeOptions | 33554432);
        this.f961t.setText("");
        setIconified(false);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        removeCallbacks(this.f953l0);
        post(this.f954m0);
        super.onDetachedFromWindow();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.appcompat.widget.q1, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z9, int i10, int i11, int i12, int i13) {
        super.onLayout(z9, i10, i11, i12, i13);
        if (z9) {
            G(this.f961t, this.D);
            Rect rect = this.E;
            Rect rect2 = this.D;
            rect.set(rect2.left, 0, rect2.right, i13 - i11);
            q qVar = this.C;
            if (qVar != null) {
                qVar.a(this.E, this.D);
                return;
            }
            q qVar2 = new q(this.E, this.D, this.f961t);
            this.C = qVar2;
            setTouchDelegate(qVar2);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x001f, code lost:
        if (r0 <= 0) goto L13;
     */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0043  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x004b  */
    @Override // androidx.appcompat.widget.q1, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onMeasure(int i10, int i11) {
        int i12;
        int mode;
        if (J()) {
            super.onMeasure(i10, i11);
            return;
        }
        int mode2 = View.MeasureSpec.getMode(i10);
        int size = View.MeasureSpec.getSize(i10);
        if (mode2 != Integer.MIN_VALUE) {
            if (mode2 == 0) {
                size = this.f945d0;
                if (size <= 0) {
                    size = getPreferredWidth();
                }
            } else if (mode2 == 1073741824) {
                i12 = this.f945d0;
            }
            mode = View.MeasureSpec.getMode(i11);
            int size2 = View.MeasureSpec.getSize(i11);
            if (mode != Integer.MIN_VALUE) {
                size2 = Math.min(getPreferredHeight(), size2);
            } else if (mode == 0) {
                size2 = getPreferredHeight();
            }
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(size2, 1073741824));
        }
        i12 = this.f945d0;
        if (i12 <= 0) {
            i12 = getPreferredWidth();
        }
        size = Math.min(i12, size);
        mode = View.MeasureSpec.getMode(i11);
        int size22 = View.MeasureSpec.getSize(i11);
        if (mode != Integer.MIN_VALUE) {
        }
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(size22, 1073741824));
    }

    @Override // android.view.View
    protected void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof p)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        p pVar = (p) parcelable;
        super.onRestoreInstanceState(pVar.a());
        i0(pVar.f987g);
        requestLayout();
    }

    @Override // android.view.View
    protected Parcelable onSaveInstanceState() {
        p pVar = new p(super.onSaveInstanceState());
        pVar.f987g = J();
        return pVar;
    }

    @Override // android.view.View
    public void onWindowFocusChanged(boolean z9) {
        super.onWindowFocusChanged(z9);
        Z();
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean requestFocus(int i10, Rect rect) {
        if (!this.f944c0 && isFocusable()) {
            if (J()) {
                return super.requestFocus(i10, rect);
            }
            boolean requestFocus = this.f961t.requestFocus(i10, rect);
            if (requestFocus) {
                i0(false);
            }
            return requestFocus;
        }
        return false;
    }

    public void setAppSearchData(Bundle bundle) {
        this.f952k0 = bundle;
    }

    public void setIconified(boolean z9) {
        if (z9) {
            P();
        } else {
            T();
        }
    }

    public void setIconifiedByDefault(boolean z9) {
        if (this.T == z9) {
            return;
        }
        this.T = z9;
        i0(z9);
        e0();
    }

    public void setImeOptions(int i10) {
        this.f961t.setImeOptions(i10);
    }

    public void setInputType(int i10) {
        this.f961t.setInputType(i10);
    }

    public void setMaxWidth(int i10) {
        this.f945d0 = i10;
        requestLayout();
    }

    public void setOnCloseListener(l lVar) {
        this.P = lVar;
    }

    public void setOnQueryTextFocusChangeListener(View.OnFocusChangeListener onFocusChangeListener) {
        this.Q = onFocusChangeListener;
    }

    public void setOnQueryTextListener(m mVar) {
        this.O = mVar;
    }

    public void setOnSearchClickListener(View.OnClickListener onClickListener) {
        this.S = onClickListener;
    }

    public void setOnSuggestionListener(n nVar) {
        this.R = nVar;
    }

    public void setQueryHint(CharSequence charSequence) {
        this.f942a0 = charSequence;
        e0();
    }

    public void setQueryRefinementEnabled(boolean z9) {
        this.f943b0 = z9;
        b1.a aVar = this.V;
        if (aVar instanceof f2) {
            ((f2) aVar).w(z9 ? 2 : 1);
        }
    }

    public void setSearchableInfo(SearchableInfo searchableInfo) {
        this.f951j0 = searchableInfo;
        if (searchableInfo != null) {
            f0();
            e0();
        }
        boolean I = I();
        this.f946e0 = I;
        if (I) {
            this.f961t.setPrivateImeOptions("nm");
        }
        i0(J());
    }

    public void setSubmitButtonEnabled(boolean z9) {
        this.W = z9;
        i0(J());
    }

    public void setSuggestionsAdapter(b1.a aVar) {
        this.V = aVar;
        this.f961t.setAdapter(aVar);
    }

    void z() {
        if (this.B.getWidth() > 1) {
            Resources resources = getContext().getResources();
            int paddingLeft = this.f964v.getPaddingLeft();
            Rect rect = new Rect();
            boolean b10 = x2.b(this);
            int dimensionPixelSize = this.T ? resources.getDimensionPixelSize(h.d.f9154e) + resources.getDimensionPixelSize(h.d.f9155f) : 0;
            this.f961t.getDropDownBackground().getPadding(rect);
            int i10 = rect.left;
            this.f961t.setDropDownHorizontalOffset(b10 ? -i10 : paddingLeft - (i10 + dimensionPixelSize));
            this.f961t.setDropDownWidth((((this.B.getWidth() + rect.left) + rect.right) + dimensionPixelSize) - paddingLeft);
        }
    }
}
