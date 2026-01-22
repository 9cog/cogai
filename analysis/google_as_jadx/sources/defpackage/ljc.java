package defpackage;
/* compiled from: PG */
/* renamed from: ljc  reason: default package */
/* loaded from: classes.dex */
public final class ljc {
    boolean a;
    int b = -1;
    int c = -1;
    ljr d;
    ljr e;
    kyz f;

    /* JADX INFO: Access modifiers changed from: package-private */
    public final int a() {
        int i = this.c;
        if (i == -1) {
            return 4;
        }
        return i;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final int b() {
        int i = this.b;
        if (i == -1) {
            return 16;
        }
        return i;
    }

    public final ljr c() {
        return (ljr) hgz.aB(this.d, ljr.STRONG);
    }

    public final ljr d() {
        return (ljr) hgz.aB(this.e, ljr.STRONG);
    }

    public final void e(kyz kyzVar) {
        boolean z;
        kyz kyzVar2 = this.f;
        if (kyzVar2 == null) {
            z = true;
        } else {
            z = false;
        }
        hgz.aq(z, "key equivalence was already set to %s", kyzVar2);
        hgz.at(kyzVar);
        this.f = kyzVar;
        this.a = true;
    }

    public final void f(ljr ljrVar) {
        boolean z;
        ljr ljrVar2 = this.d;
        if (ljrVar2 == null) {
            z = true;
        } else {
            z = false;
        }
        hgz.aq(z, "Key strength was already set to %s", ljrVar2);
        hgz.at(ljrVar);
        this.d = ljrVar;
        if (ljrVar != ljr.STRONG) {
            this.a = true;
        }
    }

    public final String toString() {
        kzh aA = hgz.aA(this);
        int i = this.b;
        if (i != -1) {
            aA.e("initialCapacity", i);
        }
        int i2 = this.c;
        if (i2 != -1) {
            aA.e("concurrencyLevel", i2);
        }
        ljr ljrVar = this.d;
        if (ljrVar != null) {
            aA.b("keyStrength", knj.s(ljrVar.toString()));
        }
        ljr ljrVar2 = this.e;
        if (ljrVar2 != null) {
            aA.b("valueStrength", knj.s(ljrVar2.toString()));
        }
        if (this.f != null) {
            aA.a("keyEquivalence");
        }
        return aA.toString();
    }
}
