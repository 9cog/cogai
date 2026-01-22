package defpackage;
/* compiled from: PG */
/* renamed from: ldx  reason: default package */
/* loaded from: classes.dex */
public enum ldx {
    OPEN,
    CLOSED;

    /* JADX INFO: Access modifiers changed from: package-private */
    public static ldx a(boolean z) {
        if (z) {
            return CLOSED;
        }
        return OPEN;
    }
}
