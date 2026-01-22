package defpackage;
/* compiled from: PG */
/* renamed from: chv  reason: default package */
/* loaded from: classes.dex */
public enum chv {
    AUDIO_SOURCE_MEDIA(1),
    AUDIO_SOURCE_VOICE_CALL(2),
    AUDIO_SOURCE_VOIP_CALL(2);
    
    public final int d;

    chv(int i) {
        this.d = i;
    }

    public static boolean a(chv chvVar) {
        if (chvVar != AUDIO_SOURCE_VOICE_CALL && !b(chvVar)) {
            return false;
        }
        return true;
    }

    public static boolean b(chv chvVar) {
        if (chvVar == AUDIO_SOURCE_VOIP_CALL) {
            return true;
        }
        return false;
    }
}
