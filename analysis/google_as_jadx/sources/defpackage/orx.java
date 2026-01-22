package defpackage;
/* compiled from: PG */
/* renamed from: orx  reason: default package */
/* loaded from: classes.dex */
public class orx {
    private final oja a = new oja(0, ojd.a);
    public ory[] b;

    private final void h(int i, int i2) {
        ory[] oryVarArr = this.b;
        ogo.b(oryVarArr);
        ory oryVar = oryVarArr[i2];
        ogo.b(oryVar);
        ory oryVar2 = oryVarArr[i];
        ogo.b(oryVar2);
        oryVarArr[i] = oryVar;
        oryVarArr[i2] = oryVar2;
        oryVar.e(i);
        oryVar2.e(i2);
    }

    public final int a() {
        return this.a.b;
    }

    public final ory b() {
        ory[] oryVarArr = this.b;
        if (oryVarArr != null) {
            return oryVarArr[0];
        }
        return null;
    }

    public final ory c() {
        ory b;
        synchronized (this) {
            b = b();
        }
        return b;
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x0063, code lost:
        if (((java.lang.Comparable) r5).compareTo(r6) < 0) goto L15;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final ory d(int i) {
        boolean z = okk.a;
        ory[] oryVarArr = this.b;
        ogo.b(oryVarArr);
        e(a() - 1);
        if (i < a()) {
            h(i, a());
            int i2 = i - 1;
            if (i > 0) {
                int i3 = i2 / 2;
                ory oryVar = oryVarArr[i];
                ogo.b(oryVar);
                ory oryVar2 = oryVarArr[i3];
                ogo.b(oryVar2);
                if (((Comparable) oryVar).compareTo(oryVar2) < 0) {
                    h(i, i3);
                    f(i3);
                }
            }
            while (true) {
                int i4 = i + i;
                int i5 = i4 + 1;
                if (i5 >= a()) {
                    break;
                }
                ory[] oryVarArr2 = this.b;
                ogo.b(oryVarArr2);
                int i6 = i4 + 2;
                if (i6 < a()) {
                    ory oryVar3 = oryVarArr2[i6];
                    ogo.b(oryVar3);
                    ory oryVar4 = oryVarArr2[i5];
                    ogo.b(oryVar4);
                }
                i6 = i5;
                ory oryVar5 = oryVarArr2[i];
                ogo.b(oryVar5);
                ory oryVar6 = oryVarArr2[i6];
                ogo.b(oryVar6);
                if (((Comparable) oryVar5).compareTo(oryVar6) <= 0) {
                    break;
                }
                h(i, i6);
                i = i6;
            }
        }
        ory oryVar7 = oryVarArr[a()];
        ogo.b(oryVar7);
        oryVar7.d(null);
        oryVar7.e(-1);
        oryVarArr[a()] = null;
        return oryVar7;
    }

    public final void e(int i) {
        this.a.b = i;
    }

    public final void f(int i) {
        while (i > 0) {
            ory[] oryVarArr = this.b;
            ogo.b(oryVarArr);
            int i2 = (i - 1) >> 1;
            ory oryVar = oryVarArr[i2];
            ogo.b(oryVar);
            ory oryVar2 = oryVarArr[i];
            ogo.b(oryVar2);
            if (((Comparable) oryVar).compareTo(oryVar2) > 0) {
                h(i, i2);
                i = i2;
            } else {
                return;
            }
        }
    }

    public final boolean g() {
        if (a() == 0) {
            return true;
        }
        return false;
    }
}
