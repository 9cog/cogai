package defpackage;

import android.media.AudioManager;
import java.util.concurrent.Executor;
/* compiled from: PG */
/* renamed from: cfh  reason: default package */
/* loaded from: classes.dex */
public final class cfh implements cew {
    public static final lph a = flc.a;
    public final AudioManager b;
    public final mar c;
    public man d;
    public int e;
    public int f;
    public final hnd g;
    private final Executor h;

    public cfh(AudioManager audioManager, mar marVar, hnd hndVar) {
        this.b = audioManager;
        this.c = marVar;
        this.h = new mbb(marVar);
        this.g = hndVar;
    }

    @Override // defpackage.cew
    public final void a() {
        this.h.execute(new Runnable() { // from class: cff
            @Override // java.lang.Runnable
            public final void run() {
                cfh cfhVar = cfh.this;
                if (cfhVar.d != null) {
                    ((lpe) ((lpe) cfh.a.e()).j("com/google/android/apps/miphone/aiai/captions/audiosource/impl/AudioModeMonitorImpl", "cancelPolling", 90, "AudioModeMonitorImpl.java")).s("AudioModeMonitorImpl: Cancelling polling");
                    cfhVar.d.cancel(false);
                    cfhVar.d = null;
                }
            }
        });
    }

    @Override // defpackage.cew
    public final void b(pac pacVar) {
        this.h.execute(new cfg(this, pacVar, 1));
    }
}
