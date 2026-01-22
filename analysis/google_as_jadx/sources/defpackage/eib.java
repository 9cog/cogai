package defpackage;
/* compiled from: PG */
/* renamed from: eib  reason: default package */
/* loaded from: classes.dex */
public final class eib extends hdv {
    static final heb a = new heb("StatsLog__enabled", true);
    static final heb b = new heb("StatsLog__active_users_logger_enabled", false);
    static final hef c = new hef("StatsLog__active_users_logging_timeout_seconds", 120L);
    static final hee d = new hee("StatsLog__active_users_logging_max_delay_hours", 10);
    static final heb e = new heb("StatsLog__active_users_logger_non_persistent", false);
    static final hef f = new hef("StatsLog__active_users_logger_non_persistent_initial_delay", 0L);
    static final hef g = new hef("StatsLog__active_users_logger_non_persistent_period", 1L);
    static final hee h = new hee("StatsLog__active_users_logging_reschedule_limit", 5);
    public final hei i;

    public eib(hei heiVar) {
        this.i = heiVar;
    }

    @Override // defpackage.hdv
    public final /* synthetic */ Object a() {
        egt egtVar = new egt();
        egtVar.a(false);
        egtVar.g(120L);
        egtVar.f(10);
        egtVar.b(false);
        egtVar.c(0L);
        egtVar.d(1L);
        egtVar.e(5);
        egtVar.a = hfc.c(this.i, a).booleanValue();
        egtVar.i = (byte) (egtVar.i | 1);
        egtVar.a(hfc.c(this.i, b).booleanValue());
        egtVar.g(hfc.f(this.i, c).longValue());
        egtVar.f(hfc.e(this.i, d).intValue());
        egtVar.b(hfc.c(this.i, e).booleanValue());
        egtVar.c(hfc.f(this.i, f).longValue());
        egtVar.d(hfc.f(this.i, g).longValue());
        egtVar.e(hfc.e(this.i, h).intValue());
        if (egtVar.i != -1) {
            StringBuilder sb = new StringBuilder();
            if ((egtVar.i & 1) == 0) {
                sb.append(" enabled");
            }
            if ((egtVar.i & 2) == 0) {
                sb.append(" activeUsersLoggerEnabled");
            }
            if ((egtVar.i & 4) == 0) {
                sb.append(" activeUsersLoggingTimeoutSeconds");
            }
            if ((egtVar.i & 8) == 0) {
                sb.append(" activeUsersLoggingMaxDelayHours");
            }
            if ((egtVar.i & 16) == 0) {
                sb.append(" activeUsersLoggerNonPersistent");
            }
            if ((egtVar.i & 32) == 0) {
                sb.append(" activeUsersLoggerNonPersistentInitialDelay");
            }
            if ((egtVar.i & 64) == 0) {
                sb.append(" activeUsersLoggerNonPersistentPeriod");
            }
            if ((egtVar.i & 128) == 0) {
                sb.append(" activeUsersLoggerRescheduleLimit");
            }
            throw new IllegalStateException("Missing required properties:".concat(sb.toString()));
        }
        return new egu(egtVar.a, egtVar.b, egtVar.c, egtVar.d, egtVar.e, egtVar.f, egtVar.g, egtVar.h);
    }
}
