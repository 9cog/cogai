package p1;

import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.k;
/* loaded from: classes.dex */
public abstract class a {

    /* renamed from: a  reason: collision with root package name */
    private final Map<b<?>, Object> f12514a = new LinkedHashMap();

    /* renamed from: p1.a$a  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static final class C0189a extends a {

        /* renamed from: b  reason: collision with root package name */
        public static final C0189a f12515b = new C0189a();

        private C0189a() {
        }

        @Override // p1.a
        public <T> T a(b<T> key) {
            k.e(key, "key");
            return null;
        }
    }

    /* loaded from: classes.dex */
    public interface b<T> {
    }

    public abstract <T> T a(b<T> bVar);

    public final Map<b<?>, Object> b() {
        return this.f12514a;
    }
}
