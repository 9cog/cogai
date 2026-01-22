package defpackage;

import android.text.TextUtils;
import androidx.preference.ListPreference;
import androidx.preference.Preference;
import com.google.android.as.R;
/* compiled from: PG */
/* renamed from: ads  reason: default package */
/* loaded from: classes.dex */
public final class ads implements aef {
    public static ads a;

    @Override // defpackage.aef
    public final /* bridge */ /* synthetic */ CharSequence a(Preference preference) {
        ListPreference listPreference = (ListPreference) preference;
        if (TextUtils.isEmpty(listPreference.l())) {
            return listPreference.i.getString(R.string.not_set);
        }
        return listPreference.l();
    }
}
