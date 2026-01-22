package defpackage;

import android.media.MediaPlayer;
/* compiled from: PG */
/* renamed from: dbc  reason: default package */
/* loaded from: classes.dex */
public final /* synthetic */ class dbc implements Runnable {
    public final /* synthetic */ dbe a;
    private final /* synthetic */ int b;

    public /* synthetic */ dbc(dbe dbeVar, int i) {
        this.b = i;
        this.a = dbeVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.b != 0) {
            final dbe dbeVar = this.a;
            synchronized (dbeVar) {
                MediaPlayer mediaPlayer = dbeVar.j;
                if (mediaPlayer == null) {
                    return;
                }
                final int currentPosition = mediaPlayer.getCurrentPosition();
                final int duration = dbeVar.j.getDuration();
                if (currentPosition < dbeVar.m) {
                    ((lpe) ((lpe) dbe.a.e()).j("com/google/android/apps/miphone/aiai/captions/settingsui/settingsfragments/typingimpl/TtsVoicesSamplePlayer", "schedulePlaybackUiUpdate", 192, "TtsVoicesSamplePlayer.java")).t("TypingVoicesViewModel::schedulePlaybackUiUpdate(): Skipping position: %d", currentPosition);
                    return;
                }
                dbeVar.m = currentPosition;
                dbeVar.i.execute(new Runnable() { // from class: day
                    @Override // java.lang.Runnable
                    public final void run() {
                        dbe.this.o.x((currentPosition * 100) / duration);
                    }
                });
                return;
            }
        }
        this.a.o.x(100);
    }
}
