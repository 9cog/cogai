package defpackage;

import android.content.SharedPreferences;
/* compiled from: PG */
/* renamed from: cvo  reason: default package */
/* loaded from: classes.dex */
final class cvo implements SharedPreferences.OnSharedPreferenceChangeListener {
    final /* synthetic */ cvs a;

    public cvo(cvs cvsVar) {
        this.a = cvsVar;
    }

    @Override // android.content.SharedPreferences.OnSharedPreferenceChangeListener
    public final void onSharedPreferenceChanged(SharedPreferences sharedPreferences, String str) {
        cvx cvxVar;
        cvs cvsVar = this.a;
        String str2 = cvsVar.k;
        String str3 = cvsVar.l;
        boolean equals = str.equals(cvsVar.m);
        boolean equals2 = str.equals(str3);
        boolean equals3 = str.equals(str2);
        if ((equals || equals2 || equals3) && (cvxVar = cvsVar.r) != null) {
            cvxVar.i.set(cvsVar.G());
        }
        if (!equals && !equals3) {
            return;
        }
        cvsVar.N(cvsVar.O());
    }
}
