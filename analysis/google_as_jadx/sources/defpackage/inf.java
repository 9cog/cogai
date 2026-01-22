package defpackage;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PG */
/* renamed from: inf  reason: default package */
/* loaded from: classes.dex */
public final class inf extends iny {
    private final ino a;
    private final int b;
    private final int c;
    private final int d;
    private final int e;
    private final int f;
    private volatile transient String g;

    public inf(ino inoVar, int i, int i2, int i3, int i4, int i5) {
        this.a = inoVar;
        this.b = i;
        this.c = i2;
        this.d = i3;
        this.e = i4;
        this.f = i5;
    }

    @Override // defpackage.iny
    public final int a() {
        return this.e;
    }

    @Override // defpackage.iny
    public final int b() {
        return this.c;
    }

    @Override // defpackage.iny
    public final int c() {
        return this.b;
    }

    @Override // defpackage.iny
    public final int d() {
        return this.d;
    }

    @Override // defpackage.iny
    public final int e() {
        return this.f;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof iny) {
            iny inyVar = (iny) obj;
            if (this.a.equals(inyVar.f()) && this.b == inyVar.c() && this.c == inyVar.b() && this.d == inyVar.d() && this.e == inyVar.a() && this.f == inyVar.e()) {
                return true;
            }
        }
        return false;
    }

    @Override // defpackage.iny
    public final ino f() {
        return this.a;
    }

    public final int hashCode() {
        return this.f ^ ((((((((((this.a.hashCode() ^ 1000003) * 1000003) ^ this.b) * 1000003) ^ this.c) * 1000003) ^ this.d) * 1000003) ^ this.e) * 1000003);
    }

    @Override // defpackage.iny
    public final String toString() {
        if (this.g == null) {
            synchronized (this) {
                if (this.g == null) {
                    this.g = super.i(false, true);
                    if (this.g == null) {
                        throw new NullPointerException("toString() cannot return null");
                    }
                }
            }
        }
        return this.g;
    }
}
