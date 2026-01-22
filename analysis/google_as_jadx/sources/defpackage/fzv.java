package defpackage;

import j$.time.Instant;
import j$.time.LocalDateTime;
import j$.time.ZoneId;
import j$.time.format.DateTimeFormatter;
import java.util.Arrays;
/* compiled from: PG */
/* renamed from: fzv  reason: default package */
/* loaded from: classes.dex */
public final class fzv {
    private static final DateTimeFormatter b = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss.SSS");
    public final Instant a;
    private final String c;
    private final String d;

    public fzv(Instant instant, String str) {
        ogo.e(instant, "timestamp");
        ogo.e(str, "text");
        this.a = instant;
        this.c = str;
        this.d = "AiAiPeople";
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof fzv)) {
            return false;
        }
        fzv fzvVar = (fzv) obj;
        if (ogo.i(this.a, fzvVar.a) && ogo.i(this.c, fzvVar.c) && ogo.i(this.d, fzvVar.d)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return (((this.a.hashCode() * 31) + this.c.hashCode()) * 31) + this.d.hashCode();
    }

    public final String toString() {
        String format = String.format("[%s] %s: %s", Arrays.copyOf(new Object[]{b.format(LocalDateTime.ofInstant(this.a, ZoneId.systemDefault())), this.d, this.c}, 3));
        ogo.d(format, "format(...)");
        return format;
    }
}
