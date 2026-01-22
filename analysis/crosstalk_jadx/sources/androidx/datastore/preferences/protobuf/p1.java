package androidx.datastore.preferences.protobuf;
/* loaded from: classes.dex */
class p1 extends n1<o1, o1> {
    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // androidx.datastore.preferences.protobuf.n1
    /* renamed from: A */
    public o1 g(Object obj) {
        return ((y) obj).unknownFields;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // androidx.datastore.preferences.protobuf.n1
    /* renamed from: B */
    public int h(o1 o1Var) {
        return o1Var.f();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // androidx.datastore.preferences.protobuf.n1
    /* renamed from: C */
    public int i(o1 o1Var) {
        return o1Var.g();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // androidx.datastore.preferences.protobuf.n1
    /* renamed from: D */
    public o1 k(o1 o1Var, o1 o1Var2) {
        return o1Var2.equals(o1.e()) ? o1Var : o1.k(o1Var, o1Var2);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // androidx.datastore.preferences.protobuf.n1
    /* renamed from: E */
    public o1 n() {
        return o1.l();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // androidx.datastore.preferences.protobuf.n1
    /* renamed from: F */
    public void o(Object obj, o1 o1Var) {
        p(obj, o1Var);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // androidx.datastore.preferences.protobuf.n1
    /* renamed from: G */
    public void p(Object obj, o1 o1Var) {
        ((y) obj).unknownFields = o1Var;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // androidx.datastore.preferences.protobuf.n1
    /* renamed from: H */
    public o1 r(o1 o1Var) {
        o1Var.j();
        return o1Var;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // androidx.datastore.preferences.protobuf.n1
    /* renamed from: I */
    public void s(o1 o1Var, u1 u1Var) {
        o1Var.o(u1Var);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // androidx.datastore.preferences.protobuf.n1
    /* renamed from: J */
    public void t(o1 o1Var, u1 u1Var) {
        o1Var.q(u1Var);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // androidx.datastore.preferences.protobuf.n1
    public void j(Object obj) {
        g(obj).j();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // androidx.datastore.preferences.protobuf.n1
    public boolean q(f1 f1Var) {
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // androidx.datastore.preferences.protobuf.n1
    /* renamed from: u */
    public void a(o1 o1Var, int i10, int i11) {
        o1Var.n(t1.c(i10, 5), Integer.valueOf(i11));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // androidx.datastore.preferences.protobuf.n1
    /* renamed from: v */
    public void b(o1 o1Var, int i10, long j10) {
        o1Var.n(t1.c(i10, 1), Long.valueOf(j10));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // androidx.datastore.preferences.protobuf.n1
    /* renamed from: w */
    public void c(o1 o1Var, int i10, o1 o1Var2) {
        o1Var.n(t1.c(i10, 3), o1Var2);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // androidx.datastore.preferences.protobuf.n1
    /* renamed from: x */
    public void d(o1 o1Var, int i10, h hVar) {
        o1Var.n(t1.c(i10, 2), hVar);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // androidx.datastore.preferences.protobuf.n1
    /* renamed from: y */
    public void e(o1 o1Var, int i10, long j10) {
        o1Var.n(t1.c(i10, 0), Long.valueOf(j10));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // androidx.datastore.preferences.protobuf.n1
    /* renamed from: z */
    public o1 f(Object obj) {
        o1 g10 = g(obj);
        if (g10 == o1.e()) {
            o1 l10 = o1.l();
            p(obj, l10);
            return l10;
        }
        return g10;
    }
}
