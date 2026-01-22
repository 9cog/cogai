package defpackage;

import java.util.Objects;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicInteger;
/* compiled from: PG */
/* renamed from: ayp  reason: default package */
/* loaded from: classes.dex */
public final class ayp extends ofb implements ofx {
    Object a;
    Object b;
    int c;
    final /* synthetic */ aps d;
    final /* synthetic */ awp e;
    final /* synthetic */ bdx f;
    private /* synthetic */ Object g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ayp(aps apsVar, bdx bdxVar, awp awpVar, oei oeiVar) {
        super(2, oeiVar);
        this.d = apsVar;
        this.f = bdxVar;
        this.e = awpVar;
    }

    @Override // defpackage.ofx
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((ayp) c((okh) obj, (oei) obj2)).b(ocn.a);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [olm, oeq, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v7, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v10 */
    /* JADX WARN: Type inference failed for: r1v5, types: [man] */
    /* JADX WARN: Type inference failed for: r1v7 */
    /* JADX WARN: Type inference failed for: r1v8 */
    /* JADX WARN: Type inference failed for: r1v9, types: [java.lang.Object] */
    @Override // defpackage.oev
    public final Object b(Object obj) {
        Throwable th;
        AtomicInteger atomicInteger;
        man manVar;
        CancellationException e;
        olm olmVar;
        ?? r0 = oeq.a;
        try {
            if (this.c != 0) {
                ?? r02 = this.b;
                manVar = this.a;
                atomicInteger = (AtomicInteger) this.g;
                try {
                    obr.k(obj);
                    olmVar = r02;
                    manVar = manVar;
                } catch (CancellationException e2) {
                    e = e2;
                    String str = ayx.a;
                    aps apsVar = this.d;
                    apt.b();
                    Objects.toString(apsVar.getClass());
                    int i = atomicInteger.get();
                    if (!manVar.isCancelled() && i != -256) {
                        throw new aym(atomicInteger.get());
                    }
                    throw e;
                } catch (Throwable th2) {
                    th = th2;
                    String str2 = ayx.a;
                    aps apsVar2 = this.d;
                    apt.b();
                    Objects.toString(apsVar2.getClass());
                    throw th;
                }
            } else {
                obr.k(obj);
                AtomicInteger atomicInteger2 = new AtomicInteger(-256);
                aps apsVar3 = this.d;
                bdx bdxVar = this.f;
                awp awpVar = this.e;
                man a = apsVar3.a();
                olm s = ogl.s((okh) this.g, null, null, new ayr(bdxVar, awpVar, atomicInteger2, a, (oei) null, 1), 3);
                try {
                    this.g = atomicInteger2;
                    this.a = a;
                    this.b = s;
                    this.c = 1;
                    Object w = kr.w(a, this);
                    if (w != r0) {
                        olmVar = s;
                        obj = w;
                        atomicInteger = atomicInteger2;
                        manVar = a;
                    } else {
                        return r0;
                    }
                } catch (CancellationException e3) {
                    atomicInteger = atomicInteger2;
                    manVar = a;
                    e = e3;
                    String str3 = ayx.a;
                    aps apsVar4 = this.d;
                    apt.b();
                    Objects.toString(apsVar4.getClass());
                    int i2 = atomicInteger.get();
                    if (!manVar.isCancelled()) {
                    }
                    throw e;
                } catch (Throwable th3) {
                    th = th3;
                    String str22 = ayx.a;
                    aps apsVar22 = this.d;
                    apt.b();
                    Objects.toString(apsVar22.getClass());
                    throw th;
                }
            }
            yf yfVar = (yf) obj;
            olmVar.s(null);
            return yfVar;
        } catch (Throwable th4) {
            r0.s(null);
            throw th4;
        }
    }

    @Override // defpackage.oev
    public final oei c(Object obj, oei oeiVar) {
        ayp aypVar = new ayp(this.d, this.f, this.e, oeiVar);
        aypVar.g = obj;
        return aypVar;
    }
}
