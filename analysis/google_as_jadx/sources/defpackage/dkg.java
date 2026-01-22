package defpackage;

import android.content.Intent;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.View;
import com.google.android.as.R;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PG */
/* renamed from: dkg  reason: default package */
/* loaded from: classes.dex */
public final class dkg extends vu {
    public dkb a;
    private final cji b;
    private final dkf d;
    private final dkd e;
    private final nzn f;

    public dkg(cji cjiVar, dkf dkfVar, dkd dkdVar, nzn nznVar) {
        this.b = cjiVar;
        this.d = dkfVar;
        this.e = dkdVar;
        this.f = nznVar;
    }

    @Override // defpackage.vu
    public final void c(View view, xq xqVar) {
        int i;
        int i2;
        super.c(view, xqVar);
        Resources resources = view.getResources();
        if (true != this.f.P(this.a)) {
            i = R.id.action_expand;
        } else {
            i = R.id.action_collapse;
        }
        if (true != this.f.P(this.a)) {
            i2 = R.string.captions_a11y_switch_access_expand;
        } else {
            i2 = R.string.captions_a11y_switch_access_collapse;
        }
        xqVar.h(new xp(i, resources.getString(i2)));
        if (this.d.e() != 0) {
            xqVar.h(new xp((int) R.id.action_move_up, resources.getString(R.string.captions_a11y_switch_access_move_up)));
        }
        dkf dkfVar = this.d;
        if (dkfVar.e() != dkfVar.c()) {
            xqVar.h(new xp((int) R.id.action_move_down, resources.getString(R.string.captions_a11y_switch_access_move_down)));
        }
        if (this.b.H()) {
            if (this.d.d() != 0) {
                xqVar.h(new xp((int) R.id.action_move_left, resources.getString(R.string.captions_a11y_switch_access_move_left)));
            }
            dkf dkfVar2 = this.d;
            if (dkfVar2.d() != dkfVar2.b()) {
                xqVar.h(new xp((int) R.id.action_move_right, resources.getString(R.string.captions_a11y_switch_access_move_right)));
            }
        }
        xqVar.h(new xp((int) R.id.action_move_to_center, resources.getString(R.string.captions_a11y_switch_access_move_to_center)));
        xqVar.h(new xp((int) R.id.action_dismiss, resources.getString(R.string.captions_a11y_switch_access_dismiss)));
    }

    @Override // defpackage.vu
    public final boolean i(View view, int i, Bundle bundle) {
        if (i != R.id.action_expand && i != R.id.action_collapse) {
            if (i == R.id.action_move_up) {
                dkf dkfVar = this.d;
                dkfVar.h(dkfVar.e() - dkfVar.h);
                return true;
            } else if (i == R.id.action_move_down) {
                dkf dkfVar2 = this.d;
                dkfVar2.h(dkfVar2.e() + dkfVar2.h);
                return true;
            } else if (i == R.id.action_move_left) {
                dkf dkfVar3 = this.d;
                dkfVar3.f(-dkfVar3.a());
                return true;
            } else if (i == R.id.action_move_right) {
                dkf dkfVar4 = this.d;
                dkfVar4.f(dkfVar4.a());
                return true;
            } else if (i == R.id.action_move_to_center) {
                dkf dkfVar5 = this.d;
                dkfVar5.h((dkfVar5.i.i() / 2) - (dkfVar5.c.getHeight() / 2));
                return true;
            } else if (i == R.id.action_dismiss) {
                adg.a(view.getContext()).d(new Intent("com.google.android.apps.miphone.aiai.captions.DISMISS_CAPTIONS"));
                return true;
            } else {
                return super.i(view, i, bundle);
            }
        }
        dkd dkdVar = this.e;
        dkdVar.f((dkb) dkdVar.f.a(), false, this.f);
        return true;
    }
}
