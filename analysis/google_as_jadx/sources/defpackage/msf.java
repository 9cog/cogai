package defpackage;

import com.google.android.libraries.barhopper.Barcode;
/* compiled from: PG */
/* renamed from: msf  reason: default package */
/* loaded from: classes.dex */
public enum msf implements mob {
    MODEL_STATUS_UNKNOWN(0),
    MODEL_STATUS_UNAVAILABLE(1),
    MODEL_STATUS_BIND_FAILURE(2),
    MODEL_STATUS_DOWNLOADING(3),
    MODEL_STATUS_INFERENCE_ERROR(4),
    MODEL_STATUS_EMPTY_RESULT(5),
    MODEL_STATUS_TIME_OUT(6),
    MODEL_STATUS_SUCCEED(7),
    MODEL_STATUS_NOT_RUN(8),
    MODEL_STATUS_INIT_TIMEOUT(9),
    MODEL_STATUS_PERSISTENT_OFF(10),
    MODEL_STATUS_INIT_FAILURE(11),
    MODEL_STATUS_REMOTE_EXCEPTION(12),
    MODEL_STATUS_INFERENCE_ERROR_IPC(13),
    MODEL_STATUS_RESULT_RANK_ERROR(14);
    
    public final int p;

    msf(int i) {
        this.p = i;
    }

    public static msf b(int i) {
        switch (i) {
            case 0:
                return MODEL_STATUS_UNKNOWN;
            case 1:
                return MODEL_STATUS_UNAVAILABLE;
            case 2:
                return MODEL_STATUS_BIND_FAILURE;
            case 3:
                return MODEL_STATUS_DOWNLOADING;
            case 4:
                return MODEL_STATUS_INFERENCE_ERROR;
            case Barcode.PRODUCT /* 5 */:
                return MODEL_STATUS_EMPTY_RESULT;
            case Barcode.SMS /* 6 */:
                return MODEL_STATUS_TIME_OUT;
            case Barcode.TEXT /* 7 */:
                return MODEL_STATUS_SUCCEED;
            case 8:
                return MODEL_STATUS_NOT_RUN;
            case Barcode.WIFI /* 9 */:
                return MODEL_STATUS_INIT_TIMEOUT;
            case Barcode.GEO /* 10 */:
                return MODEL_STATUS_PERSISTENT_OFF;
            case Barcode.CALENDAR_EVENT /* 11 */:
                return MODEL_STATUS_INIT_FAILURE;
            case Barcode.DRIVER_LICENSE /* 12 */:
                return MODEL_STATUS_REMOTE_EXCEPTION;
            case Barcode.BOARDING_PASS /* 13 */:
                return MODEL_STATUS_INFERENCE_ERROR_IPC;
            case 14:
                return MODEL_STATUS_RESULT_RANK_ERROR;
            default:
                return null;
        }
    }

    @Override // defpackage.mob
    public final int a() {
        return this.p;
    }

    @Override // java.lang.Enum
    public final String toString() {
        return Integer.toString(this.p);
    }
}
