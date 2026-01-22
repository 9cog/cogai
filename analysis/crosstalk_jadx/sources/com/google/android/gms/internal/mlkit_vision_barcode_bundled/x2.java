package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

import java.util.AbstractMap;
import java.util.Iterator;
import java.util.Map;
/* loaded from: classes.dex */
final class x2 {

    /* renamed from: d  reason: collision with root package name */
    private static final x2 f6744d = new x2(true);

    /* renamed from: a  reason: collision with root package name */
    final a6 f6745a = new q5(16);

    /* renamed from: b  reason: collision with root package name */
    private boolean f6746b;

    /* renamed from: c  reason: collision with root package name */
    private boolean f6747c;

    private x2() {
    }

    private x2(boolean z9) {
        g();
        g();
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public static int a(w2 w2Var, Object obj) {
        long longValue;
        int intValue;
        int a10;
        int intValue2;
        v6 c10 = w2Var.c();
        int zza = w2Var.zza();
        w2Var.f();
        int A = n2.A(zza << 3);
        if (c10 == v6.zzj) {
            t4 t4Var = (t4) obj;
            byte[] bArr = q3.f6641d;
            if (t4Var instanceof o1) {
                o1 o1Var = (o1) t4Var;
                throw null;
            }
            A += A;
        }
        w6 w6Var = w6.INT;
        int i10 = 4;
        switch (c10.ordinal()) {
            case 0:
                ((Double) obj).doubleValue();
                i10 = 8;
                break;
            case 1:
                ((Float) obj).floatValue();
                break;
            case 2:
            case 3:
                longValue = ((Long) obj).longValue();
                i10 = n2.B(longValue);
                break;
            case 4:
                intValue = ((Integer) obj).intValue();
                i10 = n2.w(intValue);
                break;
            case 5:
            case 15:
                ((Long) obj).longValue();
                i10 = 8;
                break;
            case 6:
            case 14:
                ((Integer) obj).intValue();
                break;
            case 7:
                ((Boolean) obj).booleanValue();
                i10 = 1;
                break;
            case 8:
                if (!(obj instanceof f2)) {
                    i10 = n2.z((String) obj);
                    break;
                }
                a10 = ((f2) obj).s();
                i10 = n2.A(a10) + a10;
                break;
            case 9:
                i10 = ((t4) obj).c();
                break;
            case 10:
                if (!(obj instanceof x3)) {
                    i10 = n2.x((t4) obj);
                    break;
                } else {
                    a10 = ((x3) obj).a();
                    i10 = n2.A(a10) + a10;
                    break;
                }
            case 11:
                if (!(obj instanceof f2)) {
                    a10 = ((byte[]) obj).length;
                    i10 = n2.A(a10) + a10;
                    break;
                }
                a10 = ((f2) obj).s();
                i10 = n2.A(a10) + a10;
            case 12:
                intValue2 = ((Integer) obj).intValue();
                i10 = n2.A(intValue2);
                break;
            case 13:
                if (obj instanceof j3) {
                    intValue = ((j3) obj).zza();
                    i10 = n2.w(intValue);
                    break;
                }
                intValue = ((Integer) obj).intValue();
                i10 = n2.w(intValue);
            case 16:
                int intValue3 = ((Integer) obj).intValue();
                intValue2 = (intValue3 >> 31) ^ (intValue3 + intValue3);
                i10 = n2.A(intValue2);
                break;
            case 17:
                long longValue2 = ((Long) obj).longValue();
                longValue = (longValue2 >> 63) ^ (longValue2 + longValue2);
                i10 = n2.B(longValue);
                break;
            default:
                throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
        }
        return A + i10;
    }

    public static x2 d() {
        return f6744d;
    }

    private static Object l(Object obj) {
        if (obj instanceof y4) {
            return ((y4) obj).a();
        }
        if (obj instanceof byte[]) {
            byte[] bArr = (byte[]) obj;
            int length = bArr.length;
            byte[] bArr2 = new byte[length];
            System.arraycopy(bArr, 0, bArr2, 0, length);
            return bArr2;
        }
        return obj;
    }

    private final void m(Map.Entry entry) {
        AbstractMap abstractMap;
        Object l10;
        Object e10;
        w2 w2Var = (w2) entry.getKey();
        Object value = entry.getValue();
        if (value instanceof x3) {
            x3 x3Var = (x3) value;
            throw null;
        }
        w2Var.f();
        if (w2Var.b() != w6.MESSAGE || (e10 = e(w2Var)) == null) {
            abstractMap = this.f6745a;
            l10 = l(value);
        } else {
            if (e10 instanceof y4) {
                l10 = w2Var.l((y4) e10, (y4) value);
            } else {
                s4 i10 = ((t4) e10).i();
                w2Var.w(i10, (t4) value);
                l10 = i10.o();
            }
            abstractMap = this.f6745a;
        }
        abstractMap.put(w2Var, l10);
    }

    private static boolean n(Map.Entry entry) {
        w2 w2Var = (w2) entry.getKey();
        if (w2Var.b() == w6.MESSAGE) {
            w2Var.f();
            Object value = entry.getValue();
            if (value instanceof u4) {
                return ((u4) value).d();
            }
            if (value instanceof x3) {
                return true;
            }
            throw new IllegalArgumentException("Wrong object type used with protocol message reflection.");
        }
        return true;
    }

    private static final int o(Map.Entry entry) {
        w2 w2Var = (w2) entry.getKey();
        Object value = entry.getValue();
        if (w2Var.b() == w6.MESSAGE) {
            w2Var.f();
            w2Var.e();
            boolean z9 = value instanceof x3;
            int zza = ((w2) entry.getKey()).zza();
            if (!z9) {
                int A = n2.A(zza);
                int A2 = n2.A(24) + n2.x((t4) value);
                int A3 = n2.A(16);
                int A4 = n2.A(8);
                return A4 + A4 + A3 + A + A2;
            }
            int A5 = n2.A(zza);
            int a10 = ((x3) value).a();
            int A6 = n2.A(a10) + a10;
            int A7 = n2.A(24);
            int A8 = n2.A(16);
            int A9 = n2.A(8);
            return A9 + A9 + A8 + A5 + A7 + A6;
        }
        return a(w2Var, value);
    }

    public final int b() {
        int i10 = 0;
        for (int i11 = 0; i11 < this.f6745a.b(); i11++) {
            i10 += o(this.f6745a.g(i11));
        }
        for (Map.Entry entry : this.f6745a.c()) {
            i10 += o(entry);
        }
        return i10;
    }

    /* renamed from: c */
    public final x2 clone() {
        x2 x2Var = new x2();
        for (int i10 = 0; i10 < this.f6745a.b(); i10++) {
            Map.Entry g10 = this.f6745a.g(i10);
            x2Var.i((w2) g10.getKey(), g10.getValue());
        }
        for (Map.Entry entry : this.f6745a.c()) {
            x2Var.i((w2) entry.getKey(), entry.getValue());
        }
        x2Var.f6747c = this.f6747c;
        return x2Var;
    }

    public final Object e(w2 w2Var) {
        Object obj = this.f6745a.get(w2Var);
        if (obj instanceof x3) {
            x3 x3Var = (x3) obj;
            throw null;
        }
        return obj;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof x2) {
            return this.f6745a.equals(((x2) obj).f6745a);
        }
        return false;
    }

    public final Iterator f() {
        return this.f6747c ? new w3(this.f6745a.entrySet().iterator()) : this.f6745a.entrySet().iterator();
    }

    public final void g() {
        if (this.f6746b) {
            return;
        }
        for (int i10 = 0; i10 < this.f6745a.b(); i10++) {
            Map.Entry g10 = this.f6745a.g(i10);
            if (g10.getValue() instanceof h3) {
                ((h3) g10.getValue()).z();
            }
        }
        this.f6745a.a();
        this.f6746b = true;
    }

    public final void h(x2 x2Var) {
        for (int i10 = 0; i10 < x2Var.f6745a.b(); i10++) {
            m(x2Var.f6745a.g(i10));
        }
        for (Map.Entry entry : x2Var.f6745a.c()) {
            m(entry);
        }
    }

    public final int hashCode() {
        return this.f6745a.hashCode();
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x002c, code lost:
        if ((r7 instanceof com.google.android.gms.internal.mlkit_vision_barcode_bundled.j3) == false) goto L28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0035, code lost:
        if ((r7 instanceof byte[]) == false) goto L28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0049, code lost:
        if (r0 == false) goto L28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0023, code lost:
        if ((r7 instanceof com.google.android.gms.internal.mlkit_vision_barcode_bundled.x3) == false) goto L28;
     */
    /* JADX WARN: Removed duplicated region for block: B:29:0x004f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void i(w2 w2Var, Object obj) {
        boolean z9;
        w2Var.f();
        v6 c10 = w2Var.c();
        byte[] bArr = q3.f6641d;
        obj.getClass();
        v6 v6Var = v6.zza;
        w6 w6Var = w6.INT;
        switch (c10.g().ordinal()) {
            case 0:
                z9 = obj instanceof Integer;
                break;
            case 1:
                z9 = obj instanceof Long;
                break;
            case 2:
                z9 = obj instanceof Float;
                break;
            case 3:
                z9 = obj instanceof Double;
                break;
            case 4:
                z9 = obj instanceof Boolean;
                break;
            case 5:
                z9 = obj instanceof String;
                break;
            case 6:
                if (!(obj instanceof f2)) {
                    break;
                }
                if (obj instanceof x3) {
                    this.f6747c = true;
                }
                this.f6745a.put(w2Var, obj);
                return;
            case 7:
                if (!(obj instanceof Integer)) {
                    break;
                }
                if (obj instanceof x3) {
                }
                this.f6745a.put(w2Var, obj);
                return;
            case 8:
                if (!(obj instanceof t4)) {
                    break;
                }
                if (obj instanceof x3) {
                }
                this.f6745a.put(w2Var, obj);
                return;
            default:
                throw new IllegalArgumentException(String.format("Wrong object type used with protocol message reflection.\nField number: %d, field java type: %s, value type: %s\n", Integer.valueOf(w2Var.zza()), w2Var.c().g(), obj.getClass().getName()));
        }
    }

    public final boolean j() {
        return this.f6746b;
    }

    public final boolean k() {
        for (int i10 = 0; i10 < this.f6745a.b(); i10++) {
            if (!n(this.f6745a.g(i10))) {
                return false;
            }
        }
        for (Map.Entry entry : this.f6745a.c()) {
            if (!n(entry)) {
                return false;
            }
        }
        return true;
    }
}
