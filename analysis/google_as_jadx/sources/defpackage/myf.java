package defpackage;

import com.google.android.libraries.barhopper.Barcode;
/* compiled from: PG */
/* renamed from: myf  reason: default package */
/* loaded from: classes.dex */
public enum myf implements mob {
    ERRORTYPE_UNKNOWN(0),
    ERRORTYPE_MDD_NOT_SUPPORTED(1),
    ERRORTYPE_INVALID_RECOGNITION_INTENT(2),
    ERRORTYPE_PACK_READ(3),
    ERRORTYPE_GRPC_ACTIVITY_MISSING(4),
    ERRORTYPE_LOCALE_NOT_FOUND(5),
    ERRORTYPE_NO_LP_SUPPORTED(6),
    ERRORTYPE_ENQUEUE_FAIL(7),
    ERRORTYPE_DIALOG_CANCELED(8),
    ERRORTYPE_GPRC_FAIL(9),
    ERRORTYPE_DOWNLOAD_TIMEOUT(10),
    ERRORTYPE_DOWNLOAD_ERROR(11),
    ERRORTYPE_DOWNLOAD_CONDITION_NOT_ALLOWED(12);
    
    public final int n;

    myf(int i) {
        this.n = i;
    }

    public static myf b(int i) {
        switch (i) {
            case 0:
                return ERRORTYPE_UNKNOWN;
            case 1:
                return ERRORTYPE_MDD_NOT_SUPPORTED;
            case 2:
                return ERRORTYPE_INVALID_RECOGNITION_INTENT;
            case 3:
                return ERRORTYPE_PACK_READ;
            case 4:
                return ERRORTYPE_GRPC_ACTIVITY_MISSING;
            case Barcode.PRODUCT /* 5 */:
                return ERRORTYPE_LOCALE_NOT_FOUND;
            case Barcode.SMS /* 6 */:
                return ERRORTYPE_NO_LP_SUPPORTED;
            case Barcode.TEXT /* 7 */:
                return ERRORTYPE_ENQUEUE_FAIL;
            case 8:
                return ERRORTYPE_DIALOG_CANCELED;
            case Barcode.WIFI /* 9 */:
                return ERRORTYPE_GPRC_FAIL;
            case Barcode.GEO /* 10 */:
                return ERRORTYPE_DOWNLOAD_TIMEOUT;
            case Barcode.CALENDAR_EVENT /* 11 */:
                return ERRORTYPE_DOWNLOAD_ERROR;
            case Barcode.DRIVER_LICENSE /* 12 */:
                return ERRORTYPE_DOWNLOAD_CONDITION_NOT_ALLOWED;
            default:
                return null;
        }
    }

    @Override // defpackage.mob
    public final int a() {
        return this.n;
    }

    @Override // java.lang.Enum
    public final String toString() {
        return Integer.toString(this.n);
    }
}
