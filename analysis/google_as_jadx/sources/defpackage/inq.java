package defpackage;

import j$.util.DesugarCollections;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
/* compiled from: PG */
/* renamed from: inq  reason: default package */
/* loaded from: classes.dex */
public final class inq implements ima {
    public final lgy a;
    public final AtomicBoolean b = new AtomicBoolean(false);
    public final byte[] c;
    private final lgq d;
    private lgq e;

    public inq(lgy lgyVar, lgq lgqVar, byte[] bArr) {
        this.a = d(lgyVar);
        this.d = lgqVar;
        this.c = bArr;
    }

    public static inq c(byte[] bArr) {
        lgy lgyVar = lmh.a;
        int i = lgq.d;
        return new inq(lgyVar, lmc.a, bArr);
    }

    public static lgy d(Map map) {
        lgu lguVar = new lgu();
        for (Map.Entry entry : map.entrySet()) {
            lguVar.h((String) entry.getKey(), ((ima) entry.getValue()).a());
        }
        return lguVar.b();
    }

    @Override // defpackage.ima
    public final /* bridge */ /* synthetic */ ima a() {
        ina.o(this.b.get());
        return new inq(this.a, this.d, this.c);
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [java.util.List, java.util.Collection, java.lang.Object] */
    public final synchronized inc b() {
        Object next;
        ?? e = e();
        if (!e.isEmpty()) {
            hgz.at(e);
            if (e instanceof List) {
                next = e.get(0);
            } else {
                lnr listIterator = ((lgq) e).listIterator();
                int U = hie.U(listIterator, 0);
                if (listIterator.hasNext()) {
                    next = listIterator.next();
                } else {
                    throw new IndexOutOfBoundsException(a.ar(U, "position (0) must be less than the number of elements that remained (", ")"));
                }
            }
            return ((ino) next).e();
        }
        return null;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        if (!this.b.getAndSet(true)) {
            for (String str : f()) {
                inl inlVar = (inl) this.a.get(str);
                if (inlVar != null) {
                    inlVar.close();
                }
            }
        }
    }

    public final synchronized Collection e() {
        lgq lgqVar = this.e;
        if (lgqVar != null) {
            return lgqVar;
        }
        if (this.a.isEmpty()) {
            int i = lgq.d;
            this.e = lmc.a;
        } else {
            int i2 = lgq.d;
            lgl lglVar = new lgl();
            lnq it = this.a.values().iterator();
            while (it.hasNext()) {
                lglVar.h(((inl) it.next()).a);
            }
            this.e = lglVar.f();
        }
        return this.e;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof inq)) {
            return false;
        }
        inq inqVar = (inq) obj;
        boolean L = hie.L(this.a, inqVar.a);
        boolean equals = Arrays.equals(this.c, inqVar.c);
        if (L && equals) {
            return true;
        }
        return false;
    }

    public final Set f() {
        return DesugarCollections.unmodifiableSet(this.a.keySet());
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        boolean z;
        kzh kzhVar = new kzh("");
        kzhVar.b("superpack", b());
        if (this.c != null) {
            z = true;
        } else {
            z = false;
        }
        kzhVar.g("metadata", z);
        kzhVar.b("packs", kze.b(',').c(this.a.values()));
        return kzhVar.toString();
    }
}
