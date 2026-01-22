package defpackage;

import java.util.Random;
import java.util.concurrent.TimeUnit;
/* compiled from: PG */
/* renamed from: ivc  reason: default package */
/* loaded from: classes.dex */
public final class ivc {
    public static final ivc a = new ivc(TimeUnit.HOURS.toSeconds(1));
    public static final Random b = new Random();
    public final long c;

    public ivc(long j) {
        ina.r("expBackoffMinDelaySeconds", 30L);
        ina.r("expBackoffMaxDelaySeconds", j);
        this.c = j;
    }
}
