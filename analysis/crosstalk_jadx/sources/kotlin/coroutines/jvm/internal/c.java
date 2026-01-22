package kotlin.coroutines.jvm.internal;
/* loaded from: classes.dex */
public final class c implements q7.d<Object> {

    /* renamed from: e  reason: collision with root package name */
    public static final c f11444e = new c();

    private c() {
    }

    @Override // q7.d
    public q7.g getContext() {
        throw new IllegalStateException("This continuation is already complete".toString());
    }

    @Override // q7.d
    public void resumeWith(Object obj) {
        throw new IllegalStateException("This continuation is already complete".toString());
    }

    public String toString() {
        return "This continuation is already complete";
    }
}
