package r5;

import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.Objects;
import m5.b;
/* loaded from: classes.dex */
public class a<T> {

    /* renamed from: a  reason: collision with root package name */
    private final Class<? super T> f15144a;

    /* renamed from: b  reason: collision with root package name */
    private final Type f15145b;

    /* renamed from: c  reason: collision with root package name */
    private final int f15146c;

    /* JADX INFO: Access modifiers changed from: protected */
    public a() {
        Type e10 = e();
        this.f15145b = e10;
        this.f15144a = (Class<? super T>) b.k(e10);
        this.f15146c = e10.hashCode();
    }

    private a(Type type) {
        Objects.requireNonNull(type);
        Type b10 = b.b(type);
        this.f15145b = b10;
        this.f15144a = (Class<? super T>) b.k(b10);
        this.f15146c = b10.hashCode();
    }

    public static <T> a<T> a(Class<T> cls) {
        return new a<>(cls);
    }

    public static a<?> b(Type type) {
        return new a<>(type);
    }

    private Type e() {
        Type genericSuperclass = getClass().getGenericSuperclass();
        if (genericSuperclass instanceof ParameterizedType) {
            ParameterizedType parameterizedType = (ParameterizedType) genericSuperclass;
            if (parameterizedType.getRawType() == a.class) {
                return b.b(parameterizedType.getActualTypeArguments()[0]);
            }
        } else if (genericSuperclass == a.class) {
            throw new IllegalStateException("TypeToken must be created with a type argument: new TypeToken<...>() {}; When using code shrinkers (ProGuard, R8, ...) make sure that generic signatures are preserved.");
        }
        throw new IllegalStateException("Must only create direct subclasses of TypeToken");
    }

    public final Class<? super T> c() {
        return this.f15144a;
    }

    public final Type d() {
        return this.f15145b;
    }

    public final boolean equals(Object obj) {
        return (obj instanceof a) && b.f(this.f15145b, ((a) obj).f15145b);
    }

    public final int hashCode() {
        return this.f15146c;
    }

    public final String toString() {
        return b.t(this.f15145b);
    }
}
