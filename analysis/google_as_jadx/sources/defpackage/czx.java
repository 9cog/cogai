package defpackage;

import androidx.preference.Preference;
import androidx.preference.SwitchPreference;
import com.android.settingslib.widget.TwoTargetSwitchPreference;
import com.google.android.apps.miphone.aiai.common.settings.ui.SettingsFragment;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PG */
/* renamed from: czx  reason: default package */
/* loaded from: classes.dex */
public final class czx extends ogp implements oft {
    final /* synthetic */ SettingsFragment a;
    final /* synthetic */ czy b;
    private final /* synthetic */ int c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public czx(SettingsFragment settingsFragment, czy czyVar, int i) {
        super(1);
        this.c = i;
        this.a = settingsFragment;
        this.b = czyVar;
    }

    @Override // defpackage.oft
    public final /* synthetic */ Object a(Object obj) {
        boolean z;
        if (this.c != 0) {
            Boolean bool = (Boolean) obj;
            ogo.b(bool);
            this.b.c(bool.booleanValue(), this.a);
            return ocn.a;
        }
        Boolean bool2 = (Boolean) obj;
        if (bool2 != null) {
            boolean z2 = false;
            if (bool2.booleanValue() && dor.v(this.a.u())) {
                z = false;
            } else {
                z = true;
            }
            czy czyVar = this.b;
            boolean z3 = !z;
            SwitchPreference switchPreference = czyVar.j;
            if (switchPreference != null) {
                if (!z && czyVar.d.e() && czyVar.d.c()) {
                    z2 = true;
                }
                switchPreference.j(z2);
                switchPreference.P(Boolean.valueOf(z2));
                switchPreference.F(z3);
                for (Preference preference : this.b.p) {
                    preference.F(z3);
                    if (preference instanceof TwoTargetSwitchPreference) {
                        ((TwoTargetSwitchPreference) preference).ac(z3);
                    }
                }
            } else {
                throw new IllegalArgumentException("Required value was null.");
            }
        }
        return ocn.a;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public czx(czy czyVar, SettingsFragment settingsFragment, int i) {
        super(1);
        this.c = i;
        this.b = czyVar;
        this.a = settingsFragment;
    }
}
