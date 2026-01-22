package defpackage;

import android.text.TextUtils;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.util.zip.ZipEntry;
import java.util.zip.ZipInputStream;
/* compiled from: PG */
/* renamed from: itd  reason: default package */
/* loaded from: classes.dex */
public final class itd implements ilc {
    public final nzn a;

    public itd(maq maqVar) {
        this.a = new nzn(maqVar, "ZipUnpacker");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static String b(ZipEntry zipEntry) {
        String n = jro.n(zipEntry);
        if (!TextUtils.isEmpty(n)) {
            return n;
        }
        throw new IOException("Cannot unzip file containing entry with empty name");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void d(File file) {
        if (!file.isDirectory() && !file.mkdirs()) {
            throw new IOException("Cannot create directory ".concat(String.valueOf(file.getAbsolutePath())));
        }
    }

    public static void e(InputStream inputStream, File file, itc itcVar, ilb ilbVar, kzk kzkVar) {
        ZipInputStream zipInputStream = new ZipInputStream(inputStream);
        while (true) {
            try {
                ilbVar.a();
                ZipEntry nextEntry = zipInputStream.getNextEntry();
                if (nextEntry == null) {
                    zipInputStream.close();
                    return;
                } else if (kzkVar.a(nextEntry)) {
                    itcVar.a(file, new isz(zipInputStream), nextEntry, ilbVar);
                    zipInputStream.closeEntry();
                }
            } catch (Throwable th) {
                try {
                    zipInputStream.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        }
    }

    public static final boolean f(String str) {
        if (!"zip".equals(str) && !"zip_zip".equals(str)) {
            return false;
        }
        return true;
    }

    @Override // defpackage.ilo
    public final String a() {
        return "ZipUnpacker";
    }

    @Override // defpackage.ilc
    public final man c(ily ilyVar) {
        ((lpe) ilj.a.l().j("com/google/android/libraries/micore/superpacks/packs/ZipUnpacker", "cancel", 83, "ZipUnpacker.java")).v("Canceling unzipping of %s", ilyVar);
        return this.a.u(ilyVar);
    }
}
