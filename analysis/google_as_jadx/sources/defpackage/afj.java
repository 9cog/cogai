package defpackage;

import android.widget.CompoundButton;
import androidx.preference.SwitchPreferenceCompat;
/* compiled from: PG */
/* renamed from: afj  reason: default package */
/* loaded from: classes.dex */
public final class afj implements CompoundButton.OnCheckedChangeListener {
    final /* synthetic */ SwitchPreferenceCompat a;

    public afj(SwitchPreferenceCompat switchPreferenceCompat) {
        this.a = switchPreferenceCompat;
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
