package defpackage;

import java.util.concurrent.Executor;
/* compiled from: PG */
/* renamed from: kar  reason: default package */
/* loaded from: classes.dex */
public final /* synthetic */ class kar implements lzc {
    public final /* synthetic */ lzc a;
    public final /* synthetic */ Executor b;
    public final /* synthetic */ Object c;
    private final /* synthetic */ int d;

    public /* synthetic */ kar(Object obj, lzc lzcVar, Executor executor, int i) {
        this.d = i;
        this.c = obj;
        this.a = lzcVar;
        this.b = executor;
    }

    @Override // defpackage.lzc
    public final man a(Object obj) {
        if (this.d != 0) {
            Executor executor = this.b;
            return ((kas) this.c).b.i(this.a, executor);
        }
        Void r2 = (Void) obj;
        return ((kas) ((pac) this.c).a).b.i(this.a, this.b);
    }
}
