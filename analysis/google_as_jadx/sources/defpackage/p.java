package defpackage;

import android.view.View;
/* compiled from: PG */
/* renamed from: p  reason: default package */
/* loaded from: classes.dex */
public class p {
    public final ce a;

    public p(ce ceVar) {
        ogo.e(ceVar, "operation");
        this.a = ceVar;
    }

    public final boolean b() {
        cd cdVar;
        View view = this.a.c.P;
        if (view != null) {
            cdVar = a.V(view);
        } else {
            cdVar = null;
        }
        cd cdVar2 = this.a.a;
        if (cdVar == cdVar2) {
            return true;
        }
        cd cdVar3 = cd.VISIBLE;
        if (cdVar != cdVar3 && cdVar2 != cdVar3) {
            return true;
        }
        return false;
    }
}
