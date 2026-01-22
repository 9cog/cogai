package defpackage;

import java.util.Locale;
import java.util.Set;
/* compiled from: PG */
/* renamed from: crz  reason: default package */
/* loaded from: classes.dex */
public final /* synthetic */ class crz implements kza {
    public final /* synthetic */ Object a;
    private final /* synthetic */ int b;

    public /* synthetic */ crz(Object obj, int i) {
        this.b = i;
        this.a = obj;
    }

    /* JADX WARN: Type inference failed for: r11v17, types: [java.util.Collection, java.util.Set, java.lang.Object] */
    @Override // defpackage.kza
    public final Object a(Object obj) {
        Object valueOf;
        int i = this.b;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    lph lphVar = csh.a;
                    return new csf((Locale) this.a, ((Boolean) obj).booleanValue());
                }
                ?? r11 = this.a;
                lph lphVar2 = csh.a;
                r11.retainAll((Set) obj);
                return lhz.G(r11);
            }
            lph lphVar3 = csh.a;
            lgq h = ((ijj) obj).h(((csg) this.a).b);
            int i2 = ((lmc) h).c;
            long j = 0;
            for (int i3 = 0; i3 < i2; i3++) {
                ino inoVar = (ino) h.get(i3);
                ((lpe) csh.a.l().j("com/google/android/apps/miphone/aiai/captions/resources/remoteimpl/CaptionsResourceDownloaderImpl", "getSuperpacksDownloadSize", 262, "CaptionsResourceDownloaderImpl.java")).D("Found size %d for pack %s", inoVar.c(), inoVar.i());
                j += inoVar.c();
            }
            return Long.valueOf(j);
        }
        ijj j2 = csh.j((ijj) obj, csh.l((Locale) this.a));
        if (j2.j().isEmpty()) {
            lpe lpeVar = (lpe) ((lpe) csh.a.h()).j("com/google/android/apps/miphone/aiai/captions/resources/remoteimpl/CaptionsResourceDownloaderImpl", "checkSuperpacksLocaleAvailableToDownload", 533, "CaptionsResourceDownloaderImpl.java");
            ihw ihwVar = (ihw) j2;
            String str = ihwVar.a;
            int i4 = ihwVar.b;
            if (i4 < 0) {
                valueOf = "Unknown";
            } else {
                valueOf = Integer.valueOf(i4);
            }
            lpeVar.G("No packs found in manifest of superpack '%s' (version %s).", str, valueOf);
            return false;
        }
        return true;
    }
}
