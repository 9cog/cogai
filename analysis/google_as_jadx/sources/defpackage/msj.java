package defpackage;

import com.google.android.libraries.barhopper.Barcode;
/* compiled from: PG */
/* renamed from: msj  reason: default package */
/* loaded from: classes.dex */
public enum msj implements mob {
    UNKNOWN(0),
    DOWNLOAD_SCHEDULED(1),
    DOWNLOAD_CANCELLED(2),
    DOWNLOAD_STARTED(3),
    DOWNLOAD_COMPLETED(4),
    DOWNLOAD_PAUSED(5),
    DOWNLOAD_RESUMED(6),
    DOWNLOAD_FAILED(7),
    PACK_USED(8),
    PACK_DELETED(9),
    URL_PARSING_FAILURE(10),
    MANIFEST_PARSING_FAILURE(11),
    VALIDATION_FAILURE(12),
    UNPACKING_FAILURE(13),
    SUPERPACK_CANCELLED(14),
    DOWNLOAD_SCHEDULING_FAILURE(15),
    SUPERPACK_RELEASED(16),
    SUPERPACK_RELEASE_FAILURE(17);
    
    public final int s;

    msj(int i) {
        this.s = i;
    }

    public static msj b(int i) {
        switch (i) {
            case 0:
                return UNKNOWN;
            case 1:
                return DOWNLOAD_SCHEDULED;
            case 2:
                return DOWNLOAD_CANCELLED;
            case 3:
                return DOWNLOAD_STARTED;
            case 4:
                return DOWNLOAD_COMPLETED;
            case Barcode.PRODUCT /* 5 */:
                return DOWNLOAD_PAUSED;
            case Barcode.SMS /* 6 */:
                return DOWNLOAD_RESUMED;
            case Barcode.TEXT /* 7 */:
                return DOWNLOAD_FAILED;
            case 8:
                return PACK_USED;
            case Barcode.WIFI /* 9 */:
                return PACK_DELETED;
            case Barcode.GEO /* 10 */:
                return URL_PARSING_FAILURE;
            case Barcode.CALENDAR_EVENT /* 11 */:
                return MANIFEST_PARSING_FAILURE;
            case Barcode.DRIVER_LICENSE /* 12 */:
                return VALIDATION_FAILURE;
            case Barcode.BOARDING_PASS /* 13 */:
                return UNPACKING_FAILURE;
            case 14:
                return SUPERPACK_CANCELLED;
            case 15:
                return DOWNLOAD_SCHEDULING_FAILURE;
            case 16:
                return SUPERPACK_RELEASED;
            case 17:
                return SUPERPACK_RELEASE_FAILURE;
            default:
                return null;
        }
    }

    @Override // defpackage.mob
    public final int a() {
        return this.s;
    }

    @Override // java.lang.Enum
    public final String toString() {
        return Integer.toString(this.s);
    }
}
