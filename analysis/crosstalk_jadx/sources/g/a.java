package g;

import android.content.Context;
import android.content.Intent;
import kotlin.jvm.internal.k;
/* loaded from: classes.dex */
public abstract class a<I, O> {

    /* renamed from: g.a$a  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static final class C0128a<T> {

        /* renamed from: a  reason: collision with root package name */
        private final T f8938a;

        public C0128a(T t9) {
            this.f8938a = t9;
        }

        public final T a() {
            return this.f8938a;
        }
    }

    public abstract Intent a(Context context, I i10);

    public C0128a<O> b(Context context, I i10) {
        k.e(context, "context");
        return null;
    }

    public abstract O c(int i10, Intent intent);
}
