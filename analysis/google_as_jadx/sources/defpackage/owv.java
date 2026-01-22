package defpackage;
/* compiled from: PG */
/* renamed from: owv  reason: default package */
/* loaded from: classes.dex */
public final class owv {
    public int a;
    public final int[] b = new int[10];

    public final int a(int i) {
        return this.b[i];
    }

    public final int b() {
        if ((this.a & 2) != 0) {
            return this.b[1];
        }
        return -1;
    }

    public final int c() {
        if ((this.a & 128) != 0) {
            return this.b[7];
        }
        return 65535;
    }

    public final int d() {
        if ((this.a & 16) != 0) {
            return this.b[4];
        }
        return Integer.MAX_VALUE;
    }

    public final void e(owv owvVar) {
        ogo.e(owvVar, "other");
        for (int i = 0; i < 10; i++) {
            if (owvVar.f(i)) {
                g(i, owvVar.a(i));
            }
        }
    }

    public final boolean f(int i) {
        if ((this.a & (1 << i)) != 0) {
            return true;
        }
        return false;
    }

    public final void g(int i, int i2) {
        if (i >= 0 && i < 10) {
            this.a = (1 << i) | this.a;
            this.b[i] = i2;
        }
    }
}
