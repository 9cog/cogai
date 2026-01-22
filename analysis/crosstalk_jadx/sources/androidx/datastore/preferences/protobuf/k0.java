package androidx.datastore.preferences.protobuf;

import androidx.datastore.preferences.protobuf.t1;
/* loaded from: classes.dex */
public class k0<K, V> {

    /* renamed from: a  reason: collision with root package name */
    private final a<K, V> f3905a;

    /* renamed from: b  reason: collision with root package name */
    private final K f3906b;

    /* renamed from: c  reason: collision with root package name */
    private final V f3907c;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static class a<K, V> {

        /* renamed from: a  reason: collision with root package name */
        public final t1.b f3908a;

        /* renamed from: b  reason: collision with root package name */
        public final K f3909b;

        /* renamed from: c  reason: collision with root package name */
        public final t1.b f3910c;

        /* renamed from: d  reason: collision with root package name */
        public final V f3911d;

        public a(t1.b bVar, K k10, t1.b bVar2, V v9) {
            this.f3908a = bVar;
            this.f3909b = k10;
            this.f3910c = bVar2;
            this.f3911d = v9;
        }
    }

    private k0(t1.b bVar, K k10, t1.b bVar2, V v9) {
        this.f3905a = new a<>(bVar, k10, bVar2, v9);
        this.f3906b = k10;
        this.f3907c = v9;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static <K, V> int b(a<K, V> aVar, K k10, V v9) {
        return u.d(aVar.f3908a, 1, k10) + u.d(aVar.f3910c, 2, v9);
    }

    public static <K, V> k0<K, V> d(t1.b bVar, K k10, t1.b bVar2, V v9) {
        return new k0<>(bVar, k10, bVar2, v9);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static <K, V> void e(k kVar, a<K, V> aVar, K k10, V v9) {
        u.z(kVar, aVar.f3908a, 1, k10);
        u.z(kVar, aVar.f3910c, 2, v9);
    }

    public int a(int i10, K k10, V v9) {
        return k.V(i10) + k.C(b(this.f3905a, k10, v9));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public a<K, V> c() {
        return this.f3905a;
    }
}
