package com.google.android.gms.internal.mlkit_vision_barcode_bundled;
/* loaded from: classes.dex */
final class e5 implements q4 {

    /* renamed from: a  reason: collision with root package name */
    private final t4 f6531a;

    /* renamed from: b  reason: collision with root package name */
    private final String f6532b;

    /* renamed from: c  reason: collision with root package name */
    private final Object[] f6533c;

    /* renamed from: d  reason: collision with root package name */
    private final int f6534d;

    /* JADX INFO: Access modifiers changed from: package-private */
    public e5(t4 t4Var, String str, Object[] objArr) {
        this.f6531a = t4Var;
        this.f6532b = str;
        this.f6533c = objArr;
        char charAt = str.charAt(0);
        if (charAt < 55296) {
            this.f6534d = charAt;
            return;
        }
        int i10 = charAt & 8191;
        int i11 = 1;
        int i12 = 13;
        while (true) {
            int i13 = i11 + 1;
            char charAt2 = str.charAt(i11);
            if (charAt2 < 55296) {
                this.f6534d = i10 | (charAt2 << i12);
                return;
            }
            i10 |= (charAt2 & 8191) << i12;
            i12 += 13;
            i11 = i13;
        }
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.q4
    public final int a() {
        return (this.f6534d & 1) != 0 ? 1 : 2;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final String b() {
        return this.f6532b;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final Object[] c() {
        return this.f6533c;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.q4
    public final t4 zza() {
        return this.f6531a;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.q4
    public final boolean zzb() {
        return (this.f6534d & 2) == 2;
    }
}
