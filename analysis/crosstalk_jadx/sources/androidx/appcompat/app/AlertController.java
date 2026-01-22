package androidx.appcompat.app;

import android.content.Context;
import android.content.DialogInterface;
import android.content.res.TypedArray;
import android.database.Cursor;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Handler;
import android.os.Message;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewStub;
import android.view.Window;
import android.widget.AbsListView;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.CheckedTextView;
import android.widget.CursorAdapter;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.SimpleCursorAdapter;
import android.widget.TextView;
import androidx.appcompat.widget.q1;
import androidx.core.view.v0;
import androidx.core.widget.NestedScrollView;
import java.lang.ref.WeakReference;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public class AlertController {
    NestedScrollView A;
    private Drawable C;
    private ImageView D;
    private TextView E;
    private TextView F;
    private View G;
    ListAdapter H;
    private int J;
    private int K;
    int L;
    int M;
    int N;
    int O;
    private boolean P;
    Handler R;

    /* renamed from: a  reason: collision with root package name */
    private final Context f316a;

    /* renamed from: b  reason: collision with root package name */
    final m f317b;

    /* renamed from: c  reason: collision with root package name */
    private final Window f318c;

    /* renamed from: d  reason: collision with root package name */
    private final int f319d;

    /* renamed from: e  reason: collision with root package name */
    private CharSequence f320e;

    /* renamed from: f  reason: collision with root package name */
    private CharSequence f321f;

    /* renamed from: g  reason: collision with root package name */
    ListView f322g;

    /* renamed from: h  reason: collision with root package name */
    private View f323h;

    /* renamed from: i  reason: collision with root package name */
    private int f324i;

    /* renamed from: j  reason: collision with root package name */
    private int f325j;

    /* renamed from: k  reason: collision with root package name */
    private int f326k;

    /* renamed from: l  reason: collision with root package name */
    private int f327l;

    /* renamed from: m  reason: collision with root package name */
    private int f328m;

    /* renamed from: o  reason: collision with root package name */
    Button f330o;

    /* renamed from: p  reason: collision with root package name */
    private CharSequence f331p;

    /* renamed from: q  reason: collision with root package name */
    Message f332q;

    /* renamed from: r  reason: collision with root package name */
    private Drawable f333r;

    /* renamed from: s  reason: collision with root package name */
    Button f334s;

    /* renamed from: t  reason: collision with root package name */
    private CharSequence f335t;

    /* renamed from: u  reason: collision with root package name */
    Message f336u;

    /* renamed from: v  reason: collision with root package name */
    private Drawable f337v;

    /* renamed from: w  reason: collision with root package name */
    Button f338w;

    /* renamed from: x  reason: collision with root package name */
    private CharSequence f339x;

    /* renamed from: y  reason: collision with root package name */
    Message f340y;

    /* renamed from: z  reason: collision with root package name */
    private Drawable f341z;

    /* renamed from: n  reason: collision with root package name */
    private boolean f329n = false;
    private int B = 0;
    int I = -1;
    private int Q = 0;
    private final View.OnClickListener S = new a();

    /* loaded from: classes.dex */
    public static class RecycleListView extends ListView {

        /* renamed from: e  reason: collision with root package name */
        private final int f342e;

        /* renamed from: f  reason: collision with root package name */
        private final int f343f;

        public RecycleListView(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, h.j.f9267c2);
            this.f343f = obtainStyledAttributes.getDimensionPixelOffset(h.j.f9272d2, -1);
            this.f342e = obtainStyledAttributes.getDimensionPixelOffset(h.j.f9277e2, -1);
        }

        public void a(boolean z9, boolean z10) {
            if (z10 && z9) {
                return;
            }
            setPadding(getPaddingLeft(), z9 ? getPaddingTop() : this.f342e, getPaddingRight(), z10 ? getPaddingBottom() : this.f343f);
        }
    }

    /* loaded from: classes.dex */
    class a implements View.OnClickListener {
        a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            Message message;
            Message message2;
            AlertController alertController = AlertController.this;
            Message obtain = ((view != alertController.f330o || (message2 = alertController.f332q) == null) && (view != alertController.f334s || (message2 = alertController.f336u) == null)) ? (view != alertController.f338w || (message = alertController.f340y) == null) ? null : Message.obtain(message) : Message.obtain(message2);
            if (obtain != null) {
                obtain.sendToTarget();
            }
            AlertController alertController2 = AlertController.this;
            alertController2.R.obtainMessage(1, alertController2.f317b).sendToTarget();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class b implements NestedScrollView.d {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ View f345a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ View f346b;

        b(View view, View view2) {
            this.f345a = view;
            this.f346b = view2;
        }

        @Override // androidx.core.widget.NestedScrollView.d
        public void a(NestedScrollView nestedScrollView, int i10, int i11, int i12, int i13) {
            AlertController.f(nestedScrollView, this.f345a, this.f346b);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class c implements Runnable {

        /* renamed from: e  reason: collision with root package name */
        final /* synthetic */ View f348e;

        /* renamed from: f  reason: collision with root package name */
        final /* synthetic */ View f349f;

        c(View view, View view2) {
            this.f348e = view;
            this.f349f = view2;
        }

        @Override // java.lang.Runnable
        public void run() {
            AlertController.f(AlertController.this.A, this.f348e, this.f349f);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class d implements AbsListView.OnScrollListener {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ View f351a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ View f352b;

        d(View view, View view2) {
            this.f351a = view;
            this.f352b = view2;
        }

        @Override // android.widget.AbsListView.OnScrollListener
        public void onScroll(AbsListView absListView, int i10, int i11, int i12) {
            AlertController.f(absListView, this.f351a, this.f352b);
        }

        @Override // android.widget.AbsListView.OnScrollListener
        public void onScrollStateChanged(AbsListView absListView, int i10) {
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class e implements Runnable {

        /* renamed from: e  reason: collision with root package name */
        final /* synthetic */ View f354e;

        /* renamed from: f  reason: collision with root package name */
        final /* synthetic */ View f355f;

        e(View view, View view2) {
            this.f354e = view;
            this.f355f = view2;
        }

        @Override // java.lang.Runnable
        public void run() {
            AlertController.f(AlertController.this.f322g, this.f354e, this.f355f);
        }
    }

    /* loaded from: classes.dex */
    public static class f {
        public int A;
        public int B;
        public int C;
        public int D;
        public boolean[] F;
        public boolean G;
        public boolean H;
        public DialogInterface.OnMultiChoiceClickListener J;
        public Cursor K;
        public String L;
        public String M;
        public AdapterView.OnItemSelectedListener N;
        public e O;

        /* renamed from: a  reason: collision with root package name */
        public final Context f357a;

        /* renamed from: b  reason: collision with root package name */
        public final LayoutInflater f358b;

        /* renamed from: d  reason: collision with root package name */
        public Drawable f360d;

        /* renamed from: f  reason: collision with root package name */
        public CharSequence f362f;

        /* renamed from: g  reason: collision with root package name */
        public View f363g;

        /* renamed from: h  reason: collision with root package name */
        public CharSequence f364h;

        /* renamed from: i  reason: collision with root package name */
        public CharSequence f365i;

        /* renamed from: j  reason: collision with root package name */
        public Drawable f366j;

        /* renamed from: k  reason: collision with root package name */
        public DialogInterface.OnClickListener f367k;

        /* renamed from: l  reason: collision with root package name */
        public CharSequence f368l;

        /* renamed from: m  reason: collision with root package name */
        public Drawable f369m;

        /* renamed from: n  reason: collision with root package name */
        public DialogInterface.OnClickListener f370n;

        /* renamed from: o  reason: collision with root package name */
        public CharSequence f371o;

        /* renamed from: p  reason: collision with root package name */
        public Drawable f372p;

        /* renamed from: q  reason: collision with root package name */
        public DialogInterface.OnClickListener f373q;

        /* renamed from: s  reason: collision with root package name */
        public DialogInterface.OnCancelListener f375s;

        /* renamed from: t  reason: collision with root package name */
        public DialogInterface.OnDismissListener f376t;

        /* renamed from: u  reason: collision with root package name */
        public DialogInterface.OnKeyListener f377u;

        /* renamed from: v  reason: collision with root package name */
        public CharSequence[] f378v;

        /* renamed from: w  reason: collision with root package name */
        public ListAdapter f379w;

        /* renamed from: x  reason: collision with root package name */
        public DialogInterface.OnClickListener f380x;

        /* renamed from: y  reason: collision with root package name */
        public int f381y;

        /* renamed from: z  reason: collision with root package name */
        public View f382z;

        /* renamed from: c  reason: collision with root package name */
        public int f359c = 0;

        /* renamed from: e  reason: collision with root package name */
        public int f361e = 0;
        public boolean E = false;
        public int I = -1;
        public boolean P = true;

        /* renamed from: r  reason: collision with root package name */
        public boolean f374r = true;

        /* JADX INFO: Access modifiers changed from: package-private */
        /* loaded from: classes.dex */
        public class a extends ArrayAdapter<CharSequence> {

            /* renamed from: e  reason: collision with root package name */
            final /* synthetic */ RecycleListView f383e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(Context context, int i10, int i11, CharSequence[] charSequenceArr, RecycleListView recycleListView) {
                super(context, i10, i11, charSequenceArr);
                this.f383e = recycleListView;
            }

            @Override // android.widget.ArrayAdapter, android.widget.Adapter
            public View getView(int i10, View view, ViewGroup viewGroup) {
                View view2 = super.getView(i10, view, viewGroup);
                boolean[] zArr = f.this.F;
                if (zArr != null && zArr[i10]) {
                    this.f383e.setItemChecked(i10, true);
                }
                return view2;
            }
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* loaded from: classes.dex */
        public class b extends CursorAdapter {

            /* renamed from: e  reason: collision with root package name */
            private final int f385e;

            /* renamed from: f  reason: collision with root package name */
            private final int f386f;

            /* renamed from: g  reason: collision with root package name */
            final /* synthetic */ RecycleListView f387g;

            /* renamed from: h  reason: collision with root package name */
            final /* synthetic */ AlertController f388h;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            b(Context context, Cursor cursor, boolean z9, RecycleListView recycleListView, AlertController alertController) {
                super(context, cursor, z9);
                this.f387g = recycleListView;
                this.f388h = alertController;
                Cursor cursor2 = getCursor();
                this.f385e = cursor2.getColumnIndexOrThrow(f.this.L);
                this.f386f = cursor2.getColumnIndexOrThrow(f.this.M);
            }

            @Override // android.widget.CursorAdapter
            public void bindView(View view, Context context, Cursor cursor) {
                ((CheckedTextView) view.findViewById(16908308)).setText(cursor.getString(this.f385e));
                this.f387g.setItemChecked(cursor.getPosition(), cursor.getInt(this.f386f) == 1);
            }

            @Override // android.widget.CursorAdapter
            public View newView(Context context, Cursor cursor, ViewGroup viewGroup) {
                return f.this.f358b.inflate(this.f388h.M, viewGroup, false);
            }
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* loaded from: classes.dex */
        public class c implements AdapterView.OnItemClickListener {

            /* renamed from: e  reason: collision with root package name */
            final /* synthetic */ AlertController f390e;

            c(AlertController alertController) {
                this.f390e = alertController;
            }

            @Override // android.widget.AdapterView.OnItemClickListener
            public void onItemClick(AdapterView<?> adapterView, View view, int i10, long j10) {
                f.this.f380x.onClick(this.f390e.f317b, i10);
                if (f.this.H) {
                    return;
                }
                this.f390e.f317b.dismiss();
            }
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* loaded from: classes.dex */
        public class d implements AdapterView.OnItemClickListener {

            /* renamed from: e  reason: collision with root package name */
            final /* synthetic */ RecycleListView f392e;

            /* renamed from: f  reason: collision with root package name */
            final /* synthetic */ AlertController f393f;

            d(RecycleListView recycleListView, AlertController alertController) {
                this.f392e = recycleListView;
                this.f393f = alertController;
            }

            @Override // android.widget.AdapterView.OnItemClickListener
            public void onItemClick(AdapterView<?> adapterView, View view, int i10, long j10) {
                boolean[] zArr = f.this.F;
                if (zArr != null) {
                    zArr[i10] = this.f392e.isItemChecked(i10);
                }
                f.this.J.onClick(this.f393f.f317b, i10, this.f392e.isItemChecked(i10));
            }
        }

        /* loaded from: classes.dex */
        public interface e {
            void a(ListView listView);
        }

        public f(Context context) {
            this.f357a = context;
            this.f358b = (LayoutInflater) context.getSystemService("layout_inflater");
        }

        /* JADX WARN: Removed duplicated region for block: B:31:0x0093  */
        /* JADX WARN: Removed duplicated region for block: B:34:0x009a  */
        /* JADX WARN: Removed duplicated region for block: B:35:0x009e  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        private void b(AlertController alertController) {
            ListAdapter listAdapter;
            AdapterView.OnItemClickListener dVar;
            AdapterView.OnItemSelectedListener onItemSelectedListener;
            RecycleListView recycleListView = (RecycleListView) this.f358b.inflate(alertController.L, (ViewGroup) null);
            if (this.G) {
                listAdapter = this.K == null ? new a(this.f357a, alertController.M, 16908308, this.f378v, recycleListView) : new b(this.f357a, this.K, false, recycleListView, alertController);
            } else {
                int i10 = this.H ? alertController.N : alertController.O;
                if (this.K != null) {
                    listAdapter = new SimpleCursorAdapter(this.f357a, i10, this.K, new String[]{this.L}, new int[]{16908308});
                } else {
                    listAdapter = this.f379w;
                    if (listAdapter == null) {
                        listAdapter = new h(this.f357a, i10, 16908308, this.f378v);
                    }
                }
            }
            e eVar = this.O;
            if (eVar != null) {
                eVar.a(recycleListView);
            }
            alertController.H = listAdapter;
            alertController.I = this.I;
            if (this.f380x == null) {
                if (this.J != null) {
                    dVar = new d(recycleListView, alertController);
                }
                onItemSelectedListener = this.N;
                if (onItemSelectedListener != null) {
                    recycleListView.setOnItemSelectedListener(onItemSelectedListener);
                }
                if (!this.H) {
                    recycleListView.setChoiceMode(1);
                } else if (this.G) {
                    recycleListView.setChoiceMode(2);
                }
                alertController.f322g = recycleListView;
            }
            dVar = new c(alertController);
            recycleListView.setOnItemClickListener(dVar);
            onItemSelectedListener = this.N;
            if (onItemSelectedListener != null) {
            }
            if (!this.H) {
            }
            alertController.f322g = recycleListView;
        }

        public void a(AlertController alertController) {
            View view = this.f363g;
            if (view != null) {
                alertController.l(view);
            } else {
                CharSequence charSequence = this.f362f;
                if (charSequence != null) {
                    alertController.q(charSequence);
                }
                Drawable drawable = this.f360d;
                if (drawable != null) {
                    alertController.n(drawable);
                }
                int i10 = this.f359c;
                if (i10 != 0) {
                    alertController.m(i10);
                }
                int i11 = this.f361e;
                if (i11 != 0) {
                    alertController.m(alertController.c(i11));
                }
            }
            CharSequence charSequence2 = this.f364h;
            if (charSequence2 != null) {
                alertController.o(charSequence2);
            }
            CharSequence charSequence3 = this.f365i;
            if (charSequence3 != null || this.f366j != null) {
                alertController.k(-1, charSequence3, this.f367k, null, this.f366j);
            }
            CharSequence charSequence4 = this.f368l;
            if (charSequence4 != null || this.f369m != null) {
                alertController.k(-2, charSequence4, this.f370n, null, this.f369m);
            }
            CharSequence charSequence5 = this.f371o;
            if (charSequence5 != null || this.f372p != null) {
                alertController.k(-3, charSequence5, this.f373q, null, this.f372p);
            }
            if (this.f378v != null || this.K != null || this.f379w != null) {
                b(alertController);
            }
            View view2 = this.f382z;
            if (view2 != null) {
                if (this.E) {
                    alertController.t(view2, this.A, this.B, this.C, this.D);
                    return;
                } else {
                    alertController.s(view2);
                    return;
                }
            }
            int i12 = this.f381y;
            if (i12 != 0) {
                alertController.r(i12);
            }
        }
    }

    /* loaded from: classes.dex */
    private static final class g extends Handler {

        /* renamed from: a  reason: collision with root package name */
        private WeakReference<DialogInterface> f395a;

        public g(DialogInterface dialogInterface) {
            this.f395a = new WeakReference<>(dialogInterface);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            int i10 = message.what;
            if (i10 == -3 || i10 == -2 || i10 == -1) {
                ((DialogInterface.OnClickListener) message.obj).onClick(this.f395a.get(), message.what);
            } else if (i10 != 1) {
            } else {
                ((DialogInterface) message.obj).dismiss();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static class h extends ArrayAdapter<CharSequence> {
        public h(Context context, int i10, int i11, CharSequence[] charSequenceArr) {
            super(context, i10, i11, charSequenceArr);
        }

        @Override // android.widget.ArrayAdapter, android.widget.Adapter
        public long getItemId(int i10) {
            return i10;
        }

        @Override // android.widget.BaseAdapter, android.widget.Adapter
        public boolean hasStableIds() {
            return true;
        }
    }

    public AlertController(Context context, m mVar, Window window) {
        this.f316a = context;
        this.f317b = mVar;
        this.f318c = window;
        this.R = new g(mVar);
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(null, h.j.F, h.a.f9128n, 0);
        this.J = obtainStyledAttributes.getResourceId(h.j.G, 0);
        this.K = obtainStyledAttributes.getResourceId(h.j.I, 0);
        this.L = obtainStyledAttributes.getResourceId(h.j.K, 0);
        this.M = obtainStyledAttributes.getResourceId(h.j.L, 0);
        this.N = obtainStyledAttributes.getResourceId(h.j.N, 0);
        this.O = obtainStyledAttributes.getResourceId(h.j.J, 0);
        this.P = obtainStyledAttributes.getBoolean(h.j.M, true);
        this.f319d = obtainStyledAttributes.getDimensionPixelSize(h.j.H, 0);
        obtainStyledAttributes.recycle();
        mVar.h(1);
    }

    static boolean a(View view) {
        if (view.onCheckIsTextEditor()) {
            return true;
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            int childCount = viewGroup.getChildCount();
            while (childCount > 0) {
                childCount--;
                if (a(viewGroup.getChildAt(childCount))) {
                    return true;
                }
            }
            return false;
        }
        return false;
    }

    private void b(Button button) {
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) button.getLayoutParams();
        layoutParams.gravity = 1;
        layoutParams.weight = 0.5f;
        button.setLayoutParams(layoutParams);
    }

    static void f(View view, View view2, View view3) {
        if (view2 != null) {
            view2.setVisibility(view.canScrollVertically(-1) ? 0 : 4);
        }
        if (view3 != null) {
            view3.setVisibility(view.canScrollVertically(1) ? 0 : 4);
        }
    }

    private ViewGroup i(View view, View view2) {
        if (view == null) {
            if (view2 instanceof ViewStub) {
                view2 = ((ViewStub) view2).inflate();
            }
            return (ViewGroup) view2;
        }
        if (view2 != null) {
            ViewParent parent = view2.getParent();
            if (parent instanceof ViewGroup) {
                ((ViewGroup) parent).removeView(view2);
            }
        }
        if (view instanceof ViewStub) {
            view = ((ViewStub) view).inflate();
        }
        return (ViewGroup) view;
    }

    private int j() {
        int i10 = this.K;
        return (i10 != 0 && this.Q == 1) ? i10 : this.J;
    }

    private void p(ViewGroup viewGroup, View view, int i10, int i11) {
        View view2;
        Runnable eVar;
        View findViewById = this.f318c.findViewById(h.f.f9212v);
        View findViewById2 = this.f318c.findViewById(h.f.f9211u);
        if (Build.VERSION.SDK_INT < 23) {
            if (findViewById != null && (i10 & 1) == 0) {
                viewGroup.removeView(findViewById);
                findViewById = null;
            }
            if (findViewById2 != null && (i10 & 2) == 0) {
                viewGroup.removeView(findViewById2);
                findViewById2 = null;
            }
            if (findViewById == null && findViewById2 == null) {
                return;
            }
            if (this.f321f != null) {
                this.A.setOnScrollChangeListener(new b(findViewById, findViewById2));
                view2 = this.A;
                eVar = new c(findViewById, findViewById2);
            } else {
                ListView listView = this.f322g;
                if (listView != null) {
                    listView.setOnScrollListener(new d(findViewById, findViewById2));
                    view2 = this.f322g;
                    eVar = new e(findViewById, findViewById2);
                } else {
                    if (findViewById != null) {
                        viewGroup.removeView(findViewById);
                    }
                    if (findViewById2 == null) {
                        return;
                    }
                }
            }
            view2.post(eVar);
            return;
        }
        v0.I0(view, i10, i11);
        if (findViewById != null) {
            viewGroup.removeView(findViewById);
        }
        if (findViewById2 == null) {
            return;
        }
        viewGroup.removeView(findViewById2);
    }

    private void u(ViewGroup viewGroup) {
        boolean z9;
        Button button;
        Button button2 = (Button) viewGroup.findViewById(16908313);
        this.f330o = button2;
        button2.setOnClickListener(this.S);
        if (TextUtils.isEmpty(this.f331p) && this.f333r == null) {
            this.f330o.setVisibility(8);
            z9 = false;
        } else {
            this.f330o.setText(this.f331p);
            Drawable drawable = this.f333r;
            if (drawable != null) {
                int i10 = this.f319d;
                drawable.setBounds(0, 0, i10, i10);
                this.f330o.setCompoundDrawables(this.f333r, null, null, null);
            }
            this.f330o.setVisibility(0);
            z9 = true;
        }
        Button button3 = (Button) viewGroup.findViewById(16908314);
        this.f334s = button3;
        button3.setOnClickListener(this.S);
        if (TextUtils.isEmpty(this.f335t) && this.f337v == null) {
            this.f334s.setVisibility(8);
        } else {
            this.f334s.setText(this.f335t);
            Drawable drawable2 = this.f337v;
            if (drawable2 != null) {
                int i11 = this.f319d;
                drawable2.setBounds(0, 0, i11, i11);
                this.f334s.setCompoundDrawables(this.f337v, null, null, null);
            }
            this.f334s.setVisibility(0);
            z9 |= true;
        }
        Button button4 = (Button) viewGroup.findViewById(16908315);
        this.f338w = button4;
        button4.setOnClickListener(this.S);
        if (TextUtils.isEmpty(this.f339x) && this.f341z == null) {
            this.f338w.setVisibility(8);
        } else {
            this.f338w.setText(this.f339x);
            Drawable drawable3 = this.f341z;
            if (drawable3 != null) {
                int i12 = this.f319d;
                drawable3.setBounds(0, 0, i12, i12);
                this.f338w.setCompoundDrawables(this.f341z, null, null, null);
            }
            this.f338w.setVisibility(0);
            z9 |= true;
        }
        if (z(this.f316a)) {
            if (z9) {
                button = this.f330o;
            } else if (z9) {
                button = this.f334s;
            } else if (z9) {
                button = this.f338w;
            }
            b(button);
        }
        if (z9) {
            return;
        }
        viewGroup.setVisibility(8);
    }

    private void v(ViewGroup viewGroup) {
        NestedScrollView nestedScrollView = (NestedScrollView) this.f318c.findViewById(h.f.f9213w);
        this.A = nestedScrollView;
        nestedScrollView.setFocusable(false);
        this.A.setNestedScrollingEnabled(false);
        TextView textView = (TextView) viewGroup.findViewById(16908299);
        this.F = textView;
        if (textView == null) {
            return;
        }
        CharSequence charSequence = this.f321f;
        if (charSequence != null) {
            textView.setText(charSequence);
            return;
        }
        textView.setVisibility(8);
        this.A.removeView(this.F);
        if (this.f322g == null) {
            viewGroup.setVisibility(8);
            return;
        }
        ViewGroup viewGroup2 = (ViewGroup) this.A.getParent();
        int indexOfChild = viewGroup2.indexOfChild(this.A);
        viewGroup2.removeViewAt(indexOfChild);
        viewGroup2.addView(this.f322g, indexOfChild, new ViewGroup.LayoutParams(-1, -1));
    }

    private void w(ViewGroup viewGroup) {
        View view = this.f323h;
        if (view == null) {
            view = this.f324i != 0 ? LayoutInflater.from(this.f316a).inflate(this.f324i, viewGroup, false) : null;
        }
        boolean z9 = view != null;
        if (!z9 || !a(view)) {
            this.f318c.setFlags(131072, 131072);
        }
        if (!z9) {
            viewGroup.setVisibility(8);
            return;
        }
        FrameLayout frameLayout = (FrameLayout) this.f318c.findViewById(h.f.f9204n);
        frameLayout.addView(view, new ViewGroup.LayoutParams(-1, -1));
        if (this.f329n) {
            frameLayout.setPadding(this.f325j, this.f326k, this.f327l, this.f328m);
        }
        if (this.f322g != null) {
            ((LinearLayout.LayoutParams) ((q1.a) viewGroup.getLayoutParams())).weight = 0.0f;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v10, types: [android.view.View] */
    private void x(ViewGroup viewGroup) {
        ViewGroup viewGroup2;
        if (this.G != null) {
            viewGroup.addView(this.G, 0, new ViewGroup.LayoutParams(-1, -2));
            viewGroup2 = this.f318c.findViewById(h.f.O);
        } else {
            this.D = (ImageView) this.f318c.findViewById(16908294);
            if ((!TextUtils.isEmpty(this.f320e)) && this.P) {
                TextView textView = (TextView) this.f318c.findViewById(h.f.f9200j);
                this.E = textView;
                textView.setText(this.f320e);
                int i10 = this.B;
                if (i10 != 0) {
                    this.D.setImageResource(i10);
                    return;
                }
                Drawable drawable = this.C;
                if (drawable != null) {
                    this.D.setImageDrawable(drawable);
                    return;
                }
                this.E.setPadding(this.D.getPaddingLeft(), this.D.getPaddingTop(), this.D.getPaddingRight(), this.D.getPaddingBottom());
                this.D.setVisibility(8);
                return;
            }
            this.f318c.findViewById(h.f.O).setVisibility(8);
            this.D.setVisibility(8);
            viewGroup2 = viewGroup;
        }
        viewGroup2.setVisibility(8);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void y() {
        View findViewById;
        ListAdapter listAdapter;
        View findViewById2;
        View findViewById3 = this.f318c.findViewById(h.f.f9210t);
        int i10 = h.f.P;
        View findViewById4 = findViewById3.findViewById(i10);
        int i11 = h.f.f9203m;
        View findViewById5 = findViewById3.findViewById(i11);
        int i12 = h.f.f9201k;
        View findViewById6 = findViewById3.findViewById(i12);
        ViewGroup viewGroup = (ViewGroup) findViewById3.findViewById(h.f.f9205o);
        w(viewGroup);
        View findViewById7 = viewGroup.findViewById(i10);
        View findViewById8 = viewGroup.findViewById(i11);
        View findViewById9 = viewGroup.findViewById(i12);
        ViewGroup i13 = i(findViewById7, findViewById4);
        ViewGroup i14 = i(findViewById8, findViewById5);
        ViewGroup i15 = i(findViewById9, findViewById6);
        v(i14);
        u(i15);
        x(i13);
        boolean z9 = viewGroup.getVisibility() != 8;
        boolean z10 = (i13 == null || i13.getVisibility() == 8) ? 0 : 1;
        boolean z11 = (i15 == null || i15.getVisibility() == 8) ? false : true;
        if (!z11 && i14 != null && (findViewById2 = i14.findViewById(h.f.K)) != null) {
            findViewById2.setVisibility(0);
        }
        if (z10) {
            NestedScrollView nestedScrollView = this.A;
            if (nestedScrollView != null) {
                nestedScrollView.setClipToPadding(true);
            }
            View view = null;
            if (this.f321f != null || this.f322g != null) {
                view = i13.findViewById(h.f.N);
            }
            if (view != null) {
                view.setVisibility(0);
            }
        } else if (i14 != null && (findViewById = i14.findViewById(h.f.L)) != null) {
            findViewById.setVisibility(0);
        }
        ListView listView = this.f322g;
        if (listView instanceof RecycleListView) {
            ((RecycleListView) listView).a(z10, z11);
        }
        if (!z9) {
            View view2 = this.f322g;
            if (view2 == null) {
                view2 = this.A;
            }
            if (view2 != null) {
                p(i14, view2, z10 | (z11 ? 2 : 0), 3);
            }
        }
        ListView listView2 = this.f322g;
        if (listView2 == null || (listAdapter = this.H) == null) {
            return;
        }
        listView2.setAdapter(listAdapter);
        int i16 = this.I;
        if (i16 > -1) {
            listView2.setItemChecked(i16, true);
            listView2.setSelection(i16);
        }
    }

    private static boolean z(Context context) {
        TypedValue typedValue = new TypedValue();
        context.getTheme().resolveAttribute(h.a.f9127m, typedValue, true);
        return typedValue.data != 0;
    }

    public int c(int i10) {
        TypedValue typedValue = new TypedValue();
        this.f316a.getTheme().resolveAttribute(i10, typedValue, true);
        return typedValue.resourceId;
    }

    public ListView d() {
        return this.f322g;
    }

    public void e() {
        this.f317b.setContentView(j());
        y();
    }

    public boolean g(int i10, KeyEvent keyEvent) {
        NestedScrollView nestedScrollView = this.A;
        return nestedScrollView != null && nestedScrollView.n(keyEvent);
    }

    public boolean h(int i10, KeyEvent keyEvent) {
        NestedScrollView nestedScrollView = this.A;
        return nestedScrollView != null && nestedScrollView.n(keyEvent);
    }

    public void k(int i10, CharSequence charSequence, DialogInterface.OnClickListener onClickListener, Message message, Drawable drawable) {
        if (message == null && onClickListener != null) {
            message = this.R.obtainMessage(i10, onClickListener);
        }
        if (i10 == -3) {
            this.f339x = charSequence;
            this.f340y = message;
            this.f341z = drawable;
        } else if (i10 == -2) {
            this.f335t = charSequence;
            this.f336u = message;
            this.f337v = drawable;
        } else if (i10 != -1) {
            throw new IllegalArgumentException("Button does not exist");
        } else {
            this.f331p = charSequence;
            this.f332q = message;
            this.f333r = drawable;
        }
    }

    public void l(View view) {
        this.G = view;
    }

    public void m(int i10) {
        this.C = null;
        this.B = i10;
        ImageView imageView = this.D;
        if (imageView != null) {
            if (i10 == 0) {
                imageView.setVisibility(8);
                return;
            }
            imageView.setVisibility(0);
            this.D.setImageResource(this.B);
        }
    }

    public void n(Drawable drawable) {
        this.C = drawable;
        this.B = 0;
        ImageView imageView = this.D;
        if (imageView != null) {
            if (drawable == null) {
                imageView.setVisibility(8);
                return;
            }
            imageView.setVisibility(0);
            this.D.setImageDrawable(drawable);
        }
    }

    public void o(CharSequence charSequence) {
        this.f321f = charSequence;
        TextView textView = this.F;
        if (textView != null) {
            textView.setText(charSequence);
        }
    }

    public void q(CharSequence charSequence) {
        this.f320e = charSequence;
        TextView textView = this.E;
        if (textView != null) {
            textView.setText(charSequence);
        }
    }

    public void r(int i10) {
        this.f323h = null;
        this.f324i = i10;
        this.f329n = false;
    }

    public void s(View view) {
        this.f323h = view;
        this.f324i = 0;
        this.f329n = false;
    }

    public void t(View view, int i10, int i11, int i12, int i13) {
        this.f323h = view;
        this.f324i = 0;
        this.f329n = true;
        this.f325j = i10;
        this.f326k = i11;
        this.f327l = i12;
        this.f328m = i13;
    }
}
