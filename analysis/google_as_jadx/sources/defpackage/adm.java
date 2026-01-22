package defpackage;

import android.text.TextUtils;
import androidx.preference.EditTextPreference;
import androidx.preference.Preference;
import com.google.android.as.R;
/* compiled from: PG */
/* renamed from: adm  reason: default package */
/* loaded from: classes.dex */
public final class adm implements aef {
    public static adm a;

    @Override // defpackage.aef
    public final /* bridge */ /* synthetic */ CharSequence a(Preference preference) {
        EditTextPreference editTextPreference = (EditTextPreference) preference;
        if (TextUtils.isEmpty(editTextPreference.f)) {
            return editTextPreference.i.getString(R.string.not_set);
        }
        return editTextPreference.f;
    }
}
