package defpackage;
/* compiled from: PG */
/* renamed from: efa  reason: default package */
/* loaded from: classes.dex */
public final class efa implements lqs {
    private final hdy a;

    public efa(hdy hdyVar) {
        ogo.e(hdyVar, "configReader");
        this.a = hdyVar;
    }

    @Override // defpackage.lqs
    public final lpp a(String str) {
        ogo.e(str, "loggingClassName");
        return new eez(this.a, str);
    }
}
