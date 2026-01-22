package c5;

import java.util.Set;
/* loaded from: classes.dex */
abstract class a implements d {
    @Override // c5.d
    public <T> T a(Class<T> cls) {
        j5.b<T> b10 = b(cls);
        if (b10 == null) {
            return null;
        }
        return b10.get();
    }

    @Override // c5.d
    public <T> Set<T> d(Class<T> cls) {
        return c(cls).get();
    }
}
