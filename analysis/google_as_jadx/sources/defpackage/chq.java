package defpackage;

import com.google.android.libraries.barhopper.Barcode;
/* compiled from: PG */
/* renamed from: chq  reason: default package */
/* loaded from: classes.dex */
public enum chq {
    TRANSCRIPTION,
    SOUND_EVENT,
    SONG_EVENT,
    SYSTEM_MESSAGE,
    USER_INPUT,
    LOCAL_CALL_TURN_INDICATOR,
    CONTEXT_SWITCH;

    public final boolean a() {
        switch (ordinal()) {
            case 0:
            case 1:
            case 2:
                return true;
            case 3:
            case 4:
            case Barcode.PRODUCT /* 5 */:
            case Barcode.SMS /* 6 */:
                return false;
            default:
                throw new AssertionError("unknown type: ".concat(toString()));
        }
    }
}
