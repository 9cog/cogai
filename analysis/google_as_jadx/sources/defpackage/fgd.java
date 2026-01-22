package defpackage;

import android.content.Context;
import j$.time.Duration;
import j$.util.Optional;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
/* compiled from: PG */
/* renamed from: fgd  reason: default package */
/* loaded from: classes.dex */
public final class fgd implements ffr, hel {
    public static final Duration a;
    public static final HashMap b;
    public static final Map c;
    private static final Duration k;
    private static final Duration l;
    private static final Duration m;
    private static final Duration n;
    private static final Duration o;
    private static final Duration p;
    private static final List q;
    public final Context d;
    public final okh e;
    public final hdy f;
    public final Optional g;
    public final egr h;
    public Map i;
    public paq j;
    private final eyu r;
    private final ffu s;

    static {
        evx evxVar = evx.a;
        String str = ewe.q.s;
        String str2 = ewe.q.t;
        String str3 = ewe.e.s;
        String str4 = ewe.h.s;
        String str5 = ewe.i.s;
        Duration ofMinutes = Duration.ofMinutes(10L);
        ogo.d(ofMinutes, "ofMinutes(...)");
        k = ofMinutes;
        Duration ofMinutes2 = Duration.ofMinutes(60L);
        ogo.d(ofMinutes2, "ofMinutes(...)");
        l = ofMinutes2;
        Duration ofHours = Duration.ofHours(4L);
        ogo.d(ofHours, "ofHours(...)");
        m = ofHours;
        Duration ofHours2 = Duration.ofHours(24L);
        ogo.d(ofHours2, "ofHours(...)");
        n = ofHours2;
        Duration ofHours3 = Duration.ofHours(48L);
        ogo.d(ofHours3, "ofHours(...)");
        o = ofHours3;
        Duration ofHours4 = Duration.ofHours(72L);
        ogo.d(ofHours4, "ofHours(...)");
        p = ofHours4;
        Duration ofHours5 = Duration.ofHours(96L);
        ogo.d(ofHours5, "ofHours(...)");
        a = ofHours5;
        ocb[] ocbVarArr = {new ocb("prev_app_open_counts_10_mins", ofMinutes), new ocb("prev_app_open_counts_60_mins", ofMinutes2), new ocb("prev_app_open_counts_4_hrs", ofHours), new ocb("prev_app_open_counts_24_hrs", ofHours2), new ocb("prev_app_open_counts_48_hrs", ofHours3), new ocb("prev_app_open_counts_72_hrs", ofHours4), new ocb("prev_app_open_counts_96_hrs", ofHours5)};
        HashMap hashMap = new HashMap(obr.B(7));
        obr.J(hashMap, ocbVarArr);
        b = hashMap;
        List P = obr.P(new ocb(24, 1), new ocb(24, 2), new ocb(48, 1), new ocb(48, 2), new ocb(72, 1), new ocb(72, 2));
        q = P;
        LinkedHashMap linkedHashMap = new LinkedHashMap(ogl.i(obr.B(obr.aC(P)), 16));
        for (Object obj : P) {
            ocb ocbVar = (ocb) obj;
            String format = String.format("prev_app_open_counts_periodic_%d_hrs_bkt_%d", Arrays.copyOf(new Object[]{Integer.valueOf(((Number) ocbVar.a).intValue()), Integer.valueOf(((Number) ocbVar.b).intValue())}, 2));
            ogo.d(format, "format(...)");
            linkedHashMap.put(format, obj);
        }
        c = linkedHashMap;
        Set keySet = b.keySet();
        ogo.d(keySet, "<get-keys>(...)");
        obr.z(obr.z(keySet, linkedHashMap.keySet()), obr.P("prev_app_open_recency_last_n_unique", "prev_app_open_deltas_ms_last_n_unique", "prev_app_open_cooccurrence_1_most_recent", "prev_app_open_reverse_cooccurrence_1_most_recent", "prev_app_valid_last_n_unique"));
    }

    public fgd(eyu eyuVar, lxu lxuVar, Context context, fjp fjpVar, okh okhVar, hdy hdyVar, fcv fcvVar, ebm ebmVar, Optional optional, Optional optional2, egr egrVar) {
        ogo.e(eyuVar, "eventBuffer");
        ogo.e(lxuVar, "timeSource");
        ogo.e(context, "context");
        ogo.e(fjpVar, "systemRequest");
        ogo.e(hdyVar, "configReader");
        ogo.e(fcvVar, "pinnedAppsManager");
        ogo.e(ebmVar, "buildInfo");
        ogo.e(optional, "mddOptional");
        ogo.e(optional2, "fileStorageOptional");
        ogo.e(egrVar, "intelligenceStatsLogger");
        this.r = eyuVar;
        this.d = context;
        this.e = okhVar;
        this.f = hdyVar;
        this.g = optional;
        this.h = egrVar;
        this.s = ffu.h;
        this.i = odd.a;
        hdyVar.g(this);
        if (((exb) hdyVar.f()).u) {
            c();
        }
    }

    private final void c() {
        ogl.s(this.e, null, null, new fgc(this, null), 3);
    }

    @Override // defpackage.ffs
    public final int a() {
        return this.r.a();
    }

    @Override // defpackage.ffr
    public final ewx b(String str) {
        ewx ewxVar = new ewx(str, new ArrayList());
        int i = ((exb) this.f.f()).aa;
        if (((exb) this.f.f()).u && !ogo.i(str, "hotseat") && ogo.i(str, "home")) {
            boolean z = ((exb) this.f.f()).v;
        }
        return ewxVar;
    }

    @Override // defpackage.ffs
    public final ffu d() {
        return this.s;
    }

    @Override // defpackage.ffs
    public final void g(String str, int i) {
        ogo.e(str, "packageName");
    }

    @Override // defpackage.ffs
    public final void l(String str) {
        ogo.e(str, "uiSurface");
    }

    @Override // defpackage.hel
    public final /* synthetic */ void m(Object obj, Object obj2) {
        exb exbVar = (exb) obj;
        exb exbVar2 = (exb) obj2;
        ogo.e(exbVar, "value");
        if ((!exbVar2.u && exbVar.u && (this.j == null || this.i.isEmpty())) || exbVar2.x != exbVar.x) {
            c();
        }
    }

    @Override // defpackage.ffs
    public final void e() {
    }

    @Override // defpackage.ffs
    public final void j() {
    }

    @Override // defpackage.ffs
    public final /* synthetic */ void k() {
    }

    @Override // defpackage.ffs
    public final void f(long j, long j2) {
    }
}
