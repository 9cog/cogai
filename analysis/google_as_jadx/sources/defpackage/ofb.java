package defpackage;
/* compiled from: PG */
/* renamed from: ofb  reason: default package */
/* loaded from: classes.dex */
public abstract class ofb extends oex implements ogm {
    private final int a;

    public ofb(int i, oei oeiVar) {
        super(oeiVar);
        this.a = i;
    }

    @Override // defpackage.ogm
    public final int i() {
        return this.a;
    }

    @Override // defpackage.oev
    public final String toString() {
        if (this.l == null) {
            int i = ogx.a;
            String k = ogo.k(this);
            ogo.d(k, "renderLambdaToString(...)");
            return k;
        }
        return super.toString();
    }
}
