package defpackage;

import android.content.AttributionSource;
import android.content.Context;
import android.content.ContextParams;
import android.media.AudioFormat;
import android.media.AudioRecord;
/* compiled from: PG */
/* renamed from: eaw  reason: default package */
/* loaded from: classes.dex */
public final class eaw implements ear {
    public static final lph a = fla.a;
    private final Context b;
    private final mar c;
    private AttributionSource d;
    private man e;
    private pac f;

    public eaw(Context context, mar marVar) {
        this.b = context;
        this.c = marVar;
    }

    @Override // defpackage.ear
    public final void a(AttributionSource attributionSource) {
        this.d = attributionSource;
    }

    @Override // defpackage.ear
    public final synchronized void b(lgq lgqVar) {
        lph lphVar = a;
        ((lpe) ((lpe) lphVar.c()).j("com/google/android/apps/miphone/aiai/common/audio/impl/MicrophoneAudioTeeImpl", "start", 72, "MicrophoneAudioTeeImpl.java")).s("#start");
        if (this.e != null) {
            ((lpe) ((lpe) lphVar.f()).j("com/google/android/apps/miphone/aiai/common/audio/impl/MicrophoneAudioTeeImpl", "start", 74, "MicrophoneAudioTeeImpl.java")).s("start(): Asked to start AudioTee, but was already running");
            return;
        }
        ((lpe) ((lpe) lphVar.e()).j("com/google/android/apps/miphone/aiai/common/audio/impl/MicrophoneAudioTeeImpl", "start", 78, "MicrophoneAudioTeeImpl.java")).s("start(): Starting AudioTee");
        AudioRecord.Builder bufferSizeInBytes = new AudioRecord.Builder().setAudioSource(6).setAudioFormat(new AudioFormat.Builder().setChannelMask(16).setEncoding(2).setSampleRate(16000).build()).setBufferSizeInBytes(AudioRecord.getMinBufferSize(16000, Integer.bitCount(16), 2));
        int i = us.a;
        if (this.d != null) {
            ((lpe) ((lpe) lphVar.c()).j("com/google/android/apps/miphone/aiai/common/audio/impl/MicrophoneAudioTeeImpl", "createAudioRecord", 133, "MicrophoneAudioTeeImpl.java")).v("Attribution source: %s", this.d);
            bufferSizeInBytes.setContext(this.b.createContext(new ContextParams.Builder().setNextAttributionSource(this.d).build()));
        }
        AudioRecord build = bufferSizeInBytes.build();
        eau eauVar = new eau(this);
        man a2 = this.c.a(new eav(build, lgqVar, this.f));
        this.e = a2;
        mgb.Q(a2, eauVar, this.c);
    }

    @Override // defpackage.ear
    public final synchronized void c() {
        lph lphVar = a;
        ((lpe) ((lpe) lphVar.c()).j("com/google/android/apps/miphone/aiai/common/audio/impl/MicrophoneAudioTeeImpl", "stop", 106, "MicrophoneAudioTeeImpl.java")).s("#stop");
        man manVar = this.e;
        if (manVar == null) {
            ((lpe) ((lpe) lphVar.f()).j("com/google/android/apps/miphone/aiai/common/audio/impl/MicrophoneAudioTeeImpl", "stop", 110, "MicrophoneAudioTeeImpl.java")).s("stop(): Asked to stop AudioTee, but was not running");
            return;
        }
        ((lpe) ((lpe) lphVar.f()).j("com/google/android/apps/miphone/aiai/common/audio/impl/MicrophoneAudioTeeImpl", "stop", 114, "MicrophoneAudioTeeImpl.java")).s("stop(): Stopping AudioTee");
        manVar.cancel(true);
        this.e = null;
    }

    @Override // defpackage.ear
    public final void d(pac pacVar) {
        this.f = pacVar;
    }
}
