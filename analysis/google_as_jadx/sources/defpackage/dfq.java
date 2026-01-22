package defpackage;

import j$.time.Instant;
import j$.util.Objects;
import j$.util.Optional;
import j$.util.function.Consumer$CC;
import java.io.File;
import java.util.Locale;
import java.util.function.Consumer;
/* compiled from: PG */
/* renamed from: dfq  reason: default package */
/* loaded from: classes.dex */
final class dfq implements cxc {
    final /* synthetic */ dfr a;

    public dfq(dfr dfrVar) {
        this.a = dfrVar;
    }

    @Override // defpackage.cxc
    public final void e() {
        this.a.d.b().a();
        dfr dfrVar = this.a;
        dfrVar.j = dfrVar.j.map(new dfp(2));
    }

    @Override // defpackage.cxc
    public final void h() {
        this.a.d.b().b();
        dfr dfrVar = this.a;
        dfrVar.j = dfrVar.j.map(new dfp(0));
    }

    @Override // defpackage.cxc
    public final void m() {
        dfr dfrVar = this.a;
        dfrVar.k = dfrVar.k.map(new dfp(3));
    }

    /* JADX WARN: Type inference failed for: r13v10, types: [dgk, java.lang.Object] */
    @Override // defpackage.cxc
    public final void n(chu chuVar) {
        this.a.b.a(chuVar);
        dfr dfrVar = this.a;
        chq chqVar = chq.USER_INPUT;
        if (chqVar != null) {
            chs chsVar = (chs) chuVar;
            String str = chsVar.a;
            if (str != null) {
                Instant instant = chsVar.b;
                if (instant != null) {
                    final deq deqVar = new deq(instant, chqVar, str);
                    hgz.an(!deqVar.c.trim().isEmpty(), "Text field is empty.");
                    dfr dfrVar2 = this.a;
                    final pac pacVar = new pac(dfrVar2, null);
                    final Optional of = Optional.of((Locale) dfrVar2.p.get());
                    Optional empty = Optional.empty();
                    try {
                        if (dfrVar.g.k.isPresent()) {
                            empty = Optional.of(dgm.a((String) dfrVar.g.k.get()));
                        }
                    } catch (IllegalArgumentException e) {
                        ((lpe) ((lpe) ((lpe) dfr.a.g()).i(e)).j("com/google/android/apps/miphone/aiai/captions/tulip/runner/impl/CallSessionImpl", "playText", (char) 422, "CallSessionImpl.java")).s("Illegal tts voice name. Falling back to default voice.");
                    }
                    final deo deoVar = (deo) dfrVar.d.a();
                    hgz.an(deoVar.b.f(), "ContentPlayerImpl::playMessageToUplink(): Not initialized.");
                    deoVar.k.set(true);
                    deoVar.e.isPresent();
                    String absolutePath = deoVar.i.getAbsolutePath();
                    dge dgeVar = deoVar.c;
                    Instant instant2 = deqVar.a;
                    String str2 = deqVar.c;
                    final String str3 = absolutePath + File.separator + (instant2.toEpochMilli() + "_" + dep.a(str2) + dgeVar.c);
                    final dgg a = dgh.a();
                    a.d(str3);
                    a.e(str2);
                    Objects.requireNonNull(a);
                    of.ifPresent(new Consumer() { // from class: deg
                        @Override // java.util.function.Consumer
                        public final void accept(Object obj) {
                            dgg.this.c((Locale) obj);
                        }

                        public final /* synthetic */ Consumer andThen(Consumer consumer) {
                            return Consumer$CC.$default$andThen(this, consumer);
                        }
                    });
                    empty.ifPresent(new Consumer() { // from class: deh
                        @Override // java.util.function.Consumer
                        public final void accept(Object obj) {
                            dgg dggVar = a;
                            dgm dgmVar = (dgm) obj;
                            dggVar.f(dgmVar);
                            if (dgmVar.equals(dgm.CUSTOM_ENGINE_VOICE)) {
                                Optional optional = of;
                                deo deoVar2 = deo.this;
                                optional.isPresent();
                                dggVar.b(((dgn) deoVar2.f.get()).a((Locale) optional.get()));
                            }
                        }

                        public final /* synthetic */ Consumer andThen(Consumer consumer) {
                            return Consumer$CC.$default$andThen(this, consumer);
                        }
                    });
                    mgb.Q(lys.g(lys.h(lys.h(lxz.h(maf.q(deoVar.e.get().d(a.a())), Exception.class, new lzc() { // from class: dei
                        @Override // defpackage.lzc
                        public final man a(Object obj) {
                            if (r2 != 0) {
                                deoVar.k.set(false);
                                return mgb.H((Exception) obj);
                            }
                            return deoVar.m;
                        }
                    }, deoVar.d), new lzc() { // from class: dei
                        @Override // defpackage.lzc
                        public final man a(Object obj) {
                            if (r2 != 0) {
                                deoVar.k.set(false);
                                return mgb.H((Exception) obj);
                            }
                            return deoVar.m;
                        }
                    }, deoVar.d), new lzc() { // from class: dej
                        @Override // defpackage.lzc
                        public final man a(Object obj) {
                            Void r8 = (Void) obj;
                            String str4 = str3;
                            ((lpe) ((lpe) deo.a.c()).j("com/google/android/apps/miphone/aiai/captions/tulip/calluplinkcontrol/impl/ContentPlayerImpl", "playTtsMessage", 191, "ContentPlayerImpl.java")).v("ContentPlayerImpl::playMessageToUplink(): File created. File name: %s", str4);
                            File file = new File(str4);
                            dhh dhhVar = deo.this.h;
                            hgz.an(((dhu) dhhVar).e.f(), "UplinkPlayerImpl::playAudioFile(): not initialized.");
                            deq deqVar2 = deqVar;
                            pac pacVar2 = pacVar;
                            try {
                                ((lpe) ((lpe) dhu.a.c()).j("com/google/android/apps/miphone/aiai/captions/tulip/uplink/impl/UplinkPlayerImpl", "playAudioFile", 137, "UplinkPlayerImpl.java")).s("UplinkPlayerImpl::playAudioFile(): Playback started.");
                                ((dhu) dhhVar).g = new nzn(deqVar2, pacVar2, ((dhu) dhhVar).c);
                                return ((dhu) dhhVar).f.f(file, ((dhu) dhhVar).g, new ixj(((dhu) dhhVar).b));
                            } catch (ixq e2) {
                                return mgb.H(new dhi(e2));
                            }
                        }
                    }, deoVar.d), new kza() { // from class: dek
                        @Override // defpackage.kza
                        public final Object a(Object obj) {
                            Boolean bool = (Boolean) obj;
                            String str4 = str3;
                            ((lpe) ((lpe) deo.a.c()).j("com/google/android/apps/miphone/aiai/captions/tulip/calluplinkcontrol/impl/ContentPlayerImpl", "playTtsMessage", 200, "ContentPlayerImpl.java")).v("ContentPlayerImpl::playMessageToUplink(): About to delete %s", str4);
                            deo.this.k.set(false);
                            new File(str4).delete();
                            return null;
                        }
                    }, deoVar.d), new dfm(dfrVar, 0), dfrVar.e);
                    return;
                }
                throw new NullPointerException("Null timestamp");
            }
            throw new NullPointerException("Null text");
        }
        throw new NullPointerException("Null captionType");
    }

    /* JADX WARN: Type inference failed for: r0v6, types: [dfu, java.lang.Object] */
    @Override // defpackage.cxc
    public final void o(int i) {
        man H;
        deo deoVar = (deo) this.a.d.a();
        if (deoVar.k.get()) {
            ((lpe) ((lpe) deo.a.e()).j("com/google/android/apps/miphone/aiai/captions/tulip/calluplinkcontrol/impl/ContentPlayerImpl", "playSound", 213, "ContentPlayerImpl.java")).s("ContentPlayerImpl::playSound(): decided not to play the sound, TTS is being played.");
        } else if (deoVar.l.compareAndSet(false, true)) {
            deoVar.j.isPresent();
            byte[] a = deoVar.j.get().a(i);
            deoVar.l.set(true);
            dhh dhhVar = deoVar.h;
            hgz.an(((dhu) dhhVar).e.f(), "UplinkPlayerImpl::playAudioData(): not initialized.");
            try {
                H = ((dhu) dhhVar).f.a(a);
            } catch (ixq e) {
                H = mgb.H(new dhi(e));
            }
            deoVar.m = lys.g(maf.q(H), new dem(deoVar, 0), deoVar.d);
            mgb.Q(deoVar.m, new den(), deoVar.d);
        } else {
            ((lpe) ((lpe) deo.a.e()).j("com/google/android/apps/miphone/aiai/captions/tulip/calluplinkcontrol/impl/ContentPlayerImpl", "playSound", 220, "ContentPlayerImpl.java")).s("ContentPlayerImpl::playSound(): decided not to play the sound, another sound is being played.");
        }
    }
}
