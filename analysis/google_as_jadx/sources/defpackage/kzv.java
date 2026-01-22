package defpackage;

import java.util.regex.Matcher;
/* compiled from: PG */
/* renamed from: kzv  reason: default package */
/* loaded from: classes.dex */
final class kzv extends kyj {
    final /* synthetic */ bdy g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kzv(mjx mjxVar, CharSequence charSequence, bdy bdyVar) {
        super(mjxVar, charSequence);
        this.g = bdyVar;
    }

    @Override // defpackage.kyj
    public final int a(int i) {
        return ((Matcher) this.g.a).end();
    }

    @Override // defpackage.kyj
    public final int b(int i) {
        if (((Matcher) this.g.a).find(i)) {
            return ((Matcher) this.g.a).start();
        }
        return -1;
    }
}
