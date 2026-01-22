package defpackage;

import android.widget.CompoundButton;
import androidx.preference.SwitchPreference;
/* compiled from: PG */
/* renamed from: afi  reason: default package */
/* loaded from: classes.dex */
public final class afi implements CompoundButton.OnCheckedChangeListener {
    final /* synthetic */ SwitchPreference a;

    public afi(SwitchPreference switchPreference) {
        this.a = switchPreference;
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
