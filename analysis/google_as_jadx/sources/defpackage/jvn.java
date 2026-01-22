package defpackage;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import android.os.Parcelable;
import j$.time.Duration;
import j$.util.DesugarCollections;
import j$.util.Optional;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Locale;
import java.util.Map;
/* compiled from: PG */
/* renamed from: jvn  reason: default package */
/* loaded from: classes.dex */
public final class jvn {
    private static final lob a = lob.m("com/google/android/libraries/speech/transcription/recognition/service/RecognitionServiceIntentParser");
    private static final Duration b = Duration.ofMinutes(5);
    private static final Duration c = Duration.ofSeconds(5);
    private static final Duration d = Duration.ofSeconds(10);
    private final Context e;
    private final ggp f;

    public jvn(Context context, ggp ggpVar) {
        this.e = context;
        this.f = ggpVar;
    }

    private static Duration c(Intent intent) {
        Duration ofMillis = Duration.ofMillis(intent.getIntExtra("android.speech.extras.SPEECH_INPUT_COMPLETE_SILENCE_LENGTH_MILLIS", 0));
        Duration duration = d;
        if (ofMillis.compareTo(duration) > 0) {
            ((lnz) ((lnz) a.g()).j("com/google/android/libraries/speech/transcription/recognition/service/RecognitionServiceIntentParser", "getInputCompleteSilenceLength", 367, "RecognitionServiceIntentParser.java")).u("EXTRA_SPEECH_INPUT_COMPLETE_SILENCE_LENGTH is too high (max is %d), capped to max seconds", duration.toSeconds());
            return duration;
        }
        return ofMillis;
    }

    private static Duration d(Intent intent) {
        Duration ofMillis = Duration.ofMillis(intent.getIntExtra("android.speech.extras.SPEECH_INPUT_MINIMUM_LENGTH_MILLIS", 0));
        if (ofMillis.compareTo(b) > 0) {
            ((lnz) ((lnz) a.g()).j("com/google/android/libraries/speech/transcription/recognition/service/RecognitionServiceIntentParser", "getMinSpeechLength", 353, "RecognitionServiceIntentParser.java")).s("EXTRA_SPEECH_INPUT_MINIMUM_LENGTH_MILLIS is too high, ignored");
            return Duration.ZERO;
        }
        return ofMillis;
    }

    private static String e(String str, String str2) {
        int length = str.length() - str2.length();
        if (length >= 0 && str.regionMatches(length, str2, 0, str2.length())) {
            return str.substring(0, length);
        }
        return str;
    }

    /* JADX WARN: Removed duplicated region for block: B:114:0x03e1  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x04fe  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x050b  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x0514  */
    /* JADX WARN: Removed duplicated region for block: B:170:0x054b  */
    /* JADX WARN: Removed duplicated region for block: B:186:0x05c0  */
    /* JADX WARN: Removed duplicated region for block: B:205:0x063c  */
    /* JADX WARN: Removed duplicated region for block: B:212:0x065c  */
    /* JADX WARN: Removed duplicated region for block: B:215:0x0669  */
    /* JADX WARN: Removed duplicated region for block: B:218:0x0682  */
    /* JADX WARN: Removed duplicated region for block: B:222:0x06b9 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:226:0x06d9  */
    /* JADX WARN: Removed duplicated region for block: B:232:0x06fe  */
    /* JADX WARN: Removed duplicated region for block: B:276:0x0809  */
    /* JADX WARN: Removed duplicated region for block: B:279:0x0821  */
    /* JADX WARN: Removed duplicated region for block: B:286:0x0869  */
    /* JADX WARN: Removed duplicated region for block: B:287:0x086c  */
    /* JADX WARN: Removed duplicated region for block: B:290:0x0880 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:297:0x08c6  */
    /* JADX WARN: Removed duplicated region for block: B:302:0x08dd  */
    /* JADX WARN: Removed duplicated region for block: B:303:0x08e0  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0265  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0291  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x02ad  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x02b0  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x02e8  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x02fc  */
    /* JADX WARN: Type inference failed for: r0v124, types: [java.lang.Object, hdy] */
    /* JADX WARN: Type inference failed for: r0v195, types: [java.lang.Object, hdy] */
    /* JADX WARN: Type inference failed for: r12v3, types: [java.lang.Object, hdy] */
    /* JADX WARN: Type inference failed for: r1v9, types: [java.lang.Object, hdy] */
    /* JADX WARN: Type inference failed for: r6v2, types: [java.lang.Object, hdy] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final jus a(Intent intent, int i, boolean z) {
        int i2;
        boolean booleanExtra;
        lgq lgqVar;
        boolean booleanExtra2;
        boolean booleanExtra3;
        boolean booleanExtra4;
        myy myyVar;
        Optional ofNullable;
        Optional empty;
        String str;
        char c2;
        Optional a2;
        Optional b2;
        lob lobVar;
        String str2;
        boolean booleanExtra5;
        boolean z2;
        String str3;
        boolean z3;
        Optional empty2;
        String[] stringArrayExtra;
        lgq lgqVar2;
        String ax;
        boolean z4;
        int i3;
        jut a3;
        String str4;
        Map unmodifiableMap;
        mxu mxuVar;
        char c3;
        boolean d2 = jtd.d(intent);
        String b3 = b(intent, i);
        int millis = (int) c.toMillis();
        jus jusVar = new jus(null);
        jusVar.n(1);
        jusVar.m("");
        int i4 = lgq.d;
        jusVar.b(lmc.a);
        jusVar.z("");
        jusVar.s("");
        jusVar.m = 1;
        Optional empty3 = Optional.empty();
        if (empty3 != null) {
            jusVar.a = empty3;
            jusVar.c(mxu.UNKNOWN);
            jusVar.n = 3;
            jusVar.t(false);
            jusVar.j(false);
            jusVar.o(0);
            jusVar.y(0);
            jusVar.d(Optional.empty());
            jusVar.l = (short) (jusVar.l | 32);
            jusVar.p(false);
            jusVar.v(false);
            jusVar.u(true);
            jusVar.h(Optional.empty());
            jusVar.k(false);
            jusVar.r(false);
            jusVar.f(Optional.empty());
            jusVar.d = "";
            jusVar.e(lmc.a);
            jusVar.g(false);
            jusVar.l(Optional.empty());
            jusVar.q(Optional.empty());
            Optional empty4 = Optional.empty();
            if (empty4 != null) {
                jusVar.e = empty4;
                jusVar.x(false);
                jusVar.w(false);
                Optional empty5 = Optional.empty();
                if (empty5 != null) {
                    jusVar.f = empty5;
                    Optional empty6 = Optional.empty();
                    if (empty6 != null) {
                        jusVar.h = empty6;
                        Optional empty7 = Optional.empty();
                        if (empty7 != null) {
                            jusVar.g = empty7;
                            lgq lgqVar3 = lmc.a;
                            if (lgqVar3 != null) {
                                jusVar.i = lgqVar3;
                                jusVar.i(false);
                                jusVar.j = "";
                                Optional empty8 = Optional.empty();
                                if (empty8 != null) {
                                    jusVar.k = empty8;
                                    jusVar.l = (short) (jusVar.l | 16384);
                                    int intExtra = intent.getIntExtra("android.speech.extra.MAX_RESULTS", 1);
                                    if (intExtra <= 0) {
                                        ((lnz) ((lnz) jtd.a.g()).j("com/google/android/libraries/speech/transcription/recognition/IntentParsingUtil", "getRequestedMaxResultsOrOne", 241, "IntentParsingUtil.java")).t("Unsupported EXTRA_MAX_RESULTS %d", intExtra);
                                        intExtra = 1;
                                    }
                                    jusVar.n(intExtra);
                                    git gitVar = (git) this.f.a.f();
                                    String stringExtra = intent.getStringExtra("android.speech.extra.LANGUAGE");
                                    if (stringExtra == null) {
                                        stringExtra = "";
                                    }
                                    ((lnz) ((lnz) jtd.a.f()).j("com/google/android/libraries/speech/transcription/recognition/IntentParsingUtil", "getRequestedLanguageOrSystemDefault", 136, "IntentParsingUtil.java")).v("enableLocaleValidation: %s", false);
                                    if (hgz.ay(stringExtra)) {
                                        stringExtra = Locale.getDefault().toLanguageTag();
                                        ((lnz) ((lnz) jtd.a.f()).j("com/google/android/libraries/speech/transcription/recognition/IntentParsingUtil", "getRequestedLanguageOrSystemDefault", 150, "IntentParsingUtil.java")).v("Using Locale.getDefault() for recognition: %s", stringExtra);
                                    } else {
                                        ((lnz) ((lnz) jtd.a.f()).j("com/google/android/libraries/speech/transcription/recognition/IntentParsingUtil", "getRequestedLanguageOrSystemDefault", 153, "IntentParsingUtil.java")).v("Using language specified in RecognizerIntent: %s", stringExtra);
                                    }
                                    jusVar.m(stringExtra);
                                    jusVar.z(b3);
                                    jusVar.s(b3);
                                    jusVar.m = 3;
                                    if (d2) {
                                        i2 = 2;
                                    } else {
                                        i2 = 3;
                                    }
                                    jusVar.n = i2;
                                    jusVar.t(d2);
                                    jusVar.y(millis);
                                    jusVar.j(intent.getBooleanExtra("android.speech.extra.PARTIAL_RESULTS", false));
                                    jusVar.v(false);
                                    int i5 = us.a;
                                    if (intent.hasExtra("android.speech.extra.MASK_OFFENSIVE_WORDS")) {
                                        booleanExtra = intent.getBooleanExtra("android.speech.extra.MASK_OFFENSIVE_WORDS", true);
                                    } else {
                                        booleanExtra = intent.getBooleanExtra("com.google.recognition.extra.MASK_OFFENSIVE_WORDS", true);
                                    }
                                    jusVar.u(booleanExtra);
                                    jusVar.r(false);
                                    if (!intent.hasExtra("android.speech.extra.BIASING_STRINGS")) {
                                        lgqVar = lmc.a;
                                    } else {
                                        ArrayList<String> stringArrayListExtra = intent.getStringArrayListExtra("android.speech.extra.BIASING_STRINGS");
                                        if (stringArrayListExtra != null && !stringArrayListExtra.isEmpty()) {
                                            lgqVar = lgq.j(stringArrayListExtra);
                                        } else {
                                            ((lnz) ((lnz) jtd.a.g()).j("com/google/android/libraries/speech/transcription/recognition/IntentParsingUtil", "getBiasingStrings", 521, "IntentParsingUtil.java")).s("No valid strings passed to EXTRA_BIASING_STRINGS; ignoring it");
                                            lgqVar = lmc.a;
                                        }
                                    }
                                    jusVar.e(lgqVar);
                                    if (intent.hasExtra("android.speech.extra.ENABLE_BIASING_DEVICE_CONTEXT")) {
                                        if (!jtd.d(intent)) {
                                            ((lnz) ((lnz) jtd.a.g()).j("com/google/android/libraries/speech/transcription/recognition/IntentParsingUtil", "getEnableBiasingDeviceContext", 533, "IntentParsingUtil.java")).s("EXTRA_ENABLE_BIASING_DEVICE_CONTEXT can't be used when EXTRA_PREFER_OFFLINE is false");
                                        } else {
                                            booleanExtra2 = intent.getBooleanExtra("android.speech.extra.ENABLE_BIASING_DEVICE_CONTEXT", false);
                                            jusVar.g(booleanExtra2);
                                            booleanExtra3 = intent.getBooleanExtra("android.speech.extra.REQUEST_WORD_TIMING", false);
                                            if (!jtd.d(intent) && booleanExtra3) {
                                                ((lnz) ((lnz) jtd.a.g()).j("com/google/android/libraries/speech/transcription/recognition/IntentParsingUtil", "getRequestWordTiming", 605, "IntentParsingUtil.java")).s("Word timing is not supported when EXTRA_PREFER_OFFLINE is false");
                                                booleanExtra3 = false;
                                            }
                                            jusVar.x(booleanExtra3);
                                            booleanExtra4 = intent.getBooleanExtra("android.speech.extra.REQUEST_WORD_CONFIDENCE", false);
                                            if (!jtd.d(intent) && booleanExtra4) {
                                                ((lnz) ((lnz) jtd.a.g()).j("com/google/android/libraries/speech/transcription/recognition/IntentParsingUtil", "getRequestWordConfidence", 619, "IntentParsingUtil.java")).s("Word confidence is not supported when EXTRA_PREFER_OFFLINE is false");
                                                booleanExtra4 = false;
                                            }
                                            jusVar.w(booleanExtra4);
                                            if (!intent.hasExtra("android.speech.extra.ENABLE_FORMATTING")) {
                                                String stringExtra2 = intent.getStringExtra("android.speech.extra.ENABLE_FORMATTING");
                                                if (stringExtra2 != null) {
                                                    int hashCode = stringExtra2.hashCode();
                                                    if (hashCode != -46576386) {
                                                        if (hashCode == 651215103 && stringExtra2.equals("quality")) {
                                                            c3 = 0;
                                                            if (c3 == 0) {
                                                                if (c3 != 1) {
                                                                    ((lnz) ((lnz) jtd.a.g()).j("com/google/android/libraries/speech/transcription/recognition/IntentParsingUtil", "getFormattingOptimization", 458, "IntentParsingUtil.java")).s("Wrong value passed to EXTRA_ENABLE_FORMATTING; ignoring it");
                                                                } else {
                                                                    myyVar = myy.OPTIMIZE_LATENCY;
                                                                }
                                                            } else {
                                                                myyVar = myy.DEFAULT_OPTIMIZE_QUALITY;
                                                            }
                                                        }
                                                        c3 = 65535;
                                                        if (c3 == 0) {
                                                        }
                                                    } else {
                                                        if (stringExtra2.equals("latency")) {
                                                            c3 = 1;
                                                            if (c3 == 0) {
                                                            }
                                                        }
                                                        c3 = 65535;
                                                        if (c3 == 0) {
                                                        }
                                                    }
                                                }
                                                myyVar = null;
                                            } else {
                                                if (intent.getBooleanExtra("com.google.recognition.extra.ENABLE_TEXT_FORMATTING", false)) {
                                                    myyVar = myy.DEFAULT_OPTIMIZE_QUALITY;
                                                }
                                                myyVar = null;
                                            }
                                            if (jtd.d(intent) && myyVar != null) {
                                                ((lnz) ((lnz) jtd.a.g()).j("com/google/android/libraries/speech/transcription/recognition/IntentParsingUtil", "getFormattingOptimization", 471, "IntentParsingUtil.java")).s("EXTRA_ENABLE_FORMATTING can't be used when EXTRA_PREFER_OFFLINE is false");
                                                ofNullable = Optional.empty();
                                            } else {
                                                ofNullable = Optional.ofNullable(myyVar);
                                            }
                                            if (ofNullable.isPresent()) {
                                                jusVar.h(ofNullable);
                                                jusVar.k(intent.getBooleanExtra("android.speech.extra.HIDE_PARTIAL_TRAILING_PUNCTUATION", false));
                                            }
                                            if (!intent.hasExtra("android.speech.extra.AUDIO_SOURCE")) {
                                                jsw a4 = jsx.a();
                                                Parcelable parcelableExtra = intent.getParcelableExtra("android.speech.extra.AUDIO_SOURCE");
                                                if (!(parcelableExtra instanceof ParcelFileDescriptor)) {
                                                    ((lnz) ((lnz) jtd.a.g()).j("com/google/android/libraries/speech/transcription/recognition/IntentParsingUtil", "getPublicAudioSourceParams", 324, "IntentParsingUtil.java")).s("No valid audio source passed to EXTRA_AUDIO_SOURCE; ignoring audio source");
                                                    empty = Optional.empty();
                                                } else {
                                                    try {
                                                        a4.e(Optional.of(((ParcelFileDescriptor) parcelableExtra).dup()));
                                                        int intExtra2 = intent.getIntExtra("android.speech.extra.AUDIO_SOURCE_CHANNEL_COUNT", 1);
                                                        if (intExtra2 > 0 && intExtra2 <= 2) {
                                                            a4.c(intExtra2);
                                                            int intExtra3 = intent.getIntExtra("android.speech.extra.AUDIO_SOURCE_ENCODING", 2);
                                                            if (intExtra3 <= 0) {
                                                                ((lnz) ((lnz) jtd.a.g()).j("com/google/android/libraries/speech/transcription/recognition/IntentParsingUtil", "getPublicAudioSourceParams", 356, "IntentParsingUtil.java")).s("Invalid value passed to EXTRA_AUDIO_SOURCE_ENCODING; value must come from AudioFormat; ignoring audio source");
                                                                empty = Optional.empty();
                                                            } else {
                                                                a4.d(intExtra3);
                                                                int intExtra4 = intent.getIntExtra("android.speech.extra.AUDIO_SOURCE_SAMPLING_RATE", 16000);
                                                                if (intExtra4 <= 0) {
                                                                    ((lnz) ((lnz) jtd.a.g()).j("com/google/android/libraries/speech/transcription/recognition/IntentParsingUtil", "getPublicAudioSourceParams", 368, "IntentParsingUtil.java")).s("Invalid value passed to EXTRA_AUDIO_SOURCE_SAMPLING_RATE; ignoring audio source");
                                                                    empty = Optional.empty();
                                                                } else {
                                                                    a4.g(intExtra4);
                                                                    a4.f(!intent.getBooleanExtra("com.google.recognition.extra.EXTRA_AUDIO_SOURCE_NON_MIC", false));
                                                                    empty = Optional.of(a4.a());
                                                                }
                                                            }
                                                        } else {
                                                            ((lnz) ((lnz) jtd.a.g()).j("com/google/android/libraries/speech/transcription/recognition/IntentParsingUtil", "getPublicAudioSourceParams", 343, "IntentParsingUtil.java")).t("EXTRA_AUDIO_SOURCE_CHANNEL_COUNT must be 1 or 2; passed value is %d; ignoring audio source", intExtra2);
                                                            empty = Optional.empty();
                                                        }
                                                    } catch (IOException e) {
                                                        ((lnz) ((lnz) ((lnz) jtd.a.g()).i(e)).j("com/google/android/libraries/speech/transcription/recognition/IntentParsingUtil", "getPublicAudioSourceParams", 334, "IntentParsingUtil.java")).s("Failed to dup the ParcelFileDescriptor.");
                                                        empty = Optional.empty();
                                                    }
                                                }
                                            } else if (!intent.hasExtra("com.google.recognition.extra.AUDIO_SOURCE")) {
                                                empty = Optional.empty();
                                            } else {
                                                jsw a5 = jsx.a();
                                                Parcelable parcelableExtra2 = intent.getParcelableExtra("com.google.recognition.extra.AUDIO_SOURCE");
                                                if (parcelableExtra2 == null) {
                                                    empty = Optional.empty();
                                                } else {
                                                    if (parcelableExtra2 instanceof Uri) {
                                                        ((lnz) ((lnz) jtd.a.f()).j("com/google/android/libraries/speech/transcription/recognition/IntentParsingUtil", "getAudioSourceParams", 263, "IntentParsingUtil.java")).s("Audio source is passed in format of URI");
                                                        Uri uri = (Uri) parcelableExtra2;
                                                        if (a.m(uri, Uri.EMPTY)) {
                                                            empty = Optional.empty();
                                                        } else {
                                                            a5.h(Optional.of(uri));
                                                        }
                                                    } else if (parcelableExtra2 instanceof ParcelFileDescriptor) {
                                                        ((lnz) ((lnz) jtd.a.f()).j("com/google/android/libraries/speech/transcription/recognition/IntentParsingUtil", "getAudioSourceParams", 270, "IntentParsingUtil.java")).s("Audio source is passed in format of ParcelFileDescriptor");
                                                        try {
                                                            a5.e(Optional.of(((ParcelFileDescriptor) parcelableExtra2).dup()));
                                                        } catch (IOException e2) {
                                                            ((lnz) ((lnz) ((lnz) jtd.a.g()).i(e2)).j("com/google/android/libraries/speech/transcription/recognition/IntentParsingUtil", "getAudioSourceParams", 277, "IntentParsingUtil.java")).s("Failed to dup the ParcelFileDescriptor.");
                                                            empty = Optional.empty();
                                                        }
                                                    } else {
                                                        ((lnz) ((lnz) jtd.a.g()).j("com/google/android/libraries/speech/transcription/recognition/IntentParsingUtil", "getAudioSourceParams", 281, "IntentParsingUtil.java")).s("Audio source is passed in wrong format. Formats accepted are URI And ParcelFileDescriptor.");
                                                        empty = Optional.empty();
                                                    }
                                                    int intExtra5 = intent.getIntExtra("com.google.recognition.extra.AUDIO_SOURCE_CHANNEL_COUNT", 1);
                                                    if (intExtra5 > 0 && intExtra5 <= 2) {
                                                        a5.c(intExtra5);
                                                        int intExtra6 = intent.getIntExtra("com.google.recognition.extra.AUDIO_SOURCE_SAMPLING_RATE", 16000);
                                                        if (intExtra6 <= 0) {
                                                            ((lnz) ((lnz) jtd.a.g()).j("com/google/android/libraries/speech/transcription/recognition/IntentParsingUtil", "getAudioSourceParams", 304, "IntentParsingUtil.java")).s("Invalid value passed to EXTRA_AUDIO_SOURCE_SAMPLING_RATE; ignoring audio source");
                                                            empty = Optional.empty();
                                                        } else {
                                                            a5.g(intExtra6);
                                                            a5.f(!intent.getBooleanExtra("com.google.recognition.extra.EXTRA_AUDIO_SOURCE_NON_MIC", false));
                                                            empty = Optional.of(a5.a());
                                                        }
                                                    } else {
                                                        ((lnz) ((lnz) jtd.a.g()).j("com/google/android/libraries/speech/transcription/recognition/IntentParsingUtil", "getAudioSourceParams", 292, "IntentParsingUtil.java")).t("EXTRA_AUDIO_SOURCE_CHANNEL_COUNT must be 1 or 2; passed value is %d", intExtra5);
                                                        empty = Optional.empty();
                                                    }
                                                }
                                            }
                                            if (empty.isPresent()) {
                                                jusVar.d(empty);
                                            }
                                            String c4 = jtd.c(intent);
                                            if (!z) {
                                                if (c4 != null) {
                                                    jusVar.p(true);
                                                }
                                            } else {
                                                if (c4 == null) {
                                                    str = "com/google/android/libraries/speech/transcription/recognition/IntentParsingUtil";
                                                    Duration d3 = d(intent);
                                                    if (!d3.isNegative() && !d3.isZero()) {
                                                        jusVar.o((int) d3.toMillis());
                                                        jusVar.y(0);
                                                        jusVar.p(true);
                                                    } else {
                                                        Duration c5 = c(intent);
                                                        if (!c5.isNegative() && !c5.isZero()) {
                                                            jusVar.y((int) c5.toMillis());
                                                            jusVar.p(true);
                                                        } else if (jusVar.b.isPresent()) {
                                                            jusVar.y(0);
                                                            jusVar.p(true);
                                                        }
                                                    }
                                                } else {
                                                    int hashCode2 = c4.hashCode();
                                                    if (hashCode2 != -733110353) {
                                                        if (hashCode2 != -604887686) {
                                                            if (hashCode2 == -496591057 && c4.equals("android.speech.extras.SPEECH_INPUT_COMPLETE_SILENCE_LENGTH_MILLIS")) {
                                                                c2 = 2;
                                                                if (c2 != 0) {
                                                                    str = "com/google/android/libraries/speech/transcription/recognition/IntentParsingUtil";
                                                                    if (jusVar.b.isPresent()) {
                                                                        jusVar.y(0);
                                                                        jusVar.p(true);
                                                                    } else {
                                                                        ((lnz) ((lnz) a.g()).j("com/google/android/libraries/speech/transcription/recognition/service/RecognitionServiceIntentParser", "maybeEnableSegmentedSession", 309, "RecognitionServiceIntentParser.java")).s("EXTRA_AUDIO_SOURCE is not set correctly; ignoring EXTRA_SEGMENTED_SESSION");
                                                                    }
                                                                } else if (c2 == 1) {
                                                                    str = "com/google/android/libraries/speech/transcription/recognition/IntentParsingUtil";
                                                                    Duration d4 = d(intent);
                                                                    if (!d4.isNegative() && !d4.isZero()) {
                                                                        jusVar.o((int) d4.toMillis());
                                                                        jusVar.y(0);
                                                                        jusVar.p(true);
                                                                    } else {
                                                                        ((lnz) ((lnz) a.g()).j("com/google/android/libraries/speech/transcription/recognition/service/RecognitionServiceIntentParser", "maybeEnableSegmentedSession", 323, "RecognitionServiceIntentParser.java")).s("EXTRA_SPEECH_INPUT_MINIMUM_LENGTH_MILLIS is not set with positive value; ignoring EXTRA_SEGMENTED_SESSION");
                                                                    }
                                                                } else if (c2 == 2) {
                                                                    Duration c6 = c(intent);
                                                                    if (c6.isNegative() || c6.isZero()) {
                                                                        str = "com/google/android/libraries/speech/transcription/recognition/IntentParsingUtil";
                                                                        ((lnz) ((lnz) a.g()).j("com/google/android/libraries/speech/transcription/recognition/service/RecognitionServiceIntentParser", "maybeEnableSegmentedSession", 337, "RecognitionServiceIntentParser.java")).s("EXTRA_SPEECH_INPUT_COMPLETE_SILENCE_LENGTH_MILLIS is not set with positive value; ignoring EXTRA_SEGMENTED_SESSION");
                                                                    } else {
                                                                        str = "com/google/android/libraries/speech/transcription/recognition/IntentParsingUtil";
                                                                        jusVar.y((int) c6.toMillis());
                                                                        jusVar.p(true);
                                                                    }
                                                                }
                                                            }
                                                            c2 = 65535;
                                                            if (c2 != 0) {
                                                            }
                                                        } else {
                                                            if (c4.equals("android.speech.extras.SPEECH_INPUT_MINIMUM_LENGTH_MILLIS")) {
                                                                c2 = 1;
                                                                if (c2 != 0) {
                                                                }
                                                            }
                                                            c2 = 65535;
                                                            if (c2 != 0) {
                                                            }
                                                        }
                                                    } else {
                                                        if (c4.equals("android.speech.extra.AUDIO_SOURCE")) {
                                                            c2 = 0;
                                                            if (c2 != 0) {
                                                            }
                                                        }
                                                        c2 = 65535;
                                                        if (c2 != 0) {
                                                        }
                                                    }
                                                }
                                                if (intent.hasExtra("android.speech.extra.ENABLE_LANGUAGE_DETECTION") && !intent.hasExtra("android.speech.extra.ENABLE_LANGUAGE_SWITCH")) {
                                                    a2 = jtd.a(intent, "android.speech.extras.ENABLE_LANG_ID", "android.speech.extras.LANG_ID_ALLOWED_LANGUAGES");
                                                } else {
                                                    a2 = jtd.a(intent, "android.speech.extra.ENABLE_LANGUAGE_DETECTION", "android.speech.extra.LANGUAGE_DETECTION_ALLOWED_LANGUAGES");
                                                }
                                                if (a2.isPresent()) {
                                                    jusVar.l(a2);
                                                }
                                                b2 = jtd.b(intent);
                                                if (b2.isPresent()) {
                                                    jusVar.q(b2);
                                                }
                                                if (!lhz.G(((git) this.f.a.f()).f).contains(b3) || b3.equals(this.e.getPackageName())) {
                                                    lobVar = a;
                                                    ((lnz) ((lnz) lobVar.f()).j("com/google/android/libraries/speech/transcription/recognition/service/RecognitionServiceIntentParser", "enableFirstPartyAppFeatures", 218, "RecognitionServiceIntentParser.java")).s("#enableFirstPartyAppFeatures");
                                                    jut a6 = jusVar.a();
                                                    str2 = a6.b;
                                                    boolean z5 = a6.v;
                                                    booleanExtra5 = intent.getBooleanExtra("com.google.recognition.extra.REQUEST_SODA_EVENTS", false);
                                                    if (!jtd.d(intent) && booleanExtra5) {
                                                        ((lnz) ((lnz) lobVar.g()).j("com/google/android/libraries/speech/transcription/recognition/service/RecognitionServiceIntentParser", "getRequestSodaEvent", 246, "RecognitionServiceIntentParser.java")).s("EXTRA_REQUEST_SODA_EVENTS can't be used when EXTRA_PREFER_OFFLINE is false");
                                                        booleanExtra5 = false;
                                                    }
                                                    if (!"com.google.android.apps.recorder".equals(str2) && ((git) this.f.a.f()).l) {
                                                        z2 = true;
                                                    } else {
                                                        z2 = false;
                                                    }
                                                    boolean z6 = ((git) this.f.a.f()).y;
                                                    if (intent.hasExtra("com.google.recognition.extra.REQUEST_DIARIZATION") || intent.getByteArrayExtra("com.google.recognition.extra.REQUEST_DIARIZATION") == null) {
                                                        str3 = "";
                                                        z3 = true;
                                                        empty2 = Optional.empty();
                                                    } else if (!jtd.d(intent)) {
                                                        ((lnz) ((lnz) jtd.a.g()).j(str, "getDiarizationConfig", 390, "IntentParsingUtil.java")).s("EXTRA_REQUEST_DIARIZATION can't be used when EXTRA_PREFER_OFFLINE is false");
                                                        empty2 = Optional.empty();
                                                        str3 = "";
                                                        z3 = true;
                                                    } else {
                                                        try {
                                                            byte[] byteArrayExtra = intent.getByteArrayExtra("com.google.recognition.extra.REQUEST_DIARIZATION");
                                                            hgz.at(byteArrayExtra);
                                                            myq myqVar = (myq) mnz.parseFrom(myq.a, byteArrayExtra, mnl.a());
                                                            mns createBuilder = mym.a.createBuilder();
                                                            if (!createBuilder.b.isMutable()) {
                                                                createBuilder.o();
                                                            }
                                                            mym mymVar = (mym) createBuilder.b;
                                                            str3 = "";
                                                            try {
                                                                mymVar.c |= 2;
                                                                mymVar.e = z6;
                                                                if (z2) {
                                                                    if (true != intent.getBooleanExtra("com.google.recognition.extra.RESUME_RECOGNITION", false)) {
                                                                        i3 = 2;
                                                                    } else {
                                                                        i3 = 3;
                                                                    }
                                                                    if (!createBuilder.b.isMutable()) {
                                                                        createBuilder.o();
                                                                    }
                                                                    mym mymVar2 = (mym) createBuilder.b;
                                                                    mymVar2.d = i3 - 1;
                                                                    z3 = true;
                                                                    try {
                                                                        mymVar2.c |= 1;
                                                                    } catch (mor e3) {
                                                                        e = e3;
                                                                        ((lnz) ((lnz) ((lnz) jtd.a.g()).i(e)).j(str, "getDiarizationConfig", 431, "IntentParsingUtil.java")).s("Failed to parse diarization config from intent.");
                                                                        empty2 = Optional.empty();
                                                                        if (empty2.isPresent()) {
                                                                        }
                                                                        jusVar.v(booleanExtra5);
                                                                        jusVar.r(intent.getBooleanExtra("com.google.recognition.extra.MUTE_AUDIO_BEEPS", false));
                                                                        stringArrayExtra = intent.getStringArrayExtra("com.google.recognition.extra.ADDITIONAL_LANGUAGES");
                                                                        if (stringArrayExtra == null) {
                                                                        }
                                                                        ((lnz) ((lnz) jtd.a.f()).j(str, "getAdditionalRequestedLanguagesOrEmpty", 224, "IntentParsingUtil.java")).s("No additional languages specified in RecognizerIntent");
                                                                        lgqVar2 = lmc.a;
                                                                        jusVar.b(lgqVar2);
                                                                        if (!intent.hasExtra("android.speech.extra.LANGUAGE_MODEL")) {
                                                                        }
                                                                        jusVar.d = ax;
                                                                        if (!str2.equals("com.google.android.as")) {
                                                                        }
                                                                        z4 = false;
                                                                        jusVar.i(z4);
                                                                        a3 = jusVar.a();
                                                                        ggp ggpVar = this.f;
                                                                        str4 = a3.b;
                                                                        unmodifiableMap = DesugarCollections.unmodifiableMap(new mon(((git) ggpVar.a.f()).g.b, jpv.c));
                                                                        if (!unmodifiableMap.containsKey(str4)) {
                                                                        }
                                                                        if (a3.q.equals("smart_dictation")) {
                                                                        }
                                                                        jusVar.c(mxuVar);
                                                                        return jusVar;
                                                                    }
                                                                } else {
                                                                    z3 = true;
                                                                }
                                                                if ((myqVar.b & 16) == 0) {
                                                                    mnu mnuVar = (mnu) myqVar.toBuilder();
                                                                    if (!mnuVar.b.isMutable()) {
                                                                        mnuVar.o();
                                                                    }
                                                                    myq myqVar2 = (myq) mnuVar.b;
                                                                    myqVar2.d = 2;
                                                                    myqVar2.b |= 16;
                                                                    myqVar = (myq) mnuVar.m();
                                                                }
                                                                mnu mnuVar2 = (mnu) myqVar.toBuilder();
                                                                mnuVar2.as(mym.b, (mym) createBuilder.m());
                                                                empty2 = Optional.of((myq) mnuVar2.m());
                                                            } catch (mor e4) {
                                                                e = e4;
                                                                z3 = true;
                                                                ((lnz) ((lnz) ((lnz) jtd.a.g()).i(e)).j(str, "getDiarizationConfig", 431, "IntentParsingUtil.java")).s("Failed to parse diarization config from intent.");
                                                                empty2 = Optional.empty();
                                                                if (empty2.isPresent()) {
                                                                }
                                                                jusVar.v(booleanExtra5);
                                                                jusVar.r(intent.getBooleanExtra("com.google.recognition.extra.MUTE_AUDIO_BEEPS", false));
                                                                stringArrayExtra = intent.getStringArrayExtra("com.google.recognition.extra.ADDITIONAL_LANGUAGES");
                                                                if (stringArrayExtra == null) {
                                                                }
                                                                ((lnz) ((lnz) jtd.a.f()).j(str, "getAdditionalRequestedLanguagesOrEmpty", 224, "IntentParsingUtil.java")).s("No additional languages specified in RecognizerIntent");
                                                                lgqVar2 = lmc.a;
                                                                jusVar.b(lgqVar2);
                                                                if (!intent.hasExtra("android.speech.extra.LANGUAGE_MODEL")) {
                                                                }
                                                                jusVar.d = ax;
                                                                if (!str2.equals("com.google.android.as")) {
                                                                }
                                                                z4 = false;
                                                                jusVar.i(z4);
                                                                a3 = jusVar.a();
                                                                ggp ggpVar2 = this.f;
                                                                str4 = a3.b;
                                                                unmodifiableMap = DesugarCollections.unmodifiableMap(new mon(((git) ggpVar2.a.f()).g.b, jpv.c));
                                                                if (!unmodifiableMap.containsKey(str4)) {
                                                                }
                                                                if (a3.q.equals("smart_dictation")) {
                                                                }
                                                                jusVar.c(mxuVar);
                                                                return jusVar;
                                                            }
                                                        } catch (mor e5) {
                                                            e = e5;
                                                            str3 = "";
                                                        }
                                                    }
                                                    if (empty2.isPresent()) {
                                                        jusVar.f(empty2);
                                                    }
                                                    jusVar.v(booleanExtra5);
                                                    jusVar.r(intent.getBooleanExtra("com.google.recognition.extra.MUTE_AUDIO_BEEPS", false));
                                                    stringArrayExtra = intent.getStringArrayExtra("com.google.recognition.extra.ADDITIONAL_LANGUAGES");
                                                    if (stringArrayExtra == null && stringArrayExtra.length != 0) {
                                                        ((lnz) ((lnz) jtd.a.f()).j(str, "getAdditionalRequestedLanguagesOrEmpty", 227, "IntentParsingUtil.java")).v("Using additional languages specified in RecognizerIntent: %s", Arrays.toString(stringArrayExtra));
                                                        lgqVar2 = lgq.l(stringArrayExtra);
                                                    } else {
                                                        ((lnz) ((lnz) jtd.a.f()).j(str, "getAdditionalRequestedLanguagesOrEmpty", 224, "IntentParsingUtil.java")).s("No additional languages specified in RecognizerIntent");
                                                        lgqVar2 = lmc.a;
                                                    }
                                                    jusVar.b(lgqVar2);
                                                    if (!intent.hasExtra("android.speech.extra.LANGUAGE_MODEL")) {
                                                        ax = str3;
                                                    } else {
                                                        ax = hgz.ax(intent.getStringExtra("android.speech.extra.LANGUAGE_MODEL"));
                                                    }
                                                    jusVar.d = ax;
                                                    if (!str2.equals("com.google.android.as") && z5 && booleanExtra5) {
                                                        ((lnz) ((lnz) a.f()).j("com/google/android/libraries/speech/transcription/recognition/service/RecognitionServiceIntentParser", "getEnablePartialAlignments", 379, "RecognitionServiceIntentParser.java")).s("Enabling partial word alignments.");
                                                        z4 = z3;
                                                    } else {
                                                        z4 = false;
                                                    }
                                                    jusVar.i(z4);
                                                }
                                                a3 = jusVar.a();
                                                ggp ggpVar22 = this.f;
                                                str4 = a3.b;
                                                unmodifiableMap = DesugarCollections.unmodifiableMap(new mon(((git) ggpVar22.a.f()).g.b, jpv.c));
                                                if (!unmodifiableMap.containsKey(str4) && unmodifiableMap.get(str4) != null) {
                                                    mxuVar = (mxu) unmodifiableMap.get(str4);
                                                } else if (a3.q.equals("smart_dictation")) {
                                                    mxuVar = mxu.DEFAULT_CONTINUOUS;
                                                } else if (a3.i) {
                                                    mxuVar = mxu.AMBIENT_CONTINUOUS;
                                                } else {
                                                    mxuVar = mxu.AMBIENT_ONESHOT;
                                                }
                                                jusVar.c(mxuVar);
                                                return jusVar;
                                            }
                                            str = "com/google/android/libraries/speech/transcription/recognition/IntentParsingUtil";
                                            if (intent.hasExtra("android.speech.extra.ENABLE_LANGUAGE_DETECTION")) {
                                            }
                                            a2 = jtd.a(intent, "android.speech.extra.ENABLE_LANGUAGE_DETECTION", "android.speech.extra.LANGUAGE_DETECTION_ALLOWED_LANGUAGES");
                                            if (a2.isPresent()) {
                                            }
                                            b2 = jtd.b(intent);
                                            if (b2.isPresent()) {
                                            }
                                            if (!lhz.G(((git) this.f.a.f()).f).contains(b3)) {
                                            }
                                            lobVar = a;
                                            ((lnz) ((lnz) lobVar.f()).j("com/google/android/libraries/speech/transcription/recognition/service/RecognitionServiceIntentParser", "enableFirstPartyAppFeatures", 218, "RecognitionServiceIntentParser.java")).s("#enableFirstPartyAppFeatures");
                                            jut a62 = jusVar.a();
                                            str2 = a62.b;
                                            boolean z52 = a62.v;
                                            booleanExtra5 = intent.getBooleanExtra("com.google.recognition.extra.REQUEST_SODA_EVENTS", false);
                                            if (!jtd.d(intent)) {
                                                ((lnz) ((lnz) lobVar.g()).j("com/google/android/libraries/speech/transcription/recognition/service/RecognitionServiceIntentParser", "getRequestSodaEvent", 246, "RecognitionServiceIntentParser.java")).s("EXTRA_REQUEST_SODA_EVENTS can't be used when EXTRA_PREFER_OFFLINE is false");
                                                booleanExtra5 = false;
                                            }
                                            if (!"com.google.android.apps.recorder".equals(str2)) {
                                            }
                                            z2 = false;
                                            boolean z62 = ((git) this.f.a.f()).y;
                                            if (intent.hasExtra("com.google.recognition.extra.REQUEST_DIARIZATION")) {
                                            }
                                            str3 = "";
                                            z3 = true;
                                            empty2 = Optional.empty();
                                            if (empty2.isPresent()) {
                                            }
                                            jusVar.v(booleanExtra5);
                                            jusVar.r(intent.getBooleanExtra("com.google.recognition.extra.MUTE_AUDIO_BEEPS", false));
                                            stringArrayExtra = intent.getStringArrayExtra("com.google.recognition.extra.ADDITIONAL_LANGUAGES");
                                            if (stringArrayExtra == null) {
                                            }
                                            ((lnz) ((lnz) jtd.a.f()).j(str, "getAdditionalRequestedLanguagesOrEmpty", 224, "IntentParsingUtil.java")).s("No additional languages specified in RecognizerIntent");
                                            lgqVar2 = lmc.a;
                                            jusVar.b(lgqVar2);
                                            if (!intent.hasExtra("android.speech.extra.LANGUAGE_MODEL")) {
                                            }
                                            jusVar.d = ax;
                                            if (!str2.equals("com.google.android.as")) {
                                            }
                                            z4 = false;
                                            jusVar.i(z4);
                                            a3 = jusVar.a();
                                            ggp ggpVar222 = this.f;
                                            str4 = a3.b;
                                            unmodifiableMap = DesugarCollections.unmodifiableMap(new mon(((git) ggpVar222.a.f()).g.b, jpv.c));
                                            if (!unmodifiableMap.containsKey(str4)) {
                                            }
                                            if (a3.q.equals("smart_dictation")) {
                                            }
                                            jusVar.c(mxuVar);
                                            return jusVar;
                                        }
                                    }
                                    booleanExtra2 = false;
                                    jusVar.g(booleanExtra2);
                                    booleanExtra3 = intent.getBooleanExtra("android.speech.extra.REQUEST_WORD_TIMING", false);
                                    if (!jtd.d(intent)) {
                                        ((lnz) ((lnz) jtd.a.g()).j("com/google/android/libraries/speech/transcription/recognition/IntentParsingUtil", "getRequestWordTiming", 605, "IntentParsingUtil.java")).s("Word timing is not supported when EXTRA_PREFER_OFFLINE is false");
                                        booleanExtra3 = false;
                                    }
                                    jusVar.x(booleanExtra3);
                                    booleanExtra4 = intent.getBooleanExtra("android.speech.extra.REQUEST_WORD_CONFIDENCE", false);
                                    if (!jtd.d(intent)) {
                                        ((lnz) ((lnz) jtd.a.g()).j("com/google/android/libraries/speech/transcription/recognition/IntentParsingUtil", "getRequestWordConfidence", 619, "IntentParsingUtil.java")).s("Word confidence is not supported when EXTRA_PREFER_OFFLINE is false");
                                        booleanExtra4 = false;
                                    }
                                    jusVar.w(booleanExtra4);
                                    if (!intent.hasExtra("android.speech.extra.ENABLE_FORMATTING")) {
                                    }
                                    if (jtd.d(intent)) {
                                    }
                                    ofNullable = Optional.ofNullable(myyVar);
                                    if (ofNullable.isPresent()) {
                                    }
                                    if (!intent.hasExtra("android.speech.extra.AUDIO_SOURCE")) {
                                    }
                                    if (empty.isPresent()) {
                                    }
                                    String c42 = jtd.c(intent);
                                    if (!z) {
                                    }
                                    str = "com/google/android/libraries/speech/transcription/recognition/IntentParsingUtil";
                                    if (intent.hasExtra("android.speech.extra.ENABLE_LANGUAGE_DETECTION")) {
                                    }
                                    a2 = jtd.a(intent, "android.speech.extra.ENABLE_LANGUAGE_DETECTION", "android.speech.extra.LANGUAGE_DETECTION_ALLOWED_LANGUAGES");
                                    if (a2.isPresent()) {
                                    }
                                    b2 = jtd.b(intent);
                                    if (b2.isPresent()) {
                                    }
                                    if (!lhz.G(((git) this.f.a.f()).f).contains(b3)) {
                                    }
                                    lobVar = a;
                                    ((lnz) ((lnz) lobVar.f()).j("com/google/android/libraries/speech/transcription/recognition/service/RecognitionServiceIntentParser", "enableFirstPartyAppFeatures", 218, "RecognitionServiceIntentParser.java")).s("#enableFirstPartyAppFeatures");
                                    jut a622 = jusVar.a();
                                    str2 = a622.b;
                                    boolean z522 = a622.v;
                                    booleanExtra5 = intent.getBooleanExtra("com.google.recognition.extra.REQUEST_SODA_EVENTS", false);
                                    if (!jtd.d(intent)) {
                                    }
                                    if (!"com.google.android.apps.recorder".equals(str2)) {
                                    }
                                    z2 = false;
                                    boolean z622 = ((git) this.f.a.f()).y;
                                    if (intent.hasExtra("com.google.recognition.extra.REQUEST_DIARIZATION")) {
                                    }
                                    str3 = "";
                                    z3 = true;
                                    empty2 = Optional.empty();
                                    if (empty2.isPresent()) {
                                    }
                                    jusVar.v(booleanExtra5);
                                    jusVar.r(intent.getBooleanExtra("com.google.recognition.extra.MUTE_AUDIO_BEEPS", false));
                                    stringArrayExtra = intent.getStringArrayExtra("com.google.recognition.extra.ADDITIONAL_LANGUAGES");
                                    if (stringArrayExtra == null) {
                                    }
                                    ((lnz) ((lnz) jtd.a.f()).j(str, "getAdditionalRequestedLanguagesOrEmpty", 224, "IntentParsingUtil.java")).s("No additional languages specified in RecognizerIntent");
                                    lgqVar2 = lmc.a;
                                    jusVar.b(lgqVar2);
                                    if (!intent.hasExtra("android.speech.extra.LANGUAGE_MODEL")) {
                                    }
                                    jusVar.d = ax;
                                    if (!str2.equals("com.google.android.as")) {
                                    }
                                    z4 = false;
                                    jusVar.i(z4);
                                    a3 = jusVar.a();
                                    ggp ggpVar2222 = this.f;
                                    str4 = a3.b;
                                    unmodifiableMap = DesugarCollections.unmodifiableMap(new mon(((git) ggpVar2222.a.f()).g.b, jpv.c));
                                    if (!unmodifiableMap.containsKey(str4)) {
                                    }
                                    if (a3.q.equals("smart_dictation")) {
                                    }
                                    jusVar.c(mxuVar);
                                    return jusVar;
                                }
                                throw new NullPointerException("Null onDeviceRecognitionContext");
                            }
                            throw new NullPointerException("Null experimentIds");
                        }
                        throw new NullPointerException("Null prebuiltBiasingConfig");
                    }
                    throw new NullPointerException("Null s3DataDonationRequest");
                }
                throw new NullPointerException("Null hostAppId");
            }
            throw new NullPointerException("Null aiCoreConfig");
        }
        throw new NullPointerException("Null audioRecordingEncoding");
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x00ab A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:20:0x00ac  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final String b(Intent intent, int i) {
        String e;
        String ax = hgz.ax(this.e.getPackageManager().getNameForUid(i));
        String ax2 = hgz.ax(intent.getStringExtra("calling_package"));
        lob lobVar = a;
        ((lnz) ((lnz) lobVar.c()).j("com/google/android/libraries/speech/transcription/recognition/service/RecognitionServiceIntentParser", "getTriggerApplication", 134, "RecognitionServiceIntentParser.java")).v("TriggerApplication %s", ax);
        if (!ax2.isEmpty()) {
            if (ax.isEmpty()) {
                ((lnz) ((lnz) lobVar.f()).j("com/google/android/libraries/speech/transcription/recognition/service/RecognitionServiceIntentParser", "getTriggerApplication", 142, "RecognitionServiceIntentParser.java")).v("Trigger application overridden to %s", ax2);
            } else {
                try {
                    String[] packagesForUid = this.e.getPackageManager().getPackagesForUid(i);
                    if (packagesForUid != null) {
                        if (Arrays.asList(packagesForUid).contains(ax2)) {
                            try {
                                ((lnz) ((lnz) lobVar.f()).j("com/google/android/libraries/speech/transcription/recognition/service/RecognitionServiceIntentParser", "getTriggerApplication", 148, "RecognitionServiceIntentParser.java")).v("Trigger application overridden to %s", ax2);
                            } catch (SecurityException e2) {
                                e = e2;
                                ax = ax2;
                                ((lnz) ((lnz) ((lnz) a.h()).i(e)).j("com/google/android/libraries/speech/transcription/recognition/service/RecognitionServiceIntentParser", "getTriggerApplication", 151, "RecognitionServiceIntentParser.java")).t("Failed to validate against UID: %d", i);
                                e = e(ax, a.ak(i, ":"));
                                if (!e.equals(ax)) {
                                }
                            }
                        }
                    }
                } catch (SecurityException e3) {
                    e = e3;
                }
            }
            ax = ax2;
        }
        e = e(ax, a.ak(i, ":"));
        if (!e.equals(ax)) {
            return ax;
        }
        return e(e, ".uid");
    }
}
