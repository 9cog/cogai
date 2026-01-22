package defpackage;

import com.google.android.libraries.barhopper.Barcode;
/* compiled from: PG */
/* renamed from: ejq  reason: default package */
/* loaded from: classes.dex */
public final class ejq extends kyv {
    @Override // defpackage.kyv
    protected final /* bridge */ /* synthetic */ Object b(Object obj) {
        lwf lwfVar = (lwf) obj;
        switch (lwfVar.ordinal()) {
            case 0:
                return msq.FAILURE_CODE_UNKNOWN;
            case 1:
                return msq.FAILURE_CODE_CANCELLED;
            case 2:
                return msq.FAILURE_CODE_INTERNAL_ERROR;
            case 3:
                return msq.FAILURE_CODE_INVALID_URI;
            case 4:
                return msq.FAILURE_CODE_UNEXPECTED_RUN_EVENT;
            case Barcode.PRODUCT /* 5 */:
                return msq.FAILURE_CODE_UNEXPECTED_SELECT_DATABASE_RESPONSE;
            case Barcode.SMS /* 6 */:
                return msq.FAILURE_CODE_UNEXPECTED_SELECT_FILE_RESPONSE;
            case Barcode.TEXT /* 7 */:
                return msq.FAILURE_CODE_UNEXPECTED_GET_CHUNKS_RESPONSE;
            case 8:
                return msq.FAILURE_CODE_SERVER_STREAM_UNEXPECTED_HALF_CLOSE;
            case Barcode.WIFI /* 9 */:
                return msq.FAILURE_CODE_SERVER_STREAM_UNEXPECTED_ERROR;
            case Barcode.GEO /* 10 */:
                return msq.FAILURE_CODE_NO_SUCH_DATABASE;
            case Barcode.CALENDAR_EVENT /* 11 */:
                return msq.FAILURE_CODE_UNRECOGNIZED_SELECT_DATABASE_FAILURE;
            case Barcode.DRIVER_LICENSE /* 12 */:
                return msq.FAILURE_CODE_INVALID_ENTRY_INDEX;
            case Barcode.BOARDING_PASS /* 13 */:
                return msq.FAILURE_CODE_BEGIN_SESSION_FAILED;
            case 14:
                return msq.FAILURE_CODE_SELECT_FILE_FAILED;
            case 15:
                return msq.FAILURE_CODE_UNEXPECTED_NUMBER_OF_CHUNK_RANGES;
            case 16:
                return msq.FAILURE_CODE_UNEXPECTED_CHUNK_INDEX;
            case 17:
                return msq.FAILURE_CODE_UNEXPECTED_NUMBER_OF_CHUNKS;
            case 18:
                return msq.FAILURE_CODE_IO_ERROR_WRITING_TO_DISK;
            case 19:
                return msq.FAILURE_CODE_SERVER_REJECTED_CHUNK_RANGE;
            case 20:
                return msq.FAILURE_CODE_UNRECOGNIZED_GET_CHUNKS_FAILURE;
            case 21:
                return msq.FAILURE_CODE_BAD_PARTIAL_DOWNLOAD;
            case 22:
                return msq.FAILURE_CODE_FAILED_TO_DELETE_PARTIAL_DOWNLOAD;
            default:
                throw new IllegalArgumentException("unknown enum value: ".concat(lwfVar.toString()));
        }
    }
}
