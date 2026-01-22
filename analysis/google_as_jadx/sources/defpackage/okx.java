package defpackage;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PG */
/* renamed from: okx  reason: default package */
/* loaded from: classes.dex */
public final class okx implements olh {
    public final boolean a;

    public okx(boolean z) {
        this.a = z;
    }

    @Override // defpackage.olh
    public final oly bB() {
        return null;
    }

    @Override // defpackage.olh
    public final boolean bD() {
        return this.a;
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder("Empty{");
        if (true != this.a) {
            str = "New";
        } else {
            str = "Active";
        }
        sb.append(str);
        sb.append("}");
        return sb.toString();
    }
}
