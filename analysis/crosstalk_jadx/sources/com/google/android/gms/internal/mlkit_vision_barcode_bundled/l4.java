package com.google.android.gms.internal.mlkit_vision_barcode_bundled;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public final class l4 implements o5 {

    /* renamed from: b  reason: collision with root package name */
    private static final r4 f6590b = new j4();

    /* renamed from: a  reason: collision with root package name */
    private final r4 f6591a;

    public l4() {
        r4 r4Var;
        r4[] r4VarArr = new r4[2];
        r4VarArr[0] = a3.c();
        try {
            r4Var = (r4) Class.forName("com.google.protobuf.DescriptorMessageInfoFactory").getDeclaredMethod("getInstance", new Class[0]).invoke(null, new Object[0]);
        } catch (Exception unused) {
            r4Var = f6590b;
        }
        r4VarArr[1] = r4Var;
        k4 k4Var = new k4(r4VarArr);
        byte[] bArr = q3.f6641d;
        this.f6591a = k4Var;
    }

    private static boolean b(q4 q4Var) {
        return q4Var.a() + (-1) != 1;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.o5
    public final n5 a(Class cls) {
        z4 a10;
        h4 c10;
        e6 V;
        t2 a11;
        o4 a12;
        e6 V2;
        t2 a13;
        p5.d(cls);
        q4 a14 = this.f6591a.a(cls);
        if (a14.zzb()) {
            if (h3.class.isAssignableFrom(cls)) {
                V2 = p5.W();
                a13 = v2.b();
            } else {
                V2 = p5.V();
                a13 = v2.a();
            }
            return x4.j(V2, a13, a14.zza());
        }
        if (h3.class.isAssignableFrom(cls)) {
            boolean b10 = b(a14);
            a10 = a5.b();
            c10 = h4.d();
            V = p5.W();
            a11 = b10 ? v2.b() : null;
            a12 = p4.b();
        } else {
            boolean b11 = b(a14);
            a10 = a5.a();
            c10 = h4.c();
            V = p5.V();
            a11 = b11 ? v2.a() : null;
            a12 = p4.a();
        }
        return w4.H(cls, a14, a10, c10, V, a11, a12);
    }
}
