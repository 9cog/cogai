package q3;

import java.util.Map;
/* loaded from: classes.dex */
final class y0 extends l0 {

    /* renamed from: e  reason: collision with root package name */
    private final Object f13950e;

    /* renamed from: f  reason: collision with root package name */
    private int f13951f;

    /* renamed from: g  reason: collision with root package name */
    final /* synthetic */ a1 f13952g;

    /* JADX INFO: Access modifiers changed from: package-private */
    public y0(a1 a1Var, int i10) {
        this.f13952g = a1Var;
        Object[] objArr = a1Var.f12797g;
        objArr.getClass();
        this.f13950e = objArr[i10];
        this.f13951f = i10;
    }

    private final void a() {
        int q10;
        int i10 = this.f13951f;
        if (i10 != -1 && i10 < this.f13952g.size()) {
            Object obj = this.f13950e;
            a1 a1Var = this.f13952g;
            int i11 = this.f13951f;
            Object[] objArr = a1Var.f12797g;
            objArr.getClass();
            if (r.a(obj, objArr[i11])) {
                return;
            }
        }
        q10 = this.f13952g.q(this.f13950e);
        this.f13951f = q10;
    }

    @Override // q3.l0, java.util.Map.Entry
    public final Object getKey() {
        return this.f13950e;
    }

    @Override // q3.l0, java.util.Map.Entry
    public final Object getValue() {
        Map j10 = this.f13952g.j();
        if (j10 != null) {
            return j10.get(this.f13950e);
        }
        a();
        int i10 = this.f13951f;
        if (i10 == -1) {
            return null;
        }
        Object[] objArr = this.f13952g.f12798h;
        objArr.getClass();
        return objArr[i10];
    }

    @Override // java.util.Map.Entry
    public final Object setValue(Object obj) {
        Map j10 = this.f13952g.j();
        if (j10 != null) {
            return j10.put(this.f13950e, obj);
        }
        a();
        int i10 = this.f13951f;
        if (i10 == -1) {
            this.f13952g.put(this.f13950e, obj);
            return null;
        }
        Object[] objArr = this.f13952g.f12798h;
        objArr.getClass();
        Object obj2 = objArr[i10];
        objArr[i10] = obj;
        return obj2;
    }
}
