package defpackage;

import android.text.TextUtils;
import j$.util.Optional;
import java.util.Locale;
import java.util.Set;
/* compiled from: PG */
/* renamed from: crt  reason: default package */
/* loaded from: classes.dex */
public final /* synthetic */ class crt implements lzc {
    public final /* synthetic */ cre a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    private final /* synthetic */ int d;

    public /* synthetic */ crt(csh cshVar, cre creVar, Locale locale, int i) {
        this.d = i;
        this.c = cshVar;
        this.a = creVar;
        this.b = locale;
    }

    @Override // defpackage.lzc
    public final man a(Object obj) {
        Object valueOf;
        int i = this.d;
        if (i != 0) {
            if (i != 1) {
                Object obj2 = this.b;
                if (!((Set) obj).contains(obj2)) {
                    ((lpe) ((lpe) csh.a.h()).j("com/google/android/apps/miphone/aiai/captions/resources/remoteimpl/CaptionsResourceDownloaderImpl", "isLocaleAvailableToDownload", 506, "CaptionsResourceDownloaderImpl.java")).v("Requested locale %s is not in the list of languages available for download.", ((Locale) obj2).toLanguageTag());
                    return mgb.I(false);
                }
                csh cshVar = (csh) this.c;
                if (cshVar.d.aj()) {
                    return mgb.I(true);
                }
                return lys.g(maf.q(mgb.N(new cry(cshVar, this.a, 0), cshVar.f)), new crz(obj2, 0), cshVar.f);
            }
            boolean booleanValue = ((Boolean) obj).booleanValue();
            cre creVar = this.a;
            if (!booleanValue) {
                return mgb.H(new cri("No resources available to download for the requested locale.", crg.MISSING_RESOURCE, crh.SUPERPACKS, Optional.of(creVar)));
            }
            Object obj3 = this.b;
            return ((csh) this.c).k(creVar, csh.l((Locale) obj3));
        }
        final ijj j = csh.j((ijj) obj, (csg) this.c);
        lpe lpeVar = (lpe) ((lpe) csh.a.f()).j("com/google/android/apps/miphone/aiai/captions/resources/remoteimpl/CaptionsResourceDownloaderImpl", "generateAndDownloadSuperpack", 469, "CaptionsResourceDownloaderImpl.java");
        ihw ihwVar = (ihw) j;
        String str = ihwVar.a;
        int i2 = ihwVar.b;
        if (i2 < 0) {
            valueOf = "Unknown";
        } else {
            valueOf = Integer.valueOf(i2);
        }
        final cre creVar2 = this.a;
        csh cshVar2 = (csh) this.b;
        lpeVar.K("generateAndDownloadSuperpack(): Successfully created manifest of superpack '%s' (version %s), starting to download. Packs to skip: %s", str, valueOf, TextUtils.join(" ; ", cshVar2.i.b()));
        final Set b = cshVar2.i.b();
        final mbc mbcVar = new mbc();
        String str2 = ihwVar.a;
        int i3 = ihwVar.b;
        final ctl ctlVar = cshVar2.c;
        final inc c = inc.c(str2, i3);
        iwp iwpVar = ctlVar.b;
        imc c2 = ctl.c();
        ilx ilxVar = ilx.a;
        ilw ilwVar = new ilw();
        ilwVar.b().h("manifest_instance", j);
        c2.e(ilwVar.a());
        iwpVar.d(c, c2.a(), new ofx() { // from class: ctg
            @Override // defpackage.ofx
            public final Object a(Object obj4, Object obj5) {
                Object valueOf2;
                ijj ijjVar = (ijj) obj4;
                Throwable th = (Throwable) obj5;
                final mbc mbcVar2 = mbcVar;
                final cre creVar3 = creVar2;
                if (th == null && ijjVar != null) {
                    final ijj ijjVar2 = j;
                    lpe lpeVar2 = (lpe) ((lpe) ctl.a.f()).j("com/google/android/apps/miphone/aiai/captions/resources/remoteimpl/CaptionsSuperpacksHandler", "downloadSuperpack", 127, "CaptionsSuperpacksHandler.java");
                    ihw ihwVar2 = (ihw) ijjVar2;
                    int i4 = ihwVar2.b;
                    if (i4 < 0) {
                        valueOf2 = "Unknown";
                    } else {
                        valueOf2 = Integer.valueOf(i4);
                    }
                    String str3 = ihwVar2.a;
                    final ctl ctlVar2 = ctl.this;
                    lpeVar2.G("downloadSuperpack(): Successfully loaded embedded manifest of superpack '%s' (version %s)", str3, valueOf2);
                    String str4 = ihwVar2.a;
                    ije e = ijf.e();
                    for (ino inoVar : ijjVar2.i()) {
                        Set set = b;
                        if (!set.contains(ctl.g(inoVar))) {
                            inx g = iny.g();
                            g.f(inoVar);
                            g.g(ctl.b(creVar3));
                            g.d(ctl.a(creVar3));
                            g.c(2);
                            g.b(2);
                            g.e(2);
                            e.b(g.a());
                        }
                    }
                    ctlVar2.b.a(str4, e.a(), new ofx() { // from class: ctd
                        @Override // defpackage.ofx
                        public final Object a(Object obj6, Object obj7) {
                            mbc mbcVar3 = mbcVar2;
                            ijj ijjVar3 = ijjVar2;
                            cre creVar4 = creVar3;
                            ikn iknVar = (ikn) obj6;
                            Throwable th2 = (Throwable) obj7;
                            if (th2 != null) {
                                ihw ihwVar3 = (ihw) ijjVar3;
                                ((lpe) ((lpe) ((lpe) ctl.a.g()).i(th2)).j("com/google/android/apps/miphone/aiai/captions/resources/remoteimpl/CaptionsSuperpacksHandler", "downloadSuperpack", 137, "CaptionsSuperpacksHandler.java")).E("downloadSuperpack(): Failed to sync superpack '%s' version %d.", ihwVar3.a, ihwVar3.b);
                                ctl.k(mbcVar3, th2, crg.RESOURCE_SYNC_FAILED, creVar4);
                                return ocn.a;
                            }
                            ctl ctlVar3 = ctl.this;
                            ihw ihwVar4 = (ihw) ijjVar3;
                            String str5 = ihwVar4.a;
                            int l = ctl.l(str5, ctlVar3.b.b(str5));
                            ctlVar3.b.c(str5);
                            if (iknVar.e() && l != ihwVar4.b) {
                                if (l == -1) {
                                    ((lpe) ((lpe) ctl.a.g()).j("com/google/android/apps/miphone/aiai/captions/resources/remoteimpl/CaptionsSuperpacksHandler", "downloadSuperpack", 156, "CaptionsSuperpacksHandler.java")).E("downloadSuperpack(): Sync of superpack '%s' version %d was completed but currently using invalid version", ihwVar4.a, ihwVar4.b);
                                    ctl.j(mbcVar3, "sync completed active resources version is invalid", crg.INVALID_ACTIVE_RESOURCE_VERSION, creVar4);
                                    return ocn.a;
                                }
                                ((lpe) ((lpe) ctl.a.f()).j("com/google/android/apps/miphone/aiai/captions/resources/remoteimpl/CaptionsSuperpacksHandler", "downloadSuperpack", 169, "CaptionsSuperpacksHandler.java")).K("downloadSuperpack(): Sync of superpack '%s' version %d was completed but currently using active version %s", ihwVar4.a, Integer.valueOf(ihwVar4.b), Integer.valueOf(l));
                            }
                            ((lpe) ((lpe) ctl.a.f()).j("com/google/android/apps/miphone/aiai/captions/resources/remoteimpl/CaptionsSuperpacksHandler", "downloadSuperpack", 175, "CaptionsSuperpacksHandler.java")).E("downloadSuperpack(): Successfully downloaded superpack '%s' version %d.", ihwVar4.a, ihwVar4.b);
                            mbcVar3.d(null);
                            return ocn.a;
                        }
                    });
                    return ocn.a;
                }
                ctl.h(c, ijjVar, th, mbcVar2, "downloadSuperpack", creVar3);
                return ocn.a;
            }
        });
        return mbcVar;
    }

    public /* synthetic */ crt(csh cshVar, csg csgVar, cre creVar, int i) {
        this.d = i;
        this.b = cshVar;
        this.c = csgVar;
        this.a = creVar;
    }

    public /* synthetic */ crt(csh cshVar, Locale locale, cre creVar, int i) {
        this.d = i;
        this.c = cshVar;
        this.b = locale;
        this.a = creVar;
    }
}
