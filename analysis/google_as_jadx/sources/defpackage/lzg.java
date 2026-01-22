package defpackage;

import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PG */
/* renamed from: lzg  reason: default package */
/* loaded from: classes.dex */
public final class lzg extends lzh {
    final /* synthetic */ lzi a;
    private final Callable c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lzg(lzi lziVar, Callable callable, Executor executor) {
        super(lziVar, executor);
        this.a = lziVar;
        this.c = callable;
    }

    @Override // defpackage.mal
    public final Object a() {
        return this.c.call();
    }

    @Override // defpackage.mal
    public final String b() {
        return this.c.toString();
    }

    @Override // defpackage.lzh
    public final void c(Object obj) {
        this.a.d(obj);
    }
}
