package q3;

import java.io.Serializable;
/* loaded from: classes.dex */
final class g1 extends l0 implements Serializable {

    /* renamed from: e  reason: collision with root package name */
    final Object f13065e;

    /* renamed from: f  reason: collision with root package name */
    final Object f13066f;

    /* JADX INFO: Access modifiers changed from: package-private */
    public g1(Object obj, Object obj2) {
        this.f13065e = obj;
        this.f13066f = obj2;
    }

    @Override // q3.l0, java.util.Map.Entry
    public final Object getKey() {
        return this.f13065e;
    }

    @Override // q3.l0, java.util.Map.Entry
    public final Object getValue() {
        return this.f13066f;
    }

    @Override // java.util.Map.Entry
    public final Object setValue(Object obj) {
        throw new UnsupportedOperationException();
    }
}
