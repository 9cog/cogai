package defpackage;

import com.google.intelligence.micore.pir.core.PirClientModuleJNI;
import com.google.intelligence.micore.pir.core.PirClientSwig;
import java.io.File;
import java.util.Locale;
/* compiled from: PG */
/* renamed from: meb  reason: default package */
/* loaded from: classes.dex */
final class meb extends mds {
    final /* synthetic */ mei e;
    private final mdj f;
    private final PirClientSwig g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public meb(mei meiVar, nim nimVar, mdj mdjVar, PirClientSwig pirClientSwig, obe obeVar) {
        super(meiVar, nimVar, obeVar);
        this.e = meiVar;
        this.f = mdjVar;
        this.g = pirClientSwig;
    }

    @Override // defpackage.mdp, defpackage.mdl
    public final /* synthetic */ mdl a() {
        mes mesVar;
        super.j();
        mmd mmdVar = this.f.d;
        if (mmdVar == null) {
            mmdVar = mmd.a;
        }
        mei meiVar = this.e;
        int i = meiVar.f.g;
        int i2 = mmdVar.b;
        if (i >= 0 && i < i2) {
            try {
                kzz b = kzz.b(meiVar.b);
                PirClientSwig pirClientSwig = this.g;
                PirClientModuleJNI.PirClientSwig_beginSession(pirClientSwig.a, pirClientSwig, this.e.f.g);
                mei meiVar2 = this.e;
                mns createBuilder = lvz.a.createBuilder();
                lvw lvwVar = lvw.a;
                if (!createBuilder.b.isMutable()) {
                    createBuilder.o();
                }
                lvz lvzVar = (lvz) createBuilder.b;
                lvwVar.getClass();
                lvzVar.d = lvwVar;
                lvzVar.c = 3;
                meiVar2.g(createBuilder, b);
                mei meiVar3 = this.e;
                PirClientSwig pirClientSwig2 = this.g;
                kzz b2 = kzz.b(meiVar3.b);
                byte[] PirClientSwig_createRequest = PirClientModuleJNI.PirClientSwig_createRequest(pirClientSwig2.a, pirClientSwig2);
                if (PirClientSwig_createRequest == null) {
                    mesVar = null;
                } else {
                    try {
                        mesVar = (mes) mnz.parseFrom(mes.a, PirClientSwig_createRequest, mnl.a());
                    } catch (mor e) {
                        throw new RuntimeException("Unable to parse com.google.intelligence.micore.pir.PirRequest protocol message.", e);
                    }
                }
                mei meiVar4 = this.e;
                mns createBuilder2 = lvz.a.createBuilder();
                lvx lvxVar = lvx.a;
                if (!createBuilder2.b.isMutable()) {
                    createBuilder2.o();
                }
                lvz lvzVar2 = (lvz) createBuilder2.b;
                lvxVar.getClass();
                lvzVar2.d = lvxVar;
                lvzVar2.c = 4;
                meiVar4.g(createBuilder2, b2);
                this.e.j.b("Request=%s", mesVar);
                obe obeVar = this.d;
                mns createBuilder3 = mfz.a.createBuilder();
                mns createBuilder4 = mfy.a.createBuilder();
                if (!createBuilder4.b.isMutable()) {
                    createBuilder4.o();
                }
                mfy mfyVar = (mfy) createBuilder4.b;
                mesVar.getClass();
                mfyVar.c = mesVar;
                mfyVar.b |= 1;
                if (!createBuilder3.b.isMutable()) {
                    createBuilder3.o();
                }
                mfz mfzVar = (mfz) createBuilder3.b;
                mfy mfyVar2 = (mfy) createBuilder4.m();
                mfyVar2.getClass();
                mfzVar.c = mfyVar2;
                mfzVar.b = 2;
                obeVar.d((mfz) createBuilder3.m());
                return this;
            } catch (Exception e2) {
                nqj nqjVar = new nqj();
                nqjVar.b = e2;
                nqjVar.a = "Failed to begin PIR session.";
                nqjVar.c = lwf.BEGIN_SESSION_FAILED;
                throw new mel(nqjVar);
            }
        }
        nqj nqjVar2 = new nqj();
        nqjVar2.a = "Invalid entry index in Pir Uri";
        nqjVar2.c = lwf.INVALID_ENTRY_INDEX;
        throw new mel(nqjVar2);
    }

    @Override // defpackage.mdl
    public final String c() {
        return "SelectingFile";
    }

    @Override // defpackage.mdp
    public final lwb e() {
        return lwb.SELECTING_FILE;
    }

    @Override // defpackage.mdp
    public final mdp i(mgt mgtVar) {
        boolean z;
        boolean z2;
        this.e.e();
        int i = mgtVar.b;
        int D = a.D(i);
        if (D != 0) {
            int i2 = D - 1;
            if (i2 != 0) {
                if (i2 == 1) {
                    if (i == 2) {
                        mgr mgrVar = (mgr) mgtVar.c;
                    } else {
                        mgr mgrVar2 = mgr.a;
                    }
                    nqj nqjVar = new nqj();
                    nqjVar.a = "Select File failed";
                    nqjVar.c = lwf.SELECT_FILE_FAILED;
                    throw new mel(nqjVar);
                }
                throw new IllegalStateException(String.format(Locale.US, "Unrecognized output: %s", mgb.b(a.D(mgtVar.b))));
            }
            if (i == 1) {
                mgs mgsVar = (mgs) mgtVar.c;
            } else {
                mgs mgsVar2 = mgs.a;
            }
            try {
                mdj mdjVar = this.f;
                long length = ((File) this.e.l.a).length();
                long g = mgb.g(mdjVar);
                long h = mgb.h(mdjVar);
                if (length % g == 0) {
                    z = true;
                } else {
                    z = false;
                }
                hgz.ai(z, "byteOffset %s is not a multiple of chunk size %s", length, g);
                if (length >= 0 && length < h) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                hgz.ai(z2, "byteOffset %s must be at least 0 and less than %s", length, h);
                long j = length / g;
                mei meiVar = this.e;
                return new mdx(meiVar, this.c, this.f, this.g, this.d, (int) j, meiVar.i);
            } catch (Exception e) {
                try {
                    this.e.l.z();
                    nqj nqjVar2 = new nqj();
                    nqjVar2.b = e;
                    nqjVar2.a = "Failed to resume partial download, may be corrupt or already complete. The output has been deleted so subsequent retries start from scratch.";
                    nqjVar2.c = lwf.BAD_PARTIAL_DOWNLOAD;
                    throw new mel(nqjVar2);
                } catch (Exception e2) {
                    nqj nqjVar3 = new nqj();
                    nqjVar3.b = e2;
                    nqjVar3.a = "Failed to delete the partially downloaded file after detecting a corruption.";
                    nqjVar3.c = lwf.FAILED_TO_DELETE_PARTIAL_DOWNLOAD;
                    throw new mel(nqjVar3);
                }
            }
        }
        throw null;
    }
}
