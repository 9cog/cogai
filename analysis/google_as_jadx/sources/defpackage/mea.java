package defpackage;

import com.google.intelligence.micore.pir.core.PirClientModuleJNI;
import com.google.intelligence.micore.pir.core.PirClientSwig;
import java.util.Locale;
/* compiled from: PG */
/* renamed from: mea  reason: default package */
/* loaded from: classes.dex */
final class mea extends mds {
    final /* synthetic */ mei e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mea(mei meiVar, nim nimVar, obe obeVar) {
        super(meiVar, nimVar, obeVar);
        this.e = meiVar;
    }

    @Override // defpackage.mdp, defpackage.mdl
    public final /* synthetic */ mdl a() {
        super.j();
        mns createBuilder = mfz.a.createBuilder();
        mns createBuilder2 = mfx.a.createBuilder();
        if (!createBuilder2.b.isMutable()) {
            createBuilder2.o();
        }
        mei meiVar = this.e;
        mnz mnzVar = createBuilder2.b;
        ((mfx) mnzVar).b = meiVar.f.e;
        if (!mnzVar.isMutable()) {
            createBuilder2.o();
        }
        ((mfx) createBuilder2.b).c = meiVar.f.f;
        if (!createBuilder.b.isMutable()) {
            createBuilder.o();
        }
        obe obeVar = this.d;
        mfz mfzVar = (mfz) createBuilder.b;
        mfx mfxVar = (mfx) createBuilder2.m();
        mfxVar.getClass();
        mfzVar.c = mfxVar;
        mfzVar.b = 1;
        obeVar.d((mfz) createBuilder.m());
        return this;
    }

    @Override // defpackage.mdl
    public final String c() {
        return "SelectingDatabase";
    }

    @Override // defpackage.mdp
    public final lwb e() {
        return lwb.SELECTING_DATABASE;
    }

    @Override // defpackage.mdp
    public final mdp h(mgq mgqVar) {
        mgp mgpVar;
        byte[] byteArray;
        mgo mgoVar;
        this.e.e();
        int i = mgqVar.b;
        int D = a.D(i);
        PirClientSwig pirClientSwig = null;
        if (D != 0) {
            int i2 = D - 1;
            if (i2 != 0) {
                if (i2 == 1) {
                    if (i == 2) {
                        mgoVar = (mgo) mgqVar.c;
                    } else {
                        mgoVar = mgo.a;
                    }
                    if (mgm.a(mgoVar.b).ordinal() != 0) {
                        nqj nqjVar = new nqj();
                        nqjVar.c("Select Database failed; unrecognized error code: %s", mgm.a(mgoVar.b));
                        nqjVar.c = lwf.UNRECOGNIZED_SELECT_DATABASE_FAILURE;
                        throw new mel(nqjVar);
                    }
                    nqj nqjVar2 = new nqj();
                    nqjVar2.a = "Select Database failed; no such database";
                    nqjVar2.c = lwf.NO_SUCH_DATABASE;
                    throw new mel(nqjVar2);
                }
                throw new IllegalStateException(String.format(Locale.US, "Unrecognized output: %s", mgb.b(a.D(mgqVar.b))));
            }
            if (i == 1) {
                mgpVar = (mgp) mgqVar.c;
            } else {
                mgpVar = mgp.a;
            }
            mdj mdjVar = mgpVar.b;
            if (mdjVar == null) {
                mdjVar = mdj.a;
            }
            mdj mdjVar2 = mdjVar;
            if (mdjVar2 == null) {
                byteArray = null;
            } else {
                byteArray = mdjVar2.toByteArray();
            }
            long PirClientSwig_create = PirClientModuleJNI.PirClientSwig_create(byteArray);
            if (PirClientSwig_create != 0) {
                pirClientSwig = new PirClientSwig(PirClientSwig_create);
            }
            return new meb(this.e, this.c, mdjVar2, pirClientSwig, this.d);
        }
        throw null;
    }
}
