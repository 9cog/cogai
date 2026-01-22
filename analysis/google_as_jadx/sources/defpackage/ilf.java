package defpackage;

import java.io.File;
import java.io.FilenameFilter;
import java.io.PrintWriter;
import java.util.Locale;
/* compiled from: PG */
/* renamed from: ilf  reason: default package */
/* loaded from: classes.dex */
public final class ilf implements imj {
    private final File a;
    private final ilg b;

    public ilf(File file, ilg ilgVar) {
        this.a = file;
        this.b = ilgVar;
    }

    @Override // defpackage.imj
    public final void v(PrintWriter printWriter, boolean z) {
        Object valueOf;
        printWriter.println("## File status report");
        printWriter.printf(Locale.US, "- root dir: %s\n", this.a.getAbsolutePath());
        if (this.a.exists()) {
            for (File file : ilg.d(this.a, new FilenameFilter() { // from class: ile
                @Override // java.io.FilenameFilter
                public final boolean accept(File file2, String str) {
                    return file2.isDirectory();
                }
            })) {
                printWriter.println();
                String name = file.getName();
                printWriter.println("### ".concat(String.valueOf(name)));
                imp a = imq.a();
                a.b('|');
                imo a2 = ina.a();
                a.a = "file";
                a2.b(a.a());
                a.a = "last modified";
                a2.b(a.a());
                a.a = "size";
                a2.b(a.a());
                a2.b = "-There are no files in this directory-";
                for (File file2 : ilg.e(file)) {
                    long a3 = this.b.a(file2);
                    String name2 = file2.getName();
                    if (z) {
                        name2 = ina.k(name, name2);
                    }
                    String e = ina.e(file2.lastModified());
                    if (z) {
                        valueOf = ina.j(name, Long.valueOf(a3));
                    } else {
                        valueOf = Long.valueOf(a3);
                    }
                    a2.c(name2, e, valueOf);
                }
                a2.a().m(printWriter);
            }
            return;
        }
        printWriter.println("<root dir does not exist>");
    }
}
