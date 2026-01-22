package defpackage;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.PowerManager;
import android.util.Log;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.background.systemalarm.ConstraintProxyUpdateReceiver;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
/* compiled from: PG */
/* renamed from: ato  reason: default package */
/* loaded from: classes.dex */
final class ato implements Runnable {
    final /* synthetic */ ats a;

    public ato(ats atsVar) {
        this.a = atsVar;
    }

    /* JADX WARN: Type inference failed for: r15v4, types: [java.util.concurrent.Executor, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r15v8, types: [java.util.concurrent.Executor, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v5, types: [java.util.concurrent.Executor, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r8v16, types: [java.util.concurrent.Executor, java.lang.Object] */
    @Override // java.lang.Runnable
    public final void run() {
        int i;
        ats atsVar;
        atr atrVar;
        List<bdx> a;
        boolean z;
        synchronized (this.a.g) {
            ats atsVar2 = this.a;
            atsVar2.h = (Intent) atsVar2.g.get(0);
        }
        ats atsVar3 = this.a;
        Intent intent = atsVar3.h;
        if (intent != null) {
            String action = intent.getAction();
            int intExtra = atsVar3.h.getIntExtra("KEY_START_ID", 0);
            apt.b();
            Objects.toString(this.a.h);
            PowerManager.WakeLock a2 = ayd.a(this.a.b, action + " (" + intExtra + ")");
            try {
                apt.b();
                Objects.toString(a2);
                a2.acquire();
                ats atsVar4 = this.a;
                ati atiVar = atsVar4.f;
                Intent intent2 = atsVar4.h;
                String action2 = intent2.getAction();
                if ("ACTION_CONSTRAINTS_CHANGED".equals(action2)) {
                    apt.b();
                    Objects.toString(intent2);
                    int i2 = atl.a;
                    Context context = atiVar.b;
                    bdx bdxVar = new bdx(atsVar4.e.k);
                    List<awp> d = atsVar4.e.d.E().d();
                    int i3 = atj.a;
                    boolean z2 = false;
                    boolean z3 = false;
                    boolean z4 = false;
                    boolean z5 = false;
                    for (awp awpVar : d) {
                        aow aowVar = awpVar.j;
                        z2 |= aowVar.f;
                        z3 |= aowVar.d;
                        z4 |= aowVar.g;
                        if (aowVar.b != apu.NOT_REQUIRED) {
                            z = true;
                        } else {
                            z = false;
                        }
                        z5 |= z;
                        if (z2 && z3 && z4 && z5) {
                            break;
                        }
                    }
                    int i4 = ConstraintProxyUpdateReceiver.a;
                    Intent intent3 = new Intent("androidx.work.impl.background.systemalarm.UpdateProxies");
                    intent3.setComponent(new ComponentName(context, ConstraintProxyUpdateReceiver.class));
                    intent3.putExtra("KEY_BATTERY_NOT_LOW_PROXY_ENABLED", z2).putExtra("KEY_BATTERY_CHARGING_PROXY_ENABLED", z3).putExtra("KEY_STORAGE_NOT_LOW_PROXY_ENABLED", z4).putExtra("KEY_NETWORK_STATE_PROXY_ENABLED", z5);
                    context.sendBroadcast(intent3);
                    ArrayList arrayList = new ArrayList(d.size());
                    long currentTimeMillis = System.currentTimeMillis();
                    for (awp awpVar2 : d) {
                        if (currentTimeMillis >= awpVar2.a() && (!awpVar2.c() || bdxVar.g(awpVar2))) {
                            arrayList.add(awpVar2);
                        }
                    }
                    int size = arrayList.size();
                    for (i = 0; i < size; i++) {
                        awp awpVar3 = (awp) arrayList.get(i);
                        String str = awpVar3.a;
                        Intent c = ati.c(context, wn.P(awpVar3));
                        apt.b();
                        atsVar4.j.a.execute(new atp(atsVar4, c, intExtra));
                    }
                } else if ("ACTION_RESCHEDULE".equals(action2)) {
                    apt.b();
                    Objects.toString(intent2);
                    atsVar4.e.f();
                } else {
                    Bundle extras = intent2.getExtras();
                    String[] strArr = {"KEY_WORKSPEC_ID"};
                    if (extras != null && !extras.isEmpty() && extras.get(strArr[0]) != null) {
                        if ("ACTION_SCHEDULE_WORK".equals(action2)) {
                            awe e = ati.e(intent2);
                            apt.b();
                            Objects.toString(e);
                            e.toString();
                            WorkDatabase workDatabase = atsVar4.e.d;
                            workDatabase.p();
                            awp b = workDatabase.E().b(e.a);
                            if (b == null) {
                                apt.b();
                                Log.w(ati.a, a.al(e, "Skipping scheduling ", " because it's no longer in the DB"));
                            } else if (b.b.a()) {
                                apt.b();
                                Log.w(ati.a, a.al(e, "Skipping scheduling ", "because it is finished."));
                            } else {
                                long a3 = b.a();
                                if (!b.c()) {
                                    apt.b();
                                    Objects.toString(e);
                                    ath.b(atiVar.b, workDatabase, e, a3);
                                } else {
                                    apt.b();
                                    Objects.toString(e);
                                    ath.b(atiVar.b, workDatabase, e, a3);
                                    atsVar4.j.a.execute(new atp(atsVar4, ati.b(atiVar.b), intExtra));
                                }
                                workDatabase.s();
                            }
                            workDatabase.q();
                        } else if ("ACTION_DELAY_MET".equals(action2)) {
                            synchronized (atiVar.d) {
                                awe e2 = ati.e(intent2);
                                apt.b();
                                Objects.toString(e2);
                                if (!atiVar.c.containsKey(e2)) {
                                    atn atnVar = new atn(atiVar.b, intExtra, atsVar4, atiVar.e.d(e2));
                                    atiVar.c.put(e2, atnVar);
                                    String str2 = atnVar.c.a;
                                    atnVar.h = ayd.a(atnVar.a, str2 + " (" + atnVar.b + ")");
                                    apt.b();
                                    Objects.toString(atnVar.h);
                                    atnVar.h.acquire();
                                    awp b2 = atnVar.d.e.d.E().b(str2);
                                    if (b2 == null) {
                                        atnVar.f.execute(new atm(atnVar, 1));
                                    } else {
                                        boolean c2 = b2.c();
                                        atnVar.i = c2;
                                        if (!c2) {
                                            apt.b();
                                            atnVar.f.execute(new atm(atnVar, 0));
                                        } else {
                                            atnVar.k = aul.a(atnVar.l, b2, atnVar.j, atnVar);
                                        }
                                    }
                                } else {
                                    apt.b();
                                    Objects.toString(e2);
                                }
                            }
                        } else if ("ACTION_STOP_WORK".equals(action2)) {
                            Bundle extras2 = intent2.getExtras();
                            String string = extras2.getString("KEY_WORKSPEC_ID");
                            if (extras2.containsKey("KEY_WORKSPEC_GENERATION")) {
                                int i5 = extras2.getInt("KEY_WORKSPEC_GENERATION");
                                a = new ArrayList(1);
                                bdx c3 = atiVar.e.c(new awe(string, i5));
                                if (c3 != null) {
                                    a.add(c3);
                                }
                            } else {
                                a = atiVar.e.a(string);
                            }
                            for (bdx bdxVar2 : a) {
                                apt.b();
                                wn.T(atsVar4.k, bdxVar2);
                                Context context2 = atiVar.b;
                                WorkDatabase workDatabase2 = atsVar4.e.d;
                                Object obj = bdxVar2.a;
                                int i6 = ath.a;
                                avz B = workDatabase2.B();
                                avy h = ann.h(B, (awe) obj);
                                if (h != null) {
                                    ath.a(context2, (awe) obj, h.c);
                                    apt.b();
                                    Objects.toString(obj);
                                    ogo.e(obj, "id");
                                    String str3 = ((awe) obj).a;
                                    int i7 = ((awe) obj).b;
                                    ((awd) B).a.o();
                                    akg d2 = ((awd) B).b.d();
                                    d2.g(1, str3);
                                    d2.e(2, i7);
                                    ((awd) B).a.p();
                                    d2.a();
                                    ((awd) B).a.s();
                                    ((awd) B).a.q();
                                    ((awd) B).b.f(d2);
                                }
                                atsVar4.a((awe) bdxVar2.a, false);
                            }
                        } else if ("ACTION_EXECUTION_COMPLETED".equals(action2)) {
                            awe e3 = ati.e(intent2);
                            boolean z6 = intent2.getExtras().getBoolean("KEY_NEEDS_RESCHEDULE");
                            apt.b();
                            Objects.toString(intent2);
                            atiVar.a(e3, z6);
                        } else {
                            apt.b();
                            String str4 = ati.a;
                            Objects.toString(intent2);
                            Log.w(str4, "Ignoring intent ".concat(String.valueOf(intent2)));
                        }
                    }
                    apt.b();
                    Log.e(ati.a, "Invalid request for " + action2 + " , requires KEY_WORKSPEC_ID .");
                }
                apt.b();
                Objects.toString(a2);
                a2.release();
                atsVar = this.a;
                atrVar = new atr(atsVar);
            } catch (Throwable th) {
                try {
                    apt.b();
                    Log.e(ats.a, "Unexpected error in onHandleIntent", th);
                    apt.b();
                    Objects.toString(a2);
                    a2.release();
                    atsVar = this.a;
                    atrVar = new atr(atsVar);
                } catch (Throwable th2) {
                    apt.b();
                    Objects.toString(a2);
                    a2.release();
                    ats atsVar5 = this.a;
                    atsVar5.j.a.execute(new atr(atsVar5));
                    throw th2;
                }
            }
            atsVar.j.a.execute(atrVar);
        }
    }
}
