package defpackage;

import com.google.android.libraries.barhopper.Barcode;
import java.util.Collection;
/* compiled from: PG */
/* renamed from: nsn  reason: default package */
/* loaded from: classes.dex */
final class nsn implements Runnable {
    final /* synthetic */ Object a;
    private final /* synthetic */ int b;

    public nsn(Object obj, int i) {
        this.b = i;
        this.a = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.b) {
            case 0:
                ((ntg) this.a).F.a(2, "Entering SHUTDOWN state");
                Object obj = this.a;
                ((ntg) obj).o.a(ngi.SHUTDOWN);
                return;
            case 1:
                ((ntg) this.a).f(true);
                return;
            case 2:
                ntg ntgVar = (ntg) this.a;
                if (ntgVar.s != null) {
                    ntgVar.j(true);
                    ntgVar.x.a(null);
                    ntgVar.F.a(2, "Entering IDLE state");
                    ntgVar.o.a(ngi.IDLE);
                    nro nroVar = ntgVar.O;
                    Object[] objArr = {ntgVar.w, ntgVar.x};
                    for (int i = 0; i < 2; i++) {
                        if (nroVar.b.contains(objArr[i])) {
                            ntgVar.g();
                            return;
                        }
                    }
                    return;
                }
                return;
            case 3:
                ntg ntgVar2 = ((nsx) this.a).b;
                ntgVar2.m.c();
                if (ntgVar2.r) {
                    ntgVar2.q.d();
                    return;
                }
                return;
            case 4:
                ntd ntdVar = (ntd) this.a;
                if (ntdVar.c.v == null) {
                    if (ntdVar.a.get() == ntg.e) {
                        ((ntd) this.a).a.set(null);
                    }
                    Object obj2 = this.a;
                    ((ntd) obj2).c.y.a(ntg.b);
                    return;
                }
                return;
            case Barcode.PRODUCT /* 5 */:
                ((ntd) this.a).c.g();
                return;
            case Barcode.SMS /* 6 */:
                Object obj3 = this.a;
                Collection collection = ((ntc) obj3).f.c.v;
                if (collection != null) {
                    collection.remove(obj3);
                    if (((ntc) this.a).f.c.v.isEmpty()) {
                        ntg ntgVar3 = ((ntc) this.a).f.c;
                        ntgVar3.O.c(ntgVar3.w, false);
                        ntg ntgVar4 = ((ntc) this.a).f.c;
                        ntgVar4.v = null;
                        if (ntgVar4.z.get()) {
                            Object obj4 = this.a;
                            ((ntc) obj4).f.c.y.a(ntg.b);
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            default:
                ((noc) this.a).f.h(ntg.c);
                return;
        }
    }
}
