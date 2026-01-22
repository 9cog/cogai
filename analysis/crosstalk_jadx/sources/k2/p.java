package k2;

import java.util.Set;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public final class p implements i2.g {

    /* renamed from: a  reason: collision with root package name */
    private final Set<i2.b> f11158a;

    /* renamed from: b  reason: collision with root package name */
    private final o f11159b;

    /* renamed from: c  reason: collision with root package name */
    private final s f11160c;

    /* JADX INFO: Access modifiers changed from: package-private */
    public p(Set<i2.b> set, o oVar, s sVar) {
        this.f11158a = set;
        this.f11159b = oVar;
        this.f11160c = sVar;
    }

    @Override // i2.g
    public <T> i2.f<T> a(String str, Class<T> cls, i2.b bVar, i2.e<T, byte[]> eVar) {
        if (this.f11158a.contains(bVar)) {
            return new r(this.f11159b, str, bVar, eVar, this.f11160c);
        }
        throw new IllegalArgumentException(String.format("%s is not supported byt this factory. Supported encodings are: %s.", bVar, this.f11158a));
    }
}
