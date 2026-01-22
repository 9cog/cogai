package kotlin.jvm.internal;

import f8.g;
/* loaded from: classes.dex */
public abstract class p extends r implements f8.g {
    public p(Object obj, Class cls, String str, String str2, int i10) {
        super(obj, cls, str, str2, i10);
    }

    @Override // f8.g
    public g.a c() {
        return ((f8.g) getReflected()).c();
    }

    @Override // kotlin.jvm.internal.c
    protected f8.b computeReflected() {
        return u.e(this);
    }

    @Override // y7.l
    public Object invoke(Object obj) {
        return get(obj);
    }
}
