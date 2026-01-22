package com.google.android.gms.internal.play_billing;
/* loaded from: classes.dex */
final class v1 {

    /* renamed from: a  reason: collision with root package name */
    private static final t1 f6951a = new u1();

    /* renamed from: b  reason: collision with root package name */
    private static final t1 f6952b;

    static {
        t1 t1Var;
        try {
            t1Var = (t1) Class.forName("com.google.protobuf.ExtensionSchemaFull").getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);
        } catch (Exception unused) {
            t1Var = null;
        }
        f6952b = t1Var;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static t1 a() {
        t1 t1Var = f6952b;
        if (t1Var != null) {
            return t1Var;
        }
        throw new IllegalStateException("Protobuf runtime is not correctly loaded.");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static t1 b() {
        return f6951a;
    }
}
