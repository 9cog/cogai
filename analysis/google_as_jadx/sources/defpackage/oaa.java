package defpackage;

import java.util.Arrays;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PG */
/* renamed from: oaa  reason: default package */
/* loaded from: classes.dex */
public final class oaa {
    public final oyj a;
    nzy[] b;
    int c;
    public int d;
    private int e;

    public oaa(oyj oyjVar) {
        nzy[] nzyVarArr = new nzy[8];
        this.b = nzyVarArr;
        this.d = nzyVarArr.length - 1;
        this.a = oyjVar;
    }

    public final void a(nzy nzyVar) {
        int i;
        int i2 = nzyVar.h;
        if (i2 > 4096) {
            Arrays.fill(this.b, (Object) null);
            this.d = this.b.length - 1;
            this.c = 0;
            this.e = 0;
            return;
        }
        int i3 = (this.e + i2) - 4096;
        if (i3 > 0) {
            int length = this.b.length - 1;
            int i4 = 0;
            while (true) {
                i = this.d;
                if (length < i || i3 <= 0) {
                    break;
                }
                int i5 = this.b[length].h;
                i3 -= i5;
                this.e -= i5;
                this.c--;
                i4++;
                length--;
            }
            nzy[] nzyVarArr = this.b;
            int i6 = i + 1;
            System.arraycopy(nzyVarArr, i6, nzyVarArr, i6 + i4, this.c);
            this.d += i4;
        }
        int i7 = this.c + 1;
        nzy[] nzyVarArr2 = this.b;
        int length2 = nzyVarArr2.length;
        if (i7 > length2) {
            nzy[] nzyVarArr3 = new nzy[length2 + length2];
            System.arraycopy(nzyVarArr2, 0, nzyVarArr3, length2, length2);
            this.d = this.b.length - 1;
            this.b = nzyVarArr3;
        }
        int i8 = this.d;
        this.d = i8 - 1;
        this.b[i8] = nzyVar;
        this.c++;
        this.e += i2;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void b(oym oymVar) {
        c(oymVar.b(), 127, 0);
        this.a.E(oymVar);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void c(int i, int i2, int i3) {
        if (i < i2) {
            this.a.I(i | i3);
            return;
        }
        this.a.I(i3 | i2);
        int i4 = i - i2;
        while (i4 >= 128) {
            this.a.I(128 | (i4 & 127));
            i4 >>>= 7;
        }
        this.a.I(i4);
    }
}
