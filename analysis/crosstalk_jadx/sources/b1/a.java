package b1;

import android.content.Context;
import android.database.ContentObserver;
import android.database.Cursor;
import android.database.DataSetObserver;
import android.os.Handler;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.Filter;
import android.widget.Filterable;
import b1.b;
/* loaded from: classes.dex */
public abstract class a extends BaseAdapter implements Filterable, b.a {

    /* renamed from: e  reason: collision with root package name */
    protected boolean f5485e;

    /* renamed from: f  reason: collision with root package name */
    protected boolean f5486f;

    /* renamed from: g  reason: collision with root package name */
    protected Cursor f5487g;

    /* renamed from: h  reason: collision with root package name */
    protected Context f5488h;

    /* renamed from: i  reason: collision with root package name */
    protected int f5489i;

    /* renamed from: j  reason: collision with root package name */
    protected C0075a f5490j;

    /* renamed from: k  reason: collision with root package name */
    protected DataSetObserver f5491k;

    /* renamed from: l  reason: collision with root package name */
    protected b1.b f5492l;

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b1.a$a  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public class C0075a extends ContentObserver {
        C0075a() {
            super(new Handler());
        }

        @Override // android.database.ContentObserver
        public boolean deliverSelfNotifications() {
            return true;
        }

        @Override // android.database.ContentObserver
        public void onChange(boolean z9) {
            a.this.h();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public class b extends DataSetObserver {
        b() {
        }

        @Override // android.database.DataSetObserver
        public void onChanged() {
            a aVar = a.this;
            aVar.f5485e = true;
            aVar.notifyDataSetChanged();
        }

        @Override // android.database.DataSetObserver
        public void onInvalidated() {
            a aVar = a.this;
            aVar.f5485e = false;
            aVar.notifyDataSetInvalidated();
        }
    }

    public a(Context context, Cursor cursor, boolean z9) {
        e(context, cursor, z9 ? 1 : 2);
    }

    public void a(Cursor cursor) {
        Cursor i10 = i(cursor);
        if (i10 != null) {
            i10.close();
        }
    }

    @Override // b1.b.a
    public Cursor b() {
        return this.f5487g;
    }

    public abstract CharSequence convertToString(Cursor cursor);

    public abstract void d(View view, Context context, Cursor cursor);

    void e(Context context, Cursor cursor, int i10) {
        b bVar;
        if ((i10 & 1) == 1) {
            i10 |= 2;
            this.f5486f = true;
        } else {
            this.f5486f = false;
        }
        boolean z9 = cursor != null;
        this.f5487g = cursor;
        this.f5485e = z9;
        this.f5488h = context;
        this.f5489i = z9 ? cursor.getColumnIndexOrThrow("_id") : -1;
        if ((i10 & 2) == 2) {
            this.f5490j = new C0075a();
            bVar = new b();
        } else {
            bVar = null;
            this.f5490j = null;
        }
        this.f5491k = bVar;
        if (z9) {
            C0075a c0075a = this.f5490j;
            if (c0075a != null) {
                cursor.registerContentObserver(c0075a);
            }
            DataSetObserver dataSetObserver = this.f5491k;
            if (dataSetObserver != null) {
                cursor.registerDataSetObserver(dataSetObserver);
            }
        }
    }

    public abstract View f(Context context, Cursor cursor, ViewGroup viewGroup);

    public abstract View g(Context context, Cursor cursor, ViewGroup viewGroup);

    @Override // android.widget.Adapter
    public int getCount() {
        Cursor cursor;
        if (!this.f5485e || (cursor = this.f5487g) == null) {
            return 0;
        }
        return cursor.getCount();
    }

    @Override // android.widget.BaseAdapter, android.widget.SpinnerAdapter
    public View getDropDownView(int i10, View view, ViewGroup viewGroup) {
        if (this.f5485e) {
            this.f5487g.moveToPosition(i10);
            if (view == null) {
                view = f(this.f5488h, this.f5487g, viewGroup);
            }
            d(view, this.f5488h, this.f5487g);
            return view;
        }
        return null;
    }

    @Override // android.widget.Filterable
    public Filter getFilter() {
        if (this.f5492l == null) {
            this.f5492l = new b1.b(this);
        }
        return this.f5492l;
    }

    @Override // android.widget.Adapter
    public Object getItem(int i10) {
        Cursor cursor;
        if (!this.f5485e || (cursor = this.f5487g) == null) {
            return null;
        }
        cursor.moveToPosition(i10);
        return this.f5487g;
    }

    @Override // android.widget.Adapter
    public long getItemId(int i10) {
        Cursor cursor;
        if (this.f5485e && (cursor = this.f5487g) != null && cursor.moveToPosition(i10)) {
            return this.f5487g.getLong(this.f5489i);
        }
        return 0L;
    }

    @Override // android.widget.Adapter
    public View getView(int i10, View view, ViewGroup viewGroup) {
        if (this.f5485e) {
            if (this.f5487g.moveToPosition(i10)) {
                if (view == null) {
                    view = g(this.f5488h, this.f5487g, viewGroup);
                }
                d(view, this.f5488h, this.f5487g);
                return view;
            }
            throw new IllegalStateException("couldn't move cursor to position " + i10);
        }
        throw new IllegalStateException("this should only be called when the cursor is valid");
    }

    protected void h() {
        Cursor cursor;
        if (!this.f5486f || (cursor = this.f5487g) == null || cursor.isClosed()) {
            return;
        }
        this.f5485e = this.f5487g.requery();
    }

    public Cursor i(Cursor cursor) {
        Cursor cursor2 = this.f5487g;
        if (cursor == cursor2) {
            return null;
        }
        if (cursor2 != null) {
            C0075a c0075a = this.f5490j;
            if (c0075a != null) {
                cursor2.unregisterContentObserver(c0075a);
            }
            DataSetObserver dataSetObserver = this.f5491k;
            if (dataSetObserver != null) {
                cursor2.unregisterDataSetObserver(dataSetObserver);
            }
        }
        this.f5487g = cursor;
        if (cursor != null) {
            C0075a c0075a2 = this.f5490j;
            if (c0075a2 != null) {
                cursor.registerContentObserver(c0075a2);
            }
            DataSetObserver dataSetObserver2 = this.f5491k;
            if (dataSetObserver2 != null) {
                cursor.registerDataSetObserver(dataSetObserver2);
            }
            this.f5489i = cursor.getColumnIndexOrThrow("_id");
            this.f5485e = true;
            notifyDataSetChanged();
        } else {
            this.f5489i = -1;
            this.f5485e = false;
            notifyDataSetInvalidated();
        }
        return cursor2;
    }
}
