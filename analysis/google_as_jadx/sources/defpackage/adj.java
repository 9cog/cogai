package defpackage;

import android.view.View;
import android.widget.AdapterView;
import androidx.preference.DropDownPreference;
import androidx.preference.ListPreference;
/* compiled from: PG */
/* renamed from: adj  reason: default package */
/* loaded from: classes.dex */
public final class adj implements AdapterView.OnItemSelectedListener {
    final /* synthetic */ DropDownPreference a;

    public adj(DropDownPreference dropDownPreference) {
        this.a = dropDownPreference;
    }

    @Override // android.widget.AdapterView.OnItemSelectedListener
    public final void onItemSelected(AdapterView adapterView, View view, int i, long j) {
        if (i >= 0) {
            String charSequence = ((ListPreference) this.a).g[i].toString();
            if (!charSequence.equals(((ListPreference) this.a).h) && this.a.P(charSequence)) {
                this.a.o(charSequence);
            }
        }
    }

    @Override // android.widget.AdapterView.OnItemSelectedListener
    public final void onNothingSelected(AdapterView adapterView) {
    }
}
