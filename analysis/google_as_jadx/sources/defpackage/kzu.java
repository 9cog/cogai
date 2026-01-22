package defpackage;

import java.util.Iterator;
/* compiled from: PG */
/* renamed from: kzu  reason: default package */
/* loaded from: classes.dex */
public final class kzu implements kzx {
    final /* synthetic */ Object a;
    private final /* synthetic */ int b;

    public kzu(Object obj, int i) {
        this.b = i;
        this.a = obj;
    }

    @Override // defpackage.kzx
    public final /* synthetic */ Iterator a(mjx mjxVar, CharSequence charSequence) {
        int i = this.b;
        if (i != 0) {
            if (i != 1) {
                return new kzv(mjxVar, charSequence, ((kyu) this.a).a(charSequence));
            }
            return new kzs(mjxVar, charSequence, (kyt) this.a);
        }
        return new kzt(mjxVar, charSequence, (String) this.a);
    }
}
