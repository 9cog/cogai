package defpackage;

import android.os.Parcel;
import java.util.List;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PG */
/* renamed from: nlz  reason: default package */
/* loaded from: classes.dex */
public final class nlz extends nmc {
    private final nlo a;

    public nlz(nlo nloVar, nfs nfsVar, int i) {
        super(nloVar, nfsVar, i);
        this.a = nloVar;
    }

    @Override // defpackage.nmc
    protected final void a(nkf nkfVar) {
        ((nxg) this.g).a(nkfVar);
    }

    @Override // defpackage.nmc
    protected final void b() {
        ((nxg) this.g).b();
    }

    @Override // defpackage.nmc
    public final void c(int i, Parcel parcel) {
        nxf nmiVar;
        nlo nloVar = this.a;
        int i2 = this.d;
        List list = nloVar.a;
        nfs nfsVar = this.c;
        String readString = parcel.readString();
        niy a = nmg.a(parcel, nfsVar);
        nmo nmoVar = new nmo(nloVar, i2, nxr.f(list));
        if ((i & 16) != 0) {
            nmiVar = new nna(this, nmoVar, this.c);
        } else {
            nmiVar = new nmi(this, nmoVar, this.c);
        }
        nkf b = this.a.b(nmiVar, readString, a);
        if (b.h()) {
            hgz.at((nxg) this.g);
            if (this.b.w()) {
                ((nxg) this.g).e();
                return;
            }
            return;
        }
        h(b);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void f() {
        if (!p()) {
            m(nma.CLOSED);
            this.f.c();
            ((nxg) this.g).a(nkf.b);
        }
    }

    @Override // defpackage.nmc
    public final void d(int i, Parcel parcel) {
    }
}
