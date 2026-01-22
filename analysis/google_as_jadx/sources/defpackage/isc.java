package defpackage;

import android.net.Uri;
import java.io.File;
import java.util.concurrent.atomic.AtomicBoolean;
/* compiled from: PG */
/* renamed from: isc  reason: default package */
/* loaded from: classes.dex */
public final class isc implements irk {
    public final ilm a = new ilm(lzj.a);
    public final AtomicBoolean b = new AtomicBoolean(false);
    private final iyh c;
    private final iye d;

    public isc(iry iryVar) {
        iyh iyhVar = iryVar.c;
        hgz.at(iyhVar);
        this.c = iyhVar;
        isb isbVar = new isb(this);
        this.d = isbVar;
        iyhVar.h(isbVar);
    }

    @Override // defpackage.irk
    public final ilk a() {
        return this.a;
    }

    @Override // defpackage.irk
    public final void b(File file) {
        File parentFile = file.getParentFile();
        hgz.at(parentFile);
        this.c.d(parentFile, file.getName());
    }

    @Override // defpackage.irk
    public final boolean c(String str) {
        try {
            String scheme = Uri.parse(str).normalizeScheme().getScheme();
            if (!"http".equals(scheme)) {
                if (!"https".equals(scheme)) {
                    return false;
                }
                return true;
            }
            return true;
        } catch (Exception e) {
            ((lpe) ((lpe) ((lpe) ilj.a.h()).i(e)).j("com/google/android/libraries/micore/superpacks/packs/HttpDownloadProtocol", "canHandle", 184, "HttpDownloadProtocol.java")).v("Exception while attemption to parse URL %s", str);
            return false;
        }
    }

    @Override // defpackage.irk
    public final boolean d() {
        return this.b.get();
    }

    @Override // defpackage.irk
    public final man e(String str, String str2, File file, inh inhVar, kbj kbjVar) {
        ixz ixzVar;
        mbc mbcVar = new mbc();
        if (inhVar.j(true)) {
            ixzVar = ixz.WIFI_ONLY;
        } else {
            ixzVar = ixz.WIFI_OR_CELLULAR;
        }
        boolean j = inhVar.j(true);
        ime e = imf.e();
        e.e(j);
        e.c(false);
        e.d(false);
        e.b(false);
        imf a = e.a();
        ((lpe) ((lpe) ilj.a.f()).j("com/google/android/libraries/micore/superpacks/packs/HttpDownloadProtocol", "download", 113, "HttpDownloadProtocol.java")).K("Requesting download of URL %s to %s (constraints: %s)", ina.k(str, str2), file.getName(), a);
        File parentFile = file.getParentFile();
        hgz.at(parentFile);
        String name = file.getName();
        iya iyaVar = new iya(this.c, str2, parentFile, name, new irx(mbcVar, str2, kbjVar, file), new iqv(parentFile, name, new iux(kbjVar, str2)));
        iyaVar.h(ixzVar);
        iyaVar.e();
        kbjVar.f(str2, a);
        return mbcVar;
    }
}
