package defpackage;

import android.content.Context;
import android.media.MediaPlayer;
import com.google.android.as.R;
import java.util.Locale;
import java.util.concurrent.Executor;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PG */
/* renamed from: dbe  reason: default package */
/* loaded from: classes.dex */
public final class dbe {
    public static final lph a = flc.a;
    public final Context b;
    public final String c;
    public final Locale d;
    public final dgk e;
    public final mar f;
    public final cha g;
    public final String h;
    public final Executor i;
    man k;
    String l;
    public final hnd n;
    public final pac o;
    MediaPlayer j = new MediaPlayer();
    int m = 0;

    public dbe(dgk dgkVar, mar marVar, Locale locale, String str, pac pacVar, hnd hndVar, Context context, Executor executor) {
        this.b = context;
        this.e = dgkVar;
        this.f = marVar;
        this.c = str;
        Locale f = clu.f(locale);
        this.d = f;
        this.o = pacVar;
        this.n = hndVar;
        this.i = executor;
        this.g = new cha(marVar);
        this.h = ws.t(context, f, R.string.captions_settings_typing_voice_sample_text);
    }

    public final void a() {
        b();
        this.i.execute(new dbc(this, 0));
    }

    final synchronized void b() {
        lph lphVar = a;
        ((lpe) ((lpe) lphVar.e()).j("com/google/android/apps/miphone/aiai/captions/settingsui/settingsfragments/typingimpl/TtsVoicesSamplePlayer", "release", 220, "TtsVoicesSamplePlayer.java")).s("TtsVoicesSamplePlayer::release()...");
        if (this.j == null) {
            ((lpe) ((lpe) lphVar.e()).j("com/google/android/apps/miphone/aiai/captions/settingsui/settingsfragments/typingimpl/TtsVoicesSamplePlayer", "release", 222, "TtsVoicesSamplePlayer.java")).s("TtsVoicesSamplePlayer::release(): The player is already released.");
            return;
        }
        man manVar = this.k;
        if (manVar != null) {
            manVar.cancel(true);
        }
        mar marVar = this.f;
        MediaPlayer mediaPlayer = this.j;
        hgz.at(mediaPlayer);
        marVar.execute(new dbd(mediaPlayer, this.l));
        this.j = null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final synchronized void c() {
        lph lphVar = a;
        ((lpe) ((lpe) lphVar.e()).j("com/google/android/apps/miphone/aiai/captions/settingsui/settingsfragments/typingimpl/TtsVoicesSamplePlayer", "stop", 158, "TtsVoicesSamplePlayer.java")).s("TtsVoicesSamplePlayer::stop()");
        MediaPlayer mediaPlayer = this.j;
        if (mediaPlayer != null) {
            try {
                mediaPlayer.stop();
            } catch (IllegalStateException e) {
                ((lpe) ((lpe) ((lpe) a.h()).i(e)).j("com/google/android/apps/miphone/aiai/captions/settingsui/settingsfragments/typingimpl/TtsVoicesSamplePlayer", "stop", (char) 168, "TtsVoicesSamplePlayer.java")).s("TtsVoicesSamplePlayer::stop() - Stop is called without start");
            }
            a();
            return;
        }
        ((lpe) ((lpe) lphVar.e()).j("com/google/android/apps/miphone/aiai/captions/settingsui/settingsfragments/typingimpl/TtsVoicesSamplePlayer", "stop", 161, "TtsVoicesSamplePlayer.java")).s("TtsVoicesSamplePlayer::stop(): The player is already released.");
    }
}
