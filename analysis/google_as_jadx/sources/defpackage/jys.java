package defpackage;

import android.net.Uri;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
/* compiled from: PG */
/* renamed from: jys  reason: default package */
/* loaded from: classes.dex */
public final class jys implements jxh {
    public boolean a;

    /* JADX WARN: Code restructure failed: missing block: B:14:0x002e, code lost:
        if ((android.system.Os.lstat(r0.getAbsolutePath()).st_mode & android.system.OsConstants.S_IFLNK) != 0) goto L12;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void b(nzn nznVar, Uri uri, List list) {
        jyq jyqVar = new jyq();
        jyqVar.b();
        try {
            if (nznVar.p(uri)) {
                if (this.a) {
                    try {
                        File file = (File) nznVar.j(uri, jyqVar);
                        if (file != null && file.exists()) {
                        }
                    } catch (Exception unused) {
                    }
                }
                for (Uri uri2 : nznVar.i(uri)) {
                    b(nznVar, uri2, list);
                }
                nznVar.l(uri);
                return;
            }
            nznVar.m(uri);
        } catch (IOException e) {
            list.add(e);
        }
    }

    @Override // defpackage.jxh
    public final /* bridge */ /* synthetic */ Object a(mby mbyVar) {
        ArrayList<IOException> arrayList = new ArrayList();
        b((nzn) mbyVar.c, (Uri) mbyVar.f, arrayList);
        if (!arrayList.isEmpty()) {
            IOException iOException = new IOException("Failed to delete one or more files");
            for (IOException iOException2 : arrayList) {
                iOException.addSuppressed(iOException2);
            }
            throw iOException;
        }
        return null;
    }
}
