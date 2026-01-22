package defpackage;

import java.util.ArrayList;
import java.util.Set;
/* compiled from: PG */
/* renamed from: exr  reason: default package */
/* loaded from: classes.dex */
final class exr extends ogp implements ofx {
    final /* synthetic */ eya a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public exr(eya eyaVar) {
        super(2);
        this.a = eyaVar;
    }

    @Override // defpackage.ofx
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        String str = (String) obj;
        boolean booleanValue = ((Boolean) obj2).booleanValue();
        ogo.e(str, "key");
        String str2 = (String) ewd.a.get(str);
        if (str2 != null) {
            eya eyaVar = this.a;
            ogl.s(eyaVar.d, null, null, new exq(eyaVar, str2, booleanValue, null, 1, null), 3);
        } else if (ogo.i(str, "echo_pref_key_master_suggestions_enabled")) {
            Set c = this.a.i.c();
            ArrayList<String> arrayList = new ArrayList();
            for (Object obj3 : c) {
                if (!ewd.a.values().contains((String) obj3)) {
                    arrayList.add(obj3);
                }
            }
            eya eyaVar2 = this.a;
            for (String str3 : arrayList) {
                ogl.s(eyaVar2.d, null, null, new exq(eyaVar2, str3, booleanValue, null, 0), 3);
            }
        }
        return ocn.a;
    }
}
