package com.google.android.apps.miphone.aiai.translate.settings.settingsui.captions;

import android.os.Bundle;
import com.android.settingslib.widget.TopIntroPreference;
import com.google.android.as.R;
import j$.util.Optional;
/* compiled from: PG */
/* loaded from: classes.dex */
public class LiveCaptionLanguagePortalFragment extends guf {
    public Optional c;
    private TopIntroPreference d;

    /* JADX WARN: Type inference failed for: r3v8, types: [cji, java.lang.Object] */
    @Override // defpackage.aen
    public final void ax(Bundle bundle, String str) {
        int i;
        o(R.xml.pref_live_caption_fragment);
        this.d = (TopIntroPreference) a(N(R.string.key_pref_live_caption_intro));
        this.c.isPresent();
        boolean U = this.c.get().U();
        TopIntroPreference topIntroPreference = this.d;
        if (grx.a() == gvn.PHONE) {
            if (U) {
                i = R.string.live_caption_without_translation_intro;
            } else {
                i = R.string.live_caption_translation_intro;
            }
        } else if (U) {
            i = R.string.live_caption_without_translation_intro_for_device;
        } else {
            i = R.string.live_caption_translation_intro_for_device;
        }
        topIntroPreference.L(N(i));
    }
}
