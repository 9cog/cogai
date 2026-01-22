package defpackage;

import android.net.Uri;
import java.io.IOException;
import java.io.InputStream;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
/* compiled from: PG */
/* renamed from: iei  reason: default package */
/* loaded from: classes.dex */
public final class iei {
    private static final char[] a = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};

    public static String a(byte[] bArr) {
        int length = bArr.length;
        char[] cArr = new char[length + length];
        int i = 0;
        for (byte b : bArr) {
            char[] cArr2 = a;
            cArr[i] = cArr2[(b & 255) >>> 4];
            cArr[i + 1] = cArr2[b & 15];
            i += 2;
        }
        return new String(cArr);
    }

    public static MessageDigest b() {
        try {
            MessageDigest messageDigest = MessageDigest.getInstance("SHA1");
            if (messageDigest != null) {
                return messageDigest;
            }
            return null;
        } catch (NoSuchAlgorithmException unused) {
            return null;
        }
    }

    public static void c(nzn nznVar, hvh hvhVar, Uri uri, String str) {
        long j;
        try {
            if (nznVar.o(uri)) {
                int A = a.A(hvhVar.f);
                if (A != 0 && A == 2) {
                    return;
                }
                if (d(nznVar, uri, str)) {
                    return;
                }
                try {
                    j = nznVar.h(uri);
                } catch (IOException unused) {
                    j = -1;
                }
                iey.f("%s: Downloaded file at uri = %s, checksum = %s, size = %s verification failed", "FileValidator", uri, str, Long.valueOf(j));
                kob a2 = huu.a();
                a2.d = hut.DOWNLOADED_FILE_CHECKSUM_MISMATCH_ERROR;
                throw a2.a();
            }
            iey.f("%s: Downloaded file %s is not present at %s", "FileValidator", hjl.l(hvhVar), uri);
            kob a3 = huu.a();
            a3.d = hut.DOWNLOADED_FILE_NOT_FOUND_ERROR;
            throw a3.a();
        } catch (IOException e) {
            iey.g(e, "%s: Failed to validate download file %s", "FileValidator", hjl.l(hvhVar));
            kob a4 = huu.a();
            a4.d = hut.UNABLE_TO_VALIDATE_DOWNLOAD_FILE_ERROR;
            a4.b = e;
            throw a4.a();
        }
    }

    public static boolean d(nzn nznVar, Uri uri, String str) {
        String a2;
        String str2 = "";
        try {
            InputStream inputStream = (InputStream) nznVar.j(uri, new jyr());
            MessageDigest b = b();
            if (b == null) {
                a2 = "";
            } else {
                byte[] bArr = new byte[8192];
                for (int read = inputStream.read(bArr); read != -1; read = inputStream.read(bArr)) {
                    b.update(bArr, 0, read);
                }
                a2 = a(b.digest());
            }
            if (inputStream != null) {
                inputStream.close();
            }
            str2 = a2;
        } catch (IOException unused) {
            iey.e("%s: Failed to open file, uri = %s", "FileValidator", uri);
        }
        return str2.equals(str);
    }
}
