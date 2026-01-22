package com.google.android.apps.miphone.aiai.common.settings.ui;

import android.content.Context;
import android.util.AttributeSet;
import androidx.preference.EditTextPreference;
/* compiled from: PG */
/* loaded from: classes.dex */
public final class EditIntPreference extends EditTextPreference {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EditIntPreference(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        ogo.e(context, "context");
        ogo.e(attributeSet, "attrs");
    }

    @Override // androidx.preference.EditTextPreference
    public final void j(String str) {
        Integer l;
        if (str != null && (l = ogy.l(str)) != null) {
            l.intValue();
            super.j(str);
        }
    }
}
