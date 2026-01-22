package defpackage;

import j$.time.Duration;
/* compiled from: PG */
/* renamed from: ews  reason: default package */
/* loaded from: classes.dex */
public enum ews {
    APP_TARGET(0, Duration.ofDays(14)),
    NOTIFICATION(1, Duration.ofDays(4)),
    BLOCKED_APP(2, Duration.ofDays(36500)),
    CONTEXT_WIFI(3, Duration.ofDays(8)),
    CONTEXT_AUDIO_DEVICE(4, Duration.ofDays(8)),
    SHARESHEET(5, Duration.ofDays(28)),
    SCREENSHOT(6, Duration.ofDays(28)),
    SEARCH(7, Duration.ofDays(14)),
    PRIORITY_SUGGESTION(8, Duration.ofDays(14)),
    PRIORITY_SUGGESTION_OPT_OUT(9, Duration.ofDays(36500)),
    SMARTSPACE(10, Duration.ofDays(14)),
    TOAST_CORPUS_RESULT(11, Duration.ofDays(3)),
    PNB_AGGREGATION(12, Duration.ofDays(30)),
    IN_APP_INTERACTION(13, Duration.ofDays(14)),
    SEARCH_BLOCKED_ZERO_STATE(14, Duration.ofDays(14)),
    CHAT_MESSAGE(15, Duration.ofDays(14)),
    FA_SCORE_P_CORPUS(16, Duration.ofDays(30)),
    FA_SCORE_P_QUERY(17, Duration.ofDays(30));
    
    public final int s;
    public final int t = 0;
    public final Duration u;

    ews(int i, Duration duration) {
        this.s = i;
        this.u = duration;
    }
}
