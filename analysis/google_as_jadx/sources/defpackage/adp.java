package defpackage;

import android.content.Context;
import android.text.TextUtils;
import androidx.preference.Preference;
import androidx.preference.PreferenceGroup;
import com.google.android.as.R;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
/* compiled from: PG */
/* renamed from: adp  reason: default package */
/* loaded from: classes.dex */
final class adp extends Preference {
    private long a;

    public adp(Context context, List list, long j) {
        super(context);
        this.x = R.layout.expand_button;
        G(R.drawable.ic_arrow_down_24dp);
        L(this.i.getString(R.string.expand_button_title));
        J(999);
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        String str = null;
        while (it.hasNext()) {
            Preference preference = (Preference) it.next();
            CharSequence charSequence = preference.p;
            boolean z = preference instanceof PreferenceGroup;
            if (z && !TextUtils.isEmpty(charSequence)) {
                arrayList.add((PreferenceGroup) preference);
            }
            if (arrayList.contains(preference.z)) {
                if (z) {
                    arrayList.add((PreferenceGroup) preference);
                }
            } else if (!TextUtils.isEmpty(charSequence)) {
                if (str == null) {
                    str = charSequence;
                } else {
                    str = this.i.getString(R.string.summary_collapsed_preference_list, str, charSequence);
                }
            }
        }
        n(str);
        this.a = j + 1000000;
    }

    @Override // androidx.preference.Preference
    public final void a(afc afcVar) {
        super.a(afcVar);
        afcVar.u = false;
    }

    @Override // androidx.preference.Preference
    public final long aO() {
        return this.a;
    }
}
