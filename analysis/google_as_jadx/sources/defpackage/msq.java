package defpackage;

import com.google.android.libraries.barhopper.Barcode;
/* compiled from: PG */
/* renamed from: msq  reason: default package */
/* loaded from: classes.dex */
public enum msq implements mob {
    FAILURE_CODE_UNKNOWN(0),
    FAILURE_CODE_CANCELLED(1),
    FAILURE_CODE_INTERNAL_ERROR(2),
    FAILURE_CODE_INVALID_URI(3),
    FAILURE_CODE_UNEXPECTED_RUN_EVENT(4),
    FAILURE_CODE_UNEXPECTED_SELECT_DATABASE_RESPONSE(5),
    FAILURE_CODE_UNEXPECTED_SELECT_FILE_RESPONSE(6),
    FAILURE_CODE_UNEXPECTED_GET_CHUNKS_RESPONSE(7),
    FAILURE_CODE_SERVER_STREAM_UNEXPECTED_HALF_CLOSE(8),
    FAILURE_CODE_SERVER_STREAM_UNEXPECTED_ERROR(9),
    FAILURE_CODE_NO_SUCH_DATABASE(10),
    FAILURE_CODE_UNRECOGNIZED_SELECT_DATABASE_FAILURE(11),
    FAILURE_CODE_INVALID_ENTRY_INDEX(12),
    FAILURE_CODE_BEGIN_SESSION_FAILED(13),
    FAILURE_CODE_SELECT_FILE_FAILED(14),
    FAILURE_CODE_UNEXPECTED_NUMBER_OF_CHUNK_RANGES(15),
    FAILURE_CODE_UNEXPECTED_CHUNK_INDEX(16),
    FAILURE_CODE_UNEXPECTED_NUMBER_OF_CHUNKS(17),
    FAILURE_CODE_IO_ERROR_WRITING_TO_DISK(18),
    FAILURE_CODE_SERVER_REJECTED_CHUNK_RANGE(19),
    FAILURE_CODE_UNRECOGNIZED_GET_CHUNKS_FAILURE(20),
    FAILURE_CODE_BAD_PARTIAL_DOWNLOAD(21),
    FAILURE_CODE_FAILED_TO_DELETE_PARTIAL_DOWNLOAD(22);
    
    public final int x;

    msq(int i) {
        this.x = i;
    }

    public static msq b(int i) {
        switch (i) {
            case 0:
                return FAILURE_CODE_UNKNOWN;
            case 1:
                return FAILURE_CODE_CANCELLED;
            case 2:
                return FAILURE_CODE_INTERNAL_ERROR;
            case 3:
                return FAILURE_CODE_INVALID_URI;
            case 4:
                return FAILURE_CODE_UNEXPECTED_RUN_EVENT;
            case Barcode.PRODUCT /* 5 */:
                return FAILURE_CODE_UNEXPECTED_SELECT_DATABASE_RESPONSE;
            case Barcode.SMS /* 6 */:
                return FAILURE_CODE_UNEXPECTED_SELECT_FILE_RESPONSE;
            case Barcode.TEXT /* 7 */:
                return FAILURE_CODE_UNEXPECTED_GET_CHUNKS_RESPONSE;
            case 8:
                return FAILURE_CODE_SERVER_STREAM_UNEXPECTED_HALF_CLOSE;
            case Barcode.WIFI /* 9 */:
                return FAILURE_CODE_SERVER_STREAM_UNEXPECTED_ERROR;
            case Barcode.GEO /* 10 */:
                return FAILURE_CODE_NO_SUCH_DATABASE;
            case Barcode.CALENDAR_EVENT /* 11 */:
                return FAILURE_CODE_UNRECOGNIZED_SELECT_DATABASE_FAILURE;
            case Barcode.DRIVER_LICENSE /* 12 */:
                return FAILURE_CODE_INVALID_ENTRY_INDEX;
            case Barcode.BOARDING_PASS /* 13 */:
                return FAILURE_CODE_BEGIN_SESSION_FAILED;
            case 14:
                return FAILURE_CODE_SELECT_FILE_FAILED;
            case 15:
                return FAILURE_CODE_UNEXPECTED_NUMBER_OF_CHUNK_RANGES;
            case 16:
                return FAILURE_CODE_UNEXPECTED_CHUNK_INDEX;
            case 17:
                return FAILURE_CODE_UNEXPECTED_NUMBER_OF_CHUNKS;
            case 18:
                return FAILURE_CODE_IO_ERROR_WRITING_TO_DISK;
            case 19:
                return FAILURE_CODE_SERVER_REJECTED_CHUNK_RANGE;
            case 20:
                return FAILURE_CODE_UNRECOGNIZED_GET_CHUNKS_FAILURE;
            case 21:
                return FAILURE_CODE_BAD_PARTIAL_DOWNLOAD;
            case 22:
                return FAILURE_CODE_FAILED_TO_DELETE_PARTIAL_DOWNLOAD;
            default:
                return null;
        }
    }

    @Override // defpackage.mob
    public final int a() {
        return this.x;
    }

    @Override // java.lang.Enum
    public final String toString() {
        return Integer.toString(this.x);
    }
}
