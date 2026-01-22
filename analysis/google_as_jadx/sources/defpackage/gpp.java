package defpackage;

import j$.util.Collection;
import j$.util.Optional;
import j$.util.function.Function$CC;
import java.io.File;
import java.util.HashMap;
import java.util.concurrent.Executor;
import java.util.function.Function;
/* compiled from: PG */
/* renamed from: gpp  reason: default package */
/* loaded from: classes.dex */
public final class gpp implements gpf {
    public static final lph a = fmf.a;
    final iwp b;
    final HashMap c = new HashMap();
    public final Executor d;

    public gpp(iwp iwpVar, mar marVar) {
        this.b = iwpVar;
        this.d = new mbb(marVar);
    }

    @Override // defpackage.gpf
    public final synchronized man a(final int i, final String str, final imd imdVar) {
        return mgb.N(new lzb() { // from class: gpj
            @Override // defpackage.lzb
            public final man a() {
                gpp gppVar = gpp.this;
                int i2 = i;
                HashMap hashMap = gppVar.c;
                String str2 = str;
                if (hashMap.containsKey(str2)) {
                    mbc mbcVar = ((gpo) gppVar.c.get(str2)).a;
                    if (!mbcVar.isDone()) {
                        if (((gpo) gppVar.c.get(str2)).b == i2) {
                            ((lpe) ((lpe) gpp.a.f()).j("com/google/android/apps/miphone/aiai/textclassifier/model/common/impl/ResourceDownloaderImpl", "downloadResource", 72, "ResourceDownloaderImpl.java")).v("[ResourceDownloaderImpl]: downloadResource: Another download of %s is in progress.", str2);
                            mbcVar.d(false);
                            return lys.h(mbcVar, new lzc() { // from class: gph
                                @Override // defpackage.lzc
                                public final man a(Object obj) {
                                    Boolean bool = (Boolean) obj;
                                    lph lphVar = gpp.a;
                                    return mgb.I(new gpe(Optional.empty(), true));
                                }
                            }, gppVar.d);
                        }
                        ((lpe) ((lpe) gpp.a.f()).j("com/google/android/apps/miphone/aiai/textclassifier/model/common/impl/ResourceDownloaderImpl", "downloadResource", 85, "ResourceDownloaderImpl.java")).v("[ResourceDownloaderImpl]: downloadResource: A new download of %s is executed, canceling previous download.", str2);
                        mbcVar.cancel(true);
                    }
                }
                imd imdVar2 = imdVar;
                mbc mbcVar2 = new mbc();
                gppVar.c.put(str2, new gpo(mbcVar2, i2));
                return gppVar.d(i2, str2, imdVar2, mbcVar2);
            }
        }, this.d);
    }

    @Override // defpackage.gpf
    public final man b(final String str, final String str2) {
        return mgb.N(new lzb() { // from class: gpi
            @Override // defpackage.lzb
            public final man a() {
                gpp gppVar = gpp.this;
                Optional c = gppVar.c(gppVar.b.b(str), str2);
                if (c.isPresent()) {
                    return mgb.I((String) c.get());
                }
                return mgb.G();
            }
        }, this.d);
    }

    @Override // defpackage.gpf
    public final Optional c(inv invVar, final String str) {
        if (invVar != null && !hgz.ay(str)) {
            return Collection.EL.stream(invVar.d()).map(new gpm(0)).map(new Function() { // from class: gpn
                @Override // java.util.function.Function
                /* renamed from: andThen */
                public final /* synthetic */ Function mo39andThen(Function function) {
                    return Function$CC.$default$andThen(this, function);
                }

                @Override // java.util.function.Function
                public final Object apply(Object obj) {
                    lph lphVar = gpp.a;
                    return ((String) obj) + File.separator + str;
                }

                public final /* synthetic */ Function compose(Function function) {
                    return Function$CC.$default$compose(this, function);
                }
            }).findFirst();
        }
        return Optional.empty();
    }

    public final synchronized man d(final int i, final String str, imd imdVar, final mbc mbcVar) {
        boolean z = true;
        hgz.ab(!hgz.ay(str), "checkDownloadArguments(): Resource name can't be empty.");
        if (i < 0) {
            z = false;
        }
        hgz.ab(z, "checkDownloadArguments(): Resource version must be non-negative.");
        this.b.d(inc.c(str, i), imdVar, new ofx() { // from class: gpk
            @Override // defpackage.ofx
            public final Object a(Object obj, Object obj2) {
                final String str2 = str;
                final int i2 = i;
                final mbc mbcVar2 = mbcVar;
                ijj ijjVar = (ijj) obj;
                Throwable th = (Throwable) obj2;
                if (th != null) {
                    ((lpe) ((lpe) gpp.a.h()).j("com/google/android/apps/miphone/aiai/textclassifier/model/common/impl/ResourceDownloaderImpl", "downloadResourceInner", 113, "ResourceDownloaderImpl.java")).E("[ResourceDownloaderImpl]: downloadResource(): Failed to register superpack manifest for: %s, download version: %s.", str2, i2);
                    ((lpe) ((lpe) gpp.a.l().i(th)).j("com/google/android/apps/miphone/aiai/textclassifier/model/common/impl/ResourceDownloaderImpl", "downloadResourceInner", 117, "ResourceDownloaderImpl.java")).s("[ResourceDownloaderImpl]: downloadResource()");
                    mbcVar2.n(new RuntimeException(th.getMessage()));
                    return ocn.a;
                } else if (ijjVar == null) {
                    ((lpe) ((lpe) gpp.a.h()).j("com/google/android/apps/miphone/aiai/textclassifier/model/common/impl/ResourceDownloaderImpl", "downloadResourceInner", 124, "ResourceDownloaderImpl.java")).E("[ResourceDownloaderImpl]: downloadResource(): Failed to register superpack manifest %s, download version: %s.", str2, i2);
                    ((lpe) ((lpe) gpp.a.l().i(null)).j("com/google/android/apps/miphone/aiai/textclassifier/model/common/impl/ResourceDownloaderImpl", "downloadResourceInner", 128, "ResourceDownloaderImpl.java")).s("[ResourceDownloaderImpl]: downloadResource()");
                    mbcVar2.d(false);
                    return ocn.a;
                } else {
                    final gpp gppVar = gpp.this;
                    ((lpe) ((lpe) gpp.a.f()).j("com/google/android/apps/miphone/aiai/textclassifier/model/common/impl/ResourceDownloaderImpl", "downloadResourceInner", 134, "ResourceDownloaderImpl.java")).E("[ResourceDownloaderImpl]: downloadResource(): Successfully loaded embedded superpacks manifest for '%s' (download version %s), starting to download superpack.", str2, i2);
                    ije e = ijf.e();
                    for (ino inoVar : ijjVar.i()) {
                        inx g = iny.g();
                        g.f(inoVar);
                        e.b(g.a());
                    }
                    gppVar.b.a(str2, e.a(), new ofx() { // from class: gpg
                        @Override // defpackage.ofx
                        public final Object a(Object obj3, Object obj4) {
                            Optional map;
                            ikn iknVar = (ikn) obj3;
                            mbc mbcVar3 = mbcVar2;
                            String str3 = str2;
                            int i3 = i2;
                            Throwable th2 = (Throwable) obj4;
                            if (th2 != null) {
                                ((lpe) ((lpe) gpp.a.h()).j("com/google/android/apps/miphone/aiai/textclassifier/model/common/impl/ResourceDownloaderImpl", "downloadResourceInner", 145, "ResourceDownloaderImpl.java")).E("[ResourceDownloaderImpl]: downloadResource(): Failed to sync superpack %s,download version: %s.", str3, i3);
                                ((lpe) ((lpe) gpp.a.l().i(th2)).j("com/google/android/apps/miphone/aiai/textclassifier/model/common/impl/ResourceDownloaderImpl", "downloadResourceInner", 149, "ResourceDownloaderImpl.java")).s("[ResourceDownloaderImpl]: downloadResource()");
                                mbcVar3.n(new RuntimeException(th2.getMessage()));
                                return ocn.a;
                            }
                            inv b = gpp.this.b.b(str3);
                            boolean z2 = true;
                            if (b == null) {
                                ((lpe) ((lpe) gpp.a.g()).j("com/google/android/apps/miphone/aiai/textclassifier/model/common/impl/ResourceDownloaderImpl", "getDownloadedModelVersion", 192, "ResourceDownloaderImpl.java")).v("[ResourceDownloaderImpl]: getDownloadedModelVersion(): Failed to acquire pack set for superpack '%s'.", str3);
                                map = Optional.empty();
                            } else {
                                map = Optional.ofNullable(b.a).map(new gpm(1));
                            }
                            if (!map.isPresent() || ((Integer) map.get()).intValue() != i3) {
                                z2 = false;
                            }
                            if (z2) {
                                ((lpe) ((lpe) gpp.a.f()).j("com/google/android/apps/miphone/aiai/textclassifier/model/common/impl/ResourceDownloaderImpl", "downloadResourceInner", 160, "ResourceDownloaderImpl.java")).E("[ResourceDownloaderImpl]: downloadResource(): Successfully downloaded superpack '%s', download version %d.", str3, i3);
                            }
                            mbcVar3.d(Boolean.valueOf(z2));
                            return ocn.a;
                        }
                    });
                    return ocn.a;
                }
            }
        });
        return lys.h(mbcVar, new lzc() { // from class: gpl
            @Override // defpackage.lzc
            public final man a(Object obj) {
                if (((Boolean) obj).booleanValue()) {
                    inv b = gpp.this.b.b(str);
                    if (b != null) {
                        return mgb.I(new gpe(Optional.of(b), false));
                    }
                }
                return mgb.I(new gpe(Optional.empty(), false));
            }
        }, this.d);
    }
}
