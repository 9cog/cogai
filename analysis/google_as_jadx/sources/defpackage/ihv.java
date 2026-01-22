package defpackage;

import java.util.Arrays;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PG */
/* renamed from: ihv  reason: default package */
/* loaded from: classes.dex */
public final class ihv extends ijf {
    private final lgq a;
    private final boolean b;
    private final byte[] c;
    private volatile transient lgq d;
    private volatile transient String e;

    public ihv(lgq lgqVar, boolean z, byte[] bArr) {
        if (lgqVar != null) {
            this.a = lgqVar;
            this.b = z;
            this.c = bArr;
            return;
        }
        throw new NullPointerException("Null slices");
    }

    @Override // defpackage.ijf
    public final lgq a() {
        return this.a;
    }

    @Override // defpackage.ijf
    public final boolean b() {
        return this.b;
    }

    @Override // defpackage.ijf
    public final byte[] c() {
        return this.c;
    }

    @Override // defpackage.ijf
    public final lgq d() {
        lgq f;
        if (this.d == null) {
            synchronized (this) {
                if (this.d == null) {
                    if (this.a.isEmpty()) {
                        f = lmc.a;
                    } else {
                        lgl e = lgq.e(((lmc) this.a).c);
                        lgq lgqVar = this.a;
                        int i = ((lmc) lgqVar).c;
                        for (int i2 = 0; i2 < i; i2++) {
                            e.h(((iny) lgqVar.get(i2)).f());
                        }
                        f = e.f();
                    }
                    this.d = f;
                    if (this.d == null) {
                        throw new NullPointerException("packManifests() cannot return null");
                    }
                }
            }
        }
        return this.d;
    }

    public final boolean equals(Object obj) {
        byte[] c;
        if (obj == this) {
            return true;
        }
        if (obj instanceof ijf) {
            ijf ijfVar = (ijf) obj;
            if (hie.T(this.a, ijfVar.a()) && this.b == ijfVar.b()) {
                byte[] bArr = this.c;
                if (ijfVar instanceof ihv) {
                    c = ((ihv) ijfVar).c;
                } else {
                    c = ijfVar.c();
                }
                if (Arrays.equals(bArr, c)) {
                    return true;
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        int i;
        int hashCode = this.a.hashCode() ^ 1000003;
        if (true != this.b) {
            i = 1237;
        } else {
            i = 1231;
        }
        return Arrays.hashCode(this.c) ^ (((hashCode * 1000003) ^ i) * 1000003);
    }

    @Override // defpackage.ijf
    public final String toString() {
        boolean z;
        if (this.e == null) {
            synchronized (this) {
                if (this.e == null) {
                    kzh kzhVar = new kzh("");
                    kzhVar.b("slices", this.a);
                    kzhVar.g("last batch", this.b);
                    if (this.c != null) {
                        z = true;
                    } else {
                        z = false;
                    }
                    kzhVar.g("sync metadata", z);
                    this.e = kzhVar.toString();
                    if (this.e == null) {
                        throw new NullPointerException("toString() cannot return null");
                    }
                }
            }
        }
        return this.e;
    }
}
