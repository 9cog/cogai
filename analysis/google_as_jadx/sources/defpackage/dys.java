package defpackage;

import j$.time.Instant;
import j$.time.ZoneId;
import j$.time.format.DateTimeFormatter;
/* compiled from: PG */
/* renamed from: dys  reason: default package */
/* loaded from: classes.dex */
public final class dys {
    private static final DateTimeFormatter a = DateTimeFormatter.ofPattern("HH:mm:ss.SSS").withZone(ZoneId.systemDefault());

    public static String a(long j) {
        return a.format(Instant.ofEpochMilli(j));
    }
}
