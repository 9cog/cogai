package kotlin.jvm.internal;
/* loaded from: classes.dex */
public abstract class n extends r implements f8.f {
    public n(Object obj, Class cls, String str, String str2, int i10) {
        super(obj, cls, str, str2, i10);
    }

    @Override // kotlin.jvm.internal.c
    protected f8.b computeReflected() {
        return u.d(this);
    }

    @Override // y7.a
    public Object invoke() {
        return get();
    }
}
