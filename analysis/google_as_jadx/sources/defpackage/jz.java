package defpackage;

import android.view.View;
import android.widget.AdapterView;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PG */
/* renamed from: jz  reason: default package */
/* loaded from: classes.dex */
public final class jz implements AdapterView.OnItemSelectedListener {
    final /* synthetic */ ke a;

    public jz(ke keVar) {
        this.a = keVar;
    }

    @Override // android.widget.AdapterView.OnItemSelectedListener
    public final void onItemSelected(AdapterView adapterView, View view, int i, long j) {
        je jeVar;
        if (i != -1 && (jeVar = this.a.e) != null) {
            jeVar.a = false;
        }
    }

    @Override // android.widget.AdapterView.OnItemSelectedListener
    public final void onNothingSelected(AdapterView adapterView) {
    }
}
