package androidx.work.impl.workers;

import android.content.Context;
import android.database.Cursor;
import android.util.Log;
import androidx.work.Worker;
import androidx.work.WorkerParameters;
import androidx.work.impl.WorkDatabase;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.TimeUnit;
/* compiled from: PG */
/* loaded from: classes.dex */
public final class DiagnosticsWorker extends Worker {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DiagnosticsWorker(Context context, WorkerParameters workerParameters) {
        super(context, workerParameters);
        ogo.e(context, "context");
        ogo.e(workerParameters, "parameters");
    }

    @Override // androidx.work.Worker
    public final yf b() {
        agx agxVar;
        avz avzVar;
        awf awfVar;
        axk axkVar;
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
        ask c = ask.c(this.b);
        WorkDatabase workDatabase = c.d;
        ogo.d(workDatabase, "workManager.workDatabase");
        awq E = workDatabase.E();
        awf C = workDatabase.C();
        axk F = workDatabase.F();
        avz B = workDatabase.B();
        aaw aawVar = c.c.h;
        agx a = agx.a("SELECT * FROM workspec WHERE last_enqueue_time >= ? AND state IN (2, 3, 5) ORDER BY last_enqueue_time DESC", 1);
        a.e(1, System.currentTimeMillis() - TimeUnit.DAYS.toMillis(1L));
        axj axjVar = (axj) E;
        axjVar.a.o();
        Cursor p = wl.p(axjVar.a, a, false);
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
                List c2 = E.c();
                List k = E.k();
                if (!arrayList.isEmpty()) {
                    apt.b();
                    Log.i(ayy.a, "Recently completed work:\n\n");
                    apt.b();
                    avzVar = B;
                    awfVar = C;
                    axkVar = F;
                    Log.i(ayy.a, ayy.a(awfVar, axkVar, avzVar, arrayList));
                } else {
                    avzVar = B;
                    awfVar = C;
                    axkVar = F;
                }
                if (!c2.isEmpty()) {
                    apt.b();
                    Log.i(ayy.a, "Running work:\n\n");
                    apt.b();
                    Log.i(ayy.a, ayy.a(awfVar, axkVar, avzVar, c2));
                }
                if (!k.isEmpty()) {
                    apt.b();
                    Log.i(ayy.a, "Enqueued work:\n\n");
                    apt.b();
                    Log.i(ayy.a, ayy.a(awfVar, axkVar, avzVar, k));
                }
                return new apr();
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
}
