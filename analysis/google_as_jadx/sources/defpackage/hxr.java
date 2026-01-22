package defpackage;

import com.google.android.libraries.barhopper.Barcode;
import java.io.File;
/* compiled from: PG */
/* renamed from: hxr  reason: default package */
/* loaded from: classes.dex */
public final class hxr implements ixx {
    private final qo a;

    public hxr(qo qoVar) {
        this.a = qoVar;
    }

    @Override // defpackage.ixx
    public final void a(File file, ixw ixwVar) {
        hut hutVar;
        file.getName();
        int i = iey.a;
        kob a = huu.a();
        int i2 = ixwVar.d;
        if (i2 != 0) {
            switch (i2 - 1) {
                case 0:
                    hutVar = hut.ANDROID_DOWNLOADER_UNKNOWN;
                    break;
                case 1:
                    hutVar = hut.ANDROID_DOWNLOADER_CANCELED;
                    break;
                case 2:
                    hutVar = hut.ANDROID_DOWNLOADER_INVALID_REQUEST;
                    break;
                case 3:
                    hutVar = hut.ANDROID_DOWNLOADER_HTTP_ERROR;
                    break;
                case 4:
                    hutVar = hut.ANDROID_DOWNLOADER_REQUEST_ERROR;
                    break;
                case Barcode.PRODUCT /* 5 */:
                    hutVar = hut.ANDROID_DOWNLOADER_RESPONSE_OPEN_ERROR;
                    break;
                case Barcode.SMS /* 6 */:
                    hutVar = hut.ANDROID_DOWNLOADER_RESPONSE_CLOSE_ERROR;
                    break;
                case Barcode.TEXT /* 7 */:
                    hutVar = hut.ANDROID_DOWNLOADER_NETWORK_IO_ERROR;
                    break;
                case 8:
                    hutVar = hut.ANDROID_DOWNLOADER_DISK_IO_ERROR;
                    break;
                case Barcode.WIFI /* 9 */:
                    hutVar = hut.ANDROID_DOWNLOADER_FILE_SYSTEM_ERROR;
                    break;
                default:
                    hutVar = hut.ANDROID_DOWNLOADER_UNKNOWN_IO_ERROR;
                    break;
            }
            a.d = hutVar;
            String str = "ANDROID_DOWNLOADER_" + hgz.l(i2) + "; ";
            int i3 = ixwVar.a;
            if (i3 >= 0) {
                str = str + "HttpCode: " + i3 + "; ";
            }
            String str2 = ixwVar.b;
            if (str2 != null) {
                str = str + "Message: " + str2 + "; ";
            }
            Throwable th = ixwVar.c;
            a.c = str;
            if (th != null) {
                a.b = th;
            }
            this.a.d(a.a());
            return;
        }
        throw null;
    }

    @Override // defpackage.ixx
    public final void b(File file) {
        file.getName();
        int i = iey.a;
        this.a.c(null);
    }
}
