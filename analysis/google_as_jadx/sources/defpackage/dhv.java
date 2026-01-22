package defpackage;

import android.content.Context;
import android.media.AudioAttributes;
import android.media.AudioFormat;
import android.media.AudioTrack;
import android.media.audiopolicy.AudioMix;
import android.media.audiopolicy.AudioMixingRule;
import android.media.audiopolicy.AudioPolicy;
import java.util.Locale;
import java.util.Set;
/* compiled from: PG */
/* renamed from: dhv  reason: default package */
/* loaded from: classes.dex */
public final class dhv implements ixb {
    private static final lph b = flc.a;
    private final Context c;
    private final AudioMix d;
    private AudioPolicy f;
    private final ftc g;
    final Set a = hie.u();
    private final Object e = new Object();

    public dhv(Context context, ftc ftcVar) {
        this.g = ftcVar;
        this.c = context;
        AudioMixingRule build = new AudioMixingRule.Builder().addRule(new AudioAttributes.Builder().setCapturePreset(7).build(), 2).build();
        int nativeOutputSampleRate = AudioTrack.getNativeOutputSampleRate(0);
        ((lpe) ((lpe) b.e()).j("com/google/android/apps/miphone/aiai/captions/tulip/uplink/impl/VoipUplinkAudioTrackFactory", "createAudioMix", 124, "VoipUplinkAudioTrackFactory.java")).t("VoipUplinkAudioTrackFactory.createAudioMix(): Created AudioMix for sample rate: %d", nativeOutputSampleRate);
        this.d = new AudioMix.Builder(build).setFormat(new AudioFormat.Builder().setEncoding(2).setChannelMask(4).setSampleRate(nativeOutputSampleRate).build()).setRouteFlags(2).build();
    }

    @Override // defpackage.ixb
    public final ixa a(AudioFormat audioFormat) {
        AudioPolicy audioPolicy;
        lph lphVar = b;
        ((lpe) ((lpe) lphVar.e()).j("com/google/android/apps/miphone/aiai/captions/tulip/uplink/impl/VoipUplinkAudioTrackFactory", "createUplinkAudioTrack", 57, "VoipUplinkAudioTrackFactory.java")).v("VoipUplinkAudioTrackFactory.createUplinkAudioTrack(): Creating audio track. Format: %s.", audioFormat);
        synchronized (this.e) {
            if (this.f == null) {
                ((lpe) ((lpe) lphVar.e()).j("com/google/android/apps/miphone/aiai/captions/tulip/uplink/impl/VoipUplinkAudioTrackFactory", "setupAudioPolicy", 150, "VoipUplinkAudioTrackFactory.java")).s("VoipUplinkAudioTrackFactory.setupAudioPolicy(): Setting up AudioPolicy...");
                AudioPolicy build = new AudioPolicy.Builder(this.c).addMix(this.d).build();
                this.f = build;
                int J = this.g.J(build);
                if (J == 0) {
                    ((lpe) ((lpe) lphVar.e()).j("com/google/android/apps/miphone/aiai/captions/tulip/uplink/impl/VoipUplinkAudioTrackFactory", "setupAudioPolicy", 161, "VoipUplinkAudioTrackFactory.java")).s("VoipUplinkAudioTrackFactory.setupAudioPolicy(): Audio policy was successfully set up!");
                } else {
                    throw new iwz(String.format(Locale.US, "Error %d registering audio policy", Integer.valueOf(J)));
                }
            }
            audioPolicy = this.f;
            hgz.at(audioPolicy);
        }
        AudioTrack createAudioTrackSource = audioPolicy.createAudioTrackSource(this.d);
        if (createAudioTrackSource.getState() == 1) {
            createAudioTrackSource.setPlaybackRate(audioFormat.getSampleRate());
            this.a.add(createAudioTrackSource);
            return new iwv(createAudioTrackSource);
        }
        int state = createAudioTrackSource.getState();
        throw new iwz("Failed to create audio track for the policy, current state: " + state);
    }

    @Override // defpackage.ixb
    public final void b() {
        ((lpe) ((lpe) b.f()).j("com/google/android/apps/miphone/aiai/captions/tulip/uplink/impl/VoipUplinkAudioTrackFactory", "shutdown", 83, "VoipUplinkAudioTrackFactory.java")).s("VoipUplinkAudioTrackFactory.shutdown(): Shutting down...");
        for (AudioTrack audioTrack : this.a) {
            try {
                if (audioTrack.getState() != 0 && audioTrack.getPlayState() == 3) {
                    audioTrack.stop();
                }
                audioTrack.release();
            } catch (RuntimeException e) {
                ((lpe) ((lpe) ((lpe) b.h()).i(e)).j("com/google/android/apps/miphone/aiai/captions/tulip/uplink/impl/VoipUplinkAudioTrackFactory", "shutdown", ']', "VoipUplinkAudioTrackFactory.java")).s("Failed to release audio track object");
            }
        }
        this.a.clear();
        synchronized (this.e) {
            if (this.f != null) {
                ((lpe) ((lpe) b.e()).j("com/google/android/apps/miphone/aiai/captions/tulip/uplink/impl/VoipUplinkAudioTrackFactory", "releaseAudioPolicy", 172, "VoipUplinkAudioTrackFactory.java")).s("VoipUplinkAudioTrackFactory.releaseAudioPolicy(): Releasing AudioPolicy...");
                ftc ftcVar = this.g;
                AudioPolicy audioPolicy = this.f;
                hgz.at(audioPolicy);
                ftcVar.K(audioPolicy);
                this.f = null;
            }
        }
    }
}
