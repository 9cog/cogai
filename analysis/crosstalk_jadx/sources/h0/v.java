package h0;
/* loaded from: classes.dex */
public class v<T> implements w0.a<T> {

    /* renamed from: a  reason: collision with root package name */
    private w0.a<T> f9532a;

    public void a(w0.a<T> aVar) {
        this.f9532a = aVar;
    }

    @Override // w0.a
    public void accept(T t9) {
        kotlin.jvm.internal.k.c(this.f9532a, "Listener is not set.");
        this.f9532a.accept(t9);
    }
}
