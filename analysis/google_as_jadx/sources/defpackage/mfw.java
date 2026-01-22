package defpackage;
/* compiled from: PG */
/* renamed from: mfw  reason: default package */
/* loaded from: classes.dex */
public enum mfw {
    SELECT_DATABASE_REQUEST,
    SELECT_FILE_REQUEST,
    GET_CHUNKS_REQUEST,
    KIND_NOT_SET;

    public static mfw a(int i) {
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        return null;
                    }
                    return GET_CHUNKS_REQUEST;
                }
                return SELECT_FILE_REQUEST;
            }
            return SELECT_DATABASE_REQUEST;
        }
        return KIND_NOT_SET;
    }
}
