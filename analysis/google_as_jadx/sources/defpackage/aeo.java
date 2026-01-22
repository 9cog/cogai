package defpackage;

import androidx.preference.PreferenceGroup;
/* compiled from: PG */
/* renamed from: aeo  reason: default package */
/* loaded from: classes.dex */
public final class aeo implements Runnable {
    final /* synthetic */ PreferenceGroup a;

    public aeo(PreferenceGroup preferenceGroup) {
        this.a = preferenceGroup;
    }

    @Override // java.lang.Runnable
    public final void run() {
        synchronized (this) {
            this.a.a.clear();
        }
    }
}
