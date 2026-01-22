package defpackage;

import android.os.Bundle;
import android.view.View;
import com.google.android.setupdesign.items.ExpandableSwitchItem;
/* compiled from: PG */
/* renamed from: kqt  reason: default package */
/* loaded from: classes.dex */
public final class kqt extends vu {
    final /* synthetic */ ExpandableSwitchItem a;

    public kqt(ExpandableSwitchItem expandableSwitchItem) {
        this.a = expandableSwitchItem;
    }

    @Override // defpackage.vu
    public final void c(View view, xq xqVar) {
        xp xpVar;
        super.c(view, xqVar);
        if (this.a.a) {
            xpVar = xp.e;
        } else {
            xpVar = xp.d;
        }
        xqVar.h(xpVar);
    }

    @Override // defpackage.vu
    public final boolean i(View view, int i, Bundle bundle) {
        if (i != 262144 && i != 524288) {
            return super.i(view, i, bundle);
        }
        ExpandableSwitchItem expandableSwitchItem = this.a;
        expandableSwitchItem.d(!expandableSwitchItem.a);
        return true;
    }
}
