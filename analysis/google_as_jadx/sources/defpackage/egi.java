package defpackage;

import java.util.Date;
/* compiled from: PG */
/* renamed from: egi  reason: default package */
/* loaded from: classes.dex */
public final class egi {
    private final long a = hnd.K().toEpochMilli();

    public final String toString() {
        Date date = new Date(this.a);
        date.toString();
        return date.toString().concat(", periodic");
    }
}
