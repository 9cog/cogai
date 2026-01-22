package p0;

import java.util.Arrays;
/* loaded from: classes.dex */
public class j extends e implements i {

    /* renamed from: w0  reason: collision with root package name */
    public e[] f12508w0 = new e[4];

    /* renamed from: x0  reason: collision with root package name */
    public int f12509x0 = 0;

    @Override // p0.i
    public void a(e eVar) {
        if (eVar == this || eVar == null) {
            return;
        }
        int i10 = this.f12509x0 + 1;
        e[] eVarArr = this.f12508w0;
        if (i10 > eVarArr.length) {
            this.f12508w0 = (e[]) Arrays.copyOf(eVarArr, eVarArr.length * 2);
        }
        e[] eVarArr2 = this.f12508w0;
        int i11 = this.f12509x0;
        eVarArr2[i11] = eVar;
        this.f12509x0 = i11 + 1;
    }

    @Override // p0.i
    public void b() {
        this.f12509x0 = 0;
        Arrays.fill(this.f12508w0, (Object) null);
    }

    @Override // p0.i
    public void c(f fVar) {
    }
}
