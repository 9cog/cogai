package o3;

import java.util.Objects;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public final class w0 extends v0 {

    /* renamed from: i  reason: collision with root package name */
    static final v0 f12329i = new w0(new Object[0], 0);

    /* renamed from: g  reason: collision with root package name */
    final transient Object[] f12330g;

    /* renamed from: h  reason: collision with root package name */
    private final transient int f12331h;

    /* JADX INFO: Access modifiers changed from: package-private */
    public w0(Object[] objArr, int i10) {
        this.f12330g = objArr;
        this.f12331h = i10;
    }

    @Override // java.util.List
    public final Object get(int i10) {
        p0.a(i10, this.f12331h, "index");
        Object obj = this.f12330g[i10];
        Objects.requireNonNull(obj);
        return obj;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // o3.s0
    public final Object[] m() {
        return this.f12330g;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // o3.s0
    public final int o() {
        return 0;
    }

    @Override // o3.s0
    final int s() {
        return this.f12331h;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f12331h;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // o3.s0
    public final boolean v() {
        return false;
    }

    @Override // o3.v0, o3.s0
    final int w(Object[] objArr, int i10) {
        System.arraycopy(this.f12330g, 0, objArr, 0, this.f12331h);
        return this.f12331h;
    }
}
