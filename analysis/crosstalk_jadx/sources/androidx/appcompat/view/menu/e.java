package androidx.appcompat.view.menu;

import android.content.Context;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.BaseAdapter;
import android.widget.ListAdapter;
import androidx.appcompat.view.menu.m;
import androidx.appcompat.view.menu.n;
import java.util.ArrayList;
/* loaded from: classes.dex */
public class e implements m, AdapterView.OnItemClickListener {

    /* renamed from: e  reason: collision with root package name */
    Context f740e;

    /* renamed from: f  reason: collision with root package name */
    LayoutInflater f741f;

    /* renamed from: g  reason: collision with root package name */
    g f742g;

    /* renamed from: h  reason: collision with root package name */
    ExpandedMenuView f743h;

    /* renamed from: i  reason: collision with root package name */
    int f744i;

    /* renamed from: j  reason: collision with root package name */
    int f745j;

    /* renamed from: k  reason: collision with root package name */
    int f746k;

    /* renamed from: l  reason: collision with root package name */
    private m.a f747l;

    /* renamed from: m  reason: collision with root package name */
    a f748m;

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public class a extends BaseAdapter {

        /* renamed from: e  reason: collision with root package name */
        private int f749e = -1;

        public a() {
            a();
        }

        void a() {
            i v9 = e.this.f742g.v();
            if (v9 != null) {
                ArrayList<i> z9 = e.this.f742g.z();
                int size = z9.size();
                for (int i10 = 0; i10 < size; i10++) {
                    if (z9.get(i10) == v9) {
                        this.f749e = i10;
                        return;
                    }
                }
            }
            this.f749e = -1;
        }

        @Override // android.widget.Adapter
        /* renamed from: b */
        public i getItem(int i10) {
            ArrayList<i> z9 = e.this.f742g.z();
            int i11 = i10 + e.this.f744i;
            int i12 = this.f749e;
            if (i12 >= 0 && i11 >= i12) {
                i11++;
            }
            return z9.get(i11);
        }

        @Override // android.widget.Adapter
        public int getCount() {
            int size = e.this.f742g.z().size() - e.this.f744i;
            return this.f749e < 0 ? size : size - 1;
        }

        @Override // android.widget.Adapter
        public long getItemId(int i10) {
            return i10;
        }

        @Override // android.widget.Adapter
        public View getView(int i10, View view, ViewGroup viewGroup) {
            if (view == null) {
                e eVar = e.this;
                view = eVar.f741f.inflate(eVar.f746k, viewGroup, false);
            }
            ((n.a) view).d(getItem(i10), 0);
            return view;
        }

        @Override // android.widget.BaseAdapter
        public void notifyDataSetChanged() {
            a();
            super.notifyDataSetChanged();
        }
    }

    public e(int i10, int i11) {
        this.f746k = i10;
        this.f745j = i11;
    }

    public e(Context context, int i10) {
        this(i10, 0);
        this.f740e = context;
        this.f741f = LayoutInflater.from(context);
    }

    public ListAdapter a() {
        if (this.f748m == null) {
            this.f748m = new a();
        }
        return this.f748m;
    }

    @Override // androidx.appcompat.view.menu.m
    public void b(g gVar, boolean z9) {
        m.a aVar = this.f747l;
        if (aVar != null) {
            aVar.b(gVar, z9);
        }
    }

    public n c(ViewGroup viewGroup) {
        if (this.f743h == null) {
            this.f743h = (ExpandedMenuView) this.f741f.inflate(h.g.f9223g, viewGroup, false);
            if (this.f748m == null) {
                this.f748m = new a();
            }
            this.f743h.setAdapter((ListAdapter) this.f748m);
            this.f743h.setOnItemClickListener(this);
        }
        return this.f743h;
    }

    @Override // androidx.appcompat.view.menu.m
    public void d(boolean z9) {
        a aVar = this.f748m;
        if (aVar != null) {
            aVar.notifyDataSetChanged();
        }
    }

    @Override // androidx.appcompat.view.menu.m
    public boolean e() {
        return false;
    }

    @Override // androidx.appcompat.view.menu.m
    public boolean f(g gVar, i iVar) {
        return false;
    }

    @Override // androidx.appcompat.view.menu.m
    public boolean g(g gVar, i iVar) {
        return false;
    }

    @Override // androidx.appcompat.view.menu.m
    public void h(m.a aVar) {
        this.f747l = aVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0029  */
    /* JADX WARN: Removed duplicated region for block: B:15:? A[RETURN, SYNTHETIC] */
    @Override // androidx.appcompat.view.menu.m
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void i(Context context, g gVar) {
        LayoutInflater from;
        a aVar;
        if (this.f745j == 0) {
            if (this.f740e != null) {
                this.f740e = context;
                if (this.f741f == null) {
                    from = LayoutInflater.from(context);
                }
            }
            this.f742g = gVar;
            aVar = this.f748m;
            if (aVar == null) {
                aVar.notifyDataSetChanged();
                return;
            }
            return;
        }
        ContextThemeWrapper contextThemeWrapper = new ContextThemeWrapper(context, this.f745j);
        this.f740e = contextThemeWrapper;
        from = LayoutInflater.from(contextThemeWrapper);
        this.f741f = from;
        this.f742g = gVar;
        aVar = this.f748m;
        if (aVar == null) {
        }
    }

    @Override // androidx.appcompat.view.menu.m
    public boolean k(r rVar) {
        if (rVar.hasVisibleItems()) {
            new h(rVar).d(null);
            m.a aVar = this.f747l;
            if (aVar != null) {
                aVar.c(rVar);
                return true;
            }
            return true;
        }
        return false;
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public void onItemClick(AdapterView<?> adapterView, View view, int i10, long j10) {
        this.f742g.M(this.f748m.getItem(i10), this, 0);
    }
}
