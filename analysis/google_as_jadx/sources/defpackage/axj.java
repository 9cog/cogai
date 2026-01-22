package defpackage;

import android.database.Cursor;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Set;
/* compiled from: PG */
/* renamed from: axj  reason: default package */
/* loaded from: classes.dex */
public final class axj implements awq {
    public final agp a;
    public final afs b;
    public final afq c;
    public final agz d;
    public final agz e;
    public final agz f;
    public final agz g;
    public final agz h;
    private final agz i;
    private final agz j;
    private final agz k;
    private final agz l;
    private final agz m;
    private final agz n;
    private final agz o;

    public axj(agp agpVar) {
        this.a = agpVar;
        this.b = new axa(agpVar);
        this.c = new afq(agpVar);
        this.i = new axc(agpVar);
        this.j = new axd(agpVar);
        this.d = new axe(agpVar);
        this.e = new axf(agpVar);
        this.k = new axg(agpVar);
        this.l = new axh(agpVar);
        this.f = new axi(agpVar);
        this.g = new aws(agpVar);
        new awt(agpVar);
        this.m = new awu(agpVar);
        this.n = new awv(agpVar);
        this.h = new aww(agpVar);
        new awx(agpVar);
        new awy(agpVar);
        this.o = new awz(agpVar);
    }

    @Override // defpackage.awq
    public final aqg a(String str) {
        Integer valueOf;
        agx a = agx.a("SELECT state FROM workspec WHERE id=?", 1);
        a.g(1, str);
        this.a.o();
        Cursor p = wl.p(this.a, a, false);
        try {
            aqg aqgVar = null;
            if (p.moveToFirst()) {
                if (p.isNull(0)) {
                    valueOf = null;
                } else {
                    valueOf = Integer.valueOf(p.getInt(0));
                }
                if (valueOf != null) {
                    aqgVar = wn.J(valueOf.intValue());
                }
            }
            return aqgVar;
        } finally {
            p.close();
            a.j();
        }
    }

    @Override // defpackage.awq
    public final awp b(String str) {
        agx agxVar;
        int i;
        boolean z;
        int i2;
        boolean z2;
        int i3;
        boolean z3;
        int i4;
        boolean z4;
        int i5;
        boolean z5;
        agx a = agx.a("SELECT * FROM workspec WHERE id=?", 1);
        a.g(1, str);
        this.a.o();
        Cursor p = wl.p(this.a, a, false);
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
            int d14 = abo.d(p, "minimum_retention_duration");
            agxVar = a;
            try {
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
                awp awpVar = null;
                String string = null;
                if (p.moveToFirst()) {
                    String string2 = p.getString(d);
                    aqg J = wn.J(p.getInt(d2));
                    String string3 = p.getString(d3);
                    String string4 = p.getString(d4);
                    apa a2 = apa.a(p.getBlob(d5));
                    apa a3 = apa.a(p.getBlob(d6));
                    long j = p.getLong(d7);
                    long j2 = p.getLong(d8);
                    long j3 = p.getLong(d9);
                    int i6 = p.getInt(d10);
                    aor G = wn.G(p.getInt(d11));
                    long j4 = p.getLong(d12);
                    long j5 = p.getLong(d13);
                    long j6 = p.getLong(d14);
                    long j7 = p.getLong(d15);
                    if (p.getInt(d16) != 0) {
                        i = d17;
                        z = true;
                    } else {
                        i = d17;
                        z = false;
                    }
                    aqd I = wn.I(p.getInt(i));
                    int i7 = p.getInt(d18);
                    int i8 = p.getInt(d19);
                    long j8 = p.getLong(d20);
                    int i9 = p.getInt(d21);
                    int i10 = p.getInt(d22);
                    if (!p.isNull(d23)) {
                        string = p.getString(d23);
                    }
                    String str2 = string;
                    apu H = wn.H(p.getInt(d24));
                    axv K = wn.K(p.getBlob(d25));
                    if (p.getInt(d26) != 0) {
                        i2 = d27;
                        z2 = true;
                    } else {
                        i2 = d27;
                        z2 = false;
                    }
                    if (p.getInt(i2) != 0) {
                        i3 = d28;
                        z3 = true;
                    } else {
                        i3 = d28;
                        z3 = false;
                    }
                    if (p.getInt(i3) != 0) {
                        i4 = d29;
                        z4 = true;
                    } else {
                        i4 = d29;
                        z4 = false;
                    }
                    if (p.getInt(i4) != 0) {
                        i5 = d30;
                        z5 = true;
                    } else {
                        i5 = d30;
                        z5 = false;
                    }
                    awpVar = new awp(string2, J, string3, string4, a2, a3, j, j2, j3, new aow(K, H, z2, z3, z4, z5, p.getLong(i5), p.getLong(d31), wn.L(p.getBlob(d32))), i6, G, j4, j5, j6, j7, z, I, i7, i8, j8, i9, i10, str2);
                }
                p.close();
                agxVar.j();
                return awpVar;
            } catch (Throwable th) {
                th = th;
                p.close();
                agxVar.j();
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            agxVar = a;
        }
    }

    @Override // defpackage.awq
    public final List c() {
        agx agxVar;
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
        agp agpVar = this.a;
        agx a = agx.a("SELECT * FROM workspec WHERE state=1", 0);
        agpVar.o();
        Cursor p = wl.p(this.a, a, false);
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
            int d14 = abo.d(p, "minimum_retention_duration");
            agxVar = a;
            try {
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
                int i6 = d14;
                ArrayList arrayList = new ArrayList(p.getCount());
                while (p.moveToNext()) {
                    String string2 = p.getString(d);
                    aqg J = wn.J(p.getInt(d2));
                    String string3 = p.getString(d3);
                    String string4 = p.getString(d4);
                    apa a2 = apa.a(p.getBlob(d5));
                    apa a3 = apa.a(p.getBlob(d6));
                    long j = p.getLong(d7);
                    long j2 = p.getLong(d8);
                    long j3 = p.getLong(d9);
                    int i7 = p.getInt(d10);
                    aor G = wn.G(p.getInt(d11));
                    long j4 = p.getLong(d12);
                    long j5 = p.getLong(d13);
                    int i8 = i6;
                    long j6 = p.getLong(i8);
                    int i9 = d;
                    int i10 = d15;
                    long j7 = p.getLong(i10);
                    d15 = i10;
                    int i11 = d16;
                    if (p.getInt(i11) != 0) {
                        d16 = i11;
                        i = d17;
                        z = true;
                    } else {
                        d16 = i11;
                        i = d17;
                        z = false;
                    }
                    aqd I = wn.I(p.getInt(i));
                    d17 = i;
                    int i12 = d18;
                    int i13 = p.getInt(i12);
                    d18 = i12;
                    int i14 = d19;
                    int i15 = p.getInt(i14);
                    d19 = i14;
                    int i16 = d20;
                    long j8 = p.getLong(i16);
                    d20 = i16;
                    int i17 = d21;
                    int i18 = p.getInt(i17);
                    d21 = i17;
                    int i19 = d22;
                    int i20 = p.getInt(i19);
                    d22 = i19;
                    int i21 = d23;
                    if (p.isNull(i21)) {
                        string = null;
                    } else {
                        string = p.getString(i21);
                    }
                    String str = string;
                    d23 = i21;
                    int i22 = d24;
                    apu H = wn.H(p.getInt(i22));
                    d24 = i22;
                    int i23 = d25;
                    axv K = wn.K(p.getBlob(i23));
                    d25 = i23;
                    int i24 = d26;
                    if (p.getInt(i24) != 0) {
                        d26 = i24;
                        i2 = d27;
                        z2 = true;
                    } else {
                        d26 = i24;
                        i2 = d27;
                        z2 = false;
                    }
                    if (p.getInt(i2) != 0) {
                        d27 = i2;
                        i3 = d28;
                        z3 = true;
                    } else {
                        d27 = i2;
                        i3 = d28;
                        z3 = false;
                    }
                    if (p.getInt(i3) != 0) {
                        d28 = i3;
                        i4 = d29;
                        z4 = true;
                    } else {
                        d28 = i3;
                        i4 = d29;
                        z4 = false;
                    }
                    if (p.getInt(i4) != 0) {
                        d29 = i4;
                        i5 = d30;
                        z5 = true;
                    } else {
                        d29 = i4;
                        i5 = d30;
                        z5 = false;
                    }
                    long j9 = p.getLong(i5);
                    d30 = i5;
                    int i25 = d31;
                    long j10 = p.getLong(i25);
                    d31 = i25;
                    int i26 = d32;
                    d32 = i26;
                    arrayList.add(new awp(string2, J, string3, string4, a2, a3, j, j2, j3, new aow(K, H, z2, z3, z4, z5, j9, j10, wn.L(p.getBlob(i26))), i7, G, j4, j5, j6, j7, z, I, i13, i15, j8, i18, i20, str));
                    d = i9;
                    i6 = i8;
                }
                p.close();
                agxVar.j();
                return arrayList;
            } catch (Throwable th) {
                th = th;
                p.close();
                agxVar.j();
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            agxVar = a;
        }
    }

    @Override // defpackage.awq
    public final List d() {
        agx agxVar;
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
        agp agpVar = this.a;
        agx a = agx.a("SELECT * FROM workspec WHERE state=0 AND schedule_requested_at<>-1", 0);
        agpVar.o();
        Cursor p = wl.p(this.a, a, false);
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
            int d14 = abo.d(p, "minimum_retention_duration");
            agxVar = a;
            try {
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
                int i6 = d14;
                ArrayList arrayList = new ArrayList(p.getCount());
                while (p.moveToNext()) {
                    String string2 = p.getString(d);
                    aqg J = wn.J(p.getInt(d2));
                    String string3 = p.getString(d3);
                    String string4 = p.getString(d4);
                    apa a2 = apa.a(p.getBlob(d5));
                    apa a3 = apa.a(p.getBlob(d6));
                    long j = p.getLong(d7);
                    long j2 = p.getLong(d8);
                    long j3 = p.getLong(d9);
                    int i7 = p.getInt(d10);
                    aor G = wn.G(p.getInt(d11));
                    long j4 = p.getLong(d12);
                    long j5 = p.getLong(d13);
                    int i8 = i6;
                    long j6 = p.getLong(i8);
                    int i9 = d;
                    int i10 = d15;
                    long j7 = p.getLong(i10);
                    d15 = i10;
                    int i11 = d16;
                    if (p.getInt(i11) != 0) {
                        d16 = i11;
                        i = d17;
                        z = true;
                    } else {
                        d16 = i11;
                        i = d17;
                        z = false;
                    }
                    aqd I = wn.I(p.getInt(i));
                    d17 = i;
                    int i12 = d18;
                    int i13 = p.getInt(i12);
                    d18 = i12;
                    int i14 = d19;
                    int i15 = p.getInt(i14);
                    d19 = i14;
                    int i16 = d20;
                    long j8 = p.getLong(i16);
                    d20 = i16;
                    int i17 = d21;
                    int i18 = p.getInt(i17);
                    d21 = i17;
                    int i19 = d22;
                    int i20 = p.getInt(i19);
                    d22 = i19;
                    int i21 = d23;
                    if (p.isNull(i21)) {
                        string = null;
                    } else {
                        string = p.getString(i21);
                    }
                    String str = string;
                    d23 = i21;
                    int i22 = d24;
                    apu H = wn.H(p.getInt(i22));
                    d24 = i22;
                    int i23 = d25;
                    axv K = wn.K(p.getBlob(i23));
                    d25 = i23;
                    int i24 = d26;
                    if (p.getInt(i24) != 0) {
                        d26 = i24;
                        i2 = d27;
                        z2 = true;
                    } else {
                        d26 = i24;
                        i2 = d27;
                        z2 = false;
                    }
                    if (p.getInt(i2) != 0) {
                        d27 = i2;
                        i3 = d28;
                        z3 = true;
                    } else {
                        d27 = i2;
                        i3 = d28;
                        z3 = false;
                    }
                    if (p.getInt(i3) != 0) {
                        d28 = i3;
                        i4 = d29;
                        z4 = true;
                    } else {
                        d28 = i3;
                        i4 = d29;
                        z4 = false;
                    }
                    if (p.getInt(i4) != 0) {
                        d29 = i4;
                        i5 = d30;
                        z5 = true;
                    } else {
                        d29 = i4;
                        i5 = d30;
                        z5 = false;
                    }
                    long j9 = p.getLong(i5);
                    d30 = i5;
                    int i25 = d31;
                    long j10 = p.getLong(i25);
                    d31 = i25;
                    int i26 = d32;
                    d32 = i26;
                    arrayList.add(new awp(string2, J, string3, string4, a2, a3, j, j2, j3, new aow(K, H, z2, z3, z4, z5, j9, j10, wn.L(p.getBlob(i26))), i7, G, j4, j5, j6, j7, z, I, i13, i15, j8, i18, i20, str));
                    d = i9;
                    i6 = i8;
                }
                p.close();
                agxVar.j();
                return arrayList;
            } catch (Throwable th) {
                th = th;
                p.close();
                agxVar.j();
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            agxVar = a;
        }
    }

    @Override // defpackage.awq
    public final List e(String str) {
        agx a = agx.a("SELECT id, state FROM workspec WHERE id IN (SELECT work_spec_id FROM workname WHERE name=?)", 1);
        a.g(1, str);
        this.a.o();
        Cursor p = wl.p(this.a, a, false);
        try {
            ArrayList arrayList = new ArrayList(p.getCount());
            while (p.moveToNext()) {
                arrayList.add(new awn(p.getString(0), wn.J(p.getInt(1))));
            }
            return arrayList;
        } finally {
            p.close();
            a.j();
        }
    }

    @Override // defpackage.awq
    public final void f(String str) {
        this.a.o();
        akg d = this.i.d();
        d.g(1, str);
        try {
            this.a.p();
            d.a();
            this.a.s();
            this.a.q();
        } finally {
            this.i.f(d);
        }
    }

    @Override // defpackage.awq
    public final void g(String str, int i) {
        this.a.o();
        akg d = this.m.d();
        d.g(1, str);
        d.e(2, i);
        try {
            this.a.p();
            d.a();
            this.a.s();
            this.a.q();
        } finally {
            this.m.f(d);
        }
    }

    @Override // defpackage.awq
    public final void h(String str, long j) {
        this.a.o();
        akg d = this.l.d();
        d.e(1, j);
        d.g(2, str);
        try {
            this.a.p();
            d.a();
            this.a.s();
            this.a.q();
        } finally {
            this.l.f(d);
        }
    }

    @Override // defpackage.awq
    public final void i(String str, apa apaVar) {
        this.a.o();
        akg d = this.k.d();
        apa apaVar2 = apa.a;
        d.c(1, yf.h(apaVar));
        d.g(2, str);
        try {
            this.a.p();
            d.a();
            this.a.s();
            this.a.q();
        } finally {
            this.k.f(d);
        }
    }

    @Override // defpackage.awq
    public final void j(String str, int i) {
        this.a.o();
        long j = i;
        akg d = this.o.d();
        d.e(1, j);
        d.g(2, str);
        try {
            this.a.p();
            d.a();
            this.a.s();
            this.a.q();
        } finally {
            this.o.f(d);
        }
    }

    @Override // defpackage.awq
    public final List k() {
        agx agxVar;
        int d;
        int d2;
        int d3;
        int d4;
        int d5;
        int d6;
        int d7;
        int d8;
        int d9;
        int d10;
        int d11;
        int d12;
        int d13;
        int d14;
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
        agx a = agx.a("SELECT * FROM workspec WHERE state=0 ORDER BY last_enqueue_time LIMIT ?", 1);
        a.e(1, 200L);
        this.a.o();
        Cursor p = wl.p(this.a, a, false);
        try {
            d = abo.d(p, "id");
            d2 = abo.d(p, "state");
            d3 = abo.d(p, "worker_class_name");
            d4 = abo.d(p, "input_merger_class_name");
            d5 = abo.d(p, "input");
            d6 = abo.d(p, "output");
            d7 = abo.d(p, "initial_delay");
            d8 = abo.d(p, "interval_duration");
            d9 = abo.d(p, "flex_duration");
            d10 = abo.d(p, "run_attempt_count");
            d11 = abo.d(p, "backoff_policy");
            d12 = abo.d(p, "backoff_delay_duration");
            d13 = abo.d(p, "last_enqueue_time");
            d14 = abo.d(p, "minimum_retention_duration");
            agxVar = a;
        } catch (Throwable th) {
            th = th;
            agxVar = a;
        }
        try {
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
            int i6 = d14;
            ArrayList arrayList = new ArrayList(p.getCount());
            while (p.moveToNext()) {
                String string2 = p.getString(d);
                aqg J = wn.J(p.getInt(d2));
                String string3 = p.getString(d3);
                String string4 = p.getString(d4);
                apa a2 = apa.a(p.getBlob(d5));
                apa a3 = apa.a(p.getBlob(d6));
                long j = p.getLong(d7);
                long j2 = p.getLong(d8);
                long j3 = p.getLong(d9);
                int i7 = p.getInt(d10);
                aor G = wn.G(p.getInt(d11));
                long j4 = p.getLong(d12);
                long j5 = p.getLong(d13);
                int i8 = i6;
                long j6 = p.getLong(i8);
                int i9 = d;
                int i10 = d15;
                long j7 = p.getLong(i10);
                d15 = i10;
                int i11 = d16;
                if (p.getInt(i11) != 0) {
                    d16 = i11;
                    i = d17;
                    z = true;
                } else {
                    d16 = i11;
                    i = d17;
                    z = false;
                }
                aqd I = wn.I(p.getInt(i));
                d17 = i;
                int i12 = d18;
                int i13 = p.getInt(i12);
                d18 = i12;
                int i14 = d19;
                int i15 = p.getInt(i14);
                d19 = i14;
                int i16 = d20;
                long j8 = p.getLong(i16);
                d20 = i16;
                int i17 = d21;
                int i18 = p.getInt(i17);
                d21 = i17;
                int i19 = d22;
                int i20 = p.getInt(i19);
                d22 = i19;
                int i21 = d23;
                if (p.isNull(i21)) {
                    string = null;
                } else {
                    string = p.getString(i21);
                }
                String str = string;
                d23 = i21;
                int i22 = d24;
                apu H = wn.H(p.getInt(i22));
                d24 = i22;
                int i23 = d25;
                axv K = wn.K(p.getBlob(i23));
                d25 = i23;
                int i24 = d26;
                if (p.getInt(i24) != 0) {
                    d26 = i24;
                    i2 = d27;
                    z2 = true;
                } else {
                    d26 = i24;
                    i2 = d27;
                    z2 = false;
                }
                if (p.getInt(i2) != 0) {
                    d27 = i2;
                    i3 = d28;
                    z3 = true;
                } else {
                    d27 = i2;
                    i3 = d28;
                    z3 = false;
                }
                if (p.getInt(i3) != 0) {
                    d28 = i3;
                    i4 = d29;
                    z4 = true;
                } else {
                    d28 = i3;
                    i4 = d29;
                    z4 = false;
                }
                if (p.getInt(i4) != 0) {
                    d29 = i4;
                    i5 = d30;
                    z5 = true;
                } else {
                    d29 = i4;
                    i5 = d30;
                    z5 = false;
                }
                long j9 = p.getLong(i5);
                d30 = i5;
                int i25 = d31;
                long j10 = p.getLong(i25);
                d31 = i25;
                int i26 = d32;
                d32 = i26;
                arrayList.add(new awp(string2, J, string3, string4, a2, a3, j, j2, j3, new aow(K, H, z2, z3, z4, z5, j9, j10, wn.L(p.getBlob(i26))), i7, G, j4, j5, j6, j7, z, I, i13, i15, j8, i18, i20, str));
                d = i9;
                i6 = i8;
            }
            p.close();
            agxVar.j();
            return arrayList;
        } catch (Throwable th2) {
            th = th2;
            p.close();
            agxVar.j();
            throw th;
        }
    }

    @Override // defpackage.awq
    public final void l(String str, long j) {
        this.a.o();
        akg d = this.n.d();
        d.e(1, j);
        d.g(2, str);
        try {
            this.a.p();
            d.a();
            this.a.s();
            this.a.q();
        } finally {
            this.n.f(d);
        }
    }

    @Override // defpackage.awq
    public final void m(aqg aqgVar, String str) {
        this.a.o();
        akg d = this.j.d();
        d.e(1, wn.F(aqgVar));
        d.g(2, str);
        try {
            this.a.p();
            d.a();
            this.a.s();
            this.a.q();
        } finally {
            this.j.f(d);
        }
    }

    public final void n(HashMap hashMap) {
        Set<String> keySet = hashMap.keySet();
        if (keySet.isEmpty()) {
            return;
        }
        if (hashMap.size() <= 999) {
            StringBuilder sb = new StringBuilder();
            sb.append("SELECT `progress`,`work_spec_id` FROM `WorkProgress` WHERE `work_spec_id` IN (");
            int size = keySet.size();
            wo.n(sb, size);
            sb.append(")");
            agx a = agx.a(sb.toString(), size);
            int i = 1;
            for (String str : keySet) {
                a.g(i, str);
                i++;
            }
            Cursor p = wl.p(this.a, a, false);
            try {
                int c = abo.c(p, "work_spec_id");
                if (c != -1) {
                    while (p.moveToNext()) {
                        ArrayList arrayList = (ArrayList) hashMap.get(p.getString(c));
                        if (arrayList != null) {
                            arrayList.add(apa.a(p.getBlob(0)));
                        }
                    }
                }
                return;
            } finally {
                p.close();
            }
        }
        wn.x(hashMap, new awr(this, 0));
    }

    public final void o(HashMap hashMap) {
        Set<String> keySet = hashMap.keySet();
        if (keySet.isEmpty()) {
            return;
        }
        if (hashMap.size() <= 999) {
            StringBuilder sb = new StringBuilder();
            sb.append("SELECT `tag`,`work_spec_id` FROM `WorkTag` WHERE `work_spec_id` IN (");
            int size = keySet.size();
            wo.n(sb, size);
            sb.append(")");
            agx a = agx.a(sb.toString(), size);
            int i = 1;
            for (String str : keySet) {
                a.g(i, str);
                i++;
            }
            Cursor p = wl.p(this.a, a, false);
            try {
                int c = abo.c(p, "work_spec_id");
                if (c != -1) {
                    while (p.moveToNext()) {
                        ArrayList arrayList = (ArrayList) hashMap.get(p.getString(c));
                        if (arrayList != null) {
                            arrayList.add(p.getString(0));
                        }
                    }
                }
                return;
            } finally {
                p.close();
            }
        }
        wn.x(hashMap, new awr(this, 1));
    }
}
