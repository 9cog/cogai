package defpackage;

import android.net.Uri;
import java.io.IOException;
import java.io.OutputStream;
import java.util.zip.ZipEntry;
import java.util.zip.ZipInputStream;
/* compiled from: PG */
/* renamed from: ier  reason: default package */
/* loaded from: classes.dex */
public final class ier implements jxh {
    private final Uri a;

    public ier(Uri uri) {
        this.a = uri;
    }

    @Override // defpackage.jxh
    public final /* bridge */ /* synthetic */ Object a(mby mbyVar) {
        Object obj = mbyVar.c;
        try {
            jyr jyrVar = new jyr();
            jyrVar.a = true;
            ZipInputStream zipInputStream = new ZipInputStream(jyrVar.a(mbyVar));
            while (true) {
                ZipEntry nextEntry = zipInputStream.getNextEntry();
                if (nextEntry != null) {
                    Uri build = this.a.buildUpon().appendPath(jro.n(nextEntry)).build();
                    if (nextEntry.isDirectory()) {
                        ((nzn) obj).k(build);
                    } else {
                        OutputStream outputStream = (OutputStream) ((nzn) obj).j(build, new jyw());
                        ltz.a(zipInputStream, outputStream);
                        if (outputStream != null) {
                            outputStream.close();
                        }
                    }
                } else {
                    zipInputStream.close();
                    return null;
                }
            }
        } catch (IOException e) {
            ((nzn) obj).q(this.a);
            throw e;
        }
    }
}
