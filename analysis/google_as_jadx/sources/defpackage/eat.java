package defpackage;

import android.content.AttributionSource;
import j$.util.concurrent.ConcurrentHashMap;
import java.io.IOException;
import java.io.InputStream;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
/* compiled from: PG */
/* renamed from: eat  reason: default package */
/* loaded from: classes.dex */
public final class eat implements eaq {
    public static final lph a = fla.a;
    public final ear b;
    public AttributionSource e;
    public final bdy f;
    public pac g;
    public final AtomicBoolean d = new AtomicBoolean(false);
    public final ConcurrentHashMap c = new ConcurrentHashMap();

    public eat(ear earVar, bdy bdyVar) {
        this.b = earVar;
        this.f = bdyVar;
    }

    @Override // defpackage.eaq
    public final InputStream a(Long l) {
        if (this.c.containsKey(l)) {
            eas easVar = (eas) this.c.get(l);
            hgz.at(easVar);
            return easVar.a;
        }
        return null;
    }

    @Override // defpackage.eaq
    public final void b() {
        lph lphVar = a;
        ((lpe) ((lpe) lphVar.f()).j("com/google/android/apps/miphone/aiai/common/audio/impl/AudioListeningSessionImpl", "stopListeningAndCleanUpSession", 124, "AudioListeningSessionImpl.java")).s("#stopListeningAndCleanUpSession");
        if (!this.d.compareAndSet(true, false)) {
            ((lpe) ((lpe) lphVar.f()).j("com/google/android/apps/miphone/aiai/common/audio/impl/AudioListeningSessionImpl", "stopListeningAndCleanUpSession", 126, "AudioListeningSessionImpl.java")).s("Session not running");
        } else {
            this.b.c();
        }
        for (Map.Entry entry : this.c.entrySet()) {
            try {
                ((eas) entry.getValue()).b.close();
            } catch (IOException e) {
                throw new eap(String.format("Failed to close stream [%d]", entry.getKey()), e);
            }
        }
        this.c.clear();
    }
}
