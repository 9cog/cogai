package defpackage;
/* compiled from: PG */
/* renamed from: aqg  reason: default package */
/* loaded from: classes.dex */
public enum aqg {
    ENQUEUED,
    RUNNING,
    SUCCEEDED,
    FAILED,
    BLOCKED,
    CANCELLED;

    public final boolean a() {
        if (this != SUCCEEDED && this != FAILED && this != CANCELLED) {
            return false;
        }
        return true;
    }
}
