package defpackage;

import android.media.MediaPlayer;
import java.io.File;
/* compiled from: PG */
/* renamed from: dbd  reason: default package */
/* loaded from: classes.dex */
final class dbd implements Runnable {
    final MediaPlayer a;
    final String b;

    public dbd(MediaPlayer mediaPlayer, String str) {
        this.a = mediaPlayer;
        this.b = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ((lpe) ((lpe) dbe.a.e()).j("com/google/android/apps/miphone/aiai/captions/settingsui/settingsfragments/typingimpl/TtsVoicesSamplePlayer$AudioComponentsReleaseTask", "run", 248, "TtsVoicesSamplePlayer.java")).s("TtsVoicesSamplePlayer::release(): Release of audio components");
        this.a.release();
        String str = this.b;
        if (str != null) {
            File file = new File(str);
            if (file.exists()) {
                file.delete();
            }
        }
    }
}
