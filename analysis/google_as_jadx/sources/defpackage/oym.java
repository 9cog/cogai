package defpackage;

import java.io.EOFException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.lang.reflect.Field;
import java.util.Arrays;
/* compiled from: PG */
/* renamed from: oym  reason: default package */
/* loaded from: classes.dex */
public class oym implements Serializable, Comparable {
    public static final oym a = new oym(new byte[0]);
    private static final long serialVersionUID = 1;
    public final byte[] b;
    public transient int c;
    public transient String d;

    public oym(byte[] bArr) {
        ogo.e(bArr, "data");
        this.b = bArr;
    }

    public static final oym f(byte... bArr) {
        ogo.e(bArr, "data");
        byte[] copyOf = Arrays.copyOf(bArr, bArr.length);
        ogo.d(copyOf, "copyOf(...)");
        return new oym(copyOf);
    }

    private final void readObject(ObjectInputStream objectInputStream) {
        int readInt = objectInputStream.readInt();
        ogo.e(objectInputStream, "<this>");
        if (readInt >= 0) {
            byte[] bArr = new byte[readInt];
            int i = 0;
            while (i < readInt) {
                int read = objectInputStream.read(bArr, i, readInt - i);
                if (read != -1) {
                    i += read;
                } else {
                    throw new EOFException();
                }
            }
            oym oymVar = new oym(bArr);
            Field declaredField = oym.class.getDeclaredField("b");
            declaredField.setAccessible(true);
            declaredField.set(this, oymVar.b);
            return;
        }
        throw new IllegalArgumentException(a.ak(readInt, "byteCount < 0: "));
    }

    private final void writeObject(ObjectOutputStream objectOutputStream) {
        objectOutputStream.writeInt(this.b.length);
        objectOutputStream.write(this.b);
    }

    public byte a(int i) {
        return this.b[i];
    }

    public int b() {
        return this.b.length;
    }

    public final String c() {
        byte[] bArr = oyd.a;
        byte[] bArr2 = this.b;
        ogo.e(bArr2, "<this>");
        ogo.e(bArr, "map");
        int length = bArr2.length;
        int i = length + 2;
        int i2 = length - (length % 3);
        byte[] bArr3 = new byte[(i / 3) * 4];
        int i3 = 0;
        int i4 = 0;
        while (i3 < i2) {
            int i5 = i4 + 3;
            byte b = bArr2[i3];
            int i6 = i3 + 2;
            byte b2 = bArr2[i3 + 1];
            i3 += 3;
            byte b3 = bArr2[i6];
            bArr3[i4] = bArr[(b & 255) >> 2];
            bArr3[i4 + 1] = bArr[((b & 3) << 4) | ((b2 & 255) >> 4)];
            bArr3[i4 + 2] = bArr[((b2 & 15) << 2) | ((b3 & 255) >> 6)];
            i4 += 4;
            bArr3[i5] = bArr[b3 & 63];
        }
        int length2 = bArr2.length - i2;
        if (length2 != 1) {
            if (length2 == 2) {
                int i7 = i3 + 1;
                byte b4 = bArr2[i3];
                byte b5 = bArr2[i7];
                bArr3[i4] = bArr[(b4 & 255) >> 2];
                bArr3[i4 + 1] = bArr[((b4 & 3) << 4) | ((b5 & 255) >> 4)];
                bArr3[i4 + 2] = bArr[(b5 & 15) << 2];
                bArr3[i4 + 3] = 61;
            }
        } else {
            byte b6 = bArr2[i3];
            bArr3[i4] = bArr[(b6 & 255) >> 2];
            bArr3[i4 + 1] = bArr[(b6 & 3) << 4];
            bArr3[i4 + 2] = 61;
            bArr3[i4 + 3] = 61;
        }
        return obr.bo(bArr3);
    }

    @Override // java.lang.Comparable
    public final /* bridge */ /* synthetic */ int compareTo(Object obj) {
        oym oymVar = (oym) obj;
        ogo.e(oymVar, "other");
        int b = b();
        int b2 = oymVar.b();
        int min = Math.min(b, b2);
        int i = 0;
        while (true) {
            if (i < min) {
                int a2 = a(i) & 255;
                int a3 = oymVar.a(i) & 255;
                if (a2 == a3) {
                    i++;
                } else if (a2 < a3) {
                    return -1;
                }
            } else if (b == b2) {
                return 0;
            } else {
                if (b < b2) {
                    return -1;
                }
            }
        }
        return 1;
    }

    public String d() {
        byte[] bArr = this.b;
        int length = bArr.length;
        char[] cArr = new char[length + length];
        int i = 0;
        for (byte b : bArr) {
            cArr[i] = ozm.a[(b >> 4) & 15];
            cArr[i + 1] = ozm.a[b & 15];
            i += 2;
        }
        return new String(cArr);
    }

    public final String e() {
        String str = this.d;
        if (str == null) {
            String bo = obr.bo(j());
            this.d = bo;
            return bo;
        }
        return str;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof oym) {
            oym oymVar = (oym) obj;
            int b = oymVar.b();
            byte[] bArr = this.b;
            int length = bArr.length;
            if (b == length && oymVar.h(0, bArr, 0, length)) {
                return true;
            }
        }
        return false;
    }

    public oym g() {
        int i = 0;
        while (true) {
            byte[] bArr = this.b;
            int length = bArr.length;
            if (i < length) {
                int i2 = i + 1;
                byte b = bArr[i];
                if (b >= 65 && b <= 90) {
                    byte[] copyOf = Arrays.copyOf(bArr, length);
                    ogo.d(copyOf, "copyOf(...)");
                    copyOf[i] = (byte) (b + 32);
                    while (i2 < copyOf.length) {
                        int i3 = i2 + 1;
                        byte b2 = copyOf[i2];
                        if (b2 >= 65 && b2 <= 90) {
                            copyOf[i2] = (byte) (b2 + 32);
                        }
                        i2 = i3;
                    }
                    return new oym(copyOf);
                }
                i = i2;
            } else {
                return this;
            }
        }
    }

    public boolean h(int i, byte[] bArr, int i2, int i3) {
        ogo.e(bArr, "other");
        if (i >= 0) {
            byte[] bArr2 = this.b;
            if (i <= bArr2.length - i3 && i2 >= 0 && i2 <= bArr.length - i3 && nxl.w(bArr2, i, bArr, i2, i3)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public int hashCode() {
        int i = this.c;
        if (i != 0) {
            return i;
        }
        int hashCode = Arrays.hashCode(this.b);
        this.c = hashCode;
        return hashCode;
    }

    public final boolean i(oym oymVar) {
        ogo.e(oymVar, "prefix");
        return l(oymVar, oymVar.b());
    }

    public byte[] j() {
        return this.b;
    }

    public byte[] k() {
        byte[] bArr = this.b;
        byte[] copyOf = Arrays.copyOf(bArr, bArr.length);
        ogo.d(copyOf, "copyOf(...)");
        return copyOf;
    }

    public boolean l(oym oymVar, int i) {
        ogo.e(oymVar, "other");
        return oymVar.h(0, this.b, 0, i);
    }

    public void m(oyj oyjVar, int i) {
        char[] cArr = ozm.a;
        oyjVar.G(this.b, 0, i);
    }

    /* JADX WARN: Code restructure failed: missing block: B:104:0x010f, code lost:
        if (r5 != 64) goto L18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:109:0x011a, code lost:
        if (r5 != 64) goto L18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:112:0x0120, code lost:
        if (r5 != 64) goto L18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:117:0x012e, code lost:
        if (r5 != 64) goto L18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:119:0x0132, code lost:
        if (r5 != 64) goto L18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:121:0x0136, code lost:
        if (r5 != 64) goto L18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:123:0x013a, code lost:
        if (r5 != 64) goto L18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:166:0x004f, code lost:
        continue;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x0063, code lost:
        if (r5 != 64) goto L18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x0075, code lost:
        if (r5 != 64) goto L18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x0086, code lost:
        if (r9 < 65536) goto L70;
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x0088, code lost:
        r14 = 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x008b, code lost:
        r14 = 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x008e, code lost:
        if (r5 != 64) goto L18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x009c, code lost:
        if (r5 != 64) goto L18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:72:0x00bb, code lost:
        if (r5 != 64) goto L18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:77:0x00c5, code lost:
        if (r5 != 64) goto L18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:84:0x00d2, code lost:
        if (r3 < 65536) goto L70;
     */
    /* JADX WARN: Code restructure failed: missing block: B:86:0x00d5, code lost:
        if (r5 != 64) goto L18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:88:0x00d8, code lost:
        if (r5 != 64) goto L18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:94:0x00e3, code lost:
        if (r5 != 64) goto L18;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public String toString() {
        int i;
        int i2;
        byte[] bArr = this.b;
        int length = bArr.length;
        if (length == 0) {
            return "[size=0]";
        }
        char[] cArr = ozm.a;
        int i3 = 0;
        int i4 = 0;
        int i5 = 0;
        loop0: while (true) {
            if (i3 >= length) {
                break;
            }
            byte b = bArr[i3];
            if (b >= 0) {
                i = i4 + 1;
                if (i4 == 64) {
                    break;
                } else if (b != 10 && b != 13 && (b < 32 || b >= Byte.MAX_VALUE)) {
                    break;
                } else {
                    i5++;
                    i3++;
                    while (i3 < length) {
                        byte b2 = bArr[i3];
                        if (b2 >= 0) {
                            i3++;
                            int i6 = i + 1;
                            if (i != 64) {
                                if (b2 != 10 && b2 != 13 && (b2 < 32 || b2 >= Byte.MAX_VALUE)) {
                                    break loop0;
                                }
                                i5++;
                                i = i6;
                            } else {
                                break loop0;
                            }
                        }
                    }
                    continue;
                    i4 = i;
                }
            } else {
                if ((b >> 5) == -2) {
                    int i7 = i3 + 1;
                    if (length > i7) {
                        byte b3 = bArr[i7];
                        if ((b3 & 192) == 128) {
                            int i8 = (b << 6) ^ (b3 ^ 3968);
                            if (i8 >= 128) {
                                i = i4 + 1;
                                if (i4 != 64) {
                                    if (i8 < 160 || i8 == 65533) {
                                        break;
                                    }
                                    i3 += 2;
                                } else {
                                    break;
                                }
                            }
                        }
                    }
                } else if ((b >> 4) == -2) {
                    int i9 = i3 + 2;
                    if (length > i9) {
                        byte b4 = bArr[i3 + 1];
                        if ((b4 & 192) == 128) {
                            byte b5 = bArr[i9];
                            if ((b5 & 192) == 128) {
                                int i10 = ((b5 ^ (-123008)) ^ (b4 << 6)) ^ (b << 12);
                                if (i10 >= 2048) {
                                    if (i10 < 55296 || i10 >= 57344) {
                                        i = i4 + 1;
                                        if (i4 == 64) {
                                            break;
                                        } else if (i10 == 65533) {
                                            break;
                                        } else {
                                            i3 += 3;
                                        }
                                    }
                                }
                            }
                        }
                    }
                } else if ((b >> 3) == -2) {
                    int i11 = i3 + 3;
                    if (length > i11) {
                        byte b6 = bArr[i3 + 1];
                        if ((b6 & 192) == 128) {
                            byte b7 = bArr[i3 + 2];
                            if ((b7 & 192) == 128) {
                                byte b8 = bArr[i11];
                                if ((b8 & 192) == 128) {
                                    int i12 = (((b8 ^ 3678080) ^ (b7 << 6)) ^ (b6 << 12)) ^ (b << 18);
                                    if (i12 <= 1114111) {
                                        if (i12 < 55296 || i12 >= 57344) {
                                            if (i12 >= 65536) {
                                                i = i4 + 1;
                                                if (i4 == 64) {
                                                    break;
                                                }
                                                i5 += 2;
                                                i3 += 4;
                                                i4 = i;
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
                i5 += i2;
                i4 = i;
            }
        }
        i5 = -1;
        if (i5 == -1) {
            byte[] bArr2 = this.b;
            int length2 = bArr2.length;
            if (length2 <= 64) {
                return "[hex=" + d() + "]";
            }
            return "[size=" + length2 + " hex=" + new oym(obr.be(bArr2, 64)).d() + "…]";
        }
        String e = e();
        String substring = e.substring(0, i5);
        ogo.d(substring, "substring(...)");
        String M = ogy.M(ogy.M(ogy.M(substring, "\\", "\\\\"), "\n", "\\n"), "\r", "\\r");
        if (i5 < e.length()) {
            return "[size=" + this.b.length + " text=" + M + "…]";
        }
        return a.am(M, "[text=", "]");
    }
}
