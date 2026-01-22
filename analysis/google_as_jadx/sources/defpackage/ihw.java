package defpackage;
/* compiled from: PG */
/* renamed from: ihw  reason: default package */
/* loaded from: classes.dex */
public final class ihw extends ijj {
    public final String a;
    public final int b;
    public final lgy c;
    private final lgy d;
    private volatile transient inc e;
    private volatile transient ilx f;
    private volatile transient String g;

    public ihw(String str, int i, lgy lgyVar, lgy lgyVar2) {
        this.a = str;
        this.b = i;
        if (lgyVar != null) {
            this.d = lgyVar;
            if (lgyVar2 != null) {
                this.c = lgyVar2;
                return;
            }
            throw new NullPointerException("Null packs");
        }
        throw new NullPointerException("Null extraMap");
    }

    @Override // defpackage.ijj
    public final int a() {
        return this.b;
    }

    @Override // defpackage.ijj
    public final lgy b() {
        return this.c;
    }

    @Override // defpackage.ijj
    public final String c() {
        return this.a;
    }

    @Override // defpackage.ijj
    public final ilx d() {
        if (this.f == null) {
            synchronized (this) {
                if (this.f == null) {
                    ilx ilxVar = ilx.a;
                    ilw ilwVar = new ilw();
                    ilwVar.c(this.d);
                    this.f = ilwVar.a();
                    if (this.f == null) {
                        throw new NullPointerException("extras() cannot return null");
                    }
                }
            }
        }
        return this.f;
    }

    @Override // defpackage.ijj
    public final inc e() {
        if (this.e == null) {
            synchronized (this) {
                if (this.e == null) {
                    this.e = inc.c(this.a, this.b);
                    if (this.e == null) {
                        throw new NullPointerException("versionedName() cannot return null");
                    }
                }
            }
        }
        return this.e;
    }

    @Override // defpackage.ijj
    public final String toString() {
        if (this.g == null) {
            synchronized (this) {
                if (this.g == null) {
                    this.g = e().toString();
                    if (this.g == null) {
                        throw new NullPointerException("toString() cannot return null");
                    }
                }
            }
        }
        return this.g;
    }
}
