package defpackage;

import android.content.Context;
import j$.util.Optional;
/* compiled from: PG */
/* renamed from: cpi  reason: default package */
/* loaded from: classes.dex */
public final class cpi implements cpe {
    private static final lph a = flc.a;
    private final Context b;
    private final Optional c;

    public cpi(Context context, Optional optional) {
        this.b = context;
        this.c = optional;
    }

    private final void b(String str) {
        if (!this.b.deleteSharedPreferences(str)) {
            ((lpe) ((lpe) a.h()).j("com/google/android/apps/miphone/aiai/captions/prefs/impl/CaptionsPrefsResetterImpl", "deletePreferencesFileByName", 42, "CaptionsPrefsResetterImpl.java")).v("CaptionsPrefsResetterImpl::clearPreferencesByName(), failed to delete %s", str);
        }
    }

    /* JADX WARN: Type inference failed for: r5v2, types: [cpe, java.lang.Object] */
    @Override // defpackage.cpe
    public final void a() {
        ((lpe) ((lpe) a.f()).j("com/google/android/apps/miphone/aiai/captions/prefs/impl/CaptionsPrefsResetterImpl", "clearPrefs", 32, "CaptionsPrefsResetterImpl.java")).s("CaptionsPrefsResetterImpl::clearPrefs()");
        b("LCPersistentProcessPreferences");
        b("LCNonPersistentProcessPreferences");
        b("Tap2CaptionsPreferences");
        b("captionsUserInterfaceSettings");
        this.c.isPresent();
        this.c.get().a();
    }
}
