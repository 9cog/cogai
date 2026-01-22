package defpackage;

import android.content.Context;
import android.media.AudioFormat;
import android.media.AudioRecord;
import android.media.audiopolicy.AudioMix;
import android.media.audiopolicy.AudioMixingRule;
import android.media.audiopolicy.AudioPolicy;
import android.os.Process;
import java.util.Locale;
/* compiled from: PG */
/* renamed from: dcp  reason: default package */
/* loaded from: classes.dex */
public final class dcp implements dch {
    public static final lph a = flc.a;
    private final Context b;
    private final maq c;
    private final chv d;
    private AudioPolicy e;
    private man f;
    private final ftc g;

    public dcp(Context context, ftc ftcVar, maq maqVar, chv chvVar) {
        this.b = context;
        this.g = ftcVar;
        this.c = maqVar;
        this.d = chvVar;
    }

    public static dcp c(Context context, chv chvVar) {
        ftc N = ftc.N(context);
        lph lphVar = dwy.a;
        return new dcp(context, N, dvi.a, chvVar);
    }

    @Override // defpackage.dch
    public final synchronized void a(lgq lgqVar, dcg dcgVar) {
        if (this.f != null) {
            ((lpe) ((lpe) a.f()).j("com/google/android/apps/miphone/aiai/captions/tee/impl/PlaybackAudioTeeImpl", "start", 72, "PlaybackAudioTeeImpl.java")).s("start(): Asked to start AudioTee, but was already running");
            return;
        }
        lph lphVar = a;
        ((lpe) ((lpe) lphVar.e()).j("com/google/android/apps/miphone/aiai/captions/tee/impl/PlaybackAudioTeeImpl", "start", 76, "PlaybackAudioTeeImpl.java")).s("start(): Starting AudioTee");
        chv chvVar = this.d;
        int myUid = Process.myUid();
        AudioMixingRule.Builder builder = new AudioMixingRule.Builder();
        dcm.a(chvVar, builder);
        AudioMixingRule build = builder.excludeMixRule(4, Integer.valueOf(myUid)).allowPrivilegedPlaybackCapture(true).build();
        AudioFormat.Builder channelMask = new AudioFormat.Builder().setChannelMask(4);
        channelMask.setSampleRate(16000).setEncoding(2);
        AudioMix build2 = new AudioMix.Builder(build).setFormat(channelMask.build()).setRouteFlags(3).build();
        AudioPolicy build3 = new AudioPolicy.Builder(this.b).addMix(build2).build();
        this.e = build3;
        int J = this.g.J(build3);
        if (J == 0) {
            ((lpe) ((lpe) lphVar.f()).j("com/google/android/apps/miphone/aiai/captions/tee/impl/PlaybackAudioTeeImpl", "start", 86, "PlaybackAudioTeeImpl.java")).s("start(): Successfully registered loopback audio policy");
            AudioRecord createAudioRecordSink = this.e.createAudioRecordSink(build2);
            if (createAudioRecordSink != null) {
                ((lpe) ((lpe) lphVar.f()).j("com/google/android/apps/miphone/aiai/captions/tee/impl/PlaybackAudioTeeImpl", "start", 95, "PlaybackAudioTeeImpl.java")).s("start(): Successfully created audio record sink");
                dcn dcnVar = new dcn(this);
                man a2 = this.c.a(new dco(createAudioRecordSink, lgqVar, dcgVar));
                this.f = a2;
                mgb.Q(a2, dcnVar, this.c);
                return;
            }
            this.g.K(this.e);
            throw new dcj("Could not create AudioRecord sink");
        }
        throw new dcj(String.format(Locale.US, "Error %d registering audio policy", Integer.valueOf(J)));
    }

    @Override // defpackage.dch
    public final synchronized void b() {
        man manVar = this.f;
        if (manVar == null) {
            ((lpe) ((lpe) a.f()).j("com/google/android/apps/miphone/aiai/captions/tee/impl/PlaybackAudioTeeImpl", "stop", 125, "PlaybackAudioTeeImpl.java")).s("stop(): Asked to stop AudioTee, but was not running");
            return;
        }
        manVar.cancel(true);
        this.f = null;
        lph lphVar = a;
        ((lpe) ((lpe) lphVar.f()).j("com/google/android/apps/miphone/aiai/captions/tee/impl/PlaybackAudioTeeImpl", "stop", 132, "PlaybackAudioTeeImpl.java")).s("stop(): Stopping AudioTee");
        AudioPolicy audioPolicy = this.e;
        if (audioPolicy != null) {
            ((lpe) ((lpe) lphVar.f()).j("com/google/android/apps/miphone/aiai/captions/tee/impl/PlaybackAudioTeeImpl", "stop", 136, "PlaybackAudioTeeImpl.java")).s("stop(): Unregistering audio policy");
            this.g.K(audioPolicy);
            this.e = null;
        }
    }
}
