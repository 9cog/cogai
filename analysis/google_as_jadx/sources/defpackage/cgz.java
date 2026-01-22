package defpackage;

import java.util.function.Consumer;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PG */
/* renamed from: cgz  reason: default package */
/* loaded from: classes.dex */
public final class cgz implements maa {
    private final String a;
    private final Consumer b;
    private final Consumer c;

    public cgz(String str, Consumer consumer, Consumer consumer2) {
        this.a = str;
        this.b = consumer;
        this.c = consumer2;
    }

    @Override // defpackage.maa
    public final void a(Throwable th) {
        ((lpe) ((lpe) ((lpe) cha.a.g()).i(th)).j("com/google/android/apps/miphone/aiai/captions/common/AsyncFutureRunner$Callback", "onFailure", 72, "AsyncFutureRunner.java")).v("%s: Failed", this.a);
        Consumer consumer = this.c;
        if (consumer != null) {
            consumer.accept(th);
        }
    }

    @Override // defpackage.maa
    public final void b(Object obj) {
        ((lpe) cha.a.l().j("com/google/android/apps/miphone/aiai/captions/common/AsyncFutureRunner$Callback", "onSuccess", 63, "AsyncFutureRunner.java")).v("%s: Success", this.a);
        Consumer consumer = this.b;
        if (consumer != null) {
            consumer.accept(obj);
        }
    }
}
