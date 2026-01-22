package defpackage;

import android.widget.Filter;
/* compiled from: PG */
/* renamed from: dbj  reason: default package */
/* loaded from: classes.dex */
final class dbj extends Filter {
    final /* synthetic */ dbk a;

    public dbj(dbk dbkVar) {
        this.a = dbkVar;
    }

    @Override // android.widget.Filter
    protected final Filter.FilterResults performFiltering(CharSequence charSequence) {
        return new Filter.FilterResults();
    }

    @Override // android.widget.Filter
    protected final void publishResults(CharSequence charSequence, Filter.FilterResults filterResults) {
        this.a.notifyDataSetChanged();
    }
}
