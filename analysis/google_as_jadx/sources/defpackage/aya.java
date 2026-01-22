package defpackage;

import android.database.Cursor;
import androidx.work.impl.WorkDatabase;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.UUID;
/* compiled from: PG */
/* renamed from: aya  reason: default package */
/* loaded from: classes.dex */
public final class aya extends ogp implements oft {
    public aya() {
        super(1);
    }

    @Override // defpackage.oft
    public final /* synthetic */ Object a(Object obj) {
        int i;
        apa apaVar;
        boolean z;
        int i2;
        aow aowVar;
        aqf aqfVar;
        aqf aqfVar2;
        long j;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6;
        WorkDatabase workDatabase = (WorkDatabase) obj;
        ogo.e(workDatabase, "db");
        int i3 = awp.y;
        awq E = workDatabase.E();
        agx a = agx.a("SELECT id, state, output, run_attempt_count, generation, required_network_type, required_network_request, requires_charging, requires_device_idle, requires_battery_not_low, requires_storage_not_low, trigger_content_update_delay, trigger_max_content_delay, content_uri_triggers, initial_delay, interval_duration, flex_duration, backoff_policy, backoff_delay_duration, last_enqueue_time, period_count, next_schedule_time_override, stop_reason FROM workspec WHERE id IN\n            (SELECT work_spec_id FROM worktag WHERE tag=?)", 1);
        a.g(1, "com.google.android.libraries.speech.modeldownload.languagepacks.backgroundtask.workmanager.LanguagePackAutoUpdateWorker");
        axj axjVar = (axj) E;
        axjVar.a.o();
        axjVar.a.p();
        try {
            Cursor p = wl.p(((axj) E).a, a, true);
            HashMap hashMap = new HashMap();
            HashMap hashMap2 = new HashMap();
            while (true) {
                i = 0;
                if (!p.moveToNext()) {
                    break;
                }
                String string = p.getString(0);
                if (!hashMap.containsKey(string)) {
                    hashMap.put(string, new ArrayList());
                }
                String string2 = p.getString(0);
                if (!hashMap2.containsKey(string2)) {
                    hashMap2.put(string2, new ArrayList());
                }
            }
            p.moveToPosition(-1);
            ((axj) E).o(hashMap);
            ((axj) E).n(hashMap2);
            ArrayList arrayList = new ArrayList(p.getCount());
            while (p.moveToNext()) {
                String string3 = p.getString(0);
                aqg J = wn.J(p.getInt(1));
                apa a2 = apa.a(p.getBlob(2));
                int i4 = p.getInt(3);
                int i5 = p.getInt(4);
                long j2 = p.getLong(14);
                long j3 = p.getLong(15);
                long j4 = p.getLong(16);
                aor G = wn.G(p.getInt(17));
                long j5 = p.getLong(18);
                long j6 = p.getLong(19);
                int i6 = p.getInt(20);
                long j7 = p.getLong(21);
                int i7 = p.getInt(22);
                apu H = wn.H(p.getInt(5));
                axv K = wn.K(p.getBlob(6));
                if (p.getInt(7) != 0) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (p.getInt(8) != 0) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                if (p.getInt(9) != 0) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                if (p.getInt(10) != 0) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                arrayList.add(new awo(string3, J, a2, j2, j3, j4, new aow(K, H, z3, z4, z5, z6, p.getLong(11), p.getLong(12), wn.L(p.getBlob(13))), i4, G, j5, j6, i6, i5, j7, i7, (ArrayList) hashMap.get(p.getString(0)), (ArrayList) hashMap2.get(p.getString(0))));
            }
            ((axj) E).a.s();
            p.close();
            a.j();
            axjVar.a.q();
            ArrayList arrayList2 = new ArrayList(obr.aC(arrayList));
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                awo awoVar = (awo) it.next();
                if (!awoVar.q.isEmpty()) {
                    apaVar = (apa) awoVar.q.get(i);
                } else {
                    apaVar = apa.a;
                }
                apa apaVar2 = apaVar;
                UUID fromString = UUID.fromString(awoVar.a);
                ogo.d(fromString, "fromString(id)");
                aqg aqgVar = awoVar.b;
                HashSet hashSet = new HashSet(awoVar.p);
                apa apaVar3 = awoVar.c;
                int i8 = awoVar.h;
                int i9 = awoVar.m;
                aow aowVar2 = awoVar.g;
                long j8 = awoVar.d;
                ArrayList arrayList3 = arrayList2;
                Iterator it2 = it;
                long j9 = awoVar.e;
                int i10 = (j9 > 0L ? 1 : (j9 == 0L ? 0 : -1));
                if (i10 != 0) {
                    z = false;
                } else {
                    z = true;
                }
                if (i10 != 0) {
                    i2 = i9;
                    aowVar = aowVar2;
                    aqfVar = new aqf(j9, awoVar.f);
                } else {
                    i2 = i9;
                    aowVar = aowVar2;
                    aqfVar = null;
                }
                aqg aqgVar2 = awoVar.b;
                aqg aqgVar3 = aqg.ENQUEUED;
                if (aqgVar2 == aqgVar3) {
                    if (aqgVar2 == aqgVar3 && i8 > 0) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    aqfVar2 = aqfVar;
                    j = ann.f(z2, i8, awoVar.i, awoVar.j, awoVar.k, awoVar.l, !z, j8, awoVar.f, j9, awoVar.n);
                } else {
                    aqfVar2 = aqfVar;
                    j = Long.MAX_VALUE;
                }
                aqh aqhVar = new aqh(fromString, aqgVar, hashSet, apaVar3, apaVar2, i8, i2, aowVar, j8, aqfVar2, j, awoVar.o);
                arrayList2 = arrayList3;
                arrayList2.add(aqhVar);
                it = it2;
                i = 0;
            }
            return arrayList2;
        } catch (Throwable th) {
            axjVar.a.q();
            throw th;
        }
    }
}
