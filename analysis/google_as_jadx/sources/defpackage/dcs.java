package defpackage;

import android.content.Context;
import android.media.AudioAttributes;
import android.media.AudioFormat;
import android.media.AudioRecord;
import android.media.AudioTrack;
import android.media.audiopolicy.AudioMix;
import android.media.audiopolicy.AudioMixingRule;
import android.media.audiopolicy.AudioPolicy;
import android.os.Process;
import java.io.IOException;
import java.io.OutputStream;
import java.util.Locale;
/* compiled from: PG */
/* renamed from: dcs  reason: default package */
/* loaded from: classes.dex */
public final class dcs implements dch {
    public static final lph a = flc.a;
    private final Context b;
    private final maq c;
    private final chv d;
    private lgq e;
    private AudioPolicy f;
    private man g;
    private final ftc h;

    public dcs(Context context, ftc ftcVar, maq maqVar, chv chvVar) {
        this.b = context;
        this.h = ftcVar;
        this.c = maqVar;
        this.d = chvVar;
    }

    @Override // defpackage.dch
    public final synchronized void a(lgq lgqVar, dcg dcgVar) {
        int i;
        if (this.g != null) {
            ((lpe) ((lpe) a.f()).j("com/google/android/apps/miphone/aiai/captions/tee/impl/RoutingAudioTeeImpl", "start", 80, "RoutingAudioTeeImpl.java")).s("start(): Asked to start RoutingAudioTeeImpl, but was already running");
            return;
        }
        lph lphVar = a;
        ((lpe) ((lpe) lphVar.f()).j("com/google/android/apps/miphone/aiai/captions/tee/impl/RoutingAudioTeeImpl", "start", 84, "RoutingAudioTeeImpl.java")).s("start(): Starting RoutingAudioTeeImpl");
        this.e = lgqVar;
        chv chvVar = this.d;
        int myUid = Process.myUid();
        AudioMixingRule.Builder builder = new AudioMixingRule.Builder();
        dcm.a(chvVar, builder);
        AudioMix build = new AudioMix.Builder(builder.excludeMixRule(4, Integer.valueOf(myUid)).build()).setFormat(new AudioFormat.Builder().setSampleRate(16000).setEncoding(2).setChannelMask(4).build()).setRouteFlags(2).build();
        AudioPolicy build2 = new AudioPolicy.Builder(this.b).addMix(build).build();
        this.f = build2;
        int J = this.h.J(build2);
        if (J == 0) {
            ((lpe) ((lpe) lphVar.f()).j("com/google/android/apps/miphone/aiai/captions/tee/impl/RoutingAudioTeeImpl", "start", 95, "RoutingAudioTeeImpl.java")).s("start(): Successfully registered loopback audio policy");
            AudioRecord createAudioRecordSink = this.f.createAudioRecordSink(build);
            if (createAudioRecordSink != null) {
                ((lpe) ((lpe) lphVar.f()).j("com/google/android/apps/miphone/aiai/captions/tee/impl/RoutingAudioTeeImpl", "start", 104, "RoutingAudioTeeImpl.java")).s("start(): Successfully created audio record sink");
                dcq dcqVar = new dcq(this);
                maq maqVar = this.c;
                chv chvVar2 = this.d;
                chv chvVar3 = chv.AUDIO_SOURCE_MEDIA;
                int ordinal = chvVar2.ordinal();
                if (ordinal != 0) {
                    if (ordinal == 2) {
                        i = 2;
                    } else {
                        throw new UnsupportedOperationException(String.format("Audio source '%s' is not supported.", chvVar2));
                    }
                } else {
                    i = 1;
                }
                man a2 = maqVar.a(new dcr(createAudioRecordSink, lgqVar, new AudioTrack.Builder().setAudioAttributes(new AudioAttributes.Builder().setUsage(i).setContentType(0).build()).setAudioFormat(new AudioFormat.Builder().setSampleRate(16000).setEncoding(2).setChannelMask(4).build()).setBufferSizeInBytes(2048).setTransferMode(1).setSessionId(0).build(), dcgVar));
                this.g = a2;
                mgb.Q(a2, dcqVar, this.c);
                return;
            }
            this.h.K(this.f);
            throw new dcj("Could not create AudioRecord sink");
        }
        throw new dcj(String.format(Locale.US, "Error %d registering audio policy", Integer.valueOf(J)));
    }

    @Override // defpackage.dch
    public final synchronized void b() {
        man manVar = this.g;
        if (manVar == null) {
            ((lpe) ((lpe) a.f()).j("com/google/android/apps/miphone/aiai/captions/tee/impl/RoutingAudioTeeImpl", "stop", 139, "RoutingAudioTeeImpl.java")).s("stop(): Asked to stop RoutingAudioTeeImpl, but was not running");
            return;
        }
        manVar.cancel(true);
        this.g = null;
        ((lpe) ((lpe) a.f()).j("com/google/android/apps/miphone/aiai/captions/tee/impl/RoutingAudioTeeImpl", "stop", 146, "RoutingAudioTeeImpl.java")).s("stop(): Stopping RoutingAudioTeeImpl");
        lgq lgqVar = this.e;
        if (lgqVar != null) {
            for (int i = 0; i < ((lmc) lgqVar).c; i++) {
                try {
                    ((OutputStream) lgqVar.get(i)).close();
                } catch (IOException e) {
                    ((lpe) ((lpe) ((lpe) a.h()).i(e)).j("com/google/android/apps/miphone/aiai/captions/tee/impl/RoutingAudioTeeImpl", "stop", (char) 153, "RoutingAudioTeeImpl.java")).s("stop(): Error closing output stream for RoutingAudioTeeImpl");
                }
            }
            this.e = null;
        }
        AudioPolicy audioPolicy = this.f;
        if (audioPolicy != null) {
            ((lpe) ((lpe) a.f()).j("com/google/android/apps/miphone/aiai/captions/tee/impl/RoutingAudioTeeImpl", "stop", 162, "RoutingAudioTeeImpl.java")).s("stop(): Unregistering audio policy");
            this.h.K(audioPolicy);
            this.f = null;
        }
    }
}
