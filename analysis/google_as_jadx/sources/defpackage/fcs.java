package defpackage;

import java.util.Arrays;
/* compiled from: PG */
/* renamed from: fcs  reason: default package */
/* loaded from: classes.dex */
public final class fcs {
    public int a;
    public int b;
    public int c;
    public long d;
    public byte[] e;

    public fcs() {
        this(0, 0L, null, 31);
    }

    public final boolean equals(Object obj) {
        Class<?> cls;
        if (this == obj) {
            return true;
        }
        Class<?> cls2 = getClass();
        if (obj != null) {
            cls = obj.getClass();
        } else {
            cls = null;
        }
        if (!ogo.i(cls2, cls)) {
            return false;
        }
        ogo.c(obj, "null cannot be cast to non-null type com.google.android.apps.miphone.aiai.echo.persistence.EchoEventEntity");
        fcs fcsVar = (fcs) obj;
        if (this.a == fcsVar.a && this.b == fcsVar.b && this.c == fcsVar.c && this.d == fcsVar.d && Arrays.equals(this.e, fcsVar.e)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int i = (((this.a * 31) + this.b) * 31) + this.c;
        return (((i * 31) + a.l(this.d)) * 31) + Arrays.hashCode(this.e);
    }

    public final String toString() {
        int i = this.a;
        int i2 = this.b;
        int i3 = this.c;
        long j = this.d;
        String arrays = Arrays.toString(this.e);
        return "EchoEventEntity(id=" + i + ", entityType=" + i2 + ", entityVersion=" + i3 + ", triggerTime=" + j + ", blob=" + arrays + ")";
    }

    public fcs(int i, int i2, int i3, long j, byte[] bArr) {
        ogo.e(bArr, "blob");
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = j;
        this.e = bArr;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* synthetic */ fcs(int i, long j, byte[] bArr, int i2) {
        this(0, r14 != 0 ? 0 : i, 0, r13 != 0 ? 0L : j, r8);
        byte[] bArr2 = (i2 & 16) != 0 ? new byte[0] : bArr;
        int i3 = i2 & 8;
        int i4 = i2 & 2;
    }
}
