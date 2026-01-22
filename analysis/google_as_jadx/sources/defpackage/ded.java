package defpackage;

import android.content.Context;
import j$.util.Collection;
import j$.util.Optional;
import j$.util.function.Consumer$CC;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.Callable;
import java.util.function.Consumer;
/* compiled from: PG */
/* renamed from: ded  reason: default package */
/* loaded from: classes.dex */
public final class ded implements ddx {
    public static final /* synthetic */ int m = 0;
    private static final lph n = flc.a;
    public final ihp a = ihp.a(getClass());
    public final Optional b;
    public final Context c;
    public final maq d;
    public final Optional e;
    public final Optional f;
    public ixb g;
    public deo h;
    public dhg i;
    public final dhk j;
    public final bdy k;
    public final nzn l;
    private volatile man o;

    public ded(bdy bdyVar, nzn nznVar, dhk dhkVar, Optional optional, Optional optional2, Optional optional3, Context context, maq maqVar) {
        this.k = bdyVar;
        this.l = nznVar;
        this.j = dhkVar;
        this.b = optional;
        this.c = context;
        this.e = optional2;
        this.d = maqVar;
        this.f = optional.flatMap(new dec(optional3, 1));
    }

    @Override // defpackage.ddx
    public final ddy a() {
        this.a.c();
        deo deoVar = this.h;
        hgz.at(deoVar);
        return deoVar;
    }

    @Override // defpackage.ddx
    public final dhg b() {
        this.a.c();
        dhg dhgVar = this.i;
        hgz.at(dhgVar);
        return dhgVar;
    }

    @Override // defpackage.ddx
    public final man c(final chv chvVar) {
        this.o = this.a.b(new lab() { // from class: deb
            @Override // defpackage.lab
            public final Object a() {
                final ixb ixdVar;
                chv chvVar2 = chv.AUDIO_SOURCE_MEDIA;
                ded dedVar = ded.this;
                dhk dhkVar = dedVar.j;
                final chv chvVar3 = chvVar;
                int ordinal = chvVar3.ordinal();
                if (ordinal != 1) {
                    if (ordinal == 2) {
                        Context context = dhkVar.a;
                        ixdVar = new dhv(context, ftc.N(context));
                    } else {
                        throw new IllegalStateException(String.format(Locale.US, "internalInitialize(): Illegal audio source: %s", chvVar3));
                    }
                } else if (dhkVar.b.ac()) {
                    ixdVar = new iwx(new ixd(dhkVar.a));
                } else {
                    ixdVar = new ixd(dhkVar.a);
                }
                bdy bdyVar = dedVar.k;
                lph lphVar = dwy.a;
                final deo deoVar = new deo(new dhu(new ixs(dwu.a), dvg.a, (nzn) bdyVar.a), dedVar.b, dedVar.e, dedVar.f, dedVar.d, dedVar.c);
                dedVar.g = ixdVar;
                dedVar.h = deoVar;
                dedVar.i = dedVar.l.R(chvVar3, ixdVar);
                ((lpe) ((lpe) deo.a.c()).j("com/google/android/apps/miphone/aiai/captions/tulip/calluplinkcontrol/impl/ContentPlayerImpl", "initialize", 90, "ContentPlayerImpl.java")).s("ContentPlayerImpl::initialize().");
                return deoVar.b.b(new lab() { // from class: def
                    /* JADX WARN: Type inference failed for: r11v8, types: [dgk, java.lang.Object] */
                    @Override // defpackage.lab
                    public final Object a() {
                        man manVar;
                        man[] manVarArr = new man[2];
                        deo deoVar2 = deo.this;
                        manVarArr[0] = deoVar2.d.b(new del(deoVar2, 1));
                        chv chvVar4 = chv.AUDIO_SOURCE_MEDIA;
                        final chv chvVar5 = chvVar3;
                        final ixb ixbVar = ixdVar;
                        dhh dhhVar = deoVar2.h;
                        int ordinal2 = chvVar5.ordinal();
                        if (ordinal2 != 1) {
                            if (ordinal2 != 2) {
                                manVar = mgb.H(new IllegalStateException(String.format(Locale.US, "initialize(): Illegal audio source: %s", chvVar5)));
                                manVarArr[1] = manVar;
                                ArrayList arrayList = new ArrayList(Arrays.asList(manVarArr));
                                deoVar2.e.isPresent();
                                arrayList.add(deoVar2.e.get().b());
                                return lys.g(mgb.E(arrayList), new kza() { // from class: dee
                                    @Override // defpackage.kza
                                    public final Object a(Object obj) {
                                        List list = (List) obj;
                                        lph lphVar2 = deo.a;
                                        return null;
                                    }
                                }, deoVar2.d);
                            }
                            ((dhu) dhhVar).c = new dhj();
                        } else {
                            dhu dhuVar = (dhu) dhhVar;
                            dhuVar.c = dhuVar.h.R(chvVar5, ixbVar);
                        }
                        final dhu dhuVar2 = (dhu) dhhVar;
                        if (dhuVar2.d != null) {
                            ((lpe) ((lpe) dhu.a.h()).j("com/google/android/apps/miphone/aiai/captions/tulip/uplink/impl/UplinkPlayerImpl", "initialize", 88, "UplinkPlayerImpl.java")).s("Initialization request before calling shutdown. Will not reinitialize...");
                        }
                        dhuVar2.d = dhuVar2.e.b(new lab() { // from class: dhs
                            @Override // defpackage.lab
                            public final Object a() {
                                final dhu dhuVar3 = dhu.this;
                                final chv chvVar6 = chvVar5;
                                final ixb ixbVar2 = ixbVar;
                                return dhuVar3.b.b(new Callable() { // from class: dht
                                    @Override // java.util.concurrent.Callable
                                    public final Object call() {
                                        ((lpe) ((lpe) dhu.a.c()).j("com/google/android/apps/miphone/aiai/captions/tulip/uplink/impl/UplinkPlayerImpl", "internalInitialize", 102, "UplinkPlayerImpl.java")).v("UplinkPlayerImpl::internalInitialize(): Initializing.... Audio Source: %s", chvVar6);
                                        dhu dhuVar4 = dhu.this;
                                        try {
                                            dhuVar4.f.c(ixbVar2);
                                            return null;
                                        } catch (ixq e) {
                                            throw new dhi(e);
                                        }
                                    }
                                });
                            }
                        });
                        manVar = dhuVar2.d;
                        manVarArr[1] = manVar;
                        ArrayList arrayList2 = new ArrayList(Arrays.asList(manVarArr));
                        deoVar2.e.isPresent();
                        arrayList2.add(deoVar2.e.get().b());
                        return lys.g(mgb.E(arrayList2), new kza() { // from class: dee
                            @Override // defpackage.kza
                            public final Object a(Object obj) {
                                List list = (List) obj;
                                lph lphVar2 = deo.a;
                                return null;
                            }
                        }, deoVar2.d);
                    }
                });
            }
        });
        return this.o;
    }

    @Override // defpackage.ddx
    public final man d() {
        man manVar = this.o;
        if (manVar == null) {
            ((lpe) ((lpe) n.f()).j("com/google/android/apps/miphone/aiai/captions/tulip/calluplinkcontrol/impl/CallUplinkControllerImpl", "shutdown", 119, "CallUplinkControllerImpl.java")).s("CallUplinkControllerImpl::shutdown(): not initialized - skipping.");
            return mai.a;
        }
        this.o = null;
        return lys.g(lys.h(maf.q(manVar), new lzc() { // from class: ddz
            /* JADX WARN: Type inference failed for: r0v7, types: [dgk, java.lang.Object] */
            @Override // defpackage.lzc
            public final man a(Object obj) {
                man g;
                Void r7 = (Void) obj;
                deo deoVar = ded.this.h;
                hgz.at(deoVar);
                ((lpe) ((lpe) deo.a.c()).j("com/google/android/apps/miphone/aiai/captions/tulip/calluplinkcontrol/impl/ContentPlayerImpl", "shutdown", 256, "ContentPlayerImpl.java")).s("ContentPlayerImpl::shutdown(): Shutting down...");
                man[] manVarArr = new man[2];
                manVarArr[0] = deoVar.d.b(new del(deoVar, 0));
                ((lpe) ((lpe) dhu.a.f()).j("com/google/android/apps/miphone/aiai/captions/tulip/uplink/impl/UplinkPlayerImpl", "shutdown", 190, "UplinkPlayerImpl.java")).s("UplinkPlayerImpl::shutdown(): Uplink player is shutting down...");
                final dhu dhuVar = (dhu) deoVar.h;
                man manVar2 = dhuVar.d;
                if (manVar2 == null) {
                    ((lpe) ((lpe) dhu.a.f()).j("com/google/android/apps/miphone/aiai/captions/tulip/uplink/impl/UplinkPlayerImpl", "shutdown", 195, "UplinkPlayerImpl.java")).s("UplinkPlayerImpl::shutdown(): Uplink player was not initialized - skipping.");
                    g = mai.a;
                } else {
                    dhuVar.d = null;
                    g = lys.g(lys.h(maf.q(manVar2), new lzc() { // from class: dhq
                        @Override // defpackage.lzc
                        public final man a(Object obj2) {
                            Void r1 = (Void) obj2;
                            dhu dhuVar2 = dhu.this;
                            return dhuVar2.f.b(dhuVar2.b);
                        }
                    }, dhuVar.b), new kza() { // from class: dhr
                        @Override // defpackage.kza
                        public final Object a(Object obj2) {
                            Void r1 = (Void) obj2;
                            dhu.this.e.d();
                            return null;
                        }
                    }, dhuVar.b);
                }
                manVarArr[1] = g;
                ArrayList arrayList = new ArrayList(Arrays.asList(manVarArr));
                deoVar.e.isPresent();
                arrayList.add(deoVar.e.get().c());
                return lys.g(mgb.E(arrayList), new dem(deoVar, 1), deoVar.d);
            }
        }, this.d), new kza() { // from class: dea
            /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object, java.util.concurrent.ConcurrentMap] */
            /* JADX WARN: Type inference failed for: r1v0, types: [java.lang.Object, java.util.concurrent.ConcurrentMap] */
            @Override // defpackage.kza
            public final Object a(Object obj) {
                Void r4 = (Void) obj;
                ded dedVar = ded.this;
                dedVar.h = null;
                nzn nznVar = dedVar.l;
                ArrayList arrayList = new ArrayList(nznVar.c.values());
                nznVar.c.clear();
                Collection.EL.forEach(arrayList, new Consumer() { // from class: dhm
                    @Override // java.util.function.Consumer
                    public final void accept(Object obj2) {
                        ((dho) obj2).a();
                    }

                    public final /* synthetic */ Consumer andThen(Consumer consumer) {
                        return Consumer$CC.$default$andThen(this, consumer);
                    }
                });
                dhg dhgVar = dedVar.i;
                hgz.at(dhgVar);
                dhgVar.b();
                dedVar.i = null;
                ixb ixbVar = dedVar.g;
                hgz.at(ixbVar);
                ixbVar.b();
                dedVar.g = null;
                dedVar.a.d();
                return null;
            }
        }, this.d);
    }
}
