package com.google.android.gms.internal.play_billing;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
/* loaded from: classes.dex */
final class x1 {

    /* renamed from: d  reason: collision with root package name */
    private static final x1 f6962d = new x1(true);

    /* renamed from: a  reason: collision with root package name */
    final k4 f6963a = new a4(16);

    /* renamed from: b  reason: collision with root package name */
    private boolean f6964b;

    /* renamed from: c  reason: collision with root package name */
    private boolean f6965c;

    private x1() {
    }

    private x1(boolean z9) {
        b();
        b();
    }

    public static x1 a() {
        throw null;
    }

    /* JADX WARN: Removed duplicated region for block: B:29:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static final void d(w1 w1Var, Object obj) {
        boolean z9;
        f5 zzb = w1Var.zzb();
        byte[] bArr = o2.f6865d;
        obj.getClass();
        f5 f5Var = f5.zza;
        g5 g5Var = g5.INT;
        switch (zzb.g().ordinal()) {
            case 0:
                z9 = obj instanceof Integer;
                if (z9) {
                    return;
                }
                throw new IllegalArgumentException(String.format("Wrong object type used with protocol message reflection.\nField number: %d, field java type: %s, value type: %s\n", Integer.valueOf(w1Var.zza()), w1Var.zzb().g(), obj.getClass().getName()));
            case 1:
                z9 = obj instanceof Long;
                if (z9) {
                }
                throw new IllegalArgumentException(String.format("Wrong object type used with protocol message reflection.\nField number: %d, field java type: %s, value type: %s\n", Integer.valueOf(w1Var.zza()), w1Var.zzb().g(), obj.getClass().getName()));
            case 2:
                z9 = obj instanceof Float;
                if (z9) {
                }
                throw new IllegalArgumentException(String.format("Wrong object type used with protocol message reflection.\nField number: %d, field java type: %s, value type: %s\n", Integer.valueOf(w1Var.zza()), w1Var.zzb().g(), obj.getClass().getName()));
            case 3:
                z9 = obj instanceof Double;
                if (z9) {
                }
                throw new IllegalArgumentException(String.format("Wrong object type used with protocol message reflection.\nField number: %d, field java type: %s, value type: %s\n", Integer.valueOf(w1Var.zza()), w1Var.zzb().g(), obj.getClass().getName()));
            case 4:
                z9 = obj instanceof Boolean;
                if (z9) {
                }
                throw new IllegalArgumentException(String.format("Wrong object type used with protocol message reflection.\nField number: %d, field java type: %s, value type: %s\n", Integer.valueOf(w1Var.zza()), w1Var.zzb().g(), obj.getClass().getName()));
            case 5:
                z9 = obj instanceof String;
                if (z9) {
                }
                throw new IllegalArgumentException(String.format("Wrong object type used with protocol message reflection.\nField number: %d, field java type: %s, value type: %s\n", Integer.valueOf(w1Var.zza()), w1Var.zzb().g(), obj.getClass().getName()));
            case 6:
                if ((obj instanceof f1) || (obj instanceof byte[])) {
                    return;
                }
                throw new IllegalArgumentException(String.format("Wrong object type used with protocol message reflection.\nField number: %d, field java type: %s, value type: %s\n", Integer.valueOf(w1Var.zza()), w1Var.zzb().g(), obj.getClass().getName()));
            case 7:
                if ((obj instanceof Integer) || (obj instanceof i2)) {
                    return;
                }
                throw new IllegalArgumentException(String.format("Wrong object type used with protocol message reflection.\nField number: %d, field java type: %s, value type: %s\n", Integer.valueOf(w1Var.zza()), w1Var.zzb().g(), obj.getClass().getName()));
            case 8:
                if (obj instanceof m3) {
                    return;
                }
                throw new IllegalArgumentException(String.format("Wrong object type used with protocol message reflection.\nField number: %d, field java type: %s, value type: %s\n", Integer.valueOf(w1Var.zza()), w1Var.zzb().g(), obj.getClass().getName()));
            default:
                throw new IllegalArgumentException(String.format("Wrong object type used with protocol message reflection.\nField number: %d, field java type: %s, value type: %s\n", Integer.valueOf(w1Var.zza()), w1Var.zzb().g(), obj.getClass().getName()));
        }
    }

    public final void b() {
        if (this.f6964b) {
            return;
        }
        for (int i10 = 0; i10 < this.f6963a.b(); i10++) {
            Map.Entry g10 = this.f6963a.g(i10);
            if (g10.getValue() instanceof g2) {
                ((g2) g10.getValue()).t();
            }
        }
        this.f6963a.a();
        this.f6964b = true;
    }

    public final void c(w1 w1Var, Object obj) {
        if (!w1Var.a()) {
            d(w1Var, obj);
        } else if (!(obj instanceof List)) {
            throw new IllegalArgumentException("Wrong object type used with protocol message reflection.");
        } else {
            ArrayList arrayList = new ArrayList();
            arrayList.addAll((List) obj);
            int size = arrayList.size();
            for (int i10 = 0; i10 < size; i10++) {
                d(w1Var, arrayList.get(i10));
            }
            obj = arrayList;
        }
        this.f6963a.put(w1Var, obj);
    }

    public final /* bridge */ /* synthetic */ Object clone() {
        x1 x1Var = new x1();
        for (int i10 = 0; i10 < this.f6963a.b(); i10++) {
            Map.Entry g10 = this.f6963a.g(i10);
            x1Var.c((w1) g10.getKey(), g10.getValue());
        }
        for (Map.Entry entry : this.f6963a.c()) {
            x1Var.c((w1) entry.getKey(), entry.getValue());
        }
        x1Var.f6965c = this.f6965c;
        return x1Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof x1) {
            return this.f6963a.equals(((x1) obj).f6963a);
        }
        return false;
    }

    public final int hashCode() {
        return this.f6963a.hashCode();
    }
}
