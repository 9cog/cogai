package defpackage;

import android.database.Cursor;
import androidx.work.impl.WorkDatabase;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
/* compiled from: PG */
/* renamed from: arm  reason: default package */
/* loaded from: classes.dex */
public final class arm {
    public static final /* synthetic */ int a = 0;

    static {
        apt.a("Schedulers");
    }

    public static void a(aot aotVar, WorkDatabase workDatabase, List list) {
        agx agxVar;
        ArrayList arrayList;
        agx agxVar2;
        int i;
        boolean z;
        String string;
        int i2;
        boolean z2;
        int i3;
        boolean z3;
        int i4;
        boolean z4;
        int i5;
        boolean z5;
        int i6;
        boolean z6;
        String string2;
        int i7;
        boolean z7;
        int i8;
        boolean z8;
        int i9;
        boolean z9;
        int i10;
        boolean z10;
        if (list != null && list.size() != 0) {
            awq E = workDatabase.E();
            workDatabase.p();
            try {
                agx a2 = agx.a("SELECT * FROM workspec WHERE state=0 AND schedule_requested_at=-1 AND LENGTH(content_uri_triggers)<>0 ORDER BY last_enqueue_time", 0);
                ((axj) E).a.o();
                Cursor p = wl.p(((axj) E).a, a2, false);
                try {
                    int d = abo.d(p, "id");
                    int d2 = abo.d(p, "state");
                    int d3 = abo.d(p, "worker_class_name");
                    int d4 = abo.d(p, "input_merger_class_name");
                    int d5 = abo.d(p, "input");
                    int d6 = abo.d(p, "output");
                    int d7 = abo.d(p, "initial_delay");
                    int d8 = abo.d(p, "interval_duration");
                    int d9 = abo.d(p, "flex_duration");
                    int d10 = abo.d(p, "run_attempt_count");
                    int d11 = abo.d(p, "backoff_policy");
                    int d12 = abo.d(p, "backoff_delay_duration");
                    int d13 = abo.d(p, "last_enqueue_time");
                    agxVar = a2;
                    try {
                        int d14 = abo.d(p, "minimum_retention_duration");
                        int d15 = abo.d(p, "schedule_requested_at");
                        int d16 = abo.d(p, "run_in_foreground");
                        int d17 = abo.d(p, "out_of_quota_policy");
                        int d18 = abo.d(p, "period_count");
                        int d19 = abo.d(p, "generation");
                        int d20 = abo.d(p, "next_schedule_time_override");
                        int d21 = abo.d(p, "next_schedule_time_override_generation");
                        int d22 = abo.d(p, "stop_reason");
                        int d23 = abo.d(p, "trace_tag");
                        int d24 = abo.d(p, "required_network_type");
                        int d25 = abo.d(p, "required_network_request");
                        int d26 = abo.d(p, "requires_charging");
                        int d27 = abo.d(p, "requires_device_idle");
                        int d28 = abo.d(p, "requires_battery_not_low");
                        int d29 = abo.d(p, "requires_storage_not_low");
                        int d30 = abo.d(p, "trigger_content_update_delay");
                        int d31 = abo.d(p, "trigger_max_content_delay");
                        int d32 = abo.d(p, "content_uri_triggers");
                        int i11 = d20;
                        ArrayList arrayList2 = new ArrayList(p.getCount());
                        while (true) {
                            arrayList = arrayList2;
                            if (!p.moveToNext()) {
                                break;
                            }
                            String string3 = p.getString(d);
                            aqg J = wn.J(p.getInt(d2));
                            String string4 = p.getString(d3);
                            String string5 = p.getString(d4);
                            apa a3 = apa.a(p.getBlob(d5));
                            apa a4 = apa.a(p.getBlob(d6));
                            long j = p.getLong(d7);
                            long j2 = p.getLong(d8);
                            long j3 = p.getLong(d9);
                            int i12 = p.getInt(d10);
                            aor G = wn.G(p.getInt(d11));
                            long j4 = p.getLong(d12);
                            long j5 = p.getLong(d13);
                            int i13 = d14;
                            long j6 = p.getLong(i13);
                            int i14 = d15;
                            long j7 = p.getLong(i14);
                            int i15 = d6;
                            int i16 = d16;
                            if (p.getInt(i16) != 0) {
                                d16 = i16;
                                i6 = d17;
                                z6 = true;
                            } else {
                                d16 = i16;
                                i6 = d17;
                                z6 = false;
                            }
                            aqd I = wn.I(p.getInt(i6));
                            d17 = i6;
                            int i17 = d18;
                            int i18 = p.getInt(i17);
                            d18 = i17;
                            int i19 = d19;
                            int i20 = p.getInt(i19);
                            d19 = i19;
                            int i21 = i11;
                            long j8 = p.getLong(i21);
                            i11 = i21;
                            int i22 = d21;
                            int i23 = p.getInt(i22);
                            d21 = i22;
                            int i24 = d22;
                            int i25 = p.getInt(i24);
                            d22 = i24;
                            int i26 = d23;
                            if (p.isNull(i26)) {
                                string2 = null;
                            } else {
                                string2 = p.getString(i26);
                            }
                            String str = string2;
                            d23 = i26;
                            int i27 = d24;
                            apu H = wn.H(p.getInt(i27));
                            d24 = i27;
                            int i28 = d25;
                            axv K = wn.K(p.getBlob(i28));
                            d25 = i28;
                            int i29 = d26;
                            if (p.getInt(i29) != 0) {
                                d26 = i29;
                                i7 = d27;
                                z7 = true;
                            } else {
                                d26 = i29;
                                i7 = d27;
                                z7 = false;
                            }
                            if (p.getInt(i7) != 0) {
                                d27 = i7;
                                i8 = d28;
                                z8 = true;
                            } else {
                                d27 = i7;
                                i8 = d28;
                                z8 = false;
                            }
                            if (p.getInt(i8) != 0) {
                                d28 = i8;
                                i9 = d29;
                                z9 = true;
                            } else {
                                d28 = i8;
                                i9 = d29;
                                z9 = false;
                            }
                            if (p.getInt(i9) != 0) {
                                d29 = i9;
                                i10 = d30;
                                z10 = true;
                            } else {
                                d29 = i9;
                                i10 = d30;
                                z10 = false;
                            }
                            long j9 = p.getLong(i10);
                            d30 = i10;
                            int i30 = d31;
                            long j10 = p.getLong(i30);
                            d31 = i30;
                            int i31 = d32;
                            d32 = i31;
                            int i32 = d5;
                            arrayList.add(new awp(string3, J, string4, string5, a3, a4, j, j2, j3, new aow(K, H, z7, z8, z9, z10, j9, j10, wn.L(p.getBlob(i31))), i12, G, j4, j5, j6, j7, z6, I, i18, i20, j8, i23, i25, str));
                            d14 = i13;
                            d6 = i15;
                            d15 = i14;
                            arrayList2 = arrayList;
                            d5 = i32;
                        }
                        p.close();
                        agxVar.j();
                        aaw aawVar = aotVar.h;
                        b(E, arrayList);
                        int i33 = aotVar.g;
                        agx a5 = agx.a("SELECT * FROM workspec WHERE state=0 AND schedule_requested_at=-1 ORDER BY last_enqueue_time LIMIT (SELECT MAX(?-COUNT(*), 0) FROM workspec WHERE schedule_requested_at<>-1 AND LENGTH(content_uri_triggers)=0 AND state NOT IN (2, 3, 5))", 1);
                        a5.e(1, 20L);
                        ((axj) E).a.o();
                        Cursor p2 = wl.p(((axj) E).a, a5, false);
                        try {
                            int d33 = abo.d(p2, "id");
                            int d34 = abo.d(p2, "state");
                            int d35 = abo.d(p2, "worker_class_name");
                            int d36 = abo.d(p2, "input_merger_class_name");
                            int d37 = abo.d(p2, "input");
                            int d38 = abo.d(p2, "output");
                            int d39 = abo.d(p2, "initial_delay");
                            int d40 = abo.d(p2, "interval_duration");
                            int d41 = abo.d(p2, "flex_duration");
                            int d42 = abo.d(p2, "run_attempt_count");
                            int d43 = abo.d(p2, "backoff_policy");
                            int d44 = abo.d(p2, "backoff_delay_duration");
                            int d45 = abo.d(p2, "last_enqueue_time");
                            int d46 = abo.d(p2, "minimum_retention_duration");
                            agxVar2 = a5;
                            try {
                                int d47 = abo.d(p2, "schedule_requested_at");
                                int d48 = abo.d(p2, "run_in_foreground");
                                int d49 = abo.d(p2, "out_of_quota_policy");
                                int d50 = abo.d(p2, "period_count");
                                int d51 = abo.d(p2, "generation");
                                int d52 = abo.d(p2, "next_schedule_time_override");
                                int d53 = abo.d(p2, "next_schedule_time_override_generation");
                                int d54 = abo.d(p2, "stop_reason");
                                int d55 = abo.d(p2, "trace_tag");
                                int d56 = abo.d(p2, "required_network_type");
                                int d57 = abo.d(p2, "required_network_request");
                                int d58 = abo.d(p2, "requires_charging");
                                int d59 = abo.d(p2, "requires_device_idle");
                                int d60 = abo.d(p2, "requires_battery_not_low");
                                int d61 = abo.d(p2, "requires_storage_not_low");
                                int d62 = abo.d(p2, "trigger_content_update_delay");
                                int d63 = abo.d(p2, "trigger_max_content_delay");
                                int d64 = abo.d(p2, "content_uri_triggers");
                                int i34 = d46;
                                ArrayList arrayList3 = new ArrayList(p2.getCount());
                                while (p2.moveToNext()) {
                                    String string6 = p2.getString(d33);
                                    aqg J2 = wn.J(p2.getInt(d34));
                                    String string7 = p2.getString(d35);
                                    String string8 = p2.getString(d36);
                                    apa a6 = apa.a(p2.getBlob(d37));
                                    apa a7 = apa.a(p2.getBlob(d38));
                                    long j11 = p2.getLong(d39);
                                    long j12 = p2.getLong(d40);
                                    long j13 = p2.getLong(d41);
                                    int i35 = p2.getInt(d42);
                                    aor G2 = wn.G(p2.getInt(d43));
                                    long j14 = p2.getLong(d44);
                                    long j15 = p2.getLong(d45);
                                    int i36 = i34;
                                    long j16 = p2.getLong(i36);
                                    i34 = i36;
                                    int i37 = d47;
                                    long j17 = p2.getLong(i37);
                                    d47 = i37;
                                    int i38 = d48;
                                    if (p2.getInt(i38) != 0) {
                                        d48 = i38;
                                        i = d49;
                                        z = true;
                                    } else {
                                        d48 = i38;
                                        i = d49;
                                        z = false;
                                    }
                                    aqd I2 = wn.I(p2.getInt(i));
                                    d49 = i;
                                    int i39 = d50;
                                    int i40 = p2.getInt(i39);
                                    d50 = i39;
                                    int i41 = d51;
                                    int i42 = p2.getInt(i41);
                                    d51 = i41;
                                    int i43 = d52;
                                    long j18 = p2.getLong(i43);
                                    d52 = i43;
                                    int i44 = d53;
                                    int i45 = p2.getInt(i44);
                                    d53 = i44;
                                    int i46 = d54;
                                    int i47 = p2.getInt(i46);
                                    d54 = i46;
                                    int i48 = d55;
                                    if (p2.isNull(i48)) {
                                        string = null;
                                    } else {
                                        string = p2.getString(i48);
                                    }
                                    String str2 = string;
                                    d55 = i48;
                                    int i49 = d56;
                                    apu H2 = wn.H(p2.getInt(i49));
                                    d56 = i49;
                                    int i50 = d57;
                                    axv K2 = wn.K(p2.getBlob(i50));
                                    d57 = i50;
                                    int i51 = d58;
                                    if (p2.getInt(i51) != 0) {
                                        d58 = i51;
                                        i2 = d59;
                                        z2 = true;
                                    } else {
                                        d58 = i51;
                                        i2 = d59;
                                        z2 = false;
                                    }
                                    if (p2.getInt(i2) != 0) {
                                        d59 = i2;
                                        i3 = d60;
                                        z3 = true;
                                    } else {
                                        d59 = i2;
                                        i3 = d60;
                                        z3 = false;
                                    }
                                    if (p2.getInt(i3) != 0) {
                                        d60 = i3;
                                        i4 = d61;
                                        z4 = true;
                                    } else {
                                        d60 = i3;
                                        i4 = d61;
                                        z4 = false;
                                    }
                                    if (p2.getInt(i4) != 0) {
                                        d61 = i4;
                                        i5 = d62;
                                        z5 = true;
                                    } else {
                                        d61 = i4;
                                        i5 = d62;
                                        z5 = false;
                                    }
                                    long j19 = p2.getLong(i5);
                                    d62 = i5;
                                    int i52 = d63;
                                    long j20 = p2.getLong(i52);
                                    d63 = i52;
                                    int i53 = d64;
                                    d64 = i53;
                                    arrayList3.add(new awp(string6, J2, string7, string8, a6, a7, j11, j12, j13, new aow(K2, H2, z2, z3, z4, z5, j19, j20, wn.L(p2.getBlob(i53))), i35, G2, j14, j15, j16, j17, z, I2, i40, i42, j18, i45, i47, str2));
                                }
                                p2.close();
                                agxVar2.j();
                                aaw aawVar2 = aotVar.h;
                                b(E, arrayList3);
                                arrayList3.addAll(arrayList);
                                List k = E.k();
                                workDatabase.s();
                                workDatabase.q();
                                if (arrayList3.size() > 0) {
                                    awp[] awpVarArr = (awp[]) arrayList3.toArray(new awp[arrayList3.size()]);
                                    Iterator it = list.iterator();
                                    while (it.hasNext()) {
                                        arj arjVar = (arj) it.next();
                                        if (arjVar.d()) {
                                            arjVar.c(awpVarArr);
                                        }
                                    }
                                }
                                if (k.size() > 0) {
                                    awp[] awpVarArr2 = (awp[]) k.toArray(new awp[k.size()]);
                                    Iterator it2 = list.iterator();
                                    while (it2.hasNext()) {
                                        arj arjVar2 = (arj) it2.next();
                                        if (!arjVar2.d()) {
                                            arjVar2.c(awpVarArr2);
                                        }
                                    }
                                }
                            } catch (Throwable th) {
                                th = th;
                                p2.close();
                                agxVar2.j();
                                throw th;
                            }
                        } catch (Throwable th2) {
                            th = th2;
                            agxVar2 = a5;
                        }
                    } catch (Throwable th3) {
                        th = th3;
                        p.close();
                        agxVar.j();
                        throw th;
                    }
                } catch (Throwable th4) {
                    th = th4;
                    agxVar = a2;
                }
            } catch (Throwable th5) {
                workDatabase.q();
                throw th5;
            }
        }
    }

    private static void b(awq awqVar, List list) {
        if (list.size() > 0) {
            long currentTimeMillis = System.currentTimeMillis();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                awqVar.l(((awp) it.next()).a, currentTimeMillis);
            }
        }
    }
}
