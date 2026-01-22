package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import android.util.Base64;
import java.util.Arrays;
/* compiled from: PG */
/* renamed from: hnq  reason: default package */
/* loaded from: classes.dex */
public final class hnq extends hmw implements Comparable {
    public static final Parcelable.Creator CREATOR = new hnr();
    public final String a;
    public final long b;
    public final boolean c;
    public final double d;
    public final String e;
    public final byte[] f;
    public final int g;
    public final int h;
    public final int i;

    public hnq(String str, long j, boolean z, double d, String str2, byte[] bArr, int i, int i2, int i3) {
        this.a = str;
        this.b = j;
        this.c = z;
        this.d = d;
        this.e = str2;
        this.f = bArr;
        this.g = i;
        this.h = i2;
        this.i = i3;
    }

    private static int b(int i, int i2) {
        if (i < i2) {
            return -1;
        }
        if (i != i2) {
            return 1;
        }
        return 0;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void a(StringBuilder sb) {
        sb.append("Flag(");
        sb.append(this.a);
        sb.append(", ");
        int i = this.g;
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i != 4) {
                        if (i == 5) {
                            sb.append("'");
                            byte[] bArr = this.f;
                            grx.n(bArr);
                            sb.append(Base64.encodeToString(bArr, 3));
                            sb.append("'");
                        } else {
                            String str = this.a;
                            throw new AssertionError("Invalid type: " + str + ", " + i);
                        }
                    } else {
                        sb.append("'");
                        String str2 = this.e;
                        grx.n(str2);
                        sb.append(str2);
                        sb.append("'");
                    }
                } else {
                    sb.append(this.d);
                }
            } else {
                sb.append(this.c);
            }
        } else {
            sb.append(this.b);
        }
        sb.append(", ");
        sb.append(this.g);
        sb.append(", ");
        sb.append(this.h);
        sb.append(", ");
        sb.append(this.i);
        sb.append(")");
    }

    /* JADX WARN: Code restructure failed: missing block: B:46:0x008f, code lost:
        if (r6 != false) goto L32;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x009c, code lost:
        if (r6 == 0) goto L34;
     */
    @Override // java.lang.Comparable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final /* bridge */ /* synthetic */ int compareTo(Object obj) {
        hnq hnqVar = (hnq) obj;
        int compareTo = this.a.compareTo(hnqVar.a);
        if (compareTo == 0) {
            int i = this.g;
            int b = b(i, hnqVar.g);
            if (b == 0) {
                b = -1;
                if (i != 1) {
                    if (i != 2) {
                        if (i != 3) {
                            if (i != 4) {
                                if (i == 5) {
                                    byte[] bArr = this.f;
                                    byte[] bArr2 = hnqVar.f;
                                    if (bArr != bArr2) {
                                        if (bArr != null) {
                                            if (bArr2 != null) {
                                                for (int i2 = 0; i2 < Math.min(this.f.length, hnqVar.f.length); i2++) {
                                                    int i3 = this.f[i2] - hnqVar.f[i2];
                                                    if (i3 != 0) {
                                                        return i3;
                                                    }
                                                }
                                                return b(this.f.length, hnqVar.f.length);
                                            }
                                            return 1;
                                        }
                                    }
                                    return 0;
                                }
                                throw new AssertionError(a.ak(i, "Invalid enum value: "));
                            }
                            String str = this.e;
                            String str2 = hnqVar.e;
                            if (str != str2) {
                                if (str != null) {
                                    if (str2 != null) {
                                        return str.compareTo(str2);
                                    }
                                    return 1;
                                }
                            }
                            return 0;
                        }
                        return Double.compare(this.d, hnqVar.d);
                    }
                    boolean z = this.c;
                    if (z != hnqVar.c) {
                    }
                    return 0;
                }
                int i4 = (this.b > hnqVar.b ? 1 : (this.b == hnqVar.b ? 0 : -1));
                if (i4 >= 0) {
                }
            }
            return b;
        }
        return compareTo;
    }

    public final boolean equals(Object obj) {
        int i;
        if (obj instanceof hnq) {
            hnq hnqVar = (hnq) obj;
            if (a.m(this.a, hnqVar.a) && (i = this.g) == hnqVar.g && this.h == hnqVar.h && this.i == hnqVar.i) {
                if (i != 1) {
                    if (i != 2) {
                        if (i != 3) {
                            if (i != 4) {
                                if (i == 5) {
                                    return Arrays.equals(this.f, hnqVar.f);
                                }
                                throw new AssertionError(a.ak(i, "Invalid enum value: "));
                            }
                            return a.m(this.e, hnqVar.e);
                        } else if (this.d != hnqVar.d) {
                            return false;
                        } else {
                            return true;
                        }
                    } else if (this.c != hnqVar.c) {
                        return false;
                    } else {
                        return true;
                    }
                } else if (this.b == hnqVar.b) {
                    return true;
                }
            }
        }
        return false;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        a(sb);
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int c = hnd.c(parcel);
        String str = this.a;
        if (!hnr.b(str)) {
            hnd.p(parcel, 2, str);
        }
        long j = this.b;
        if (j != 0) {
            hnd.i(parcel, 3, j);
        }
        if (this.c) {
            hnd.f(parcel, 4, true);
        }
        double d = this.d;
        if (d != 0.0d) {
            hnd.g(parcel, 5, 8);
            parcel.writeDouble(d);
        }
        String str2 = this.e;
        if (!hnr.b(str2)) {
            hnd.p(parcel, 6, str2);
        }
        byte[] bArr = this.f;
        if (!hnr.b(bArr)) {
            hnd.k(parcel, 7, bArr);
        }
        int i2 = this.g;
        if (!hnr.a(i2)) {
            hnd.h(parcel, 8, i2);
        }
        int i3 = this.h;
        if (!hnr.a(i3)) {
            hnd.h(parcel, 9, i3);
        }
        int i4 = this.i;
        if (!hnr.a(i4)) {
            hnd.h(parcel, 10, i4);
        }
        hnd.e(parcel, c);
    }
}
