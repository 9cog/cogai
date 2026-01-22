package defpackage;
/* compiled from: PG */
/* renamed from: iuw  reason: default package */
/* loaded from: classes.dex */
final class iuw {
    private final int a;
    private final int b;

    public iuw(int i, int i2) {
        boolean z;
        if ((i & 16383) == 0) {
            z = true;
        } else {
            z = false;
        }
        hgz.ah(z, "%s expected to have the %s least significant bits equal to 0", i, 14);
        int i3 = i + 16383;
        hgz.ah(i3 <= i2, "%s expected to be at least %s", i2, i3);
        this.a = i;
        this.b = i2;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static imf b(int i) {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4 = true;
        if ((i & 8) > 0) {
            z = true;
        } else {
            z = false;
        }
        ime e = imf.e();
        e.e(z);
        if ((i & 16) > 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        e.c(z2);
        if ((i & 32) > 0) {
            z3 = true;
        } else {
            z3 = false;
        }
        e.d(z3);
        if ((i & 64) <= 0) {
            z4 = false;
        }
        e.b(z4);
        return e.a();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static boolean c(int i) {
        if ((i & 3) == 0) {
            return true;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final int a(imf imfVar, int i) {
        ikt iktVar = (ikt) imfVar;
        boolean z = iktVar.a;
        int i2 = this.a;
        int i3 = i | i2;
        if (z) {
            i3 |= 8;
        }
        if (iktVar.b) {
            i3 |= 16;
        }
        if (iktVar.c) {
            i3 |= 32;
        }
        if (iktVar.d) {
            i3 |= 64;
        }
        if (i3 >= i2 && i3 <= this.b) {
            return i3;
        }
        throw new laj(String.format("Invalid job ID: %d. The valid range is between %d and %d", Integer.valueOf(i3), Integer.valueOf(this.a), Integer.valueOf(this.b)));
    }
}
