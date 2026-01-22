package defpackage;

import android.os.StrictMode;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.text.ParseException;
/* compiled from: PG */
/* renamed from: hsj  reason: default package */
/* loaded from: classes.dex */
public final class hsj {
    private static final lob a = lob.m("com/google/android/libraries/concurrent/threadpool/ProcSchedStatUtils");

    public static hsk a(File file) {
        hsk hskVar;
        FileInputStream fileInputStream;
        if (file.isDirectory()) {
            return hsk.a;
        }
        StrictMode.ThreadPolicy allowThreadDiskReads = StrictMode.allowThreadDiskReads();
        byte[] bArr = new byte[62];
        try {
            try {
            } catch (IOException | ParseException e) {
                e = e;
            }
            try {
                fileInputStream = new FileInputStream(file);
            } catch (IOException | ParseException e2) {
                e = e2;
                ((lnz) ((lnz) ((lnz) a.h()).i(e)).j("com/google/android/libraries/concurrent/threadpool/ProcSchedStatUtils", "getThreadSchedStat", 87, "ProcSchedStatUtils.java")).v("Failed to read SchedStat for thread %s", file.getName());
                hskVar = hsk.a;
                return hskVar;
            }
            try {
                int i = ltz.a;
                hgz.al(0, 62, 62);
                int i2 = 0;
                while (i2 < 62) {
                    int read = fileInputStream.read(bArr, i2, 62 - i2);
                    if (read == -1) {
                        break;
                    }
                    i2 += read;
                }
                int i3 = 0;
                long j = -1;
                long j2 = -1;
                long j3 = 0;
                boolean z = false;
                int i4 = 0;
                while (i3 < i2) {
                    int i5 = i3 + 1;
                    byte b = bArr[i3];
                    if (b == 32) {
                        if (!z) {
                            break;
                        }
                        if (i4 == 0) {
                            j = j3;
                        } else if (i4 != 1) {
                            break;
                        } else {
                            j2 = j3;
                        }
                        i4++;
                        i3 = i5;
                        z = false;
                        j3 = 0;
                    } else if (b < 48 || b > 57 || j3 > 922337203685477580L) {
                        break;
                    } else {
                        j3 = (j3 * 10) + (b - 48);
                        z = true;
                        i3 = i5;
                    }
                    return hskVar;
                }
                if (i4 == 2) {
                    hskVar = new hsk(j, j2, j3);
                    fileInputStream.close();
                    return hskVar;
                }
                throw new ParseException("Failed to parse SchedStat", i4);
            } catch (Throwable th) {
                try {
                    fileInputStream.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        } finally {
            StrictMode.setThreadPolicy(allowThreadDiskReads);
        }
    }
}
