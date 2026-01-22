package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

import java.util.Iterator;
import java.util.Map;
/* loaded from: classes.dex */
final class x4 implements n5 {

    /* renamed from: a  reason: collision with root package name */
    private final t4 f6748a;

    /* renamed from: b  reason: collision with root package name */
    private final e6 f6749b;

    /* renamed from: c  reason: collision with root package name */
    private final boolean f6750c;

    /* renamed from: d  reason: collision with root package name */
    private final t2 f6751d;

    private x4(e6 e6Var, t2 t2Var, t4 t4Var) {
        this.f6749b = e6Var;
        this.f6750c = t2Var.g(t4Var);
        this.f6751d = t2Var;
        this.f6748a = t4Var;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static x4 j(e6 e6Var, t2 t2Var, t4 t4Var) {
        return new x4(e6Var, t2Var, t4Var);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.n5
    public final void a(Object obj) {
        this.f6749b.g(obj);
        this.f6751d.e(obj);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.n5
    public final Object b() {
        t4 t4Var = this.f6748a;
        return t4Var instanceof h3 ? ((h3) t4Var).p() : t4Var.h().s();
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.n5
    public final boolean c(Object obj) {
        return this.f6751d.b(obj).k();
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.n5
    public final int d(Object obj) {
        int hashCode = this.f6749b.d(obj).hashCode();
        return this.f6750c ? (hashCode * 53) + this.f6751d.b(obj).f6745a.hashCode() : hashCode;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.n5
    public final int e(Object obj) {
        e6 e6Var = this.f6749b;
        int b10 = e6Var.b(e6Var.d(obj));
        return this.f6750c ? b10 + this.f6751d.b(obj).b() : b10;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.n5
    public final void f(Object obj, Object obj2) {
        p5.c(this.f6749b, obj, obj2);
        if (this.f6750c) {
            p5.b(this.f6751d, obj, obj2);
        }
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.n5
    public final boolean g(Object obj, Object obj2) {
        if (this.f6749b.d(obj).equals(this.f6749b.d(obj2))) {
            if (this.f6750c) {
                return this.f6751d.b(obj).equals(this.f6751d.b(obj2));
            }
            return true;
        }
        return false;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.n5
    public final void h(Object obj, x6 x6Var) {
        Iterator f10 = this.f6751d.b(obj).f();
        while (f10.hasNext()) {
            Map.Entry entry = (Map.Entry) f10.next();
            w2 w2Var = (w2) entry.getKey();
            if (w2Var.b() != w6.MESSAGE) {
                throw new IllegalStateException("Found invalid MessageSet item.");
            }
            w2Var.f();
            w2Var.e();
            x6Var.G(w2Var.zza(), entry instanceof v3 ? ((v3) entry).a().b() : entry.getValue());
        }
        e6 e6Var = this.f6749b;
        e6Var.i(e6Var.d(obj), x6Var);
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x00ba  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00bf A[EDGE_INSN: B:56:0x00bf->B:33:0x00bf ?: BREAK  , SYNTHETIC] */
    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.n5
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void i(Object obj, byte[] bArr, int i10, int i11, r1 r1Var) {
        h3 h3Var = (h3) obj;
        f6 f6Var = h3Var.zzc;
        if (f6Var == f6.c()) {
            f6Var = f6.f();
            h3Var.zzc = f6Var;
        }
        x2 I = ((d3) obj).I();
        Object obj2 = null;
        while (i10 < i11) {
            int j10 = s1.j(bArr, i10, r1Var);
            int i12 = r1Var.f6652a;
            if (i12 == 11) {
                int i13 = 0;
                f2 f2Var = null;
                while (j10 < i11) {
                    j10 = s1.j(bArr, j10, r1Var);
                    int i14 = r1Var.f6652a;
                    int i15 = i14 >>> 3;
                    int i16 = i14 & 7;
                    if (i15 != 2) {
                        if (i15 == 3) {
                            if (obj2 != null) {
                                g3 g3Var = (g3) obj2;
                                j10 = s1.d(c5.a().b(g3Var.f6550c.getClass()), bArr, j10, i11, r1Var);
                                I.i(g3Var.f6551d, r1Var.f6654c);
                            } else if (i16 == 2) {
                                j10 = s1.a(bArr, j10, r1Var);
                                f2Var = (f2) r1Var.f6654c;
                            }
                        }
                        if (i14 != 12) {
                            break;
                        }
                        j10 = s1.p(i14, bArr, j10, i11, r1Var);
                    } else if (i16 == 0) {
                        j10 = s1.j(bArr, j10, r1Var);
                        i13 = r1Var.f6652a;
                        obj2 = this.f6751d.d(r1Var.f6655d, this.f6748a, i13);
                    } else if (i14 != 12) {
                    }
                }
                if (f2Var != null) {
                    f6Var.j((i13 << 3) | 2, f2Var);
                }
                i10 = j10;
            } else if ((i12 & 7) == 2) {
                Object d10 = this.f6751d.d(r1Var.f6655d, this.f6748a, i12 >>> 3);
                if (d10 != null) {
                    g3 g3Var2 = (g3) d10;
                    i10 = s1.d(c5.a().b(g3Var2.f6550c.getClass()), bArr, j10, i11, r1Var);
                    I.i(g3Var2.f6551d, r1Var.f6654c);
                } else {
                    i10 = s1.i(i12, bArr, j10, i11, f6Var, r1Var);
                }
                obj2 = d10;
            } else {
                i10 = s1.p(i12, bArr, j10, i11, r1Var);
            }
        }
        if (i10 != i11) {
            throw s3.e();
        }
    }
}
