package defpackage;

import j$.util.Optional;
import j$.util.function.Function$CC;
import java.util.Set;
import java.util.function.Function;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PG */
/* renamed from: cgj  reason: default package */
/* loaded from: classes.dex */
public final class cgj implements cfa {
    public final cfe a;
    public volatile cgh b;
    final /* synthetic */ cgk c;

    public cgj(cgk cgkVar, cfe cfeVar) {
        this.c = cgkVar;
        this.a = cfeVar;
    }

    private final boolean f() {
        boolean booleanValue;
        synchronized (this.c.f) {
            booleanValue = ((Boolean) ((Optional) this.c.h.get()).map(new Function() { // from class: cgi
                @Override // java.util.function.Function
                /* renamed from: andThen */
                public final /* synthetic */ Function mo39andThen(Function function) {
                    return Function$CC.$default$andThen(this, function);
                }

                @Override // java.util.function.Function
                public final Object apply(Object obj) {
                    boolean z;
                    if (((cgh) obj).e.a == cgj.this.a) {
                        z = true;
                    } else {
                        z = false;
                    }
                    return Boolean.valueOf(z);
                }

                public final /* synthetic */ Function compose(Function function) {
                    return Function$CC.$default$compose(this, function);
                }
            }).orElse(false)).booleanValue();
        }
        return booleanValue;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void a() {
        for (cfa cfaVar : this.c.e) {
            cfaVar.b(this.b.d, this.b.c, this.b.b, this.b.a);
        }
    }

    @Override // defpackage.cfa
    public final void b(Optional optional, int i, chv chvVar, int i2) {
        ((lpe) ((lpe) cgk.a.e()).j("com/google/android/apps/miphone/aiai/captions/audiosource/impl/AudioSourceManagerImpl$ObserverHandler", "onNewStreamStart", 246, "AudioSourceManagerImpl.java")).G("ObserverHandler.onNewStreamStart(): Observer handler for source: %s. Package: %s", chvVar, optional);
        Optional.empty();
        if (chvVar != null) {
            if (optional != null) {
                this.b = new cgh(i2, chvVar, i, optional, this);
                synchronized (this.c.f) {
                    if (((Optional) this.c.h.get()).isPresent()) {
                        chv chvVar2 = ((cgh) ((Optional) this.c.h.get()).get()).b;
                        if (chvVar.d <= chvVar2.d && (chvVar == chvVar2 || this.c.c(chvVar) != this.c.c(chvVar2))) {
                            ((lpe) ((lpe) cgk.a.f()).j("com/google/android/apps/miphone/aiai/captions/audiosource/impl/AudioSourceManagerImpl$ObserverHandler", "onNewStreamStart", 270, "AudioSourceManagerImpl.java")).G("ObserverHandler.onNewStreamStart(): There is still an active audio source with higher or equal priority: %s in process. Not switching to: %s", chvVar2, chvVar);
                            return;
                        }
                        ((lpe) ((lpe) cgk.a.f()).j("com/google/android/apps/miphone/aiai/captions/audiosource/impl/AudioSourceManagerImpl$ObserverHandler", "onNewStreamStart", 276, "AudioSourceManagerImpl.java")).G("ObserverHandler.onNewStreamStart(): There is still an active audio source: %s in process but its priority is less than the new one: %s", chvVar2, chvVar);
                    }
                    this.c.e(Optional.of(this.b));
                    a();
                    return;
                }
            }
            throw new NullPointerException("Null packageName");
        }
        throw new NullPointerException("Null audioSource");
    }

    @Override // defpackage.cfa
    public final void c(Set set) {
        ((lpe) ((lpe) cgk.a.e()).j("com/google/android/apps/miphone/aiai/captions/audiosource/impl/AudioSourceManagerImpl$ObserverHandler", "onStreamOptedOut", 332, "AudioSourceManagerImpl.java")).v("ObserverHandler.onStreamOptedOut(): Observer handler for source: '%s'.", this.c.b());
        for (cfa cfaVar : this.c.e) {
            cfaVar.c(set);
        }
    }

    @Override // defpackage.cfa
    public final void d() {
        ((lpe) ((lpe) cgk.a.f()).j("com/google/android/apps/miphone/aiai/captions/audiosource/impl/AudioSourceManagerImpl$ObserverHandler", "onStreamPause", 290, "AudioSourceManagerImpl.java")).v("ObserverHandler.onStreamPause(): Observer handler for source : '%s'.", this.c.b());
        if (!f()) {
            ((lpe) ((lpe) cgk.a.f()).j("com/google/android/apps/miphone/aiai/captions/audiosource/impl/AudioSourceManagerImpl$ObserverHandler", "onStreamPause", 295, "AudioSourceManagerImpl.java")).v("ObserverHandler.onStreamPause(): Handler '%s' is not active - skipping the event.", this.a);
            return;
        }
        for (cfa cfaVar : this.c.e) {
            cfaVar.d();
        }
        this.c.d();
    }

    @Override // defpackage.cfa
    public final void e() {
        ((lpe) ((lpe) cgk.a.f()).j("com/google/android/apps/miphone/aiai/captions/audiosource/impl/AudioSourceManagerImpl$ObserverHandler", "onStreamStop", 312, "AudioSourceManagerImpl.java")).v("ObserverHandler.onStreamStop(): Observer handler for source: '%s'.", this.c.b());
        if (!f()) {
            ((lpe) ((lpe) cgk.a.f()).j("com/google/android/apps/miphone/aiai/captions/audiosource/impl/AudioSourceManagerImpl$ObserverHandler", "onStreamStop", 316, "AudioSourceManagerImpl.java")).v("ObserverHandler.onStreamStop(): Handler '%s' is not active - skipping the event.", this.a);
            return;
        }
        for (cfa cfaVar : this.c.e) {
            cfaVar.e();
        }
        this.c.d();
    }
}
