package defpackage;

import android.widget.CompoundButton;
import androidx.preference.CheckBoxPreference;
/* compiled from: PG */
/* renamed from: adh  reason: default package */
/* loaded from: classes.dex */
public final class adh implements CompoundButton.OnCheckedChangeListener {
    final /* synthetic */ CheckBoxPreference a;

    public adh(CheckBoxPreference checkBoxPreference) {
        this.a = checkBoxPreference;
    }

    @Override // android.widget.CompoundButton.OnCheckedChangeListener
    public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
        if (!this.a.P(Boolean.valueOf(z))) {
            compoundButton.setChecked(!z);
        } else {
            this.a.j(z);
        }
    }
}
