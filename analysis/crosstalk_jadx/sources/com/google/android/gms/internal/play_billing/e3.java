package com.google.android.gms.internal.play_billing;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public final class e3 implements y3 {

    /* renamed from: b  reason: collision with root package name */
    private static final k3 f6789b = new c3();

    /* renamed from: a  reason: collision with root package name */
    private final k3 f6790a;

    public e3() {
        k3 k3Var;
        k3[] k3VarArr = new k3[2];
        k3VarArr[0] = b2.c();
        try {
            k3Var = (k3) Class.forName("com.google.protobuf.DescriptorMessageInfoFactory").getDeclaredMethod("getInstance", new Class[0]).invoke(null, new Object[0]);
        } catch (Exception unused) {
            k3Var = f6789b;
        }
        k3VarArr[1] = k3Var;
        d3 d3Var = new d3(k3VarArr);
        byte[] bArr = o2.f6865d;
        this.f6790a = d3Var;
    }

    private static boolean b(j3 j3Var) {
        return j3Var.a() + (-1) != 1;
    }

    @Override // com.google.android.gms.internal.play_billing.y3
    public final x3 a(Class cls) {
        r3 a10;
        a3 c10;
        o4 s9;
        t1 a11;
        h3 a12;
        o4 s10;
        t1 a13;
        z3.w(cls);
        j3 a14 = this.f6790a.a(cls);
        if (a14.zzb()) {
            if (g2.class.isAssignableFrom(cls)) {
                s10 = z3.t();
                a13 = v1.b();
            } else {
                s10 = z3.s();
                a13 = v1.a();
            }
            return q3.j(s10, a13, a14.zza());
        }
        if (g2.class.isAssignableFrom(cls)) {
            boolean b10 = b(a14);
            a10 = s3.b();
            c10 = a3.d();
            s9 = z3.t();
            a11 = b10 ? v1.b() : null;
            a12 = i3.b();
        } else {
            boolean b11 = b(a14);
            a10 = s3.a();
            c10 = a3.c();
            s9 = z3.s();
            a11 = b11 ? v1.a() : null;
            a12 = i3.a();
        }
        return p3.A(cls, a14, a10, c10, s9, a11, a12);
    }
}
