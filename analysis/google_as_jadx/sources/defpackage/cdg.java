package defpackage;

import android.media.AudioPlaybackConfiguration;
import j$.util.Collection;
import j$.util.Optional;
import j$.util.function.Function$CC;
import j$.util.function.Predicate$CC;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.TimeUnit;
import java.util.function.Function;
import java.util.function.Predicate;
/* compiled from: PG */
/* renamed from: cdg  reason: default package */
/* loaded from: classes.dex */
final class cdg implements maa {
    final /* synthetic */ List a;
    final /* synthetic */ cdh b;

    public cdg(cdh cdhVar, List list) {
        this.a = list;
        this.b = cdhVar;
    }

    @Override // defpackage.maa
    public final void a(Throwable th) {
        ((lpe) ((lpe) ((lpe) cdi.a.g()).i(th)).j("com/google/android/apps/miphone/aiai/captions/activation/impl/ActivationManagerImpl$3$1", "onFailure", (char) 271, "ActivationManagerImpl.java")).s("onPlaybackConfigChanged(): resource manager init failed");
    }

    @Override // defpackage.maa
    public final /* bridge */ /* synthetic */ void b(Object obj) {
        final cct c;
        if (((Boolean) obj).booleanValue()) {
            cdh cdhVar = this.b;
            List list = this.a;
            final cdi cdiVar = cdhVar.a;
            Optional e = cdiVar.e();
            if (!e.isEmpty()) {
                Optional findFirst = Collection.EL.stream(list).filter(new Predicate() { // from class: cdc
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
                    public final boolean test(Object obj2) {
                        AudioPlaybackConfiguration audioPlaybackConfiguration = (AudioPlaybackConfiguration) obj2;
                        lph lphVar = cdi.a;
                        if ((audioPlaybackConfiguration.getAudioAttributes().getUsage() == 1 || audioPlaybackConfiguration.getAudioAttributes().getUsage() == 0) && audioPlaybackConfiguration.getPlayerState() == 2) {
                            return true;
                        }
                        return false;
                    }
                }).findFirst();
                if (findFirst.isPresent()) {
                    final String str = (String) findFirst.map(new Function() { // from class: ccw
                        @Override // java.util.function.Function
                        /* renamed from: andThen */
                        public final /* synthetic */ Function mo39andThen(Function function) {
                            return Function$CC.$default$andThen(this, function);
                        }

                        @Override // java.util.function.Function
                        public final Object apply(Object obj2) {
                            return cdi.this.c.getNameForUid(((AudioPlaybackConfiguration) obj2).getClientUid());
                        }

                        public final /* synthetic */ Function compose(Function function) {
                            return Function$CC.$default$compose(this, function);
                        }
                    }).orElse("");
                    if (cdiVar.d.p().contains(str) && (c = cdiVar.c()) != cct.NONE) {
                        cdiVar.k.ifPresent(new ccz(1));
                        final Locale locale = (Locale) e.get();
                        cdiVar.k = Optional.of(mgb.K(new lzb() { // from class: ccy
                            @Override // defpackage.lzb
                            public final man a() {
                                final cdi cdiVar2 = cdi.this;
                                final cct cctVar = c;
                                final Locale locale2 = locale;
                                final String str2 = str;
                                dor.a(new Runnable() { // from class: ccx
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        for (ccu ccuVar : cdi.this.l) {
                                            String str3 = str2;
                                            Locale locale3 = locale2;
                                            ccuVar.c(cctVar, locale3, str3);
                                        }
                                    }
                                });
                                return mai.a;
                            }
                        }, chw.b.toSeconds(), TimeUnit.SECONDS, cdiVar.e));
                        return;
                    }
                    return;
                }
                cdiVar.k.ifPresent(new ccz(0));
                dor.a(new cda(cdiVar, 2));
                return;
            }
            ((lpe) cdi.a.l().j("com/google/android/apps/miphone/aiai/captions/activation/impl/ActivationManagerImpl", "checkMediaPlaybackState", 299, "ActivationManagerImpl.java")).s("checkMediaPlaybackState(), no matched locale");
        }
    }
}
