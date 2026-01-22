package defpackage;
/* compiled from: PG */
/* renamed from: mgl  reason: default package */
/* loaded from: classes.dex */
public enum mgl {
    SELECT_DATABASE_RESPONSE,
    SELECT_FILE_RESPONSE,
    GET_CHUNKS_RESPONSE,
    EMPTY_REQUEST_ERROR,
    KIND_NOT_SET;

    public static mgl a(int i) {
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i != 4) {
                            return null;
                        }
                        return EMPTY_REQUEST_ERROR;
                    }
                    return GET_CHUNKS_RESPONSE;
                }
                return SELECT_FILE_RESPONSE;
            }
            return SELECT_DATABASE_RESPONSE;
        }
        return KIND_NOT_SET;
    }
}
