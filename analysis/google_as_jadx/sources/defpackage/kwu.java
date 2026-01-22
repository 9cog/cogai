package defpackage;

import java.util.concurrent.Callable;
/* compiled from: PG */
/* renamed from: kwu  reason: default package */
/* loaded from: classes.dex */
public final class kwu implements Callable {
    final /* synthetic */ kwl a;
    final /* synthetic */ Callable b;

    public kwu(kwl kwlVar, Callable callable) {
        this.a = kwlVar;
        this.b = callable;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        kwl f = kvr.f(kvr.e(), this.a);
        try {
            return this.b.call();
        } finally {
        }
    }

    public final String toString() {
        return "propagating=[" + this.b + "]";
    }
}
