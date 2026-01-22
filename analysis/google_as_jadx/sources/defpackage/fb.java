package defpackage;

import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import com.google.android.as.R;
import java.util.ArrayList;
/* compiled from: PG */
/* renamed from: fb  reason: default package */
/* loaded from: classes.dex */
public final class fb extends BaseAdapter {
    final /* synthetic */ fc a;
    private int b = -1;

    public fb(fc fcVar) {
        this.a = fcVar;
        b();
    }

    @Override // android.widget.Adapter
    /* renamed from: a */
    public final fi getItem(int i) {
        ArrayList e = this.a.c.e();
        int i2 = this.b;
        if (i2 >= 0 && i >= i2) {
            i++;
        }
        return (fi) e.get(i);
    }

    final void b() {
        fg fgVar = this.a.c;
        fi fiVar = fgVar.i;
        if (fiVar != null) {
            ArrayList e = fgVar.e();
            int size = e.size();
            for (int i = 0; i < size; i++) {
                if (((fi) e.get(i)) == fiVar) {
                    this.b = i;
                    return;
                }
            }
        }
        this.b = -1;
    }

    @Override // android.widget.Adapter
    public final int getCount() {
        int size = this.a.c.e().size();
        if (this.b < 0) {
            return size;
        }
        return size - 1;
    }

    @Override // android.widget.Adapter
    public final long getItemId(int i) {
        return i;
    }

    @Override // android.widget.Adapter
    public final View getView(int i, View view, ViewGroup viewGroup) {
        if (view == null) {
            view = this.a.b.inflate(R.layout.abc_list_menu_item_layout, viewGroup, false);
        }
        ((ft) view).f(getItem(i));
        return view;
    }

    @Override // android.widget.BaseAdapter
    public final void notifyDataSetChanged() {
        b();
        super.notifyDataSetChanged();
    }
}
