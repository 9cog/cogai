package kotlin.coroutines.jvm.internal;

import kotlin.jvm.internal.u;
/* loaded from: classes.dex */
public abstract class k extends d implements kotlin.jvm.internal.h<Object> {
    private final int arity;

    public k(int i10) {
        this(i10, null);
    }

    public k(int i10, q7.d<Object> dVar) {
        super(dVar);
        this.arity = i10;
    }

    @Override // kotlin.jvm.internal.h
    public int getArity() {
        return this.arity;
    }

    @Override // kotlin.coroutines.jvm.internal.a
    public String toString() {
        if (getCompletion() == null) {
            String f10 = u.f(this);
            kotlin.jvm.internal.k.d(f10, "renderLambdaToString(this)");
            return f10;
        }
        return super.toString();
    }
}
