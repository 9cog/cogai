package defpackage;

import android.os.Handler;
import java.util.concurrent.Executor;
/* compiled from: PG */
/* renamed from: ayl  reason: default package */
/* loaded from: classes.dex */
public final class ayl implements Executor {
    final /* synthetic */ anm a;

    public ayl(anm anmVar) {
        this.a = anmVar;
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        ((Handler) this.a.b).post(runnable);
    }
}
