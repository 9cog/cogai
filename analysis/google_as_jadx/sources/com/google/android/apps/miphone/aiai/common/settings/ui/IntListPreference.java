package com.google.android.apps.miphone.aiai.common.settings.ui;

import android.content.Context;
import android.util.AttributeSet;
import androidx.preference.ListPreference;
/* compiled from: PG */
/* loaded from: classes.dex */
public final class IntListPreference extends ListPreference {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public IntListPreference(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        ogo.e(context, "context");
        ogo.e(attributeSet, "attrs");
    }

    @Override // androidx.preference.ListPreference
    public final void o(String str) {
        Integer l;
        if (str != null && j(str) >= 0 && (l = ogy.l(str)) != null) {
            l.intValue();
            super.o(str);
        }
    }
}
