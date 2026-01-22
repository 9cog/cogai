package defpackage;

import android.content.Context;
import com.google.android.as.R;
/* compiled from: PG */
/* renamed from: cpt  reason: default package */
/* loaded from: classes.dex */
public final class cpt implements cpe {
    private static final lph a = flc.a;
    private final Context b;
    private final ftc c;

    public cpt(Context context, ftc ftcVar) {
        this.b = context;
        this.c = ftcVar;
    }

    private final String b(int i) {
        return this.b.getResources().getString(i);
    }

    @Override // defpackage.cpe
    public final void a() {
        cps cpsVar = cpv.a;
        this.c.B(6, b(R.string.captions_settings_did_use_calls_key), false);
        this.c.B(6, b(R.string.captions_settings_enable_typed_input_for_calls_key), true);
        this.c.D(6, b(R.string.captions_settings_enable_for_calls_key), cpv.b);
        this.c.D(6, b(R.string.captions_last_confirmation_dialog_choice_type_key), cpv.d);
        this.c.D(6, b(R.string.captions_last_confirmation_dialog_choice_package_key), null);
        this.c.C(6, b(R.string.captions_last_confirmation_dialog_choice_time_key), 0L);
        ((lpe) ((lpe) a.f()).j("com/google/android/apps/miphone/aiai/captions/prefs/multiprocess/callimpl/CaptionsMultiProcessPreferencesResetterImpl", "clearPrefs", 70, "CaptionsMultiProcessPreferencesResetterImpl.java")).s("CaptionsMultiProcessPreferencesResetterImpl::clearPrefs(), completed");
    }
}
