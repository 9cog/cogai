package defpackage;

import android.view.View;
import android.widget.AdapterView;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PG */
/* renamed from: cn  reason: default package */
/* loaded from: classes.dex */
public final class cn implements AdapterView.OnItemClickListener {
    final /* synthetic */ cs a;
    final /* synthetic */ cp b;

    public cn(cp cpVar, cs csVar) {
        this.b = cpVar;
        this.a = csVar;
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public final void onItemClick(AdapterView adapterView, View view, int i, long j) {
        this.b.p.onClick(this.a.b, i);
        if (!this.b.u) {
            this.a.b.dismiss();
        }
    }
}
