package f1;
/* loaded from: classes.dex */
final class j<T> extends n<T> {

    /* renamed from: a  reason: collision with root package name */
    private final Throwable f8625a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(Throwable readException) {
        super(null);
        kotlin.jvm.internal.k.e(readException, "readException");
        this.f8625a = readException;
    }

    public final Throwable a() {
        return this.f8625a;
    }
}
