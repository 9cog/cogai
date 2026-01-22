package defpackage;

import android.app.usage.UsageStatsManager;
import android.content.Context;
import j$.time.Duration;
import j$.time.Instant;
import java.util.List;
/* compiled from: PG */
/* renamed from: ezy  reason: default package */
/* loaded from: classes.dex */
public final class ezy implements eyx {
    public static final Duration a;
    public static final Duration b;
    public static final Duration c;
    public static final Duration d;
    public final UsageStatsManager e;
    public final fjp f;
    private final ooa g;

    static {
        Duration ofDays = Duration.ofDays(1L);
        ogo.d(ofDays, "ofDays(...)");
        a = ofDays;
        Duration ofDays2 = Duration.ofDays(2L);
        ogo.d(ofDays2, "ofDays(...)");
        b = ofDays2;
        Duration ofSeconds = Duration.ofSeconds(4L);
        ogo.d(ofSeconds, "ofSeconds(...)");
        c = ofSeconds;
        Duration ofSeconds2 = Duration.ofSeconds(2L);
        ogo.d(ofSeconds2, "ofSeconds(...)");
        d = ofSeconds2;
    }

    public ezy(Context context, UsageStatsManager usageStatsManager, lxu lxuVar, fjp fjpVar) {
        ogo.e(context, "context");
        ogo.e(lxuVar, "timeSource");
        ogo.e(fjpVar, "systemRequest");
        this.e = usageStatsManager;
        this.f = fjpVar;
        this.g = new ont(new ezu(this, null));
    }

    @Override // defpackage.eyx
    public final Object a(List list, Instant instant, oei oeiVar) {
        return ogy.T(new ezw(this, instant, list, null), oeiVar);
    }

    @Override // defpackage.eyx
    public final ooa b() {
        return this.g;
    }
}
