package defpackage;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PG */
/* renamed from: afy  reason: default package */
/* loaded from: classes.dex */
public final class afy extends ogp implements ofi {
    final /* synthetic */ agc a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public afy(agc agcVar) {
        super(0);
        this.a = agcVar;
    }

    @Override // defpackage.ofi
    public final /* bridge */ /* synthetic */ Object a() {
        boolean z = true;
        if (this.a.a.t() && !this.a.a.v()) {
            z = false;
        }
        return Boolean.valueOf(z);
    }
}
