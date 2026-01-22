package defpackage;

import java.util.Locale;
import java.util.Set;
/* compiled from: PG */
/* renamed from: csb  reason: default package */
/* loaded from: classes.dex */
public final /* synthetic */ class csb implements lzc {
    public final /* synthetic */ csh a;
    public final /* synthetic */ Locale b;
    private final /* synthetic */ int c;

    public /* synthetic */ csb(csh cshVar, Locale locale, int i) {
        this.c = i;
        this.a = cshVar;
        this.b = locale;
    }

    @Override // defpackage.lzc
    public final man a(Object obj) {
        int i = this.c;
        boolean z = false;
        if (i != 0) {
            if (i != 1) {
                csh cshVar = this.a;
                Boolean bool = (Boolean) obj;
                if (cshVar.d.aj() && !bool.booleanValue()) {
                    return lys.h(maf.q(mgb.N(new crv(cshVar, 2), cshVar.f)), new csb(cshVar, this.b, 0), cshVar.f);
                }
                return mgb.I(bool);
            }
            Boolean bool2 = (Boolean) obj;
            ((lpe) ((lpe) csh.a.f()).j("com/google/android/apps/miphone/aiai/captions/resources/remoteimpl/CaptionsResourceDownloaderImpl", "downloadAsrLanguageResources", 222, "CaptionsResourceDownloaderImpl.java")).G("downloadAsrLanguageResources(%s), %b", this.b, bool2);
            if (bool2.booleanValue()) {
                return ((crl) this.a.b.get()).d();
            }
            return mai.a;
        }
        ijj j = csh.j((ijj) obj, csh.l(this.b));
        csh cshVar2 = this.a;
        if (cshVar2.d.aj()) {
            if (!j.j().isEmpty()) {
                Set b = cshVar2.i.b();
                lph lphVar = ctl.a;
                for (ino inoVar : j.i()) {
                    if (!b.contains(ctl.g(inoVar))) {
                        break;
                    }
                }
            }
            z = true;
        }
        return mgb.I(Boolean.valueOf(z));
    }
}
