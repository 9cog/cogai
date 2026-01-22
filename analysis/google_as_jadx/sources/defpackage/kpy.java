package defpackage;

import android.database.ContentObserver;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PG */
/* renamed from: kpy  reason: default package */
/* loaded from: classes.dex */
public final class kpy extends ContentObserver {
    public kpy() {
        super(null);
    }

    @Override // android.database.ContentObserver
    public final void onChange(boolean z) {
        super.onChange(z);
        kpz.k();
    }
}
