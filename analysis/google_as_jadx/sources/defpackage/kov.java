package defpackage;

import android.view.View;
import android.widget.AdapterView;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PG */
/* renamed from: kov  reason: default package */
/* loaded from: classes.dex */
public final class kov implements AdapterView.OnItemClickListener {
    final /* synthetic */ kox a;

    public kov(kox koxVar) {
        this.a = koxVar;
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public final void onItemClick(AdapterView adapterView, View view, int i, long j) {
        Object item;
        CharSequence convertSelectionToString;
        View view2 = null;
        if (i < 0) {
            ke keVar = this.a.a;
            if (!keVar.u()) {
                item = null;
            } else {
                item = keVar.e.getSelectedItem();
            }
        } else {
            item = this.a.getAdapter().getItem(i);
        }
        kox koxVar = this.a;
        convertSelectionToString = koxVar.convertSelectionToString(item);
        koxVar.setText(convertSelectionToString, false);
        AdapterView.OnItemClickListener onItemClickListener = this.a.getOnItemClickListener();
        if (onItemClickListener != null) {
            if (view == null || i < 0) {
                ke keVar2 = this.a.a;
                if (keVar2.u()) {
                    view2 = keVar2.e.getSelectedView();
                }
                view = view2;
                ke keVar3 = this.a.a;
                i = keVar3.o();
                if (!keVar3.u()) {
                    j = Long.MIN_VALUE;
                } else {
                    j = keVar3.e.getSelectedItemId();
                }
            }
            onItemClickListener.onItemClick(this.a.a.e, view, i, j);
        }
        this.a.a.k();
    }
}
