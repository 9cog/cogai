package defpackage;

import java.util.Arrays;
/* compiled from: PG */
/* renamed from: ihx  reason: default package */
/* loaded from: classes.dex */
final class ihx extends ikn {
    private final lgq b;
    private final lgq c;
    private final lgq d;
    private final lgq e;
    private final boolean f;
    private final boolean g;
    private final byte[] h;
    private volatile transient String i;

    public ihx(lgq lgqVar, lgq lgqVar2, lgq lgqVar3, lgq lgqVar4, boolean z, boolean z2, byte[] bArr) {
        if (lgqVar != null) {
            this.b = lgqVar;
            if (lgqVar2 != null) {
                this.c = lgqVar2;
                if (lgqVar3 != null) {
                    this.d = lgqVar3;
                    if (lgqVar4 != null) {
                        this.e = lgqVar4;
                        this.f = z;
                        this.g = z2;
                        this.h = bArr;
                        return;
                    }
                    throw new NullPointerException("Null removed");
                }
                throw new NullPointerException("Null added");
            }
            throw new NullPointerException("Null newSelection");
        }
        throw new NullPointerException("Null oldSelection");
    }

    @Override // defpackage.ikn
    public final lgq a() {
        return this.d;
    }

    @Override // defpackage.ikn
    public final lgq b() {
        return this.c;
    }

    @Override // defpackage.ikn
    public final lgq c() {
        return this.b;
    }

    @Override // defpackage.ikn
    public final lgq d() {
        return this.e;
    }

    @Override // defpackage.ikn
    public final boolean e() {
        return this.f;
    }

    public final boolean equals(Object obj) {
        byte[] g;
        if (obj == this) {
            return true;
        }
        if (obj instanceof ikn) {
            ikn iknVar = (ikn) obj;
            if (hie.T(this.b, iknVar.c()) && hie.T(this.c, iknVar.b()) && hie.T(this.d, iknVar.a()) && hie.T(this.e, iknVar.d()) && this.f == iknVar.e() && this.g == iknVar.f()) {
                byte[] bArr = this.h;
                if (iknVar instanceof ihx) {
                    g = ((ihx) iknVar).h;
                } else {
                    g = iknVar.g();
                }
                if (Arrays.equals(bArr, g)) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // defpackage.ikn
    public final boolean f() {
        return this.g;
    }

    @Override // defpackage.ikn
    public final byte[] g() {
        return this.h;
    }

    public final int hashCode() {
        int i;
        int hashCode = ((((((this.b.hashCode() ^ 1000003) * 1000003) ^ this.c.hashCode()) * 1000003) ^ this.d.hashCode()) * 1000003) ^ this.e.hashCode();
        int i2 = 1237;
        if (true != this.f) {
            i = 1237;
        } else {
            i = 1231;
        }
        int i3 = ((hashCode * 1000003) ^ i) * 1000003;
        if (true == this.g) {
            i2 = 1231;
        }
        return Arrays.hashCode(this.h) ^ ((i3 ^ i2) * 1000003);
    }

    @Override // defpackage.ikn
    public final String toString() {
        boolean z;
        if (this.i == null) {
            synchronized (this) {
                if (this.i == null) {
                    kzh kzhVar = new kzh("");
                    kzhVar.b("old", this.b);
                    kzhVar.b("new", this.c);
                    if (this.h != null) {
                        z = true;
                    } else {
                        z = false;
                    }
                    kzhVar.g("metadata", z);
                    kzhVar.g("last batch", this.g);
                    this.i = kzhVar.toString();
                    if (this.i == null) {
                        throw new NullPointerException("toString() cannot return null");
                    }
                }
            }
        }
        return this.i;
    }
}
