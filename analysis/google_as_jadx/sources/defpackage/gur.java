package defpackage;

import com.google.android.apps.miphone.aiai.common.settings.ui.SettingsFragment;
/* compiled from: PG */
/* renamed from: gur  reason: default package */
/* loaded from: classes.dex */
public final class gur extends ogp implements oft {
    final /* synthetic */ ggp a;
    private final /* synthetic */ int b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gur(ggp ggpVar, int i) {
        super(1);
        this.b = i;
        this.a = ggpVar;
    }

    @Override // defpackage.oft
    public final /* synthetic */ Object a(Object obj) {
        if (this.b != 0) {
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
