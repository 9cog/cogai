package com.google.android.gms.internal.play_billing;
/* loaded from: classes.dex */
final class w3 implements j3 {

    /* renamed from: a  reason: collision with root package name */
    private final m3 f6958a;

    /* renamed from: b  reason: collision with root package name */
    private final String f6959b;

    /* renamed from: c  reason: collision with root package name */
    private final Object[] f6960c;

    /* renamed from: d  reason: collision with root package name */
    private final int f6961d;

    /* JADX INFO: Access modifiers changed from: package-private */
    public w3(m3 m3Var, String str, Object[] objArr) {
        this.f6958a = m3Var;
        this.f6959b = str;
        this.f6960c = objArr;
        char charAt = str.charAt(0);
        if (charAt < 55296) {
            this.f6961d = charAt;
            return;
        }
        int i10 = charAt & 8191;
        int i11 = 1;
        int i12 = 13;
        while (true) {
            int i13 = i11 + 1;
            char charAt2 = str.charAt(i11);
            if (charAt2 < 55296) {
                this.f6961d = i10 | (charAt2 << i12);
                return;
            }
            i10 |= (charAt2 & 8191) << i12;
            i12 += 13;
            i11 = i13;
        }
    }

    @Override // com.google.android.gms.internal.play_billing.j3
    public final int a() {
        int i10 = this.f6961d;
        if ((i10 & 1) != 0) {
            return 1;
        }
        return (i10 & 4) == 4 ? 3 : 2;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final String b() {
        return this.f6959b;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final Object[] c() {
        return this.f6960c;
    }

    @Override // com.google.android.gms.internal.play_billing.j3
    public final m3 zza() {
        return this.f6958a;
    }

    @Override // com.google.android.gms.internal.play_billing.j3
    public final boolean zzb() {
        return (this.f6961d & 2) == 2;
    }
}
