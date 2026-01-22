package defpackage;

import android.content.Context;
import android.content.res.Resources;
import com.google.android.apps.miphone.aiai.common.settings.service.SettingsService;
import com.google.android.as.R;
import j$.util.Optional;
/* compiled from: PG */
/* renamed from: cqi  reason: default package */
/* loaded from: classes.dex */
public final class cqi implements cpq {
    static final /* synthetic */ ohs[] a;
    public final String b;
    public final String c;
    public final String d;
    private final okh e;
    private final efs f;
    private final String g;
    private final String h;

    static {
        ogs ogsVar = new ogs(cqi.class, "settingsService", "getSettingsService()Lkotlinx/coroutines/Deferred;");
        int i = ogx.a;
        a = new ohs[]{ogsVar};
    }

    public cqi(Context context, aaz aazVar, okh okhVar) {
        ogo.e(context, "context");
        this.e = okhVar;
        cqe cqeVar = cqe.a;
        ogo.e(context, "<this>");
        ogo.e(context, "context");
        this.f = new efs(new efn(context, 0), aazVar, cqeVar, new efo(SettingsService.class, 0));
        Resources resources = context.getResources();
        cps cpsVar = cpv.a;
        String string = resources.getString(R.string.captions_settings_enable_for_calls_key);
        ogo.d(string, "getString(...)");
        this.g = string;
        String string2 = context.getResources().getString(R.string.captions_settings_did_use_calls_key);
        ogo.d(string2, "getString(...)");
        this.h = string2;
        String string3 = context.getResources().getString(R.string.captions_last_confirmation_dialog_choice_type_key);
        ogo.d(string3, "getString(...)");
        this.b = string3;
        String string4 = context.getResources().getString(R.string.captions_last_confirmation_dialog_choice_time_key);
        ogo.d(string4, "getString(...)");
        this.c = string4;
        String string5 = context.getResources().getString(R.string.captions_last_confirmation_dialog_choice_package_key);
        ogo.d(string5, "getString(...)");
        this.d = string5;
    }

    private final man g(elm elmVar, oft oftVar) {
        return ogy.ak(this.e, new cqb(oftVar, this, elmVar, null));
    }

    private final man h(elm elmVar, String str, Object obj, oga ogaVar) {
        return g(elmVar, new cqh(ogaVar, str, obj, elmVar, 0));
    }

    @Override // defpackage.cpq
    public final man a(String str, boolean z) {
        ogo.e(str, "key");
        elm elmVar = new elm(obr.y(str), null, null, null, null, 30);
        return ogy.ak(this.e, new cqc(new cqh(cqa.a, str, Boolean.valueOf(z), elmVar, 1), this, elmVar, str, null));
    }

    @Override // defpackage.cpq
    public final man b(String str, boolean z) {
        ogo.e(str, "key");
        return h(new elm(obr.y(str), null, null, null, null, 30), str, Boolean.valueOf(z), cqd.a);
    }

    @Override // defpackage.cpq
    public final man c(cps cpsVar) {
        ogo.e(cpsVar, "newState");
        String str = this.g;
        return h(new elm(null, null, null, obr.y(str), null, 23), str, cpsVar.name(), cqg.a);
    }

    @Override // defpackage.cpq
    public final man d(cpo cpoVar) {
        String str;
        elm elmVar = new elm(null, null, obr.y(this.c), obr.aW(new String[]{this.b, this.d}), null, 19);
        Optional optional = cpoVar.c;
        if (optional != null) {
            cps cpsVar = cpv.a;
            str = (String) ogy.d(optional, null);
        } else {
            str = null;
        }
        long j = cpoVar.d;
        cpn cpnVar = cpoVar.b;
        if (cpnVar == null) {
            cpnVar = cpv.c;
        }
        return g(elmVar, new cqf(this, cpnVar, elmVar, j, str));
    }

    @Override // defpackage.cpq
    public final man e() {
        return b(this.h, true);
    }

    public final okn f() {
        return this.f.g(a[0]);
    }
}
