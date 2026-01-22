package f1;
/* loaded from: classes.dex */
final class h<T> extends n<T> {

    /* renamed from: a  reason: collision with root package name */
    private final Throwable f8624a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(Throwable finalException) {
        super(null);
        kotlin.jvm.internal.k.e(finalException, "finalException");
        this.f8624a = finalException;
    }

    public final Throwable a() {
        return this.f8624a;
    }
}
