package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.logging.Level;
/* compiled from: PG */
/* renamed from: ouc  reason: default package */
/* loaded from: classes.dex */
public final class ouc {
    public final oue a;
    public final String b;
    public boolean c;
    public oua d;
    public final List e = new ArrayList();
    public boolean f;

    public ouc(oue oueVar, String str) {
        this.a = oueVar;
        this.b = str;
    }

    public final void a() {
        byte[] bArr = oty.a;
        synchronized (this.a) {
            if (c()) {
                this.a.c(this);
            }
        }
    }

    public final void b() {
        byte[] bArr = oty.a;
        synchronized (this.a) {
            this.c = true;
            if (c()) {
                this.a.c(this);
            }
        }
    }

    public final boolean c() {
        if (this.d != null) {
            this.f = true;
        }
        int size = this.e.size() - 1;
        boolean z = false;
        while (size >= 0) {
            oua ouaVar = (oua) this.e.get(size);
            oua ouaVar2 = (oua) this.e.get(size);
            if (oue.b.isLoggable(Level.FINE)) {
                nxl.H(ouaVar2, this, "canceled");
            }
            this.e.remove(size);
            size--;
            z = true;
        }
        return z;
    }

    public final boolean d(oua ouaVar, long j, boolean z) {
        String concat;
        ogo.e(ouaVar, "task");
        ouc oucVar = ouaVar.b;
        if (oucVar != this) {
            if (oucVar == null) {
                ouaVar.b = this;
            } else {
                throw new IllegalStateException("task is in multiple queues");
            }
        }
        long nanoTime = System.nanoTime();
        long j2 = nanoTime + j;
        int indexOf = this.e.indexOf(ouaVar);
        if (indexOf != -1) {
            if (ouaVar.c <= j2) {
                if (oue.b.isLoggable(Level.FINE)) {
                    nxl.H(ouaVar, this, "already scheduled");
                }
                return false;
            }
            this.e.remove(indexOf);
        }
        ouaVar.c = j2;
        if (oue.b.isLoggable(Level.FINE)) {
            long j3 = j2 - nanoTime;
            if (z) {
                concat = "run again after ".concat(String.valueOf(nxl.G(j3)));
            } else {
                concat = "scheduled after ".concat(String.valueOf(nxl.G(j3)));
            }
            nxl.H(ouaVar, this, concat);
        }
        Iterator it = this.e.iterator();
        int i = 0;
        while (true) {
            if (it.hasNext()) {
                if (((oua) it.next()).c - nanoTime > j) {
                    break;
                }
                i++;
            } else {
                i = -1;
                break;
            }
        }
        if (i == -1) {
            i = this.e.size();
        }
        this.e.add(i, ouaVar);
        if (i != 0) {
            return false;
        }
        return true;
    }

    public final void e(oua ouaVar) {
        ogo.e(ouaVar, "task");
        synchronized (this.a) {
            if (this.c) {
                if (oue.b.isLoggable(Level.FINE)) {
                    nxl.H(ouaVar, this, "schedule canceled (queue is shutdown)");
                }
                return;
            }
            if (d(ouaVar, 0L, false)) {
                this.a.c(this);
            }
        }
    }

    public final String toString() {
        return this.b;
    }
}
