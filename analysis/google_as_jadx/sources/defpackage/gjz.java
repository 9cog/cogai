package defpackage;

import java.util.HashMap;
/* compiled from: PG */
/* renamed from: gjz  reason: default package */
/* loaded from: classes.dex */
public class gjz implements nft {
    public /* synthetic */ void a(gjs gjsVar, obe obeVar) {
        throw null;
    }

    public /* synthetic */ void b(gkn gknVar, obe obeVar) {
        throw null;
    }

    public /* synthetic */ void c(gkp gkpVar, obe obeVar) {
        throw null;
    }

    public /* synthetic */ void d(obe obeVar) {
        throw null;
    }

    public /* synthetic */ void e(obe obeVar) {
        throw null;
    }

    @Override // defpackage.nft
    public final par f() {
        njz njzVar = gkb.a;
        if (njzVar == null) {
            synchronized (gkb.class) {
                njzVar = gkb.a;
                if (njzVar == null) {
                    par parVar = new par("java.com.google.android.apps.miphone.aiai.speech.languagepacks.settings.grpc.LanguagePackDownloader");
                    parVar.j(gkb.a());
                    parVar.j(gkb.e());
                    parVar.j(gkb.c());
                    parVar.j(gkb.b());
                    parVar.j(gkb.d());
                    njzVar = new njz(parVar);
                    gkb.a = njzVar;
                }
            }
        }
        HashMap hashMap = new HashMap();
        njc a = gkb.a();
        obd obdVar = new obd(new gka(this, 0));
        String str = njzVar.a;
        nxl.s(a, obdVar, str, hashMap);
        nxl.s(gkb.e(), new obd(new gka(this, 1)), str, hashMap);
        nxl.s(gkb.c(), new obd(new gka(this, 2)), str, hashMap);
        nxl.s(gkb.b(), new obd(new gka(this, 3)), str, hashMap);
        nxl.s(gkb.d(), new obd(new gka(this, 4)), str, hashMap);
        return nxl.S(str, njzVar, hashMap);
    }
}
