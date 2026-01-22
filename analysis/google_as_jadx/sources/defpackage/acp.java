package defpackage;
/* compiled from: PG */
/* renamed from: acp  reason: default package */
/* loaded from: classes.dex */
public final class acp extends aco {
    public acp() {
        this((byte[]) null);
    }

    @Override // defpackage.aco
    public final Object a(acn acnVar) {
        return this.b.get(acnVar);
    }

    public final void b(acn acnVar, Object obj) {
        this.b.put(acnVar, obj);
    }

    public acp(aco acoVar) {
        ogo.e(acoVar, "initialExtras");
        this.b.putAll(acoVar.b);
    }

    public /* synthetic */ acp(byte[] bArr) {
        this(acm.a);
    }
}
