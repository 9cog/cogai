package defpackage;

import j$.util.Collection;
/* compiled from: PG */
/* renamed from: cbn  reason: default package */
/* loaded from: classes.dex */
public final class cbn {
    public static final lge a;
    public static final lge b;

    static {
        lgc lgcVar = new lgc();
        lgcVar.c(caw.NO_LABEL, gas.RF_NO_LABEL);
        lgcVar.c(caw.INPUT_SESSION_WITH_MULTIPLE_REQUESTS, gas.RF_INPUT_SESSION_WITH_MULTIPLE_REQUESTS);
        lgcVar.c(caw.NO_CANDIDATES, gas.RF_NO_CANDIDATES);
        lgcVar.c(caw.INPUT_SESSION_NOT_AVAILABLE, gas.RF_INPUT_SESSION_NOT_AVAILABLE);
        lgcVar.c(caw.NO_USER_INTERACTION, gas.RF_NO_USER_INTERACTION);
        lgcVar.c(caw.MAYBE_CLIPBOARD_PASTED, gas.RF_MAYBE_CLIPBOARD_PASTED);
        a = lgcVar.b();
        lgc lgcVar2 = new lgc();
        lgcVar2.c(bog.NO_SCENARIO, gat.SR_NO_SCENARIO);
        lgcVar2.c(bog.SUPPRESSED_SOURCE, gat.SR_SUPPRESSED_SOURCE);
        lgcVar2.c(bog.SUPPRESSED_TARGET, gat.SR_SUPPRESSED_TARGET);
        lgcVar2.c(bog.TEXT_TOO_LONG, gat.SR_TEXT_TOO_LONG);
        lgcVar2.c(bog.ALREADY_ON_SCREEN, gat.SR_ALREADY_ON_SCREEN);
        lgcVar2.c(bog.ALREADY_CONSIDERED, gat.SR_ALREADY_CONSIDERED);
        lgcVar2.c(bog.TOO_OLD, gat.SR_TOO_OLD);
        lgcVar2.c(bog.MODEL_SCORE, gat.SR_MODEL_SCORE);
        lgcVar2.c(bog.UI_MODE, gat.SR_UI_MODE);
        lgcVar2.c(bog.TOO_MANY_VIABLE_CANDIDATES, gat.SR_TOO_MANY_VIABLE_CANDIDATES);
        lgcVar2.c(bog.PRIORITY, gat.SR_PRIORITY);
        b = lgcVar2.b();
    }

    public static long a(lhz lhzVar) {
        return ((Integer) Collection.EL.stream(lhzVar).map(new cbl(1)).reduce(0, new cbm(1))).intValue();
    }
}
