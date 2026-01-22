package n8;
/* loaded from: classes.dex */
public class d0<T> extends i8.a<T> implements kotlin.coroutines.jvm.internal.e {

    /* renamed from: h  reason: collision with root package name */
    public final q7.d<T> f12113h;

    /* JADX WARN: Multi-variable type inference failed */
    public d0(q7.g gVar, q7.d<? super T> dVar) {
        super(gVar, true, true);
        this.f12113h = dVar;
    }

    @Override // i8.a
    protected void F0(Object obj) {
        q7.d<T> dVar = this.f12113h;
        dVar.resumeWith(i8.d0.a(obj, dVar));
    }

    @Override // i8.x1
    protected final boolean f0() {
        return true;
    }

    @Override // kotlin.coroutines.jvm.internal.e
    public final kotlin.coroutines.jvm.internal.e getCallerFrame() {
        q7.d<T> dVar = this.f12113h;
        if (dVar instanceof kotlin.coroutines.jvm.internal.e) {
            return (kotlin.coroutines.jvm.internal.e) dVar;
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // i8.x1
    public void s(Object obj) {
        q7.d b10;
        b10 = r7.c.b(this.f12113h);
        k.c(b10, i8.d0.a(obj, this.f12113h), null, 2, null);
    }
}
