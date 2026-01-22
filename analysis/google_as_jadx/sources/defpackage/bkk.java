package defpackage;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PG */
/* renamed from: bkk  reason: default package */
/* loaded from: classes.dex */
public final class bkk implements neh {
    private final int a;
    private final /* synthetic */ int b;
    private final Object c;

    public bkk(Object obj, int i, int i2) {
        this.b = i2;
        this.c = obj;
        this.a = i;
    }

    @Override // defpackage.obt, defpackage.obs
    public final Object a() {
        if (this.b != 0) {
            if (this.a != 0) {
                return lhz.J((eis) ((bkc) this.c).gP.a(), (eis) ((bkc) this.c).gR.a());
            }
            fqf fqfVar = (fqf) ((bkc) this.c).fB.a();
            ogo.e(fqfVar, "predictionServiceConnector");
            ogl.V(fqfVar);
            return new lmy(fqfVar);
        } else if (this.a != 0) {
            Object obj = this.c;
            return new cyy(((bkd) obj).a, dxl.b());
        } else {
            lph lphVar = dwy.a;
            mar marVar = dvg.a;
            ogl.V(marVar);
            return new cyq(marVar);
        }
    }
}
