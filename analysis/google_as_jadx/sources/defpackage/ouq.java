package defpackage;

import java.lang.ref.Reference;
import java.util.Iterator;
import java.util.List;
/* compiled from: PG */
/* renamed from: ouq  reason: default package */
/* loaded from: classes.dex */
public final class ouq extends oua {
    final /* synthetic */ our d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ouq(our ourVar, String str) {
        super(str);
        this.d = ourVar;
    }

    @Override // defpackage.oua
    public final long a() {
        long nanoTime = System.nanoTime();
        our ourVar = this.d;
        Iterator it = ourVar.d.iterator();
        ogo.d(it, "iterator(...)");
        long j = Long.MIN_VALUE;
        oup oupVar = null;
        int i = 0;
        int i2 = 0;
        while (it.hasNext()) {
            oup oupVar2 = (oup) it.next();
            ogo.b(oupVar2);
            synchronized (oupVar2) {
                byte[] bArr = oty.a;
                List list = oupVar2.l;
                int i3 = 0;
                while (true) {
                    if (i3 < list.size()) {
                        Reference reference = (Reference) list.get(i3);
                        if (reference.get() != null) {
                            i3++;
                        } else {
                            ogo.c(reference, "null cannot be cast to non-null type okhttp3.internal.connection.RealCall.CallReference");
                            otj otjVar = oupVar2.a.a.i;
                            oxc.b.g("A connection to " + otjVar + " was leaked. Did you forget to close a response body?", ((ouk) reference).a);
                            list.remove(i3);
                            oupVar2.l();
                            if (list.isEmpty()) {
                                oupVar2.m = nanoTime - ourVar.a;
                                break;
                            }
                        }
                    } else if (list.size() > 0) {
                        i2++;
                    }
                }
                i++;
                long j2 = nanoTime - oupVar2.m;
                int i4 = (j2 > j ? 1 : (j2 == j ? 0 : -1));
                if (i4 > 0) {
                    j = j2;
                }
                if (i4 > 0) {
                    oupVar = oupVar2;
                }
            }
        }
        long j3 = ourVar.a;
        if (j < j3 && i <= 5) {
            if (i > 0) {
                return j3 - j;
            }
            if (i2 <= 0) {
                return -1L;
            }
            return j3;
        }
        ogo.b(oupVar);
        synchronized (oupVar) {
            if (!oupVar.l.isEmpty()) {
                return 0L;
            }
            if (oupVar.m + j != nanoTime) {
                return 0L;
            }
            oupVar.l();
            ourVar.d.remove(oupVar);
            oty.r(oupVar.a());
            if (!ourVar.d.isEmpty()) {
                return 0L;
            }
            ourVar.b.a();
            return 0L;
        }
    }
}
