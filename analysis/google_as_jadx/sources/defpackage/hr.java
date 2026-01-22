package defpackage;

import android.view.View;
import android.widget.AdapterView;
/* compiled from: PG */
/* renamed from: hr  reason: default package */
/* loaded from: classes.dex */
final class hr implements AdapterView.OnItemClickListener {
    final /* synthetic */ hu a;

    public hr(hu huVar) {
        this.a = huVar;
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public final void onItemClick(AdapterView adapterView, View view, int i, long j) {
        this.a.d.setSelection(i);
        if (this.a.d.getOnItemClickListener() != null) {
            hu huVar = this.a;
            huVar.d.performItemClick(view, i, huVar.b.getItemId(i));
        }
        this.a.k();
    }
}
