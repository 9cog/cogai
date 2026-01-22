package androidx.appcompat.view.menu;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import androidx.appcompat.view.menu.n;
import java.util.ArrayList;
/* loaded from: classes.dex */
public class f extends BaseAdapter {

    /* renamed from: e  reason: collision with root package name */
    g f751e;

    /* renamed from: f  reason: collision with root package name */
    private int f752f = -1;

    /* renamed from: g  reason: collision with root package name */
    private boolean f753g;

    /* renamed from: h  reason: collision with root package name */
    private final boolean f754h;

    /* renamed from: i  reason: collision with root package name */
    private final LayoutInflater f755i;

    /* renamed from: j  reason: collision with root package name */
    private final int f756j;

    public f(g gVar, LayoutInflater layoutInflater, boolean z9, int i10) {
        this.f754h = z9;
        this.f755i = layoutInflater;
        this.f751e = gVar;
        this.f756j = i10;
        a();
    }

    void a() {
        i v9 = this.f751e.v();
        if (v9 != null) {
            ArrayList<i> z9 = this.f751e.z();
            int size = z9.size();
            for (int i10 = 0; i10 < size; i10++) {
                if (z9.get(i10) == v9) {
                    this.f752f = i10;
                    return;
                }
            }
        }
        this.f752f = -1;
    }

    public g b() {
        return this.f751e;
    }

    @Override // android.widget.Adapter
    /* renamed from: c */
    public i getItem(int i10) {
        ArrayList<i> z9 = this.f754h ? this.f751e.z() : this.f751e.E();
        int i11 = this.f752f;
        if (i11 >= 0 && i10 >= i11) {
            i10++;
        }
        return z9.get(i10);
    }

    public void d(boolean z9) {
        this.f753g = z9;
    }

    @Override // android.widget.Adapter
    public int getCount() {
        ArrayList<i> z9 = this.f754h ? this.f751e.z() : this.f751e.E();
        int i10 = this.f752f;
        int size = z9.size();
        return i10 < 0 ? size : size - 1;
    }

    @Override // android.widget.Adapter
    public long getItemId(int i10) {
        return i10;
    }

    @Override // android.widget.Adapter
    public View getView(int i10, View view, ViewGroup viewGroup) {
        if (view == null) {
            view = this.f755i.inflate(this.f756j, viewGroup, false);
        }
        int groupId = getItem(i10).getGroupId();
        int i11 = i10 - 1;
        ListMenuItemView listMenuItemView = (ListMenuItemView) view;
        listMenuItemView.setGroupDividerEnabled(this.f751e.F() && groupId != (i11 >= 0 ? getItem(i11).getGroupId() : groupId));
        n.a aVar = (n.a) view;
        if (this.f753g) {
            listMenuItemView.setForceShowIcon(true);
        }
        aVar.d(getItem(i10), 0);
        return view;
    }

    @Override // android.widget.BaseAdapter
    public void notifyDataSetChanged() {
        a();
        super.notifyDataSetChanged();
    }
}
