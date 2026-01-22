package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import android.util.Base64;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
/* compiled from: PG */
/* renamed from: hnn  reason: default package */
/* loaded from: classes.dex */
public final class hnn extends hmw {
    public static final Parcelable.Creator CREATOR = new hno();
    public final String a;
    public final byte[] b;
    public final byte[][] c;
    public final byte[][] d;
    public final byte[][] e;
    public final byte[][] f;
    public final int[] g;
    public final byte[][] h;
    public final int[] i;
    public final byte[][] j;

    public hnn(String str, byte[] bArr, byte[][] bArr2, byte[][] bArr3, byte[][] bArr4, byte[][] bArr5, int[] iArr, byte[][] bArr6, int[] iArr2, byte[][] bArr7) {
        this.a = str;
        this.b = bArr;
        this.c = bArr2;
        this.d = bArr3;
        this.e = bArr4;
        this.f = bArr5;
        this.g = iArr;
        this.h = bArr6;
        this.i = iArr2;
        this.j = bArr7;
    }

    private static List a(int[] iArr) {
        if (iArr == null) {
            return Collections.emptyList();
        }
        ArrayList arrayList = new ArrayList(iArr.length >> 1);
        for (int i = 0; i < iArr.length; i += 2) {
            arrayList.add(new hnw(iArr[i], iArr[i + 1]));
        }
        Collections.sort(arrayList);
        return arrayList;
    }

    private final Set b() {
        ArrayList arrayList = new ArrayList();
        byte[][] bArr = this.h;
        if (bArr != null) {
            Collections.addAll(arrayList, bArr);
        }
        byte[] bArr2 = this.b;
        if (bArr2 != null) {
            arrayList.add(bArr2);
        }
        return d((byte[][]) arrayList.toArray(new byte[0]));
    }

    private static Set c(int[] iArr) {
        int length;
        if (iArr != null && (length = iArr.length) != 0) {
            HashSet t = hie.t(length);
            for (int i : iArr) {
                t.add(Integer.valueOf(i));
            }
            return t;
        }
        return Collections.emptySet();
    }

    private static Set d(byte[][] bArr) {
        int length;
        if (bArr != null && (length = bArr.length) != 0) {
            HashSet t = hie.t(length);
            for (byte[] bArr2 : bArr) {
                grx.n(bArr2);
                t.add(Base64.encodeToString(bArr2, 3));
            }
            return t;
        }
        return Collections.emptySet();
    }

    private static void e(StringBuilder sb, String str, byte[][] bArr) {
        sb.append(str);
        sb.append("=");
        if (bArr == null) {
            sb.append("null");
            return;
        }
        sb.append("(");
        boolean z = true;
        int i = 0;
        while (i < bArr.length) {
            byte[] bArr2 = bArr[i];
            if (!z) {
                sb.append(", ");
            }
            sb.append("'");
            grx.n(bArr2);
            sb.append(Base64.encodeToString(bArr2, 3));
            sb.append("'");
            i++;
            z = false;
        }
        sb.append(")");
    }

    public final boolean equals(Object obj) {
        if (obj instanceof hnn) {
            hnn hnnVar = (hnn) obj;
            if (a.m(this.a, hnnVar.a) && a.m(b(), hnnVar.b()) && a.m(d(this.c), d(hnnVar.c)) && a.m(d(this.d), d(hnnVar.d)) && a.m(d(this.e), d(hnnVar.e)) && a.m(d(this.f), d(hnnVar.f)) && a.m(c(this.g), c(hnnVar.g)) && a.m(a(this.i), a(hnnVar.i)) && a.m(d(this.j), d(hnnVar.j))) {
                return true;
            }
        }
        return false;
    }

    public final String toString() {
        String am;
        StringBuilder sb = new StringBuilder("ExperimentTokens");
        sb.append("(");
        String str = this.a;
        if (str == null) {
            am = "null";
        } else {
            am = a.am(str, "'", "'");
        }
        sb.append(am);
        byte[] bArr = this.b;
        sb.append(", direct==");
        if (bArr == null) {
            sb.append("null");
        } else {
            sb.append("'");
            sb.append(Base64.encodeToString(bArr, 3));
            sb.append("'");
        }
        sb.append(", ");
        e(sb, "GAIA=", this.c);
        sb.append(", ");
        e(sb, "PSEUDO=", this.d);
        sb.append(", ");
        e(sb, "ALWAYS=", this.e);
        sb.append(", ");
        e(sb, "OTHER=", this.f);
        sb.append(", weak=");
        sb.append(Arrays.toString(this.g));
        sb.append(", ");
        e(sb, "directs=", this.h);
        sb.append(", genDims=");
        sb.append(Arrays.toString(a(this.i).toArray()));
        sb.append(", ");
        e(sb, "external=", this.j);
        sb.append(")");
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int c = hnd.c(parcel);
        hnd.p(parcel, 2, this.a);
        hnd.k(parcel, 3, this.b);
        hnd.l(parcel, 4, this.c);
        hnd.l(parcel, 5, this.d);
        hnd.l(parcel, 6, this.e);
        hnd.l(parcel, 7, this.f);
        hnd.n(parcel, 8, this.g);
        hnd.l(parcel, 9, this.h);
        hnd.n(parcel, 10, this.i);
        hnd.l(parcel, 11, this.j);
        hnd.e(parcel, c);
    }
}
