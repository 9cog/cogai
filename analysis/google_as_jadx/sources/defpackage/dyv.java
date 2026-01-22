package defpackage;
/* compiled from: PG */
/* renamed from: dyv  reason: default package */
/* loaded from: classes.dex */
public final class dyv implements dyw {
    public static final dyv a = new dyv(true);
    public static final dyv b = new dyv(false);
    public final boolean c;

    private dyv(boolean z) {
        this.c = z;
    }

    public final String toString() {
        if (true != this.c) {
            return "FALSE";
        }
        return "TRUE";
    }
}
