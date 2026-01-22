package defpackage;

import com.google.android.libraries.barhopper.Barcode;
/* compiled from: PG */
/* renamed from: msv  reason: default package */
/* loaded from: classes.dex */
public enum msv implements mob {
    FEATURE_UNSPECIFIED(0),
    FEATURE_BIASING_PHRASES(1),
    FEATURE_LANG_ID(2),
    FEATURE_CAPITALIZATION(3),
    FEATURE_UNSPOKEN_PUNCTUATION(4),
    FEATURE_SPOKEN_PUNCTUATION(5),
    FEATURE_SPOKEN_EMOJI(6),
    FEATURE_WORD_CONFIDENCE(7),
    FEATURE_UTTERANCE_CONFIDENCE(8),
    FEATURE_WORD_TIMING(9),
    FEATURE_OFFENSIVE_WORD_MASKING(10),
    FEATURE_DIARIZATION(11),
    FEATURE_SPEAKER_TURNS(12),
    FEATURE_VOICE_MATCH(13),
    FEATURE_WORD_CONFIDENCE_V1(14),
    FEATURE_UTTERANCE_CONFIDENCE_V1(15),
    FEATURE_ENCODER(16);
    
    public final int r;

    msv(int i) {
        this.r = i;
    }

    public static msv b(int i) {
        switch (i) {
            case 0:
                return FEATURE_UNSPECIFIED;
            case 1:
                return FEATURE_BIASING_PHRASES;
            case 2:
                return FEATURE_LANG_ID;
            case 3:
                return FEATURE_CAPITALIZATION;
            case 4:
                return FEATURE_UNSPOKEN_PUNCTUATION;
            case Barcode.PRODUCT /* 5 */:
                return FEATURE_SPOKEN_PUNCTUATION;
            case Barcode.SMS /* 6 */:
                return FEATURE_SPOKEN_EMOJI;
            case Barcode.TEXT /* 7 */:
                return FEATURE_WORD_CONFIDENCE;
            case 8:
                return FEATURE_UTTERANCE_CONFIDENCE;
            case Barcode.WIFI /* 9 */:
                return FEATURE_WORD_TIMING;
            case Barcode.GEO /* 10 */:
                return FEATURE_OFFENSIVE_WORD_MASKING;
            case Barcode.CALENDAR_EVENT /* 11 */:
                return FEATURE_DIARIZATION;
            case Barcode.DRIVER_LICENSE /* 12 */:
                return FEATURE_SPEAKER_TURNS;
            case Barcode.BOARDING_PASS /* 13 */:
                return FEATURE_VOICE_MATCH;
            case 14:
                return FEATURE_WORD_CONFIDENCE_V1;
            case 15:
                return FEATURE_UTTERANCE_CONFIDENCE_V1;
            case 16:
                return FEATURE_ENCODER;
            default:
                return null;
        }
    }

    @Override // defpackage.mob
    public final int a() {
        return this.r;
    }

    @Override // java.lang.Enum
    public final String toString() {
        return Integer.toString(this.r);
    }
}
