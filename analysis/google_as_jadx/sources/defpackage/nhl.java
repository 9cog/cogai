package defpackage;

import j$.util.concurrent.ConcurrentHashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.ConcurrentNavigableMap;
import java.util.concurrent.ConcurrentSkipListMap;
import java.util.logging.Logger;
/* compiled from: PG */
/* renamed from: nhl  reason: default package */
/* loaded from: classes.dex */
public final class nhl {
    public static final Logger a = Logger.getLogger(nhl.class.getName());
    public static final nhl b = new nhl();
    public final ConcurrentNavigableMap c = new ConcurrentSkipListMap();
    public final ConcurrentNavigableMap d = new ConcurrentSkipListMap();
    public final ConcurrentMap e = new ConcurrentHashMap();
    public final ConcurrentMap f = new ConcurrentHashMap();
    public final ConcurrentMap g = new ConcurrentHashMap();

    public static long a(nht nhtVar) {
        return nhtVar.c().a;
    }

    public static void b(Map map, nhn nhnVar) {
        nhn nhnVar2 = (nhn) map.put(Long.valueOf(nhnVar.c().a), nhnVar);
    }

    public static void c(Map map, nhn nhnVar) {
        nhn nhnVar2 = (nhn) map.remove(Long.valueOf(a(nhnVar)));
    }
}
