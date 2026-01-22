package defpackage;

import j$.time.Duration;
import j$.time.temporal.ChronoUnit;
/* compiled from: PG */
/* renamed from: lxt  reason: default package */
/* loaded from: classes.dex */
public final class lxt {
    static final Duration a;
    public static final /* synthetic */ int b = 0;

    static {
        Duration ofSeconds = Duration.ofSeconds(Long.MIN_VALUE);
        a = ofSeconds;
        ofSeconds.toSeconds();
        Duration.ofSeconds(Long.MAX_VALUE, 999999999L);
        Duration.ofMillis(Long.MAX_VALUE);
        Duration.ofMillis(Long.MIN_VALUE);
        a(Long.MAX_VALUE);
        a(Long.MIN_VALUE);
        Duration.ofNanos(Long.MAX_VALUE);
        Duration.ofNanos(Long.MIN_VALUE);
    }

    public static Duration a(long j) {
        return Duration.of(j, ChronoUnit.MICROS);
    }
}
