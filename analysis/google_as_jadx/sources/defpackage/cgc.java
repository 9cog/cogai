package defpackage;

import android.media.AudioManager;
import android.media.AudioRecordingConfiguration;
import android.os.Process;
import j$.util.Collection;
import j$.util.concurrent.ConcurrentHashMap;
import j$.util.function.Consumer$CC;
import j$.util.function.Function$CC;
import j$.util.function.Predicate$CC;
import j$.util.stream.Stream;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Executor;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;
/* compiled from: PG */
/* renamed from: cgc  reason: default package */
/* loaded from: classes.dex */
public final class cgc implements cez {
    public static final lph a = flc.a;
    public final Executor b;
    public final mar c;
    public final AudioManager d;
    public volatile boolean e = false;
    public final ConcurrentHashMap f = new ConcurrentHashMap();
    public final ConcurrentHashMap g = new ConcurrentHashMap();
    private final Object j = new Object();
    final AudioManager.AudioRecordingCallback i = new cgb(this);
    public final int h = Process.myUid();

    public cgc(AudioManager audioManager, mar marVar) {
        this.d = audioManager;
        this.c = marVar;
        this.b = new mbb(marVar);
    }

    private final lgq f(List list) {
        Stream map = Collection.EL.stream(list).filter(new Predicate() { // from class: cfx
            public final /* synthetic */ Predicate and(Predicate predicate) {
                return Predicate$CC.$default$and(this, predicate);
            }

            public final /* synthetic */ Predicate negate() {
                return Predicate$CC.$default$negate(this);
            }

            public final /* synthetic */ Predicate or(Predicate predicate) {
                return Predicate$CC.$default$or(this, predicate);
            }

            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                if (((AudioRecordingConfiguration) obj).getClientUid() != cgc.this.h) {
                    return true;
                }
                return false;
            }
        }).map(new Function() { // from class: cfy
            @Override // java.util.function.Function
            /* renamed from: andThen */
            public final /* synthetic */ Function mo39andThen(Function function) {
                return Function$CC.$default$andThen(this, function);
            }

            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                AudioRecordingConfiguration audioRecordingConfiguration = (AudioRecordingConfiguration) obj;
                lph lphVar = cgc.a;
                return new cex(audioRecordingConfiguration.getClientAudioSource(), audioRecordingConfiguration.getClientUid());
            }

            public final /* synthetic */ Function compose(Function function) {
                return Function$CC.$default$compose(this, function);
            }
        });
        int i = lgq.d;
        return (lgq) map.collect(led.a);
    }

    @Override // defpackage.cez
    public final lgq a() {
        return f(this.d.getActiveRecordingConfigurations());
    }

    @Override // defpackage.cez
    public final /* synthetic */ void b(cey ceyVar, Executor executor) {
        c(ceyVar, executor, false);
    }

    @Override // defpackage.cez
    public final void c(cey ceyVar, Executor executor, boolean z) {
        synchronized (this.j) {
            if (this.f.isEmpty() && this.g.isEmpty()) {
                this.d.registerAudioRecordingCallback(this.i, null);
                ((lpe) ((lpe) a.e()).j("com/google/android/apps/miphone/aiai/captions/audiosource/impl/AudioRecordingMonitorImpl", "addListener", 80, "AudioRecordingMonitorImpl.java")).s("AudioRecordingMonitorImpl::addListener() - callback registered");
            }
            ((lpe) ((lpe) a.e()).j("com/google/android/apps/miphone/aiai/captions/audiosource/impl/AudioRecordingMonitorImpl", "addListener", 82, "AudioRecordingMonitorImpl.java")).s("AudioRecordingMonitorImpl::addListener() - adding listener");
            if (z) {
                this.g.put(ceyVar, executor);
            } else {
                this.f.put(ceyVar, executor);
            }
        }
    }

    @Override // defpackage.cez
    public final void d(cey ceyVar) {
        if (!this.f.containsKey(ceyVar) && !this.g.containsKey(ceyVar)) {
            ((lpe) ((lpe) a.h()).j("com/google/android/apps/miphone/aiai/captions/audiosource/impl/AudioRecordingMonitorImpl", "removeListener", 96, "AudioRecordingMonitorImpl.java")).s("AudioRecordingMonitorImpl::removeListener() - listener is not registered");
            return;
        }
        synchronized (this.j) {
            lph lphVar = a;
            ((lpe) ((lpe) lphVar.e()).j("com/google/android/apps/miphone/aiai/captions/audiosource/impl/AudioRecordingMonitorImpl", "removeListener", 101, "AudioRecordingMonitorImpl.java")).s("AudioRecordingMonitorImpl::removeListener() - removing listener");
            this.f.remove(ceyVar);
            this.g.remove(ceyVar);
            if (this.f.isEmpty() && this.g.isEmpty()) {
                this.d.unregisterAudioRecordingCallback(this.i);
                ((lpe) ((lpe) lphVar.e()).j("com/google/android/apps/miphone/aiai/captions/audiosource/impl/AudioRecordingMonitorImpl", "removeListener", 107, "AudioRecordingMonitorImpl.java")).s("AudioRecordingMonitorImpl::removeListener() - callback unregistered");
            }
        }
    }

    public final void e(ConcurrentHashMap concurrentHashMap, List list) {
        final lgq f = f(list);
        Collection.EL.stream(concurrentHashMap.entrySet()).forEach(new Consumer() { // from class: cfw
            @Override // java.util.function.Consumer
            public final void accept(Object obj) {
                Map.Entry entry = (Map.Entry) obj;
                lph lphVar = cgc.a;
                ((Executor) entry.getValue()).execute(new cga(entry, lgq.this, 1));
            }

            public final /* synthetic */ Consumer andThen(Consumer consumer) {
                return Consumer$CC.$default$andThen(this, consumer);
            }
        });
    }
}
