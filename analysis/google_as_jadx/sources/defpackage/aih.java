package defpackage;
/* compiled from: PG */
/* renamed from: aih  reason: default package */
/* loaded from: classes.dex */
public abstract class aih implements ajk {
    public final ajm f;
    public final String g;
    public boolean h;

    public aih(ajm ajmVar, String str) {
        this.f = ajmVar;
        this.g = str;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final void p() {
        if (!this.h) {
            return;
        }
        wp.e(21, "statement is closed");
        throw new obw();
    }

    @Override // defpackage.ajk
    public final /* synthetic */ boolean q() {
        if (c(0) == 0) {
            return false;
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final void r() {
        this.h = true;
    }
}
