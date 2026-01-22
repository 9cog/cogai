package defpackage;

import android.os.Handler;
import java.util.Objects;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;
/* compiled from: PG */
/* renamed from: vk  reason: default package */
/* loaded from: classes.dex */
public final class vk implements Executor {
    private final Handler a;

    public vk(Handler handler) {
        this.a = handler;
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        wl.s(runnable);
        if (this.a.post(runnable)) {
            return;
        }
        Handler handler = this.a;
        Objects.toString(handler);
        throw new RejectedExecutionException(handler.toString().concat(" is shutting down"));
    }
}
