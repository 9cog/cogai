package defpackage;

import java.io.File;
import java.util.Locale;
/* compiled from: PG */
/* renamed from: jnz  reason: default package */
/* loaded from: classes.dex */
public final /* synthetic */ class jnz implements kza {
    public final /* synthetic */ Object a;
    private final /* synthetic */ int b;

    public /* synthetic */ jnz(Object obj, int i) {
        this.b = i;
        this.a = obj;
    }

    @Override // defpackage.kza
    public final Object a(Object obj) {
        int i = this.b;
        if (i != 0) {
            if (i != 1) {
                lgq lgqVar = (lgq) obj;
                Object obj2 = this.a;
                ((joc) obj2).c.a(jjc.z);
                return lgqVar;
            }
            mdc mdcVar = (mdc) obj;
            lph lphVar = joc.a;
            String str = mdcVar.d;
            return new jkw(Locale.forLanguageTag(str), mdcVar.f, 3, jna.b(mdcVar), jna.a(mdcVar), 0L, kyi.a, kzi.h(new jku(((File) this.a).getAbsolutePath())));
        }
        lgq lgqVar2 = (lgq) obj;
        Object obj3 = this.a;
        ((joc) obj3).c.a(jjc.B);
        return lgqVar2;
    }
}
