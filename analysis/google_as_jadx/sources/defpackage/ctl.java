package defpackage;

import j$.util.Optional;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.Executor;
/* compiled from: PG */
/* renamed from: ctl  reason: default package */
/* loaded from: classes.dex */
public final class ctl {
    public static final lph a = flc.a;
    public final iwp b;

    public ctl(iwp iwpVar) {
        this.b = iwpVar;
    }

    public static int a(cre creVar) {
        if (creVar == cre.FOREGROUND) {
            return 2;
        }
        return 1;
    }

    public static int b(cre creVar) {
        if (creVar == cre.FOREGROUND) {
            return 1;
        }
        return 2;
    }

    public static imc c() {
        imc j = imd.j();
        j.c(2);
        j.b(2);
        j.f(2);
        return j;
    }

    public static String g(ino inoVar) {
        return inoVar.n().b("pack_type", null);
    }

    public static void h(inc incVar, ijj ijjVar, Throwable th, mbc mbcVar, String str, cre creVar) {
        if (th != null) {
            ikw ikwVar = (ikw) incVar;
            ((lpe) ((lpe) ((lpe) a.g()).i(th)).j("com/google/android/apps/miphone/aiai/captions/resources/remoteimpl/CaptionsSuperpacksHandler", "logRegistrationErrorAndSetException", 316, "CaptionsSuperpacksHandler.java")).K("%s(): Failed to register manifest of superpack '%s' (version %s)", str, ikwVar.a, Integer.valueOf(ikwVar.b));
            k(mbcVar, th, crg.REGISTER_FAILED, creVar);
        } else if (ijjVar == null) {
            ikw ikwVar2 = (ikw) incVar;
            ((lpe) ((lpe) a.g()).j("com/google/android/apps/miphone/aiai/captions/resources/remoteimpl/CaptionsSuperpacksHandler", "logRegistrationErrorAndSetException", 322, "CaptionsSuperpacksHandler.java")).K("%s(): Failed to register empty manifest of superpack '%s' (version %s)", str, ikwVar2.a, Integer.valueOf(ikwVar2.b));
            j(mbcVar, "manifest is empty", crg.CORRUPTED_RESOURCE, creVar);
        }
    }

    public static void j(mbc mbcVar, String str, crg crgVar, cre creVar) {
        mbcVar.n(new cri(str, crgVar, crh.SUPERPACKS, Optional.of(creVar)));
    }

    public static void k(mbc mbcVar, Throwable th, crg crgVar, cre creVar) {
        String message;
        if (th.getMessage() == null) {
            message = "Task failed with unknown reason";
        } else {
            message = th.getMessage();
        }
        if ("Task was cancelled.".equals(th.getMessage())) {
            crgVar = crg.CANCELLED_TASK;
        }
        mbcVar.n(new cri(message, crgVar, crh.SUPERPACKS, Optional.of(creVar)));
    }

    public static final int l(String str, inv invVar) {
        if (invVar == null) {
            ((lpe) ((lpe) a.g()).j("com/google/android/apps/miphone/aiai/captions/resources/remoteimpl/CaptionsSuperpacksHandler", "getVersionNumberFromPackSet", 263, "CaptionsSuperpacksHandler.java")).v("Failed to acquire pack set for superpack '%s'.", str);
            return -1;
        }
        inc incVar = invVar.a;
        if (incVar == null) {
            return -1;
        }
        return incVar.a();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final man d(final String str, final Executor executor) {
        return lys.h(maf.q(e(str, executor)), new lzc() { // from class: cte
            @Override // defpackage.lzc
            public final man a(Object obj) {
                Boolean bool = (Boolean) obj;
                if (bool != null && bool.booleanValue()) {
                    return mgb.I(true);
                }
                String str2 = str;
                int i = ctc.b;
                if (!"captions_i18n_v0_mandatory".equals(str2) && !ctc.a(Locale.US).equals(str2)) {
                    return mgb.I(false);
                }
                return ctl.this.e("captions_v1", executor);
            }
        }, executor);
    }

    public final man e(final String str, Executor executor) {
        iwp iwpVar = this.b;
        return lys.g(maf.q(lys.g(maf.q(ogy.ag(ogl.r(iwpVar.c, new iwj(iwpVar, str, (oei) null, 5, (boolean[]) null)))), new kza() { // from class: ctf
            @Override // defpackage.kza
            public final Object a(Object obj) {
                iwp iwpVar2 = ctl.this.b;
                String str2 = str;
                iwpVar2.c(str2);
                return Integer.valueOf(ctl.l(str2, (inv) obj));
            }
        }, executor)), new kza() { // from class: ctj
            @Override // defpackage.kza
            public final Object a(Object obj) {
                Integer num = (Integer) obj;
                lph lphVar = ctl.a;
                boolean z = false;
                if (num != null && num.intValue() != -1) {
                    z = true;
                }
                return Boolean.valueOf(z);
            }
        }, executor);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final man f(List list) {
        final mbc mbcVar = new mbc();
        this.b.f(list, new oft() { // from class: cti
            @Override // defpackage.oft
            public final Object a(Object obj) {
                Throwable th = (Throwable) obj;
                lph lphVar = ctl.a;
                mbc mbcVar2 = mbc.this;
                if (th != null) {
                    ((lpe) ((lpe) ((lpe) ctl.a.g()).i(th)).j("com/google/android/apps/miphone/aiai/captions/resources/remoteimpl/CaptionsSuperpacksHandler", "releaseSuperpacksResources", (char) 197, "CaptionsSuperpacksHandler.java")).s("releaseSuperpacksResources(): failed to release resources");
                    ctl.k(mbcVar2, th, crg.RESOURCE_RELEASE_FAILED, cre.BACKGROUND);
                }
                mbcVar2.d(null);
                return ocn.a;
            }
        });
        return mbcVar;
    }

    public final void i(String str, long j) {
        iwi iwiVar = new iwi(str, j, new iko(200, 0));
        iwp iwpVar = this.b;
        ogl.s(iwpVar.c, null, null, new iwj(iwpVar, iwiVar, (oei) null, 6), 3);
    }
}
