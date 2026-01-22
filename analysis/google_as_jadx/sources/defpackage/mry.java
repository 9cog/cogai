package defpackage;

import com.google.android.libraries.barhopper.Barcode;
/* compiled from: PG */
/* renamed from: mry  reason: default package */
/* loaded from: classes.dex */
public enum mry implements mob {
    CAPTIONS_SETTINGS_ACTION_UNSPECIFIED(0),
    PROFANITY(1),
    SOUND_LABELS(2),
    VOLUME_CONTROL(3),
    CAPTION_CALLS(4),
    TYPE_RESPONSES_DURING_CALLS(5),
    VOICE_FOR_TYPED_RESPONSES(6),
    LEARN_MORE(7),
    EXPRESSIVE_EFFECTS(8),
    EMOTION_INTENSITY(9),
    SUGGEST_DETECTED_LANGUAGES(10),
    SUGGEST_DETECTED_LANGUAGES_DISMISSAL_COUNT(11);
    
    public final int m;

    mry(int i) {
        this.m = i;
    }

    public static mry b(int i) {
        switch (i) {
            case 0:
                return CAPTIONS_SETTINGS_ACTION_UNSPECIFIED;
            case 1:
                return PROFANITY;
            case 2:
                return SOUND_LABELS;
            case 3:
                return VOLUME_CONTROL;
            case 4:
                return CAPTION_CALLS;
            case Barcode.PRODUCT /* 5 */:
                return TYPE_RESPONSES_DURING_CALLS;
            case Barcode.SMS /* 6 */:
                return VOICE_FOR_TYPED_RESPONSES;
            case Barcode.TEXT /* 7 */:
                return LEARN_MORE;
            case 8:
                return EXPRESSIVE_EFFECTS;
            case Barcode.WIFI /* 9 */:
                return EMOTION_INTENSITY;
            case Barcode.GEO /* 10 */:
                return SUGGEST_DETECTED_LANGUAGES;
            case Barcode.CALENDAR_EVENT /* 11 */:
                return SUGGEST_DETECTED_LANGUAGES_DISMISSAL_COUNT;
            default:
                return null;
        }
    }

    @Override // defpackage.mob
    public final int a() {
        return this.m;
    }

    @Override // java.lang.Enum
    public final String toString() {
        return Integer.toString(this.m);
    }
}
