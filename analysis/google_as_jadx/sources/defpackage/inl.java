package defpackage;

import java.util.concurrent.atomic.AtomicBoolean;
/* compiled from: PG */
/* renamed from: inl  reason: default package */
/* loaded from: classes.dex */
public final class inl implements ima {
    public final ino a;
    public final ipt b;
    private final AtomicBoolean c = new AtomicBoolean(false);

    public inl(ipt iptVar, ino inoVar) {
        this.b = iptVar;
        this.a = inoVar;
    }

    @Override // defpackage.ima
    /* renamed from: b */
    public final inl a() {
        ina.o(this.c.get());
        return new inl(this.b.a(), this.a);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        if (this.c.getAndSet(true)) {
            return;
        }
        this.b.close();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof inl)) {
            return false;
        }
        inl inlVar = (inl) obj;
        ino inoVar = this.a;
        if (inoVar != null) {
            return inoVar.equals(inlVar.a);
        }
        if (inlVar.a == null) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        ino inoVar = this.a;
        if (inoVar != null) {
            return inoVar.hashCode();
        }
        return 0;
    }

    public final String toString() {
        return this.b.toString();
    }
}
