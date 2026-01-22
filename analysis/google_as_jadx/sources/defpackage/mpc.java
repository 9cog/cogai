package defpackage;
/* compiled from: PG */
/* renamed from: mpc  reason: default package */
/* loaded from: classes.dex */
final class mpc implements mpi {
    private final mpi[] a;

    public mpc(mpi... mpiVarArr) {
        this.a = mpiVarArr;
    }

    @Override // defpackage.mpi
    public final mph a(Class cls) {
        for (int i = 0; i < 2; i++) {
            mpi mpiVar = this.a[i];
            if (mpiVar.b(cls)) {
                return mpiVar.a(cls);
            }
        }
        throw new UnsupportedOperationException("No factory is available for message type: ".concat(String.valueOf(cls.getName())));
    }

    @Override // defpackage.mpi
    public final boolean b(Class cls) {
        for (int i = 0; i < 2; i++) {
            if (this.a[i].b(cls)) {
                return true;
            }
        }
        return false;
    }
}
