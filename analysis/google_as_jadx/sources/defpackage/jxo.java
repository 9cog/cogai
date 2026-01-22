package defpackage;

import android.net.Uri;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.ArrayList;
/* compiled from: PG */
/* renamed from: jxo  reason: default package */
/* loaded from: classes.dex */
public final class jxo implements jyx {
    public final jxv a;

    public jxo(jxv jxvVar) {
        this.a = jxvVar;
    }

    @Override // defpackage.jyx
    public final File d(Uri uri) {
        return hfc.C(uri);
    }

    @Override // defpackage.jyx
    public final InputStream e(Uri uri) {
        File C = hfc.C(uri);
        return new jxz(new FileInputStream(C), C);
    }

    @Override // defpackage.jyx
    public final String f() {
        return "file";
    }

    @Override // defpackage.jyx
    public final boolean g(Uri uri) {
        return hfc.C(uri).exists();
    }

    @Override // defpackage.jyx
    public final OutputStream h(Uri uri) {
        File C = hfc.C(uri);
        lre.i(C);
        return new jya(new FileOutputStream(C), C);
    }

    @Override // defpackage.jyx
    public final Iterable i(Uri uri) {
        File C = hfc.C(uri);
        if (C.isDirectory()) {
            File[] listFiles = C.listFiles();
            if (listFiles != null) {
                ArrayList arrayList = new ArrayList();
                for (File file : listFiles) {
                    String absolutePath = file.getAbsolutePath();
                    if (file.isDirectory() && !absolutePath.endsWith("/")) {
                        absolutePath = String.valueOf(absolutePath).concat("/");
                    }
                    Uri.Builder path = new Uri.Builder().scheme("file").authority("").path("/");
                    int i = lgq.d;
                    lgl lglVar = new lgl();
                    path.path(absolutePath);
                    arrayList.add(hfc.D(path, lglVar));
                }
                return arrayList;
            }
            throw new IOException(String.format("Not a directory or I/O error (unexpected): %s", uri));
        }
        throw new FileNotFoundException(String.format("%s is not a directory", uri));
    }

    @Override // defpackage.jyx
    public final void j(Uri uri) {
        if (hfc.C(uri).mkdirs()) {
            return;
        }
        throw new IOException(String.format("%s could not be created", uri));
    }

    @Override // defpackage.jyx
    public final void k(Uri uri) {
        File C = hfc.C(uri);
        if (C.isDirectory()) {
            if (C.delete()) {
                return;
            }
            throw new IOException(String.format("%s could not be deleted", uri));
        }
        throw new FileNotFoundException(String.format("%s is not a directory", uri));
    }

    @Override // defpackage.jyx
    public final void l(Uri uri) {
        File C = hfc.C(uri);
        if (!C.isDirectory()) {
            if (!C.delete()) {
                if (!C.exists()) {
                    throw new FileNotFoundException(String.format("%s does not exist", uri));
                }
                throw new IOException(String.format("%s could not be deleted", uri));
            }
            return;
        }
        throw new FileNotFoundException(String.format("%s is a directory", uri));
    }

    @Override // defpackage.jyx
    public final void m(Uri uri, Uri uri2) {
        File C = hfc.C(uri);
        File C2 = hfc.C(uri2);
        lre.i(C2);
        if (C.renameTo(C2)) {
            return;
        }
        throw new IOException(String.format("%s could not be renamed to %s", uri, uri2));
    }

    @Override // defpackage.jyx
    public final boolean n(Uri uri) {
        return hfc.C(uri).isDirectory();
    }

    @Override // defpackage.jyx
    public final long q(Uri uri) {
        File C = hfc.C(uri);
        if (C.isDirectory()) {
            return 0L;
        }
        return C.length();
    }

    @Override // defpackage.jyx
    public final jxv r() {
        return this.a;
    }

    @Override // defpackage.jyx
    public final OutputStream s(Uri uri) {
        File C = hfc.C(uri);
        lre.i(C);
        return new jya(new FileOutputStream(C, true), C);
    }

    public jxo() {
        this(new jxv());
    }
}
