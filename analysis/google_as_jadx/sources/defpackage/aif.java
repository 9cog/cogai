package defpackage;

import android.database.Cursor;
import java.util.Arrays;
/* compiled from: PG */
/* renamed from: aif  reason: default package */
/* loaded from: classes.dex */
public final class aif extends aih {
    public int[] a;
    public long[] b;
    public double[] c;
    public String[] d;
    public byte[][] e;
    private Cursor i;

    public aif(ajm ajmVar, String str) {
        super(ajmVar, str);
        this.a = new int[0];
        this.b = new long[0];
        this.c = new double[0];
        this.d = new String[0];
        this.e = new byte[0];
    }

    private final Cursor s() {
        Cursor cursor = this.i;
        if (cursor != null) {
            return cursor;
        }
        wp.e(21, "no row");
        throw new obw();
    }

    private final void t(int i, int i2) {
        int[] iArr = this.a;
        int i3 = i2 + 1;
        if (iArr.length < i3) {
            int[] copyOf = Arrays.copyOf(iArr, i3);
            ogo.d(copyOf, "copyOf(this, newSize)");
            this.a = copyOf;
        }
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i == 4) {
                        byte[][] bArr = this.e;
                        if (bArr.length < i3) {
                            Object[] copyOf2 = Arrays.copyOf(bArr, i3);
                            ogo.d(copyOf2, "copyOf(this, newSize)");
                            this.e = (byte[][]) copyOf2;
                            return;
                        }
                        return;
                    }
                    return;
                }
                String[] strArr = this.d;
                if (strArr.length < i3) {
                    Object[] copyOf3 = Arrays.copyOf(strArr, i3);
                    ogo.d(copyOf3, "copyOf(this, newSize)");
                    this.d = (String[]) copyOf3;
                    return;
                }
                return;
            }
            double[] dArr = this.c;
            if (dArr.length < i3) {
                double[] copyOf4 = Arrays.copyOf(dArr, i3);
                ogo.d(copyOf4, "copyOf(this, newSize)");
                this.c = copyOf4;
                return;
            }
            return;
        }
        long[] jArr = this.b;
        if (jArr.length < i3) {
            long[] copyOf5 = Arrays.copyOf(jArr, i3);
            ogo.d(copyOf5, "copyOf(this, newSize)");
            this.b = copyOf5;
        }
    }

    private final void u() {
        if (this.i == null) {
            this.i = this.f.a(new aie(this));
        }
    }

    private static final void v(Cursor cursor, int i) {
        if (i >= 0 && i < cursor.getColumnCount()) {
            return;
        }
        wp.e(25, "column index out of range");
        throw new obw();
    }

    @Override // defpackage.ajk
    public final double a(int i) {
        p();
        Cursor s = s();
        v(s, i);
        return s.getDouble(i);
    }

    @Override // defpackage.ajk
    public final int b() {
        p();
        u();
        Cursor cursor = this.i;
        if (cursor != null) {
            return cursor.getColumnCount();
        }
        return 0;
    }

    @Override // defpackage.ajk
    public final long c(int i) {
        p();
        Cursor s = s();
        v(s, i);
        return s.getLong(i);
    }

    @Override // defpackage.ajk
    public final String d(int i) {
        p();
        u();
        Cursor cursor = this.i;
        if (cursor != null) {
            v(cursor, i);
            String columnName = cursor.getColumnName(i);
            ogo.d(columnName, "c.getColumnName(index)");
            return columnName;
        }
        throw new IllegalStateException("Required value was null.");
    }

    @Override // defpackage.ajk
    public final String e(int i) {
        p();
        Cursor s = s();
        v(s, i);
        String string = s.getString(i);
        ogo.d(string, "c.getString(index)");
        return string;
    }

    @Override // defpackage.ajk
    public final void f(int i, double d) {
        p();
        t(2, i);
        this.a[i] = 2;
        this.c[i] = d;
    }

    @Override // defpackage.ajk
    public final void g(int i, long j) {
        p();
        t(1, i);
        this.a[i] = 1;
        this.b[i] = j;
    }

    @Override // defpackage.ajk
    public final void h(int i) {
        p();
        t(5, i);
        this.a[i] = 5;
    }

    @Override // defpackage.ajk
    public final void i(int i, String str) {
        ogo.e(str, "value");
        p();
        t(3, i);
        this.a[i] = 3;
        this.d[i] = str;
    }

    @Override // defpackage.ajk
    public final void j() {
        if (!this.h) {
            p();
            this.a = new int[0];
            this.b = new long[0];
            this.c = new double[0];
            this.d = new String[0];
            this.e = new byte[0];
            k();
        }
        r();
    }

    @Override // defpackage.ajk
    public final void k() {
        p();
        Cursor cursor = this.i;
        if (cursor != null) {
            cursor.close();
        }
        this.i = null;
    }

    @Override // defpackage.ajk
    public final boolean l(int i) {
        p();
        Cursor s = s();
        v(s, i);
        return s.isNull(i);
    }

    @Override // defpackage.ajk
    public final boolean m() {
        p();
        u();
        Cursor cursor = this.i;
        if (cursor != null) {
            return cursor.moveToNext();
        }
        throw new IllegalStateException("Required value was null.");
    }

    @Override // defpackage.ajk
    public final byte[] n(int i) {
        p();
        Cursor s = s();
        v(s, i);
        byte[] blob = s.getBlob(i);
        ogo.d(blob, "c.getBlob(index)");
        return blob;
    }

    @Override // defpackage.ajk
    public final void o(byte[] bArr) {
        ogo.e(bArr, "value");
        p();
        t(4, 5);
        this.a[5] = 4;
        this.e[5] = bArr;
    }
}
