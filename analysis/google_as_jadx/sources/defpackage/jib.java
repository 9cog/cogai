package defpackage;

import android.os.Parcel;
/* compiled from: PG */
/* renamed from: jib  reason: default package */
/* loaded from: classes.dex */
public final /* synthetic */ class jib implements lzc {
    public final /* synthetic */ String a;
    public final /* synthetic */ jhr b;
    public final /* synthetic */ jgz c;
    public final /* synthetic */ Object d;
    private final /* synthetic */ int e;

    public /* synthetic */ jib(String str, jhr jhrVar, jgz jgzVar, jif jifVar, int i) {
        this.e = i;
        this.a = str;
        this.b = jhrVar;
        this.c = jgzVar;
        this.d = jifVar;
    }

    /* JADX WARN: Type inference failed for: r8v11, types: [java.util.concurrent.Future, java.lang.Object] */
    @Override // defpackage.lzc
    public final man a(Object obj) {
        if (this.e != 0) {
            Void r8 = (Void) obj;
            jif jifVar = (jif) mgb.P(this.d);
            if (jifVar.c.isEmpty()) {
                return mai.a;
            }
            String str = this.a;
            jhr jhrVar = this.b;
            jgz jgzVar = this.c;
            return lys.h(maf.q(lys.g(maf.q(jhv.b(jgzVar).a()), new jhu(jhrVar.c, 2), jgzVar.b())), new jib(str, jhrVar, jgzVar, jifVar, 0), jgzVar.b());
        }
        String str2 = this.a;
        if (!((String) obj).equals(str2)) {
            return mai.a;
        }
        if (jic.a.containsKey(new kzj(this.b.c, str2))) {
            return mai.a;
        }
        Object obj2 = this.d;
        ico d = this.c.d();
        final String str3 = ((jif) obj2).c;
        hgz.at(str3);
        nzi nziVar = new nzi((byte[]) null);
        nziVar.b = new hlb() { // from class: hoc
            @Override // defpackage.hlb
            public final void a(Object obj3, Object obj4) {
                int i = hod.i;
                hof hofVar = new hof((ico) obj4);
                hog hogVar = (hog) ((hoh) obj3).q();
                Parcel a = hogVar.a();
                bjq.e(a, hofVar);
                a.writeString(str3);
                hogVar.z(5, a);
            }
        };
        return ico.h(((hjr) d.a).b(nziVar.d()));
    }

    public /* synthetic */ jib(jgz jgzVar, man manVar, jhr jhrVar, String str, int i) {
        this.e = i;
        this.c = jgzVar;
        this.d = manVar;
        this.b = jhrVar;
        this.a = str;
    }
}
