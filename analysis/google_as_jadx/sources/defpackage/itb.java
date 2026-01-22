package defpackage;

import java.io.File;
import java.io.InputStream;
import java.util.zip.ZipEntry;
/* compiled from: PG */
/* renamed from: itb  reason: default package */
/* loaded from: classes.dex */
final class itb implements itc {
    private final itc a;

    public itb(itc itcVar) {
        this.a = itcVar;
    }

    @Override // defpackage.itc
    public final void a(File file, InputStream inputStream, ZipEntry zipEntry, ilb ilbVar) {
        if (zipEntry.isDirectory()) {
            return;
        }
        itd.e(inputStream, new File(file, itd.b(zipEntry)), this.a, ilbVar, kzl.ALWAYS_TRUE);
    }
}
