package defpackage;

import android.content.Context;
import android.content.Intent;
import androidx.work.impl.background.systemalarm.SystemAlarmService;
import java.util.Objects;
/* compiled from: PG */
/* renamed from: atm  reason: default package */
/* loaded from: classes.dex */
public final /* synthetic */ class atm implements Runnable {
    public final /* synthetic */ atn a;
    private final /* synthetic */ int b;

    public /* synthetic */ atm(atn atnVar, int i) {
        this.b = i;
        this.a = atnVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.b != 0) {
            atn atnVar = this.a;
            String str = atnVar.c.a;
            if (atnVar.e < 2) {
                atnVar.e = 2;
                apt.b();
                Context context = atnVar.a;
                awe aweVar = atnVar.c;
                String str2 = ati.a;
                Intent intent = new Intent(context, SystemAlarmService.class);
                intent.setAction("ACTION_STOP_WORK");
                ati.f(intent, aweVar);
                atnVar.g.execute(new atp(atnVar.d, intent, atnVar.b));
                if (atnVar.d.d.c(atnVar.c.a)) {
                    apt.b();
                    Context context2 = atnVar.a;
                    awe aweVar2 = atnVar.c;
                    atnVar.g.execute(new atp(atnVar.d, ati.d(context2, aweVar2), atnVar.b));
                    return;
                }
                apt.b();
                return;
            }
            apt.b();
            return;
        }
        atn atnVar2 = this.a;
        if (atnVar2.e == 0) {
            atnVar2.e = 1;
            apt.b();
            Objects.toString(atnVar2.c);
            ats atsVar = atnVar2.d;
            if (atsVar.d.g(atnVar2.m)) {
                ats atsVar2 = atnVar2.d;
                awe aweVar3 = atnVar2.c;
                ayk aykVar = atsVar2.c;
                synchronized (aykVar.c) {
                    apt.b();
                    Objects.toString(aweVar3);
                    aykVar.a(aweVar3);
                    ayj ayjVar = new ayj(aykVar, aweVar3);
                    aykVar.a.put(aweVar3, ayjVar);
                    aykVar.b.put(aweVar3, atnVar2);
                    aykVar.d.i(600000L, ayjVar);
                }
                return;
            }
            atnVar2.a();
            return;
        }
        apt.b();
        Objects.toString(atnVar2.c);
    }
}
