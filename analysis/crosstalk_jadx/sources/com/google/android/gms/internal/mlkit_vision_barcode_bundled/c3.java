package com.google.android.gms.internal.mlkit_vision_barcode_bundled;
/* loaded from: classes.dex */
public class c3 extends b3 implements u4 {
    /* JADX INFO: Access modifiers changed from: protected */
    public c3(d3 d3Var) {
        super(d3Var);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.b3
    public final void t() {
        super.t();
        if (((d3) this.f6501f).zza != x2.d()) {
            d3 d3Var = (d3) this.f6501f;
            d3Var.zza = d3Var.zza.clone();
        }
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.b3, com.google.android.gms.internal.mlkit_vision_barcode_bundled.s4
    /* renamed from: u */
    public final d3 s() {
        h3 s9;
        if (((d3) this.f6501f).E()) {
            ((d3) this.f6501f).zza.g();
            s9 = super.s();
        } else {
            s9 = this.f6501f;
        }
        return (d3) s9;
    }
}
