package defpackage;

import java.util.concurrent.Executor;
import java.util.function.Consumer;
/* compiled from: PG */
/* renamed from: cha  reason: default package */
/* loaded from: classes.dex */
public final class cha {
    public static final lph a = flc.a;
    private final Executor b;

    public cha(Executor executor) {
        this.b = executor;
    }

    public final void a(man manVar, String str, Consumer consumer, Consumer consumer2) {
        mgb.Q(manVar, new cgz(str, consumer, consumer2), this.b);
    }
}
