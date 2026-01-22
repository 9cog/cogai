package defpackage;

import java.io.IOException;
/* compiled from: PG */
/* renamed from: ozp  reason: default package */
/* loaded from: classes.dex */
public final class ozp extends IOException {
    private static final long serialVersionUID = 1;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public ozp(int i, Throwable th) {
        super(String.format("%s #%,d: %s", r1, Integer.valueOf(i), th != null ? th.getMessage() : "Null"), th);
        String simpleName;
        if (th == null) {
            simpleName = "Null";
        } else {
            simpleName = th.getClass().getSimpleName();
        }
    }
}
