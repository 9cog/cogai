package defpackage;
/* compiled from: PG */
/* renamed from: awy  reason: default package */
/* loaded from: classes.dex */
final class awy extends agz {
    public awy(agp agpVar) {
        super(agpVar);
    }

    @Override // defpackage.agz
    public final String a() {
        return "UPDATE workspec SET generation=generation+1 WHERE id=?";
    }
}
