package defpackage;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PG */
/* renamed from: rb  reason: default package */
/* loaded from: classes.dex */
public final class rb {
    rd a;
    final /* synthetic */ rc b;

    public rb(rc rcVar) {
        this.b = rcVar;
    }

    public final String toString() {
        String str = "[ ";
        if (this.a != null) {
            for (int i = 0; i < 9; i++) {
                str = str + this.a.i[i] + " ";
            }
        }
        return str + "] " + this.a;
    }
}
