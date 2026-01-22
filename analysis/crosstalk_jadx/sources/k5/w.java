package k5;

import java.io.IOException;
/* loaded from: classes.dex */
public abstract class w<T> {

    /* loaded from: classes.dex */
    class a extends w<T> {
        a() {
        }

        @Override // k5.w
        public T b(s5.a aVar) {
            if (aVar.Q() == s5.b.NULL) {
                aVar.K();
                return null;
            }
            return (T) w.this.b(aVar);
        }

        @Override // k5.w
        public void d(s5.c cVar, T t9) {
            if (t9 == null) {
                cVar.y();
            } else {
                w.this.d(cVar, t9);
            }
        }
    }

    public final w<T> a() {
        return new a();
    }

    public abstract T b(s5.a aVar);

    public final j c(T t9) {
        try {
            n5.g gVar = new n5.g();
            d(gVar, t9);
            return gVar.V();
        } catch (IOException e10) {
            throw new k(e10);
        }
    }

    public abstract void d(s5.c cVar, T t9);
}
