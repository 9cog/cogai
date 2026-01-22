package defpackage;

import android.text.TextUtils;
import java.util.ArrayList;
import java.util.Locale;
/* compiled from: PG */
/* renamed from: mjs  reason: default package */
/* loaded from: classes.dex */
public final class mjs implements mjf {
    private final lgq a;

    public mjs(lgq lgqVar) {
        this.a = lgqVar;
    }

    @Override // defpackage.mjf
    public final kzi a() {
        return kyi.a;
    }

    @Override // defpackage.mjf
    public final String b(CharSequence charSequence) {
        ArrayList arrayList = new ArrayList();
        int i = 0;
        while (true) {
            lgq lgqVar = this.a;
            if (i < ((lmc) lgqVar).c) {
                arrayList.add(((Locale) lgqVar.get(i)).getLanguage());
                i++;
            } else {
                return TextUtils.join(",", arrayList);
            }
        }
    }
}
