package defpackage;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.logging.Logger;
/* compiled from: PG */
/* renamed from: iqv  reason: default package */
/* loaded from: classes.dex */
public final class iqv implements iyk {
    private final File a;
    private final File b;
    private final iux c;

    public iqv(File file, String str, iux iuxVar) {
        this.c = iuxVar;
        this.a = file;
        this.b = new File(file, str);
    }

    @Override // defpackage.iyk
    public final long a() {
        return this.b.length();
    }

    @Override // defpackage.iyk
    public final void b(InputStream inputStream, long j, long j2) {
        ozg a;
        if (!this.a.exists() && !this.a.mkdirs()) {
            throw new IOException("Error creating output directory");
        }
        if (j <= this.b.length()) {
            long j3 = 0;
            if (j > 0) {
                File file = this.b;
                Logger logger = oyt.a;
                a = oyt.a(new FileOutputStream(file, true));
            } else {
                File file2 = this.b;
                Logger logger2 = oyt.a;
                a = oyt.a(new FileOutputStream(file2, false));
            }
            ozc ozcVar = new ozc(oyt.c(inputStream));
            iux iuxVar = this.c;
            kbj kbjVar = (kbj) iuxVar.b;
            ily o = ((ino) kbjVar.c).o();
            inc e = ((ino) kbjVar.c).e();
            long length = ((File) kbjVar.b).length();
            ((irh) kbjVar.a).i.d.c(new irg(o, (String) iuxVar.a, e, length, 1));
            try {
                oyj oyjVar = new oyj();
                long j4 = 0;
                while (!ozcVar.z()) {
                    ozcVar.b(oyjVar, 8192L);
                    long j5 = oyjVar.b;
                    if (j5 > j3) {
                        a.bV(oyjVar, j5);
                    }
                    j4 += j5;
                    iux iuxVar2 = this.c;
                    final long j6 = j + j4;
                    final long j7 = j + j2;
                    Object obj = iuxVar2.b;
                    Object obj2 = iuxVar2.a;
                    ilm ilmVar = ((irh) ((kbj) obj).a).i.d;
                    final ino inoVar = (ino) ((kbj) obj).c;
                    final String str = (String) obj2;
                    ilmVar.c(new ihn() { // from class: ird
                        @Override // defpackage.ihn
                        public final void a(Object obj3) {
                            ino inoVar2 = ino.this;
                            ((irj) obj3).a(inoVar2.o(), str, inoVar2.e(), j6, j7);
                        }
                    });
                    j3 = 0;
                }
                a.flush();
                ((lpe) ilj.a.l().j("com/google/android/libraries/micore/superpacks/packs/DefaultResponseWriter", "writeResponse", 90, "DefaultResponseWriter.java")).K("Wrote response to file: %s, size: %d, read: %d", this.b.getAbsolutePath(), Long.valueOf(this.b.length()), Long.valueOf(j4));
                try {
                    a.close();
                } catch (IOException e2) {
                    ((lpe) ((lpe) ((lpe) ilj.a.g()).i(e2)).j("com/google/android/libraries/micore/superpacks/packs/DefaultResponseWriter", "writeResponse", 'b', "DefaultResponseWriter.java")).s("Error closing download file");
                }
                try {
                    ozcVar.close();
                    return;
                } catch (IOException e3) {
                    ((lpe) ((lpe) ((lpe) ilj.a.g()).i(e3)).j("com/google/android/libraries/micore/superpacks/packs/DefaultResponseWriter", "writeResponse", 'g', "DefaultResponseWriter.java")).s("Error closing buffered source");
                    return;
                }
            } catch (Throwable th) {
                try {
                    a.close();
                } catch (IOException e4) {
                    ((lpe) ((lpe) ((lpe) ilj.a.g()).i(e4)).j("com/google/android/libraries/micore/superpacks/packs/DefaultResponseWriter", "writeResponse", 'b', "DefaultResponseWriter.java")).s("Error closing download file");
                }
                try {
                    ozcVar.close();
                } catch (IOException e5) {
                    ((lpe) ((lpe) ((lpe) ilj.a.g()).i(e5)).j("com/google/android/libraries/micore/superpacks/packs/DefaultResponseWriter", "writeResponse", 'g', "DefaultResponseWriter.java")).s("Error closing buffered source");
                }
                throw th;
            }
        }
        throw new IOException("Given offsetBytes does not correspond with existing data: " + j + ", " + this.b.length());
    }
}
