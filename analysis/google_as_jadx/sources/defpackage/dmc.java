package defpackage;

import android.content.Context;
/* compiled from: PG */
/* renamed from: dmc  reason: default package */
/* loaded from: classes.dex */
public class dmc implements abc {
    protected final Context H;
    private final aaz a = new aaz(this);

    public dmc(Context context) {
        this.H = context;
    }

    @Override // defpackage.abc
    public final aaz J() {
        return this.a;
    }

    public void L() {
        this.a.c(aay.CREATED);
    }

    public void W(int i) {
        this.a.c(aay.DESTROYED);
    }

    public void af() {
        this.a.c(aay.STARTED);
    }

    public void ag() {
        this.a.c(aay.RESUMED);
    }

    public void ah() {
        this.a.c(aay.STARTED);
    }

    public void ai() {
        this.a.c(aay.CREATED);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final boolean am() {
        if (this.H.getResources().getConfiguration().orientation == 2) {
            return true;
        }
        return false;
    }

    public void M(int i) {
    }
}
