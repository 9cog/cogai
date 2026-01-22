package defpackage;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.zip.ZipEntry;
/* compiled from: PG */
/* renamed from: ita  reason: default package */
/* loaded from: classes.dex */
final class ita implements itc {
    @Override // defpackage.itc
    public final void a(File file, InputStream inputStream, ZipEntry zipEntry, ilb ilbVar) {
        File file2 = new File(file, itd.b(zipEntry));
        if (zipEntry.isDirectory()) {
            itd.d(file2);
            return;
        }
        File parentFile = file2.getParentFile();
        if (parentFile != null) {
            itd.d(parentFile);
            FileOutputStream fileOutputStream = new FileOutputStream(file2);
            try {
                ltz.a(inputStream, fileOutputStream);
                fileOutputStream.close();
                return;
            } catch (Throwable th) {
                try {
                    fileOutputStream.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        }
        throw new IOException("Parent of entry is null");
    }
}
