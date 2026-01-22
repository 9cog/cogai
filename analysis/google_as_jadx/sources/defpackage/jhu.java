package defpackage;

import j$.util.DesugarCollections;
import java.util.Map;
/* compiled from: PG */
/* renamed from: jhu  reason: default package */
/* loaded from: classes.dex */
public final /* synthetic */ class jhu implements kza {
    public final /* synthetic */ String a;
    private final /* synthetic */ int b;

    public /* synthetic */ jhu(String str, int i) {
        this.b = i;
        this.a = str;
    }

    @Override // defpackage.kza
    public final Object a(Object obj) {
        int i = this.b;
        if (i != 0) {
            if (i != 1) {
                int i2 = jhv.a;
                String str = this.a;
                jhl jhlVar = jhl.a;
                str.getClass();
                mpf mpfVar = ((jhq) obj).b;
                if (mpfVar.containsKey(str)) {
                    jhlVar = (jhl) mpfVar.get(str);
                }
                return jhlVar.d;
            }
            int i3 = jhv.a;
            mns createBuilder = jhq.a.createBuilder();
            for (Map.Entry entry : DesugarCollections.unmodifiableMap(((jhq) obj).b).entrySet()) {
                String str2 = this.a;
                jhl jhlVar2 = (jhl) entry.getValue();
                mns createBuilder2 = jhl.a.createBuilder();
                if (!jhlVar2.d.equals(str2)) {
                    String str3 = jhlVar2.d;
                    if (!createBuilder2.b.isMutable()) {
                        createBuilder2.o();
                    }
                    jhl jhlVar3 = (jhl) createBuilder2.b;
                    str3.getClass();
                    jhlVar3.b |= 1;
                    jhlVar3.d = str3;
                }
                for (String str4 : jhlVar2.c) {
                    if (!str4.equals(str2)) {
                        if (!createBuilder2.b.isMutable()) {
                            createBuilder2.o();
                        }
                        jhl jhlVar4 = (jhl) createBuilder2.b;
                        str4.getClass();
                        moo mooVar = jhlVar4.c;
                        if (!mooVar.c()) {
                            jhlVar4.c = mnz.mutableCopy(mooVar);
                        }
                        jhlVar4.c.add(str4);
                    }
                }
                String str5 = (String) entry.getKey();
                jhl jhlVar5 = (jhl) createBuilder2.m();
                str5.getClass();
                jhlVar5.getClass();
                if (!createBuilder.b.isMutable()) {
                    createBuilder.o();
                }
                jhq jhqVar = (jhq) createBuilder.b;
                mpf mpfVar2 = jhqVar.b;
                if (!mpfVar2.b) {
                    jhqVar.b = mpfVar2.a();
                }
                jhqVar.b.put(str5, jhlVar5);
            }
            return (jhq) createBuilder.m();
        }
        int i4 = jhv.a;
        jhl jhlVar6 = jhl.a;
        mpf mpfVar3 = ((jhq) obj).b;
        String str6 = this.a;
        if (mpfVar3.containsKey(str6)) {
            jhlVar6 = (jhl) mpfVar3.get(str6);
        }
        return jhlVar6.c;
    }
}
