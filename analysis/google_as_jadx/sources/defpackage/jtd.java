package defpackage;

import android.content.Intent;
import j$.util.Optional;
import java.util.ArrayList;
/* compiled from: PG */
/* renamed from: jtd  reason: default package */
/* loaded from: classes.dex */
public final class jtd {
    public static final lob a = lob.m("com/google/android/libraries/speech/transcription/recognition/IntentParsingUtil");

    public static Optional a(Intent intent, String str, String str2) {
        ArrayList<String> stringArrayListExtra;
        if (!intent.getBooleanExtra(str, false) && b(intent).isEmpty()) {
            return Optional.empty();
        }
        if (!d(intent)) {
            ((lnz) ((lnz) a.g()).j("com/google/android/libraries/speech/transcription/recognition/IntentParsingUtil", "getLangIdConfig", 568, "IntentParsingUtil.java")).s("Language detection can't be enabled when EXTRA_PREFER_OFFLINE is false");
            return Optional.empty();
        }
        mns createBuilder = myt.a.createBuilder();
        if (!createBuilder.b.isMutable()) {
            createBuilder.o();
        }
        myt.a((myt) createBuilder.b);
        if (intent.hasExtra(str2) && (stringArrayListExtra = intent.getStringArrayListExtra(str2)) != null && !stringArrayListExtra.isEmpty()) {
            createBuilder.ag(stringArrayListExtra);
        }
        return Optional.of((myt) createBuilder.m());
    }

    public static Optional b(Intent intent) {
        int i = us.a;
        if (intent.hasExtra("android.speech.extra.ENABLE_LANGUAGE_SWITCH")) {
            return e(intent, "android.speech.extra.ENABLE_LANGUAGE_SWITCH", "android.speech.extra.LANGUAGE_SWITCH_ALLOWED_LANGUAGES");
        }
        return e(intent, "android.speech.extras.ENABLE_MULTILANG", "android.speech.extras.MULTILANG_ALLOWED_LANGUAGES");
    }

    public static String c(Intent intent) {
        int i = us.a;
        if (!intent.hasExtra("android.speech.extra.SEGMENTED_SESSION")) {
            return null;
        }
        String stringExtra = intent.getStringExtra("android.speech.extra.SEGMENTED_SESSION");
        if (stringExtra != null && (stringExtra.equals("android.speech.extra.AUDIO_SOURCE") || stringExtra.equals("android.speech.extras.SPEECH_INPUT_MINIMUM_LENGTH_MILLIS") || stringExtra.equals("android.speech.extras.SPEECH_INPUT_COMPLETE_SILENCE_LENGTH_MILLIS"))) {
            return stringExtra;
        }
        ((lnz) ((lnz) a.g()).j("com/google/android/libraries/speech/transcription/recognition/IntentParsingUtil", "getSegmentedSessionType", 500, "IntentParsingUtil.java")).s("Wrong value passed to EXTRA_SEGMENTED_SESSION; ignoring it");
        return "";
    }

    public static boolean d(Intent intent) {
        return intent.getBooleanExtra("android.speech.extra.PREFER_OFFLINE", false);
    }

    /* JADX WARN: Code restructure failed: missing block: B:49:0x0091, code lost:
        if (r2 != true) goto L10;
     */
    /* JADX WARN: Removed duplicated region for block: B:28:0x005f  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x008f  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00b5  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static Optional e(Intent intent, String str, String str2) {
        boolean z;
        int i;
        boolean z2;
        int i2;
        int i3;
        ArrayList<String> stringArrayListExtra;
        if (!intent.hasExtra(str)) {
            return Optional.empty();
        }
        if (d(intent)) {
            String stringExtra = intent.getStringExtra(str);
            if (stringExtra != null) {
                int i4 = us.a;
                int hashCode = stringExtra.hashCode();
                if (hashCode != -2139887071) {
                    if (hashCode != -1924829944) {
                        if (hashCode == 2095348307 && stringExtra.equals("quick_response")) {
                            z = true;
                            if (z) {
                                if (!z) {
                                    i = 3;
                                    if (!z) {
                                        int hashCode2 = stringExtra.hashCode();
                                        if (hashCode2 != -2139887071) {
                                            if (hashCode2 != -1924829944) {
                                                if (hashCode2 == 168441208 && stringExtra.equals("low_reaction_time")) {
                                                    z2 = true;
                                                    if (z2) {
                                                        if (!z2) {
                                                        }
                                                    }
                                                }
                                                z2 = true;
                                                if (z2) {
                                                }
                                            } else {
                                                if (stringExtra.equals("balanced")) {
                                                    z2 = true;
                                                    if (z2) {
                                                    }
                                                }
                                                z2 = true;
                                                if (z2) {
                                                }
                                            }
                                        } else {
                                            if (stringExtra.equals("high_precision")) {
                                                z2 = false;
                                                if (z2) {
                                                }
                                            }
                                            z2 = true;
                                            if (z2) {
                                            }
                                        }
                                    }
                                    if (i == 0) {
                                        ((lnz) ((lnz) a.g()).j("com/google/android/libraries/speech/transcription/recognition/IntentParsingUtil", "getMultilangConfig", 643, "IntentParsingUtil.java")).v("Wrong value passed to %s; ignoring it", str);
                                        return Optional.empty();
                                    }
                                    mns createBuilder = jth.a.createBuilder();
                                    if (!createBuilder.b.isMutable()) {
                                        createBuilder.o();
                                    }
                                    jth jthVar = (jth) createBuilder.b;
                                    jthVar.c = i - 1;
                                    jthVar.b |= 1;
                                    if (us.a() && intent.hasExtra("android.speech.extra.LANGUAGE_SWITCH_MAX_SWITCHES")) {
                                        i2 = intent.getIntExtra("android.speech.extra.LANGUAGE_SWITCH_MAX_SWITCHES", 0);
                                    } else {
                                        i2 = 0;
                                    }
                                    if (intent.hasExtra("android.speech.extras.MULTILANG_MAX_NUM_OF_SWITCHES")) {
                                        i2 = intent.getIntExtra("android.speech.extras.MULTILANG_MAX_NUM_OF_SWITCHES", 0);
                                    }
                                    if (i2 > 0) {
                                        if (!createBuilder.b.isMutable()) {
                                            createBuilder.o();
                                        }
                                        jth jthVar2 = (jth) createBuilder.b;
                                        jthVar2.b |= 2;
                                        jthVar2.e = i2;
                                    }
                                    if (us.a() && intent.hasExtra("android.speech.extra.LANGUAGE_SWITCH_INITIAL_ACTIVE_DURATION_TIME_MILLIS")) {
                                        i3 = intent.getIntExtra("android.speech.extra.LANGUAGE_SWITCH_INITIAL_ACTIVE_DURATION_TIME_MILLIS", 0);
                                    } else {
                                        i3 = 0;
                                    }
                                    if (intent.hasExtra("android.speech.extras.MULTILANG_NO_SWITCH_AFTER_TIME_MS")) {
                                        i3 = intent.getIntExtra("android.speech.extras.MULTILANG_NO_SWITCH_AFTER_TIME_MS", 0);
                                    }
                                    if (i3 > 0) {
                                        if (!createBuilder.b.isMutable()) {
                                            createBuilder.o();
                                        }
                                        jth jthVar3 = (jth) createBuilder.b;
                                        jthVar3.b |= 4;
                                        jthVar3.f = i3;
                                    }
                                    if (intent.hasExtra(str2) && (stringArrayListExtra = intent.getStringArrayListExtra(str2)) != null && !stringArrayListExtra.isEmpty()) {
                                        if (!createBuilder.b.isMutable()) {
                                            createBuilder.o();
                                        }
                                        jth jthVar4 = (jth) createBuilder.b;
                                        moo mooVar = jthVar4.d;
                                        if (!mooVar.c()) {
                                            jthVar4.d = mnz.mutableCopy(mooVar);
                                        }
                                        mmh.addAll(stringArrayListExtra, jthVar4.d);
                                    }
                                    return Optional.of((jth) createBuilder.m());
                                }
                                i = 2;
                                if (i == 0) {
                                }
                            }
                            i = 1;
                            if (i == 0) {
                            }
                        }
                        z = true;
                        if (z) {
                        }
                        i = 1;
                        if (i == 0) {
                        }
                    } else {
                        if (stringExtra.equals("balanced")) {
                            z = true;
                            if (z) {
                            }
                            i = 1;
                            if (i == 0) {
                            }
                        }
                        z = true;
                        if (z) {
                        }
                        i = 1;
                        if (i == 0) {
                        }
                    }
                } else {
                    if (stringExtra.equals("high_precision")) {
                        z = false;
                        if (z) {
                        }
                        i = 1;
                        if (i == 0) {
                        }
                    }
                    z = true;
                    if (z) {
                    }
                    i = 1;
                    if (i == 0) {
                    }
                }
            }
            i = 0;
            if (i == 0) {
            }
        } else {
            ((lnz) ((lnz) a.g()).j("com/google/android/libraries/speech/transcription/recognition/IntentParsingUtil", "getMultilangConfig", 637, "IntentParsingUtil.java")).s("Language switch can't be enabled when EXTRA_PREFER_OFFLINE is false");
            return Optional.empty();
        }
    }
}
