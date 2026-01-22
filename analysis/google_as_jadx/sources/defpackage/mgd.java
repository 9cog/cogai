package defpackage;
/* compiled from: PG */
/* renamed from: mgd  reason: default package */
/* loaded from: classes.dex */
public enum mgd {
    INVALID_CHUNK_RANGE,
    FILE_NOT_YET_SELECTED,
    PROCESSING_CHUNK_ERROR,
    ERRORCODE_NOT_SET;

    public static mgd a(int i) {
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        return null;
                    }
                    return PROCESSING_CHUNK_ERROR;
                }
                return FILE_NOT_YET_SELECTED;
            }
            return INVALID_CHUNK_RANGE;
        }
        return ERRORCODE_NOT_SET;
    }
}
