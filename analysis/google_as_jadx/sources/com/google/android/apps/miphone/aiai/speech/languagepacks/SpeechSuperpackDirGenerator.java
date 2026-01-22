package com.google.android.apps.miphone.aiai.speech.languagepacks;

import com.google.android.apps.miphone.aiai.speech.languagepacks.SpeechSuperpackDirGenerator;
import j$.util.Optional;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.Locale;
import java.util.concurrent.atomic.AtomicReference;
/* compiled from: PG */
/* loaded from: classes.dex */
public final class SpeechSuperpackDirGenerator implements bnt, jtf {
    public static final lph a = fmb.a;
    public final hdy b;
    public final AtomicReference c = new AtomicReference(null);
    private final iwp d;
    private final hdy e;
    private final mar f;
    private final mar g;

    public SpeechSuperpackDirGenerator(iwp iwpVar, hdy hdyVar, hdy hdyVar2, mar marVar, mar marVar2) {
        this.d = iwpVar;
        this.b = hdyVar;
        this.e = hdyVar2;
        this.f = marVar;
        this.g = marVar2;
        hdyVar.g(new hel() { // from class: gjb
            @Override // defpackage.hel
            public final void m(Object obj, Object obj2) {
                gjm gjmVar = (gjm) obj;
                gjm gjmVar2 = (gjm) obj2;
                if (gjmVar.e.equals(gjmVar2.e) && gjmVar.f == gjmVar2.f) {
                    return;
                }
                SpeechSuperpackDirGenerator.this.i();
            }
        });
    }

    public static String f(ino inoVar) {
        String b = inoVar.n().b("language-tag", null);
        if (b == null) {
            ((lpe) ((lpe) a.h()).j("com/google/android/apps/miphone/aiai/speech/languagepacks/SpeechSuperpackDirGenerator", "getLocale", 418, "SpeechSuperpackDirGenerator.java")).v("getLocale() : Missing field '%s'", "language-tag");
            return null;
        }
        return b;
    }

    public static final boolean j(ijj ijjVar, final String str) {
        lgq h = ijjVar.h(new kzk() { // from class: gjf
            @Override // defpackage.kzk
            public final boolean a(Object obj) {
                ino inoVar = (ino) obj;
                lph lphVar = SpeechSuperpackDirGenerator.a;
                if (inoVar != null && str.equals(SpeechSuperpackDirGenerator.f(inoVar))) {
                    return true;
                }
                return false;
            }
        });
        int i = ((lmc) h).c;
        int i2 = 0;
        while (i2 < i) {
            boolean isEmpty = ((ino) h.get(i2)).g().isEmpty();
            i2++;
            if (!isEmpty) {
                return true;
            }
        }
        return false;
    }

    public final int b() {
        inv b = this.d.b("speech-recognition");
        int i = -1;
        if (b == null) {
            ((lpe) ((lpe) a.g()).j("com/google/android/apps/miphone/aiai/speech/languagepacks/SpeechSuperpackDirGenerator", "getOnDeviceVersionNumber", 404, "SpeechSuperpackDirGenerator.java")).v("Failed to acquire pack set for Superpack '%s'", "speech-recognition");
            return -1;
        }
        inc incVar = b.a;
        if (incVar != null) {
            i = incVar.a();
        }
        g();
        return i;
    }

    public final ins c(String str) {
        inv b = this.d.b("speech-recognition");
        if (b == null) {
            ((lpe) ((lpe) a.g()).j("com/google/android/apps/miphone/aiai/speech/languagepacks/SpeechSuperpackDirGenerator", "findPackForLocale", 239, "SpeechSuperpackDirGenerator.java")).v("Failed to acquire pack set for Superpack '%s'", "speech-recognition");
            return null;
        }
        lnq it = b.d().iterator();
        while (it.hasNext()) {
            ins insVar = (ins) it.next();
            if (str.equals(f(insVar.a))) {
                return insVar;
            }
        }
        return null;
    }

    @Override // defpackage.jtf
    public final /* synthetic */ man d(final String str, boolean z, mxu mxuVar) {
        ((lnz) ((lnz) jte.a.h()).j("com/google/android/libraries/speech/transcription/recognition/LanguagePackDirGenerator", "getLanguagePackInfo", 31, "LanguagePackDirGenerator.java")).s("#getLanguagePackInfo applicationDomain not supported, ignore domain.");
        lph lphVar = a;
        ((lpe) ((lpe) lphVar.f()).j("com/google/android/apps/miphone/aiai/speech/languagepacks/SpeechSuperpackDirGenerator", "getLanguagePackInfo", 142, "SpeechSuperpackDirGenerator.java")).v("Get language pack info for %s", str);
        if (z) {
            ((lpe) ((lpe) lphVar.h()).j("com/google/android/apps/miphone/aiai/speech/languagepacks/SpeechSuperpackDirGenerator", "getLanguagePackInfo", 144, "SpeechSuperpackDirGenerator.java")).s("Implementation does not support querying all locales");
        }
        return lys.h(lxz.h(maf.q(lys.h(this.f.b(new gji(this, str, 1)), new lzc() { // from class: gjd
            @Override // defpackage.lzc
            public final man a(Object obj) {
                Optional optional = (Optional) obj;
                if (optional.isPresent()) {
                    return mgb.I(((ins) optional.get()).b);
                }
                String str2 = str;
                if (str2.equals(Locale.getDefault().toLanguageTag())) {
                    return SpeechSuperpackDirGenerator.this.e(str2, false);
                }
                return mgb.H(new jsf(12, "LPs for locales other than system locale is not downloadable"));
            }
        }, this.f)), jsf.class, new lzc() { // from class: gje
            @Override // defpackage.lzc
            public final man a(Object obj) {
                if (r2 != 0) {
                    jsf jsfVar = (jsf) obj;
                    Integer valueOf = Integer.valueOf(jsfVar.b.a);
                    String str2 = jsfVar.a;
                    String str3 = str;
                    ((lpe) ((lpe) SpeechSuperpackDirGenerator.a.g()).j("com/google/android/apps/miphone/aiai/speech/languagepacks/SpeechSuperpackDirGenerator", "getLanguagePackInfo", 152, "SpeechSuperpackDirGenerator.java")).K("Failed to get language pack from Superpacks for [%s]. Error: %d; message: %s", str3, valueOf, str2);
                    try {
                        return mgb.I(hqf.a("", str3));
                    } catch (FileNotFoundException unused) {
                        ((lpe) ((lpe) SpeechSuperpackDirGenerator.a.h()).j("com/google/android/apps/miphone/aiai/speech/languagepacks/SpeechSuperpackDirGenerator", "getLanguagePackInfo", 162, "SpeechSuperpackDirGenerator.java")).s("No sysimg LP for backup");
                        throw jsfVar;
                    }
                }
                String str4 = (String) obj;
                String str5 = str;
                lph lphVar2 = SpeechSuperpackDirGenerator.a;
                try {
                    mns createBuilder = juw.a.createBuilder();
                    String a2 = hqf.a(str4, str5);
                    if (!createBuilder.b.isMutable()) {
                        createBuilder.o();
                    }
                    juw juwVar = (juw) createBuilder.b;
                    a2.getClass();
                    juwVar.b |= 2;
                    juwVar.d = a2;
                    return mgb.I(lgy.j(str5, (juw) createBuilder.m()));
                } catch (FileNotFoundException unused2) {
                    return mgb.H(new jsf(13, "Language pack from Superpacks is empty"));
                }
            }
        }, this.g), new lzc() { // from class: gje
            @Override // defpackage.lzc
            public final man a(Object obj) {
                if (r2 != 0) {
                    jsf jsfVar = (jsf) obj;
                    Integer valueOf = Integer.valueOf(jsfVar.b.a);
                    String str2 = jsfVar.a;
                    String str3 = str;
                    ((lpe) ((lpe) SpeechSuperpackDirGenerator.a.g()).j("com/google/android/apps/miphone/aiai/speech/languagepacks/SpeechSuperpackDirGenerator", "getLanguagePackInfo", 152, "SpeechSuperpackDirGenerator.java")).K("Failed to get language pack from Superpacks for [%s]. Error: %d; message: %s", str3, valueOf, str2);
                    try {
                        return mgb.I(hqf.a("", str3));
                    } catch (FileNotFoundException unused) {
                        ((lpe) ((lpe) SpeechSuperpackDirGenerator.a.h()).j("com/google/android/apps/miphone/aiai/speech/languagepacks/SpeechSuperpackDirGenerator", "getLanguagePackInfo", 162, "SpeechSuperpackDirGenerator.java")).s("No sysimg LP for backup");
                        throw jsfVar;
                    }
                }
                String str4 = (String) obj;
                String str5 = str;
                lph lphVar2 = SpeechSuperpackDirGenerator.a;
                try {
                    mns createBuilder = juw.a.createBuilder();
                    String a2 = hqf.a(str4, str5);
                    if (!createBuilder.b.isMutable()) {
                        createBuilder.o();
                    }
                    juw juwVar = (juw) createBuilder.b;
                    a2.getClass();
                    juwVar.b |= 2;
                    juwVar.d = a2;
                    return mgb.I(lgy.j(str5, (juw) createBuilder.m()));
                } catch (FileNotFoundException unused2) {
                    return mgb.H(new jsf(13, "Language pack from Superpacks is empty"));
                }
            }
        }, this.f);
    }

    public final man e(final String str, final boolean z) {
        man H;
        final mbc mbcVar = new mbc();
        if (!a.r(this.c, mbcVar)) {
            H = (man) this.c.get();
            if (H == null) {
                H = mgb.H(new jsf(5, "Manifest registration failed"));
            } else if (!H.isDone()) {
                H = mgb.H(new jsf(5, "Manifest registration not finished"));
            }
        } else {
            iwp iwpVar = this.d;
            inc c = inc.c("speech-recognition", ((gjm) this.b.f()).f);
            hdy hdyVar = this.b;
            imc j = imd.j();
            j.a = ((gjm) hdyVar.f()).e;
            j.g(2);
            j.c(2);
            j.d(1);
            j.f(2);
            j.b(2);
            iwpVar.d(c, j.a(), new ofx() { // from class: gjj
                @Override // defpackage.ofx
                public final Object a(Object obj, Object obj2) {
                    mbc mbcVar2 = mbcVar;
                    ijj ijjVar = (ijj) obj;
                    Throwable th = (Throwable) obj2;
                    if (th != null) {
                        mbcVar2.n(new jsf(12, hgz.ax(th.getMessage())));
                    } else if (ijjVar == null) {
                        mbcVar2.n(new jsf(12, "Failed to register empty manifest"));
                    } else {
                        String str2 = str;
                        SpeechSuperpackDirGenerator speechSuperpackDirGenerator = SpeechSuperpackDirGenerator.this;
                        mbcVar2.d(ijjVar);
                        if (SpeechSuperpackDirGenerator.j(ijjVar, str2)) {
                            speechSuperpackDirGenerator.h(ijjVar, str2, z);
                        }
                    }
                    return ocn.a;
                }
            });
            H = mgb.H(new jsf(5, "Manifest registration just scheduled"));
        }
        return lys.h(H, new lzc() { // from class: gjc
            @Override // defpackage.lzc
            public final man a(Object obj) {
                ijj ijjVar = (ijj) obj;
                hgz.at(ijjVar);
                String str2 = str;
                if (SpeechSuperpackDirGenerator.j(ijjVar, str2)) {
                    SpeechSuperpackDirGenerator.this.h(ijjVar, str2, z);
                    return mgb.H(new jsf(13, "Pack currently unavailable from Superpacks"));
                }
                return mgb.H(new jsf(12, "No downloadable pack from Superpacks"));
            }
        }, this.f);
    }

    @Override // defpackage.jtf
    public final void g() {
        this.d.c("speech-recognition");
    }

    public final void h(ijj ijjVar, String str, boolean z) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(str);
        ((lpe) ((lpe) a.f()).j("com/google/android/apps/miphone/aiai/speech/languagepacks/SpeechSuperpackDirGenerator", "downloadPacks", 351, "SpeechSuperpackDirGenerator.java")).v("Download language packs in locales: %s", arrayList);
        ije e = ijf.e();
        for (ino inoVar : ijjVar.i()) {
            if (arrayList.contains(inoVar.n().b("language-tag", null))) {
                inx g = iny.g();
                g.f(inoVar);
                g.g(2);
                g.c(2);
                g.d(1);
                g.e(2);
                g.b(2);
                if (z) {
                    g.c(1);
                    g.e(1);
                    g.b(1);
                }
                e.b(g.a());
            }
        }
        this.d.a("speech-recognition", e.a(), new ofx() { // from class: gjg
            @Override // defpackage.ofx
            public final Object a(Object obj, Object obj2) {
                ikn iknVar = (ikn) obj;
                Throwable th = (Throwable) obj2;
                if (th != null) {
                    ((lpe) ((lpe) ((lpe) SpeechSuperpackDirGenerator.a.g()).i(th)).j("com/google/android/apps/miphone/aiai/speech/languagepacks/SpeechSuperpackDirGenerator", "downloadPacks", (char) 358, "SpeechSuperpackDirGenerator.java")).s("Failed to sync Superpacks");
                } else {
                    SpeechSuperpackDirGenerator speechSuperpackDirGenerator = SpeechSuperpackDirGenerator.this;
                    if (speechSuperpackDirGenerator.b() == ((gjm) speechSuperpackDirGenerator.b.f()).f) {
                        ((lpe) ((lpe) SpeechSuperpackDirGenerator.a.f()).j("com/google/android/apps/miphone/aiai/speech/languagepacks/SpeechSuperpackDirGenerator", "downloadPacks", 364, "SpeechSuperpackDirGenerator.java")).s("Superpacks successfully synced");
                    } else {
                        ((lpe) ((lpe) SpeechSuperpackDirGenerator.a.g()).j("com/google/android/apps/miphone/aiai/speech/languagepacks/SpeechSuperpackDirGenerator", "downloadPacks", 366, "SpeechSuperpackDirGenerator.java")).s("Failed to sync Superpacks");
                    }
                }
                return ocn.a;
            }
        });
    }

    public final void i() {
        ((lpe) ((lpe) a.f()).j("com/google/android/apps/miphone/aiai/speech/languagepacks/SpeechSuperpackDirGenerator", "refreshSuperpacks", 192, "SpeechSuperpackDirGenerator.java")).s("On-device language packs are outdated. Re-downloading...");
        this.d.f(lgq.m("speech-recognition"), new oft() { // from class: gjh
            @Override // defpackage.oft
            public final Object a(Object obj) {
                Throwable th = (Throwable) obj;
                if (th != null) {
                    ((lpe) ((lpe) ((lpe) SpeechSuperpackDirGenerator.a.g()).i(th)).j("com/google/android/apps/miphone/aiai/speech/languagepacks/SpeechSuperpackDirGenerator", "refreshSuperpacks", (char) 197, "SpeechSuperpackDirGenerator.java")).s("Failed to release language resources");
                } else {
                    SpeechSuperpackDirGenerator speechSuperpackDirGenerator = SpeechSuperpackDirGenerator.this;
                    man manVar = (man) speechSuperpackDirGenerator.c.getAndSet(null);
                    if (manVar != null) {
                        manVar.cancel(true);
                    }
                    speechSuperpackDirGenerator.e(Locale.getDefault().toLanguageTag(), true);
                }
                return ocn.a;
            }
        });
    }

    @Override // defpackage.bnt
    public final void k() {
        if (((git) this.e.f()).i) {
            String languageTag = Locale.getDefault().toLanguageTag();
            mgb.Q(this.f.b(new gji(this, languageTag, 0)), new gjk(this, languageTag), this.f);
        }
    }
}
