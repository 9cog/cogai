package defpackage;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.text.style.ClickableSpan;
import android.util.Log;
import android.view.View;
import j$.util.Objects;
/* compiled from: PG */
/* renamed from: kcn  reason: default package */
/* loaded from: classes.dex */
public final class kcn extends ClickableSpan {
    final /* synthetic */ String a;
    final /* synthetic */ Activity b;
    final /* synthetic */ String c;

    public kcn(String str, Activity activity, String str2) {
        this.a = str;
        this.b = activity;
        this.c = str2;
    }

    @Override // android.text.style.ClickableSpan
    public final void onClick(View view) {
        kcs kcsVar = new kcs();
        String str = this.a;
        if (str != null) {
            kgj.n(this.b, str);
        } else {
            try {
                Activity activity = this.b;
                String str2 = this.c;
                Objects.requireNonNull(activity);
                if (str2 != null && !str2.isEmpty()) {
                    Intent putExtra = new Intent("com.google.android.gms.accountsettings.action.VIEW_SETTINGS").setPackage("com.google.android.gms").putExtra("extra.accountName", str2).putExtra("extra.screenId", 500);
                    if (putExtra.resolveActivity(activity.getPackageManager()) == null) {
                        hnd.N(activity);
                    } else {
                        activity.startActivityForResult(putExtra, 0);
                    }
                }
                hnd.N(activity);
            } catch (jip e) {
                Log.e("ResourceUtils", "No app found to open URL: ".concat(String.valueOf(e.a)));
            }
        }
        Activity activity2 = this.b;
        kgj kgjVar = kcr.c;
        Context context = kcr.b;
        kcr.d();
        lzt e2 = lzt.e();
        mns createBuilder = muy.a.createBuilder();
        if (!createBuilder.b.isMutable()) {
            createBuilder.o();
        }
        ((muy) createBuilder.b).b = a.G(2);
        if (!createBuilder.b.isMutable()) {
            createBuilder.o();
        }
        ((muy) createBuilder.b).c = mic.K(4);
        e2.d((muy) createBuilder.m(), kcsVar.b(), kcsVar.a(), activity2);
    }
}
