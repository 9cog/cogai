package com.google.android.apps.miphone.aiai.common.settings.ui;

import android.content.Context;
import android.content.DialogInterface;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import androidx.preference.SwitchPreferenceCompat;
import androidx.preference.TwoStatePreference;
import com.google.android.apps.miphone.aiai.common.settings.ui.ConfirmationSwitchPreference;
import com.google.android.as.R;
/* compiled from: PG */
/* loaded from: classes.dex */
public final class ConfirmationSwitchPreference extends SwitchPreferenceCompat {
    private final int c;
    private final String d;
    private final String e;
    private final String f;
    private final String g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ConfirmationSwitchPreference(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        ogo.e(context, "context");
        ogo.e(attributeSet, "attrs");
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, emz.b);
        ogo.d(obtainStyledAttributes, "obtainStyledAttributes(...)");
        this.c = obtainStyledAttributes.getInt(3, 0);
        this.d = af(obtainStyledAttributes, 4, R.string.confirmation_switch_pref_default_dialog_title);
        this.e = af(obtainStyledAttributes, 2, R.string.confirmation_switch_pref_default_dialog_message);
        this.f = af(obtainStyledAttributes, 1, R.string.confirmation_switch_pref_default_dialog_positive_button);
        this.g = af(obtainStyledAttributes, 0, R.string.confirmation_switch_pref_default_dialog_negative_button);
        obtainStyledAttributes.recycle();
    }

    public static final void ae(ConfirmationSwitchPreference confirmationSwitchPreference) {
        super.d();
    }

    private final String af(TypedArray typedArray, int i, int i2) {
        String string = typedArray.getString(i);
        if (string == null) {
            String string2 = this.i.getString(i2);
            ogo.d(string2, "getString(...)");
            return string2;
        }
        return string;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.preference.TwoStatePreference, androidx.preference.Preference
    public final void d() {
        int i = 1;
        if (true == ((TwoStatePreference) this).a) {
            i = 2;
        }
        int i2 = this.c;
        if (i2 != i && i2 != 0) {
            super.d();
            return;
        }
        ct ctVar = new ct(this.i);
        ctVar.i(this.d);
        ctVar.d(this.e);
        ctVar.h(this.f, new DialogInterface.OnClickListener() { // from class: emq
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i3) {
                ConfirmationSwitchPreference.ae(ConfirmationSwitchPreference.this);
            }
        });
        ctVar.f(this.g, new DialogInterface.OnClickListener() { // from class: emr
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i3) {
            }
        });
        ctVar.b().show();
    }
}
