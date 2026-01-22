package defpackage;
/* compiled from: PG */
/* renamed from: dnm  reason: default package */
/* loaded from: classes.dex */
enum dnm {
    UNINITIALIZED,
    CAPTIONS_ONLY_ASR_WITHOUT_CHIP,
    CAPTIONS_ONLY_ASR_WITH_CHIP,
    INITIAL_LANGUAGE_SELECTION_DROPDOWNS,
    OVERFLOW_ONLY_ASR,
    LANGUAGE_PICKER_FOR_ONLY_ASR_CAPTIONS,
    LANGUAGE_PICKER_ONLY_ASR_OVERFLOW,
    DOWNLOADING_ONLY_ASR_DROPDOWN_TAP,
    DOWNLOADING_ONLY_ASR_OVERFLOW,
    DOWNLOADING_DETECTED_LANGUAGE_ASR_ONLY,
    DETECTED_LANGUAGE_NEEDS_DOWNLOAD_ASR_ONLY,
    DETECTED_LANGUAGE_NEEDS_DOWNLOAD_ASR_ONLY_AFTER_DISMISSAL;

    /* JADX INFO: Access modifiers changed from: package-private */
    public final boolean a() {
        if (ordinal() != 10) {
            return false;
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final boolean b() {
        int ordinal = ordinal();
        if (ordinal != 7 && ordinal != 8 && ordinal != 9) {
            return false;
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final boolean c() {
        int ordinal = ordinal();
        if (ordinal == 1 || ordinal == 2 || ordinal == 10) {
            return true;
        }
        return false;
    }
}
