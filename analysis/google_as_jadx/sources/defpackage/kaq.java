package defpackage;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.Callable;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PG */
/* renamed from: kaq  reason: default package */
/* loaded from: classes.dex */
public final class kaq implements lzb {
    public List a;
    final /* synthetic */ kas b;

    public kaq(kas kasVar) {
        this.b = kasVar;
    }

    @Override // defpackage.lzb
    public final man a() {
        kwc p = kjt.p("Initialize ".concat(String.valueOf(this.b.a)), kxa.a);
        try {
            synchronized (this.b.d) {
                if (this.a == null) {
                    kas kasVar = this.b;
                    this.a = kasVar.e;
                    kasVar.e = Collections.emptyList();
                }
            }
            ArrayList arrayList = new ArrayList(this.a.size());
            pac pacVar = new pac(this.b, null);
            for (lzc lzcVar : this.a) {
                try {
                    arrayList.add(lzcVar.a(pacVar));
                } catch (Exception e) {
                    arrayList.add(mgb.H(e));
                }
            }
            man a = mgb.U(arrayList).a(new Callable() { // from class: kap
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    kaq kaqVar = kaq.this;
                    synchronized (kaqVar.b.d) {
                        kaqVar.a = null;
                    }
                    return null;
                }
            }, lzj.a);
            p.a(a);
            p.close();
            return a;
        } catch (Throwable th) {
            try {
                p.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }
}
