package defpackage;

import android.content.Context;
/* compiled from: PG */
/* renamed from: sd  reason: default package */
/* loaded from: classes.dex */
public final class sd extends sf {
    public int a;
    public rf b;

    public sd(Context context) {
        super(context);
        super.setVisibility(8);
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0013, code lost:
        if (r4 == 6) goto L4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:6:0x000c, code lost:
        if (r4 == 6) goto L12;
     */
    @Override // defpackage.sf
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(ri riVar, boolean z) {
        int i = this.a;
        if (z) {
            if (i != 5) {
            }
            i = 1;
        } else {
            if (i != 5) {
            }
            i = 0;
        }
        if (riVar instanceof rf) {
            ((rf) riVar).a = i;
        }
    }

    public final void b(int i) {
        this.b.c = i;
    }

    @Override // defpackage.sf
    protected final void c() {
        rf rfVar = new rf();
        this.b = rfVar;
        this.h = rfVar;
        f();
    }
}
