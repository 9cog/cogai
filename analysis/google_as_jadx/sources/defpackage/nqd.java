package defpackage;

import java.io.InputStream;
/* compiled from: PG */
/* renamed from: nqd  reason: default package */
/* loaded from: classes.dex */
final class nqd implements Runnable {
    final /* synthetic */ Object a;
    final /* synthetic */ Object b;
    private final /* synthetic */ int c;

    public nqd(Object obj, Object obj2, int i) {
        this.c = i;
        this.a = obj2;
        this.b = obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v10, types: [java.lang.Object, nxt] */
    /* JADX WARN: Type inference failed for: r0v3, types: [java.lang.Object, ngf] */
    @Override // java.lang.Runnable
    public final void run() {
        int i = this.c;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i != 4) {
                            if (i != 5) {
                                ((nqh) this.b).a.c((niy) this.a);
                                return;
                            }
                            ((nqh) this.a).a.d(this.b);
                            return;
                        }
                        ((nqi) this.b).e.c((nkf) this.a);
                        return;
                    }
                    ((nqi) this.a).e.n((InputStream) this.b);
                    return;
                }
                ((nqi) this.b).e.i((ngu) this.a);
                return;
            }
            ((nqi) this.b).e.h(this.a);
            return;
        }
        ((nqi) this.b).e.j((ngx) this.a);
    }

    public nqd(Object obj, Object obj2, int i, byte[] bArr) {
        this.c = i;
        this.b = obj2;
        this.a = obj;
    }
}
