package defpackage;
/* compiled from: PG */
/* renamed from: ihs  reason: default package */
/* loaded from: classes.dex */
public final class ihs {
    public static final /* synthetic */ int a = 0;
    private static final lgq b = lgq.v("OK", "CANCELLED", "UNKNOWN", "INVALID_ARGUMENT", "DEADLINE_EXCEEDED", "NOT_FOUND", "ALREADY_EXISTS", "PERMISSION_DENIED", "RESOURCE_EXHAUSTED", "FAILED_PRECONDITION", "ABORTED", "OUT_OF_RANGE", "UNIMPLEMENTED", "INTERNAL", "UNAVAILABLE", "DATA_LOSS", "UNAUTHENTICATED");

    public static String a(int i) {
        if (i >= 0) {
            lgq lgqVar = b;
            if (i < ((lmc) lgqVar).c) {
                return (String) lgqVar.get(i);
            }
        }
        return a.ak(i, "#");
    }
}
