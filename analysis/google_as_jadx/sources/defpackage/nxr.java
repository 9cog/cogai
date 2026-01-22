package defpackage;

import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
/* compiled from: PG */
/* renamed from: nxr  reason: default package */
/* loaded from: classes.dex */
public final class nxr {
    public static final nxr a = new nxr(new nxl[0]);
    public final nxl[] b;
    private final AtomicBoolean c = new AtomicBoolean(false);

    public nxr(nxl[] nxlVarArr) {
        this.b = nxlVarArr;
    }

    public static nxr b(ngc[] ngcVarArr) {
        nxr nxrVar = new nxr(ngcVarArr);
        for (ngc ngcVar : ngcVarArr) {
        }
        return nxrVar;
    }

    public static /* synthetic */ void d(nxr nxrVar) {
        int i = 0;
        while (true) {
            nxl[] nxlVarArr = nxrVar.b;
            if (i < nxlVarArr.length) {
                ngc ngcVar = (ngc) nxlVarArr[i];
                i++;
            } else {
                return;
            }
        }
    }

    public static /* synthetic */ void e(nxr nxrVar) {
        int i = 0;
        while (true) {
            nxl[] nxlVarArr = nxrVar.b;
            if (i < nxlVarArr.length) {
                nxl nxlVar = nxlVarArr[i];
                i++;
            } else {
                return;
            }
        }
    }

    public static nxr f(List list) {
        if (list.isEmpty()) {
            return a;
        }
        int size = list.size();
        nxl[] nxlVarArr = new nxl[size];
        for (int i = 0; i < size; i++) {
            nxlVarArr[i] = ((njy) list.get(i)).a();
        }
        return new nxr(nxlVarArr);
    }

    public final void a(long j) {
        int i = 0;
        while (true) {
            nxl[] nxlVarArr = this.b;
            if (i < nxlVarArr.length) {
                nxlVarArr[i].W(j);
                i++;
            } else {
                return;
            }
        }
    }

    public final void c() {
        nxl[] nxlVarArr;
        if (this.c.compareAndSet(false, true)) {
            for (nxl nxlVar : this.b) {
            }
        }
    }
}
