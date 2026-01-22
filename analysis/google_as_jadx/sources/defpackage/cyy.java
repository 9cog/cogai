package defpackage;

import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.function.Function;
/* compiled from: PG */
/* renamed from: cyy  reason: default package */
/* loaded from: classes.dex */
public class cyy extends ace {
    public static final lph a = flc.a;
    public final abl b;
    public final abl c;
    public final ScheduledExecutorService d;
    public ScheduledFuture e;
    private Function f;

    public cyy(abs absVar, ScheduledExecutorService scheduledExecutorService) {
        this.b = absVar.a("isModelAvailable");
        this.c = absVar.a("isVBModelAvailable");
        this.d = scheduledExecutorService;
    }

    public final synchronized Function a() {
        return this.f;
    }

    public final void b(crk crkVar, cly clyVar) {
        mgb.Q(new cja(crkVar, clyVar).a(), new cyu(this, crkVar, clyVar), this.d);
        mgb.Q(crkVar.e(), new cyv(this), this.d);
    }

    public final synchronized void d(Function function) {
        this.f = function;
    }
}
