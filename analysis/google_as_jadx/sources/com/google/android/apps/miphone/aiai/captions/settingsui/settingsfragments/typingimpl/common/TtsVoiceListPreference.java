package com.google.android.apps.miphone.aiai.captions.settingsui.settingsfragments.typingimpl.common;

import android.content.Context;
import android.util.AttributeSet;
import androidx.preference.ListPreference;
import java.util.Locale;
/* compiled from: PG */
/* loaded from: classes.dex */
public class TtsVoiceListPreference extends ListPreference {
    public TtsVoiceListPreference(Context context) {
        super(context);
        ac();
    }

    private final void ac() {
        int size = dgm.n.size();
        CharSequence[] charSequenceArr = new CharSequence[size];
        CharSequence[] charSequenceArr2 = new CharSequence[size];
        for (int i = 0; i < size; i++) {
            dgm dgmVar = (dgm) dgm.n.get(i);
            Locale locale = Locale.US;
            Integer valueOf = Integer.valueOf(dgmVar.ordinal());
            String str = dgmVar.o;
            charSequenceArr[i] = String.format(locale, "Voice %d (%s)", valueOf, str.substring(str.length() - 3));
            charSequenceArr2[i] = dgmVar.name();
        }
        ((ListPreference) this).f = charSequenceArr;
        ((ListPreference) this).g = charSequenceArr2;
    }

    public TtsVoiceListPreference(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        ac();
    }

    public TtsVoiceListPreference(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        ac();
    }

    public TtsVoiceListPreference(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        ac();
    }
}
