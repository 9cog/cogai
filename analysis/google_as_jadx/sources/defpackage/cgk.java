package defpackage;

import j$.util.Optional;
import j$.util.function.Consumer$CC;
import java.util.Set;
import java.util.concurrent.atomic.AtomicReference;
import java.util.function.Consumer;
/* compiled from: PG */
/* renamed from: cgk  reason: default package */
/* loaded from: classes.dex */
public final class cgk implements cfb {
    public static final lph a = flc.a;
    public final Optional b;
    public final lgy c;
    public final cji d;
    public final Set e = hie.u();
    public final Object f = new Object();
    public final Object g = new Object();
    public final AtomicReference h = new AtomicReference(Optional.empty());
    public boolean i = false;
    private final cfc j;
    private final cjh k;

    public cgk(cfc cfcVar, Optional optional, cji cjiVar) {
        cgg cggVar = new cgg(this);
        this.k = cggVar;
        this.j = cfcVar;
        this.b = optional.map(new cgd(0));
        this.d = cjiVar;
        cjiVar.A(cggVar);
        cfe cfeVar = cfe.AUDIO_PLAYBACK;
        cgj cgjVar = new cgj(this, cfeVar);
        cfe cfeVar2 = cfe.VOICE_CALL;
        this.c = lgy.k(cfeVar, cgjVar, cfeVar2, new cgj(this, cfeVar2));
    }

    @Override // defpackage.cfb
    public final cfd a() {
        return (cfd) ((Optional) this.h.get()).map(new cgd(1)).orElse(null);
    }

    @Override // defpackage.cfb
    public final chv b() {
        return (chv) ((Optional) this.h.get()).map(new cgd(2)).orElse(null);
    }

    public final cfc c(chv chvVar) {
        chv chvVar2 = chv.AUDIO_SOURCE_MEDIA;
        int ordinal = chvVar.ordinal();
        if (ordinal != 0) {
            if (ordinal != 1) {
                if (ordinal != 2) {
                    throw new AssertionError(String.format("Unrecognized source type: %s", chvVar));
                }
            } else {
                return (cfc) this.b.get();
            }
        }
        return this.j;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void d() {
        cgj cgjVar;
        if (this.d.J() && this.b.isPresent() && ((cfc) this.b.get()).h()) {
            cgjVar = (cgj) this.c.get(cfe.VOICE_CALL);
            hgz.at(cgjVar);
        } else if (this.j.h()) {
            cgjVar = (cgj) this.c.get(cfe.AUDIO_PLAYBACK);
            hgz.at(cgjVar);
        } else {
            cgjVar = null;
        }
        if (cgjVar != null) {
            ((lpe) ((lpe) a.e()).j("com/google/android/apps/miphone/aiai/captions/audiosource/impl/AudioSourceManagerImpl", "resetActiveAudioSource", 223, "AudioSourceManagerImpl.java")).v("AudioSourceManagerImpl.resetActiveAudioSource(): %s stream is available - posting new stream event", cgjVar.b.b);
            e(Optional.of(cgjVar.b));
            cgjVar.a();
            return;
        }
        e(Optional.empty());
    }

    public final void e(Optional optional) {
        synchronized (this.f) {
            this.h.set(optional);
        }
    }

    @Override // defpackage.cfc
    public final void f() {
        synchronized (this.g) {
            ((lpe) ((lpe) a.e()).j("com/google/android/apps/miphone/aiai/captions/audiosource/impl/AudioSourceManagerImpl", "destroy", 133, "AudioSourceManagerImpl.java")).H("AudioSourceManagerImpl.destroy(): Active source: %s. Started: %s", b(), this.i);
            if (this.i) {
                this.j.f();
                if (this.d.J()) {
                    this.b.ifPresent(new Consumer() { // from class: cge
                        @Override // java.util.function.Consumer
                        public final void accept(Object obj) {
                            ((cfc) obj).f();
                        }

                        public final /* synthetic */ Consumer andThen(Consumer consumer) {
                            return Consumer$CC.$default$andThen(this, consumer);
                        }
                    });
                }
                this.e.clear();
                this.i = false;
            }
        }
        e(Optional.empty());
    }

    @Override // defpackage.cfc
    public final void g(cfa cfaVar) {
        this.e.add(cfaVar);
        synchronized (this.g) {
            ((lpe) a.l().j("com/google/android/apps/miphone/aiai/captions/audiosource/impl/AudioSourceManagerImpl", "maybeStart", 165, "AudioSourceManagerImpl.java")).J("AudioSourceManagerImpl.start(). Starting source observers. Started: %s. isStreamCurrentlyAvailable: %s", this.i, h());
            if (!this.i) {
                cfc cfcVar = this.j;
                cgj cgjVar = (cgj) this.c.get(cfe.AUDIO_PLAYBACK);
                hgz.at(cgjVar);
                cfcVar.g(cgjVar);
                if (this.d.J()) {
                    this.b.ifPresent(new cgf(this, 1));
                }
                this.i = true;
                return;
            }
            synchronized (this.f) {
                if (!h()) {
                    return;
                }
                cgh cghVar = (cgh) ((Optional) this.h.get()).get();
                cfaVar.b(cghVar.d, cghVar.c, cghVar.b, cghVar.a);
            }
        }
    }

    @Override // defpackage.cfc
    public final boolean h() {
        chv b = b();
        if (b != null && c(b).h()) {
            return true;
        }
        return false;
    }
}
