package defpackage;

import j$.time.Duration;
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: PG */
/* renamed from: fen  reason: default package */
/* loaded from: classes.dex */
final class fen {
    public static final fen a;
    public static final fen b;
    public static final fen c;
    public static final fen d;
    public static final fen e;
    public static final fen f;
    public static final fen g;
    private static final /* synthetic */ fen[] h;
    private final long i;

    static {
        fen fenVar = new fen("UNDEFINED", 0, 0L);
        a = fenVar;
        fen fenVar2 = new fen("TEXT_INTERACTION", 1, 1L);
        b = fenVar2;
        fen fenVar3 = new fen("HEADSET", 2, 3L);
        c = fenVar3;
        fen fenVar4 = new fen("APP_INSTALL", 3, 1L);
        d = fenVar4;
        fen fenVar5 = new fen("CLIPBOARD_COPY", 4, 2L);
        e = fenVar5;
        fen fenVar6 = new fen("CONVERSATION", 5, 1L);
        f = fenVar6;
        fen fenVar7 = new fen("LOCATION_AT_A_STORE", 6, 60L);
        g = fenVar7;
        fen[] fenVarArr = {fenVar, fenVar2, fenVar3, fenVar4, fenVar5, fenVar6, fenVar7};
        h = fenVarArr;
        ogl.D(fenVarArr);
    }

    private fen(String str, int i, long j) {
        this.i = j;
    }

    public static fen[] values() {
        return (fen[]) h.clone();
    }

    public final Duration a() {
        Duration ofMinutes = Duration.ofMinutes(this.i);
        ogo.d(ofMinutes, "ofMinutes(...)");
        return ofMinutes;
    }
}
