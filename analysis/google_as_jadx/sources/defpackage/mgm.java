package defpackage;
/* compiled from: PG */
/* renamed from: mgm  reason: default package */
/* loaded from: classes.dex */
public enum mgm {
    NO_SUCH_DATABASE,
    ERRORCODE_NOT_SET;

    public static mgm a(int i) {
        if (i != 0) {
            if (i != 1) {
                return null;
            }
            return NO_SUCH_DATABASE;
        }
        return ERRORCODE_NOT_SET;
    }
}
