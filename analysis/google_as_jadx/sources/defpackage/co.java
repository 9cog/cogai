package defpackage;

import android.support.v7.app.AlertController$RecycleListView;
import android.view.View;
import android.widget.AdapterView;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PG */
/* renamed from: co  reason: default package */
/* loaded from: classes.dex */
public final class co implements AdapterView.OnItemClickListener {
    final /* synthetic */ AlertController$RecycleListView a;
    final /* synthetic */ cs b;
    final /* synthetic */ cp c;

    public co(cp cpVar, AlertController$RecycleListView alertController$RecycleListView, cs csVar) {
        this.c = cpVar;
        this.a = alertController$RecycleListView;
        this.b = csVar;
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public final void onItemClick(AdapterView adapterView, View view, int i, long j) {
        boolean[] zArr = this.c.s;
        if (zArr != null) {
            zArr[i] = this.a.isItemChecked(i);
        }
        this.c.w.onClick(this.b.b, i, this.a.isItemChecked(i));
    }
}
