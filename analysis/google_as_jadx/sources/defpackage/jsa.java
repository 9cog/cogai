package defpackage;

import android.media.AudioTrack;
/* compiled from: PG */
/* renamed from: jsa  reason: default package */
/* loaded from: classes.dex */
final class jsa implements AudioTrack.OnPlaybackPositionUpdateListener {
    final /* synthetic */ AudioTrack a;
    final /* synthetic */ jsb b;

    public jsa(jsb jsbVar, AudioTrack audioTrack) {
        this.a = audioTrack;
        this.b = jsbVar;
    }

    @Override // android.media.AudioTrack.OnPlaybackPositionUpdateListener
    public final void onMarkerReached(AudioTrack audioTrack) {
        ((lnz) ((lnz) jsb.a.f()).j("com/google/android/libraries/speech/transcription/beeps/AudioPlayer$1", "onMarkerReached", 107, "AudioPlayer.java")).s("Audio track end of file reached");
        this.a.release();
        this.b.d.set(false);
        this.b.b();
    }

    @Override // android.media.AudioTrack.OnPlaybackPositionUpdateListener
    public final void onPeriodicNotification(AudioTrack audioTrack) {
    }
}
