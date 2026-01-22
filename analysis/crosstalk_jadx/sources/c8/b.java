package c8;

import java.util.Random;
import kotlin.jvm.internal.k;
/* loaded from: classes.dex */
public final class b extends c8.a {

    /* renamed from: g  reason: collision with root package name */
    private final a f5913g = new a();

    /* loaded from: classes.dex */
    public static final class a extends ThreadLocal<Random> {
        a() {
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // java.lang.ThreadLocal
        /* renamed from: a */
        public Random initialValue() {
            return new Random();
        }
    }

    @Override // c8.a
    public Random d() {
        Random random = this.f5913g.get();
        k.d(random, "implStorage.get()");
        return random;
    }
}
