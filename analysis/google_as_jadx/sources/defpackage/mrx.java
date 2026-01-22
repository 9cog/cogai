package defpackage;

import com.google.android.libraries.barhopper.Barcode;
/* compiled from: PG */
/* renamed from: mrx  reason: default package */
/* loaded from: classes.dex */
public enum mrx implements mob {
    CAPTIONS_INTERESTS_MODEL_BIASING_STATUS_UNSPECIFIED(0),
    CAPTIONS_INTERESTS_MODEL_BIASING_STATUS_ENABLED(1),
    CAPTIONS_INTERESTS_MODEL_BIASING_STATUS_UNSUPPORTED_MEDIA_TYPE(2),
    CAPTIONS_INTERESTS_MODEL_BIASING_STATUS_DISABLED_BY_FLAG(3),
    CAPTIONS_INTERESTS_MODEL_BIASING_STATUS_ASR_NOT_STARTED(4),
    CAPTIONS_INTERESTS_MODEL_BIASING_STATUS_SERVICE_FAILED_TO_CONNECT(5),
    CAPTIONS_INTERESTS_MODEL_BIASING_STATUS_SERVICE_RETURNED_ERROR(6),
    CAPTIONS_INTERESTS_MODEL_BIASING_STATUS_SERVICE_TIMED_OUT(7);
    
    public final int i;

    mrx(int i) {
        this.i = i;
    }

    public static mrx b(int i) {
        switch (i) {
            case 0:
                return CAPTIONS_INTERESTS_MODEL_BIASING_STATUS_UNSPECIFIED;
            case 1:
                return CAPTIONS_INTERESTS_MODEL_BIASING_STATUS_ENABLED;
            case 2:
                return CAPTIONS_INTERESTS_MODEL_BIASING_STATUS_UNSUPPORTED_MEDIA_TYPE;
            case 3:
                return CAPTIONS_INTERESTS_MODEL_BIASING_STATUS_DISABLED_BY_FLAG;
            case 4:
                return CAPTIONS_INTERESTS_MODEL_BIASING_STATUS_ASR_NOT_STARTED;
            case Barcode.PRODUCT /* 5 */:
                return CAPTIONS_INTERESTS_MODEL_BIASING_STATUS_SERVICE_FAILED_TO_CONNECT;
            case Barcode.SMS /* 6 */:
                return CAPTIONS_INTERESTS_MODEL_BIASING_STATUS_SERVICE_RETURNED_ERROR;
            case Barcode.TEXT /* 7 */:
                return CAPTIONS_INTERESTS_MODEL_BIASING_STATUS_SERVICE_TIMED_OUT;
            default:
                return null;
        }
    }

    @Override // defpackage.mob
    public final int a() {
        return this.i;
    }

    @Override // java.lang.Enum
    public final String toString() {
        return Integer.toString(this.i);
    }
}
