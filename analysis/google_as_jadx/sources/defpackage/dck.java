package defpackage;

import j$.util.Optional;
/* compiled from: PG */
/* renamed from: dck  reason: default package */
/* loaded from: classes.dex */
public final class dck implements dci {
    private static final lph a = flc.a;
    private final dch b;
    private final Optional c;
    private final Optional d;
    private final cji e;

    public dck(dch dchVar, Optional optional, Optional optional2, cji cjiVar) {
        this.b = dchVar;
        this.c = optional;
        this.d = optional2;
        this.e = cjiVar;
    }

    /* JADX WARN: Type inference failed for: r9v10, types: [dch, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r9v5, types: [dch, java.lang.Object] */
    @Override // defpackage.dci
    public final dch a(chv chvVar) {
        lph lphVar = a;
        ((lpe) ((lpe) lphVar.e()).j("com/google/android/apps/miphone/aiai/captions/tee/impl/AudioTeeFactoryImpl", "getAudioTee", 46, "AudioTeeFactoryImpl.java")).v("AudioTeeFactoryImpl.getAudioTee(): Request for '%s'.", chvVar);
        boolean J = this.e.J();
        chv chvVar2 = chv.AUDIO_SOURCE_MEDIA;
        int ordinal = chvVar.ordinal();
        if (ordinal != 0) {
            if (ordinal != 1) {
                if (ordinal == 2) {
                    if (J) {
                        this.c.isPresent();
                        return this.c.get();
                    }
                    this.c.isPresent();
                    ((lpe) ((lpe) lphVar.h()).j("com/google/android/apps/miphone/aiai/captions/tee/impl/AudioTeeFactoryImpl", "getAudioTee", 57, "AudioTeeFactoryImpl.java")).J("AudioTeeFactoryImpl.getAudioTee(): Cannot provide Tee for VOIP. Calls supported: %s. Module bound: %s.", false, true);
                }
            } else if (J) {
                this.d.isPresent();
                return this.d.get();
            } else {
                this.d.isPresent();
                ((lpe) ((lpe) lphVar.h()).j("com/google/android/apps/miphone/aiai/captions/tee/impl/AudioTeeFactoryImpl", "getAudioTee", 66, "AudioTeeFactoryImpl.java")).J("AudioTeeFactoryImpl.getAudioTee(): Cannot provide Tee for VOICE. Calls supported: %s. Module bound: %s.", false, true);
            }
            throw new UnsupportedOperationException(String.format("The source type %s is not supported for this configuration.", chvVar));
        }
        return this.b;
    }
}
