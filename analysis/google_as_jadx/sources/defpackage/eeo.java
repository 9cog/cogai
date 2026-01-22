package defpackage;

import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
/* compiled from: PG */
/* renamed from: eeo  reason: default package */
/* loaded from: classes.dex */
public final class eeo implements eem {
    public final eej a;

    public eeo(Executor executor, hdy hdyVar, String str) {
        ogo.e(executor, "processingExecutor");
        ogo.e(hdyVar, "configReader");
        eej eejVar = new eej(((eep) hdyVar.f()).b, ((eep) hdyVar.f()).c, ((eep) hdyVar.f()).a, executor, str);
        ogo.e(executor, "processingExecutor");
        ogo.e(hdyVar, "configReader");
        this.a = eejVar;
        hdyVar.g(new hel() { // from class: een
            @Override // defpackage.hel
            public final void m(Object obj, Object obj2) {
                eep eepVar = (eep) obj;
                eep eepVar2 = (eep) obj2;
                if (!ogo.i(eepVar, eepVar2)) {
                    eeo eeoVar = eeo.this;
                    flj.a.l().G("Config was changed. prev = %s, current = %s", eepVar2, eepVar);
                    boolean z = eepVar.a;
                    boolean z2 = eepVar2.a;
                    if (z != z2) {
                        flj.a.l().J("Enable field was changed. prev = %s, current = %s", z2, z);
                        eej eejVar2 = eeoVar.a;
                        eejVar2.d.set(eepVar.a);
                    }
                    int i = eepVar.b;
                    int i2 = eepVar2.b;
                    if (i != i2) {
                        flj.a.l().x("Limit field was changed. prev = %d, current = %d", i2, i);
                        eej eejVar3 = eeoVar.a;
                        eejVar3.b.set(eepVar.b);
                        eejVar3.c();
                    }
                    int i3 = eepVar.c;
                    int i4 = eepVar2.c;
                    if (i3 != i4) {
                        flj.a.l().x("ExceptionEntriesLimit field was changed. prev = %d, current = %d", i4, i3);
                        eej eejVar4 = eeoVar.a;
                        eejVar4.c.set(eepVar.c);
                    }
                }
            }
        });
    }

    @Override // defpackage.eem
    public final void b(Callable callable) {
        ogo.e(callable, "task");
        ogo.e(callable, "task");
        String name = callable.getClass().getName();
        ogo.d(name, "getName(...)");
        this.a.a(name);
    }

    @Override // defpackage.eem
    public final boolean e(Callable callable) {
        ogo.e(callable, "task");
        ogo.e(callable, "task");
        String name = callable.getClass().getName();
        ogo.d(name, "getName(...)");
        return this.a.d(name);
    }

    @Override // defpackage.eem
    public final void g(Runnable runnable, man manVar) {
        ogo.e(runnable, "task");
        ogo.e(manVar, "future");
        ogo.e(runnable, "task");
        ogo.e(manVar, "future");
        String name = runnable.getClass().getName();
        ogo.d(name, "getName(...)");
        this.a.f(name, manVar);
    }

    @Override // defpackage.eem
    public final void h(Callable callable, man manVar) {
        ogo.e(callable, "task");
        ogo.e(manVar, "future");
        ogo.e(callable, "task");
        ogo.e(manVar, "future");
        String name = callable.getClass().getName();
        ogo.d(name, "getName(...)");
        this.a.f(name, manVar);
    }
}
