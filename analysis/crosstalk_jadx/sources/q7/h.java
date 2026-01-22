package q7;

import java.io.Serializable;
import kotlin.jvm.internal.k;
import q7.g;
import y7.p;
/* loaded from: classes.dex */
public final class h implements g, Serializable {

    /* renamed from: e  reason: collision with root package name */
    public static final h f14064e = new h();

    private h() {
    }

    @Override // q7.g
    public <E extends g.b> E b(g.c<E> key) {
        k.e(key, "key");
        return null;
    }

    public int hashCode() {
        return 0;
    }

    @Override // q7.g
    public g i(g.c<?> key) {
        k.e(key, "key");
        return this;
    }

    @Override // q7.g
    public g l(g context) {
        k.e(context, "context");
        return context;
    }

    public String toString() {
        return "EmptyCoroutineContext";
    }

    @Override // q7.g
    public <R> R u(R r9, p<? super R, ? super g.b, ? extends R> operation) {
        k.e(operation, "operation");
        return r9;
    }
}
