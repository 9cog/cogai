package defpackage;

import j$.util.Objects;
import java.util.Arrays;
/* compiled from: PG */
/* renamed from: lhx  reason: default package */
/* loaded from: classes.dex */
public class lhx extends lgf {
    Object[] d;
    private int e;

    public lhx() {
        super(4);
    }

    @Override // defpackage.lgg
    /* renamed from: g */
    public lhz f() {
        lhz F;
        int i = this.b;
        if (i != 0) {
            if (i != 1) {
                if (this.d != null && lhz.C(i) == this.d.length) {
                    int i2 = this.b;
                    Object[] objArr = this.a;
                    if (lhz.O(i2, objArr.length)) {
                        objArr = Arrays.copyOf(objArr, i2);
                    }
                    int i3 = this.e;
                    Object[] objArr2 = this.d;
                    F = new lmi(objArr, i3, objArr2, objArr2.length - 1, this.b);
                } else {
                    F = lhz.F(this.b, this.a);
                    this.b = F.size();
                }
                this.c = true;
                this.d = null;
                return F;
            }
            return new lmy(Objects.requireNonNull(this.a[0]));
        }
        return lmi.a;
    }

    public final void h(Object... objArr) {
        if (this.d != null) {
            for (Object obj : objArr) {
                c(obj);
            }
            return;
        }
        a(objArr, objArr.length);
    }

    public final void i(Iterable iterable) {
        hgz.at(iterable);
        if (this.d != null) {
            for (Object obj : iterable) {
                c(obj);
            }
            return;
        }
        super.d(iterable);
    }

    @Override // defpackage.lgf, defpackage.lgg
    /* renamed from: j */
    public final void c(Object obj) {
        hgz.at(obj);
        if (this.d != null) {
            int C = lhz.C(this.b);
            Object[] objArr = this.d;
            if (C <= objArr.length) {
                Objects.requireNonNull(objArr);
                int length = this.d.length - 1;
                int hashCode = obj.hashCode();
                int E = hgz.E(hashCode);
                while (true) {
                    int i = E & length;
                    Object[] objArr2 = this.d;
                    Object obj2 = objArr2[i];
                    if (obj2 == null) {
                        objArr2[i] = obj;
                        this.e += hashCode;
                        super.b(obj);
                        return;
                    } else if (obj2.equals(obj)) {
                        return;
                    } else {
                        E = i + 1;
                    }
                }
            }
        }
        this.d = null;
        super.b(obj);
    }

    public final void k(lhx lhxVar) {
        if (this.d != null) {
            for (int i = 0; i < lhxVar.b; i++) {
                c(Objects.requireNonNull(lhxVar.a[i]));
            }
            return;
        }
        a(lhxVar.a, lhxVar.b);
    }

    public lhx(int i) {
        super(i);
        this.d = new Object[lhz.C(i)];
    }
}
