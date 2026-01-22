package defpackage;

import android.os.RemoteException;
import java.util.Locale;
import java.util.Set;
/* compiled from: PG */
/* renamed from: csi  reason: default package */
/* loaded from: classes.dex */
public final /* synthetic */ class csi implements lzc {
    public final /* synthetic */ Object a;
    private final /* synthetic */ int b;

    public /* synthetic */ csi(Object obj, int i) {
        this.b = i;
        this.a = obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v4, types: [iwa, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v7, types: [iwa, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r6v4, types: [iwd, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v3, types: [iwa, java.lang.Object] */
    @Override // defpackage.lzc
    public final man a(Object obj) {
        int i = this.b;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    csx csxVar = (csx) obj;
                    final ?? r0 = csxVar.b;
                    final csz cszVar = (csz) this.a;
                    return lys.g(maf.q(lys.g(maf.q(cszVar.c.a()), new kza() { // from class: csk
                        public final /* synthetic */ String c = "LIVE_CAPTION";

                        @Override // defpackage.kza
                        public final Object a(Object obj2) {
                            String str = this.c;
                            Set set = (Set) obj2;
                            if (str.equals("LIVE_CAPTION")) {
                                iwa iwaVar = r0;
                                csz cszVar2 = csz.this;
                                int i2 = ctc.b;
                                if ((cszVar2.o(iwaVar, "captions_v1", "sound", false) || cszVar2.o(iwaVar, "captions_v1", "asr", false) || cszVar2.o(iwaVar, "captions_v1", "punctuation", false)) && cszVar2.n(iwaVar, false)) {
                                    if (cszVar2.d.aj() || !set.contains(Locale.US) || cszVar2.p(iwaVar, Locale.US, false)) {
                                        try {
                                            iwaVar.i("captions_v1", str);
                                            Set set2 = (Set) cszVar2.h.get(str);
                                            if (set2 != null) {
                                                set2.remove("captions_v1");
                                            }
                                            iwaVar.k(lgq.m("captions_v1"), new cst());
                                            ((lpe) ((lpe) csz.a.f()).j("com/google/android/apps/miphone/aiai/captions/resources/remoteimpl/CaptionsResourceManagerImpl", "maybeReleaseLegacyResources", 609, "CaptionsResourceManagerImpl.java")).s("maybeReleaseLegacyResources(): legacy resources were released successfully.");
                                            return null;
                                        } catch (RemoteException e) {
                                            ((lpe) ((lpe) ((lpe) csz.a.g()).i(e)).j("com/google/android/apps/miphone/aiai/captions/resources/remoteimpl/CaptionsResourceManagerImpl", "maybeReleaseLegacyResources", (char) 613, "CaptionsResourceManagerImpl.java")).s("maybeReleaseLegacyResources(): failed to release legacy resources.");
                                            return null;
                                        }
                                    }
                                    return null;
                                }
                                return null;
                            }
                            return null;
                        }
                    }, cszVar.g)), new csn(csxVar, 0), cszVar.g);
                }
                csx csxVar2 = (csx) obj;
                Object obj2 = this.a;
                try {
                    ((lpe) ((lpe) csz.a.f()).j("com/google/android/apps/miphone/aiai/captions/resources/remoteimpl/CaptionsResourceManagerImpl", "initialize", 132, "CaptionsResourceManagerImpl.java")).s("initialize(): bound to superpacks service.");
                    ?? r3 = csxVar2.b;
                    int i2 = ctc.b;
                    ((csz) obj2).r(r3, "captions_i18n_v0_mandatory");
                    return mgb.I(csxVar2);
                } catch (RemoteException unused) {
                    ((lpe) ((lpe) csz.a.f()).j("com/google/android/apps/miphone/aiai/captions/resources/remoteimpl/CaptionsResourceManagerImpl", "initialize", 139, "CaptionsResourceManagerImpl.java")).s("initialize(): superpacks service crashed, force re-initialization.");
                    csz cszVar2 = (csz) obj2;
                    cszVar2.f.d();
                    return cszVar2.f.b(new cso(cszVar2));
                }
            }
            lph lphVar = csz.a;
            ((csx) obj).b.l(this.a);
            return mai.a;
        }
        return ((csz) this.a).a((Set) obj);
    }
}
