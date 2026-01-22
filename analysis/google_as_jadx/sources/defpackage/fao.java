package defpackage;

import java.util.Collections;
import java.util.Map;
/* compiled from: PG */
/* renamed from: fao  reason: default package */
/* loaded from: classes.dex */
public final class fao {
    public static final Map a;
    public static final Map b;
    public static final Map c;
    public static final Map d;

    static {
        ffu ffuVar = ffu.c;
        bgf bgfVar = bgf.MULTI_TASK;
        a = obr.D(new ocb(ffu.a, bgf.RECENCY), new ocb(ffuVar, bgfVar), new ocb(ffu.d, bgfVar), new ocb(ffu.e, bgfVar), new ocb(ffu.h, bgf.GLOBAL_EXPERIMENTAL), new ocb(ffu.f, bgf.CONTEXT_WIFI), new ocb(ffu.g, bgf.CONTEXT_AUDIO_DEVICE));
        ocb ocbVar = new ocb(ffe.a, bgf.ECHO_APP_PREDICTION_DEFAULT_MODEL);
        Map singletonMap = Collections.singletonMap(ocbVar.a, ocbVar.b);
        ogo.d(singletonMap, "singletonMap(...)");
        b = singletonMap;
        c = obr.D(new ocb("home", bgg.HOME), new ocb("overview", bgg.OVERVIEW), new ocb("hotseat", bgg.HOTSEAT));
        d = obr.D(new ocb(ewe.b.s, bgc.WORKSPACE), new ocb(ewe.c.s, bgc.HOTSEAT_CONTAINER), new ocb(ewe.d.s, bgc.FOLDER), new ocb(ewe.e.s, bgc.ALL_APPS), new ocb(ewe.f.s, bgc.WIDGETS), new ocb(ewe.g.s, bgc.OVERVIEW_CONTAINER), new ocb(ewe.h.s, bgc.PREDICTION), new ocb(ewe.i.s, bgc.SEARCH_RESULT), new ocb(ewe.j.s, bgc.DEEP_SHORTCUTS), new ocb(ewe.k.s, bgc.PIN_ITEM), new ocb(ewe.l.s, bgc.NAVBAR), new ocb(ewe.m.s, bgc.TASK_SWITCHER), new ocb(ewe.n.s, bgc.APP), new ocb(ewe.o.s, bgc.TIP), new ocb(ewe.p.s, bgc.SIDELOADED_LAUNCHER), new ocb(ewe.r.s, bgc.HOTSEAT_PREDICTED), new ocb(ewe.q.s, bgc.NOTIFICATION));
    }
}
