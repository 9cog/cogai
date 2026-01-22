package defpackage;

import j$.time.Duration;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
/* compiled from: PG */
/* renamed from: dkw  reason: default package */
/* loaded from: classes.dex */
public final class dkw implements dkr {
    public final dhx c;
    public final cji f;
    public static final lph a = flc.a;
    private static final Duration j = Duration.ofSeconds(10);
    public static final Duration b = Duration.ofMinutes(10);
    public ArrayList e = new ArrayList();
    public final Set d = new LinkedHashSet();
    int i = -1;
    public final Map g = new HashMap();
    public final Map h = new HashMap();

    public dkw(dhx dhxVar, cji cjiVar) {
        this.c = dhxVar;
        this.f = cjiVar;
    }

    public static boolean e(chz chzVar, long j2, Map map) {
        if (!map.containsKey(chzVar) || j2 - ((Long) map.get(chzVar)).longValue() > j.toMillis()) {
            return true;
        }
        return false;
    }

    public static boolean f(chu chuVar, chu chuVar2, dhx dhxVar) {
        if (chuVar.j().equals(chuVar2.j()) && dhxVar.b(chuVar).equals(dhxVar.b(chuVar2))) {
            return true;
        }
        return false;
    }

    public static boolean g(chu chuVar) {
        if ((chuVar instanceof chj) && ((chj) chuVar).d.isPresent()) {
            return true;
        }
        return false;
    }

    @Override // defpackage.dkr
    public final List a() {
        return lgq.j(this.e);
    }

    @Override // defpackage.dkr
    public final void b(dkq dkqVar) {
        dor.a(new dku(this, dkqVar, 0));
    }

    @Override // defpackage.dkr
    public final void c(dkq dkqVar) {
        dor.a(new dku(this, dkqVar, 1));
    }

    @Override // defpackage.dkr
    public final void d(int i) {
        hgz.aa(true);
        int size = this.e.size() - i;
        if (size > 0) {
            this.e = new ArrayList(this.e.subList(Math.max(0, size), this.e.size()));
            int i2 = this.i - size;
            this.i = i2;
            if (i2 < 0) {
                this.i = -1;
            }
        }
    }
}
