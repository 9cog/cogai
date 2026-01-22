package defpackage;

import androidx.preference.SwitchPreference;
import com.google.android.apps.miphone.aiai.common.settings.ui.SettingsFragment;
/* compiled from: PG */
/* renamed from: czu  reason: default package */
/* loaded from: classes.dex */
public final class czu extends ogp implements oft {
    final /* synthetic */ czy a;
    private final /* synthetic */ int b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public czu(czy czyVar, int i) {
        super(1);
        this.b = i;
        this.a = czyVar;
    }

    @Override // defpackage.oft
    public final /* synthetic */ Object a(Object obj) {
        int i = this.b;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    dau dauVar = (dau) obj;
                    ogo.e(dauVar, "attacher");
                    dauVar.e(this.a.h);
                    return ocn.a;
                }
                dah dahVar = (dah) obj;
                ogo.e(dahVar, "attacher");
                dahVar.a(this.a.k);
                SwitchPreference switchPreference = this.a.i;
                if (switchPreference != null) {
                    switchPreference.M(false);
                    return ocn.a;
                }
                throw new IllegalArgumentException("Required value was null.");
            }
            SettingsFragment settingsFragment = (SettingsFragment) obj;
            ogo.e(settingsFragment, "fragment");
            this.a.b(settingsFragment);
            return ocn.a;
        }
        SettingsFragment settingsFragment2 = (SettingsFragment) obj;
        ogo.e(settingsFragment2, "fragment");
        this.a.b(settingsFragment2);
        return ocn.a;
    }
}
