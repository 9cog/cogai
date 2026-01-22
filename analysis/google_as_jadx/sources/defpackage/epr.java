package defpackage;

import com.google.android.apps.miphone.aiai.captions.settingsui.settingsactivity.CaptionsSettingsActivity;
/* compiled from: PG */
/* renamed from: epr  reason: default package */
/* loaded from: classes.dex */
public final class epr implements of {
    @Override // defpackage.of
    public final /* bridge */ /* synthetic */ void a(Object obj) {
        int i = ((oe) obj).a;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i != 4) {
                            if (i != 5) {
                                return;
                            }
                            ((lpe) ((lpe) CaptionsSettingsActivity.p.h()).j("com/google/android/apps/miphone/aiai/captions/settingsui/settingsactivity/CaptionsSettingsActivity$1", "onPresentSurveyFailed", 788, "CaptionsSettingsActivity.java")).s("SettingActivity(): Present survey failed");
                            return;
                        }
                        ((lpe) ((lpe) CaptionsSettingsActivity.p.h()).j("com/google/android/apps/miphone/aiai/captions/settingsui/settingsactivity/CaptionsSettingsActivity$1", "onSurveyRequestFailed", 783, "CaptionsSettingsActivity.java")).s("SettingActivity(): Survey request");
                        return;
                    }
                    dor.t(true);
                    return;
                }
            } else {
                ((lpe) ((lpe) CaptionsSettingsActivity.p.f()).j("com/google/android/apps/miphone/aiai/captions/settingsui/settingsactivity/CaptionsSettingsActivity$1", "onSurveyFinished", 798, "CaptionsSettingsActivity.java")).s("SettingActivity(): Survey finished");
                return;
            }
        }
        dor.t(false);
    }
}
