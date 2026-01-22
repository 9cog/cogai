package defpackage;

import java.util.concurrent.Callable;
/* compiled from: PG */
/* renamed from: ixh  reason: default package */
/* loaded from: classes.dex */
final class ixh implements Callable {
    final /* synthetic */ Runnable a;

    public ixh(Runnable runnable) {
        this.a = runnable;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        try {
            this.a.run();
            return null;
        } catch (Exception e) {
            ((lnz) ((lnz) ((lnz) ixj.a.g()).i(e)).j("com/google/android/libraries/micore/telephony/common/infra/SequentialTaskSubmitter$1", "call", 65, "SequentialTaskSubmitter.java")).s("Exception occurred while executing runnable");
            return null;
        }
    }
}
