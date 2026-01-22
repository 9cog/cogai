package defpackage;

import java.io.IOException;
import java.util.Iterator;
/* compiled from: PG */
/* renamed from: mns  reason: default package */
/* loaded from: classes.dex */
public class mns extends mmg implements mpl {
    public final mnz a;
    public mnz b;

    public mns() {
        throw null;
    }

    private static void ap(Object obj, Object obj2) {
        mpt.a.b(obj).h(obj, obj2);
    }

    public final void A(Iterable iterable) {
        if (!this.b.isMutable()) {
            o();
        }
        fos fosVar = (fos) this.b;
        fos fosVar2 = fos.a;
        moo mooVar = fosVar.Y;
        if (!mooVar.c()) {
            fosVar.Y = mnz.mutableCopy(mooVar);
        }
        mmh.addAll(iterable, fosVar.Y);
    }

    public final void B(Iterable iterable) {
        if (!this.b.isMutable()) {
            o();
        }
        fos fosVar = (fos) this.b;
        fos fosVar2 = fos.a;
        mof mofVar = fosVar.P;
        if (!mofVar.c()) {
            fosVar.P = mnz.mutableCopy(mofVar);
        }
        mmh.addAll(iterable, fosVar.P);
    }

    public final void C(Iterable iterable) {
        if (!this.b.isMutable()) {
            o();
        }
        fos fosVar = (fos) this.b;
        fos fosVar2 = fos.a;
        mof mofVar = fosVar.O;
        if (!mofVar.c()) {
            fosVar.O = mnz.mutableCopy(mofVar);
        }
        mmh.addAll(iterable, fosVar.O);
    }

    public final void D(fos fosVar) {
        if (!this.b.isMutable()) {
            o();
        }
        fos fosVar2 = (fos) this.b;
        fos fosVar3 = fos.a;
        fosVar.getClass();
        moo mooVar = fosVar2.e;
        if (!mooVar.c()) {
            fosVar2.e = mnz.mutableCopy(mooVar);
        }
        fosVar2.e.add(fosVar);
    }

    public final void E(foz fozVar) {
        if (!this.b.isMutable()) {
            o();
        }
        foy foyVar = (foy) this.b;
        foy foyVar2 = foy.a;
        fozVar.getClass();
        foyVar.a();
        foyVar.e.add(fozVar);
    }

    public final void F(fov fovVar) {
        if (!this.b.isMutable()) {
            o();
        }
        foz fozVar = (foz) this.b;
        foz fozVar2 = foz.a;
        fovVar.getClass();
        fozVar.a();
        fozVar.d.add(fovVar);
    }

    public final void G(fpa fpaVar) {
        if (!this.b.isMutable()) {
            o();
        }
        foz fozVar = (foz) this.b;
        foz fozVar2 = foz.a;
        fpaVar.getClass();
        fozVar.b();
        fozVar.e.add(fpaVar);
    }

    public final void H(int i) {
        if (!this.b.isMutable()) {
            o();
        }
        fpa fpaVar = (fpa) this.b;
        fpa fpaVar2 = fpa.a;
        fpaVar.a();
        fpaVar.e.g(i);
    }

    public final void I(fow fowVar) {
        if (!this.b.isMutable()) {
            o();
        }
        fpa fpaVar = (fpa) this.b;
        fpa fpaVar2 = fpa.a;
        fowVar.getClass();
        fpaVar.b();
        fpaVar.c.add(fowVar);
    }

    public final void J(Iterable iterable) {
        if (!this.b.isMutable()) {
            o();
        }
        gaw gawVar = (gaw) this.b;
        gaw gawVar2 = gaw.a;
        moo mooVar = gawVar.f;
        if (!mooVar.c()) {
            gawVar.f = mnz.mutableCopy(mooVar);
        }
        mmh.addAll(iterable, gawVar.f);
    }

    public final void K(gbc gbcVar) {
        if (!this.b.isMutable()) {
            o();
        }
        gaw gawVar = (gaw) this.b;
        gaw gawVar2 = gaw.a;
        gbcVar.getClass();
        moo mooVar = gawVar.c;
        if (!mooVar.c()) {
            gawVar.c = mnz.mutableCopy(mooVar);
        }
        gawVar.c.add(gbcVar);
    }

    public final void L(Iterable iterable) {
        if (!this.b.isMutable()) {
            o();
        }
        gba gbaVar = (gba) this.b;
        mog mogVar = gba.a;
        mof mofVar = gbaVar.d;
        if (!mofVar.c()) {
            gbaVar.d = mnz.mutableCopy(mofVar);
        }
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            gbaVar.d.g(((gax) it.next()).D);
        }
    }

    public final void M(Iterable iterable) {
        if (!this.b.isMutable()) {
            o();
        }
        gbc gbcVar = (gbc) this.b;
        gbc gbcVar2 = gbc.a;
        gbcVar.a();
        mmh.addAll(iterable, gbcVar.d);
    }

    public final void N(Iterable iterable) {
        if (!this.b.isMutable()) {
            o();
        }
        gbc gbcVar = (gbc) this.b;
        gbc gbcVar2 = gbc.a;
        gbcVar.b();
        mmh.addAll(iterable, gbcVar.c);
    }

    public final void O(gay gayVar) {
        if (!this.b.isMutable()) {
            o();
        }
        gbc gbcVar = (gbc) this.b;
        gbc gbcVar2 = gbc.a;
        gayVar.getClass();
        gbcVar.a();
        gbcVar.d.add(gayVar);
    }

    public final void P(String str) {
        if (!this.b.isMutable()) {
            o();
        }
        gbc gbcVar = (gbc) this.b;
        gbc gbcVar2 = gbc.a;
        moo mooVar = gbcVar.e;
        if (!mooVar.c()) {
            gbcVar.e = mnz.mutableCopy(mooVar);
        }
        gbcVar.e.add(str);
    }

    public final void Q(gay gayVar) {
        if (!this.b.isMutable()) {
            o();
        }
        gbc gbcVar = (gbc) this.b;
        gbc gbcVar2 = gbc.a;
        gayVar.getClass();
        gbcVar.b();
        gbcVar.c.add(gayVar);
    }

    public final void R(hue hueVar) {
        if (!this.b.isMutable()) {
            o();
        }
        hug hugVar = (hug) this.b;
        hug hugVar2 = hug.a;
        hueVar.getClass();
        hugVar.a();
        hugVar.h.add(hueVar);
    }

    public final void S(Iterable iterable) {
        if (!this.b.isMutable()) {
            o();
        }
        hvj hvjVar = (hvj) this.b;
        hvj hvjVar2 = hvj.a;
        moo mooVar = hvjVar.o;
        if (!mooVar.c()) {
            hvjVar.o = mnz.mutableCopy(mooVar);
        }
        mmh.addAll(iterable, hvjVar.o);
    }

    public final void T(String str, hvj hvjVar) {
        str.getClass();
        hvjVar.getClass();
        if (!this.b.isMutable()) {
            o();
        }
        hvq hvqVar = hvq.a;
        ((hvq) this.b).a().put(str, hvjVar);
    }

    public final void U(String str) {
        str.getClass();
        if (!this.b.isMutable()) {
            o();
        }
        hvq hvqVar = hvq.a;
        ((hvq) this.b).a().remove(str);
    }

    public final void V(String str, hvy hvyVar) {
        str.getClass();
        hvyVar.getClass();
        if (!this.b.isMutable()) {
            o();
        }
        hwa hwaVar = hwa.a;
        ((hwa) this.b).a().put(str, hvyVar);
    }

    public final void W(String str) {
        str.getClass();
        if (!this.b.isMutable()) {
            o();
        }
        hwa hwaVar = hwa.a;
        ((hwa) this.b).a().remove(str);
    }

    public final void X(String str) {
        if (!this.b.isMutable()) {
            o();
        }
        jcf jcfVar = (jcf) this.b;
        jcf jcfVar2 = jcf.a;
        jcfVar.a();
        jcfVar.d.add(str);
    }

    public final void Y(Iterable iterable) {
        if (!this.b.isMutable()) {
            o();
        }
        jno jnoVar = (jno) this.b;
        mog mogVar = jno.a;
        mof mofVar = jnoVar.g;
        if (!mofVar.c()) {
            jnoVar.g = mnz.mutableCopy(mofVar);
        }
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            jnoVar.g.g(((msv) it.next()).r);
        }
    }

    public final void Z(Iterable iterable) {
        if (!this.b.isMutable()) {
            o();
        }
        jnp jnpVar = (jnp) this.b;
        jnp jnpVar2 = jnp.a;
        moo mooVar = jnpVar.b;
        if (!mooVar.c()) {
            jnpVar.b = mnz.mutableCopy(mooVar);
        }
        mmh.addAll(iterable, jnpVar.b);
    }

    public final void aa(String str, mxu mxuVar) {
        mxuVar.getClass();
        if (!this.b.isMutable()) {
            o();
        }
        jpv jpvVar = (jpv) this.b;
        jpv jpvVar2 = jpv.a;
        mpf mpfVar = jpvVar.b;
        if (!mpfVar.b) {
            jpvVar.b = mpfVar.a();
        }
        new mon(jpvVar.b, jpv.c).put(str, mxuVar);
    }

    public final void ab(mbr mbrVar) {
        if (!this.b.isMutable()) {
            o();
        }
        mbs mbsVar = (mbs) this.b;
        mbs mbsVar2 = mbs.a;
        mbrVar.getClass();
        moo mooVar = mbsVar.b;
        if (!mooVar.c()) {
            mbsVar.b = mnz.mutableCopy(mooVar);
        }
        mbsVar.b.add(mbrVar);
    }

    public final mll ac(int i) {
        return (mll) ((mlm) this.b).b.get(i);
    }

    public final void ad(int i) {
        if (!this.b.isMutable()) {
            o();
        }
        mtw mtwVar = (mtw) this.b;
        mtw mtwVar2 = mtw.a;
        mof mofVar = mtwVar.d;
        if (!mofVar.c()) {
            mtwVar.d = mnz.mutableCopy(mofVar);
        }
        mtwVar.d.g(i - 2);
    }

    public final void ae(mwc mwcVar) {
        if (!this.b.isMutable()) {
            o();
        }
        mvz mvzVar = (mvz) this.b;
        mvz mvzVar2 = mvz.a;
        mwcVar.getClass();
        moo mooVar = mvzVar.b;
        if (!mooVar.c()) {
            mvzVar.b = mnz.mutableCopy(mooVar);
        }
        mvzVar.b.add(mwcVar);
    }

    public final void af(nay nayVar) {
        if (!this.b.isMutable()) {
            o();
        }
        myg mygVar = (myg) this.b;
        myg mygVar2 = myg.a;
        nayVar.getClass();
        moo mooVar = mygVar.e;
        if (!mooVar.c()) {
            mygVar.e = mnz.mutableCopy(mooVar);
        }
        mygVar.e.add(nayVar);
    }

    public final void ag(Iterable iterable) {
        if (!this.b.isMutable()) {
            o();
        }
        myt mytVar = (myt) this.b;
        myt mytVar2 = myt.a;
        moo mooVar = mytVar.d;
        if (!mooVar.c()) {
            mytVar.d = mnz.mutableCopy(mooVar);
        }
        mmh.addAll(iterable, mytVar.d);
    }

    public final void ah(String str, String str2) {
        str.getClass();
        str2.getClass();
        if (!this.b.isMutable()) {
            o();
        }
        myx myxVar = myx.a;
        ((myx) this.b).a().put(str, str2);
    }

    public final void ai(String str, nbj nbjVar) {
        nbjVar.getClass();
        if (!this.b.isMutable()) {
            o();
        }
        nbl nblVar = nbl.a;
        ((nbl) this.b).a().put(str, nbjVar);
    }

    public final void aj(mns mnsVar) {
        if (!this.b.isMutable()) {
            o();
        }
        fnp fnpVar = (fnp) this.b;
        fnt fntVar = (fnt) mnsVar.m();
        fnp fnpVar2 = fnp.a;
        fntVar.getClass();
        fnpVar.b();
        fnpVar.d.add(fntVar);
    }

    public final void ak(mns mnsVar) {
        if (!this.b.isMutable()) {
            o();
        }
        foy foyVar = (foy) this.b;
        foz fozVar = (foz) mnsVar.m();
        foy foyVar2 = foy.a;
        fozVar.getClass();
        foyVar.a();
        foyVar.e.add(fozVar);
    }

    public final void al(mns mnsVar) {
        if (!this.b.isMutable()) {
            o();
        }
        foz fozVar = (foz) this.b;
        fpa fpaVar = (fpa) mnsVar.m();
        foz fozVar2 = foz.a;
        fpaVar.getClass();
        fozVar.b();
        fozVar.e.add(fpaVar);
    }

    public final void am(mns mnsVar) {
        if (!this.b.isMutable()) {
            o();
        }
        fpe fpeVar = (fpe) this.b;
        fpf fpfVar = (fpf) mnsVar.m();
        fpe fpeVar2 = fpe.a;
        fpfVar.getClass();
        fpeVar.a();
        fpeVar.c.add(fpfVar);
    }

    public final void an(mnu mnuVar) {
        if (!this.b.isMutable()) {
            o();
        }
        hum humVar = (hum) this.b;
        hul hulVar = (hul) mnuVar.m();
        hum humVar2 = hum.a;
        hulVar.getClass();
        moo mooVar = humVar.h;
        if (!mooVar.c()) {
            humVar.h = mnz.mutableCopy(mooVar);
        }
        humVar.h.add(hulVar);
    }

    public final void ao(mns mnsVar) {
        if (!this.b.isMutable()) {
            o();
        }
        ncm ncmVar = (ncm) this.b;
        ncl nclVar = (ncl) mnsVar.m();
        ncm ncmVar2 = ncm.a;
        nclVar.getClass();
        moo mooVar = ncmVar.b;
        if (!mooVar.c()) {
            ncmVar.b = mnz.mutableCopy(mooVar);
        }
        ncmVar.b.add(nclVar);
    }

    @Override // defpackage.mmg
    protected final /* synthetic */ mmg b(mmh mmhVar) {
        q((mnz) mmhVar);
        return this;
    }

    @Override // defpackage.mpl
    public final /* synthetic */ mpk getDefaultInstanceForType() {
        return this.a;
    }

    @Override // defpackage.mmg
    public final /* bridge */ /* synthetic */ mmg h(byte[] bArr, int i, mnl mnlVar) {
        r(bArr, i, mnlVar);
        return this;
    }

    @Override // defpackage.mmg
    /* renamed from: i */
    public final mns clone() {
        mns newBuilderForType = this.a.newBuilderForType();
        newBuilderForType.b = n();
        return newBuilderForType;
    }

    @Override // defpackage.mpl
    public final boolean isInitialized() {
        boolean isInitialized;
        isInitialized = mnz.isInitialized(this.b, false);
        return isInitialized;
    }

    @Override // defpackage.mpj
    /* renamed from: j */
    public final mnz m() {
        mnz n = n();
        if (n.isInitialized()) {
            return n;
        }
        throw new mqh();
    }

    @Override // defpackage.mpj
    /* renamed from: k */
    public mnz n() {
        if (!this.b.isMutable()) {
            return this.b;
        }
        this.b.makeImmutable();
        return this.b;
    }

    public final mnz l() {
        return this.a.newMutableInstance();
    }

    public void o() {
        mnz l = l();
        ap(l, this.b);
        this.b = l;
    }

    @Override // defpackage.mmg, defpackage.mpj
    /* renamed from: p */
    public final void g(mnc mncVar, mnl mnlVar) {
        if (!this.b.isMutable()) {
            o();
        }
        try {
            mpt.a.b(this.b).l(this.b, mnd.p(mncVar), mnlVar);
        } catch (RuntimeException e) {
            if (e.getCause() instanceof IOException) {
                throw ((IOException) e.getCause());
            }
            throw e;
        }
    }

    public final void q(mnz mnzVar) {
        if (!this.a.equals(mnzVar)) {
            if (!this.b.isMutable()) {
                o();
            }
            ap(this.b, mnzVar);
        }
    }

    public final void r(byte[] bArr, int i, mnl mnlVar) {
        if (!this.b.isMutable()) {
            o();
        }
        try {
            mpt.a.b(this.b).i(this.b, bArr, 0, i, new mmn(mnlVar));
        } catch (IOException e) {
            throw new RuntimeException("Reading from byte array should not throw IOException.", e);
        } catch (IndexOutOfBoundsException unused) {
            throw new mor("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
        } catch (mor e2) {
            throw e2;
        }
    }

    public final void s(mxi mxiVar) {
        mxi mxiVar2;
        if (!this.b.isMutable()) {
            o();
        }
        bjj bjjVar = (bjj) this.b;
        bjj bjjVar2 = bjj.a;
        mxiVar.getClass();
        mxi mxiVar3 = bjjVar.d;
        if (mxiVar3 != null && mxiVar3 != (mxiVar2 = mxi.a)) {
            mnu mnuVar = (mnu) mxiVar2.createBuilder(mxiVar3);
            mnuVar.q(mxiVar);
            mxiVar = (mxi) mnuVar.n();
        }
        bjjVar.d = mxiVar;
        bjjVar.b |= 2;
    }

    public final void t(Iterable iterable) {
        if (!this.b.isMutable()) {
            o();
        }
        fnp fnpVar = (fnp) this.b;
        fnp fnpVar2 = fnp.a;
        fnpVar.a();
        mmh.addAll(iterable, fnpVar.c);
    }

    public final void u(fow fowVar) {
        if (!this.b.isMutable()) {
            o();
        }
        fnp fnpVar = (fnp) this.b;
        fnp fnpVar2 = fnp.a;
        fowVar.getClass();
        fnpVar.a();
        fnpVar.c.add(fowVar);
    }

    public final void v(Iterable iterable) {
        if (!this.b.isMutable()) {
            o();
        }
        fnq fnqVar = (fnq) this.b;
        fnq fnqVar2 = fnq.a;
        fnqVar.a();
        mmh.addAll(iterable, fnqVar.e);
    }

    public final void w(fnp fnpVar) {
        if (!this.b.isMutable()) {
            o();
        }
        fnq fnqVar = (fnq) this.b;
        fnq fnqVar2 = fnq.a;
        fnpVar.getClass();
        fnqVar.a();
        fnqVar.e.add(fnpVar);
    }

    public final void x(Iterable iterable) {
        if (!this.b.isMutable()) {
            o();
        }
        fnt fntVar = (fnt) this.b;
        fnt fntVar2 = fnt.a;
        fntVar.a();
        mmh.addAll(iterable, fntVar.c);
    }

    public final void y(fot fotVar) {
        if (!this.b.isMutable()) {
            o();
        }
        Cfor cfor = (Cfor) this.b;
        Cfor cfor2 = Cfor.a;
        fotVar.getClass();
        cfor.a();
        cfor.f.add(fotVar);
    }

    public final void z(Iterable iterable) {
        if (!this.b.isMutable()) {
            o();
        }
        fos fosVar = (fos) this.b;
        fos fosVar2 = fos.a;
        moo mooVar = fosVar.W;
        if (!mooVar.c()) {
            fosVar.W = mnz.mutableCopy(mooVar);
        }
        mmh.addAll(iterable, fosVar.W);
    }

    public mns(mnz mnzVar) {
        this.a = mnzVar;
        if (!mnzVar.isMutable()) {
            this.b = l();
            return;
        }
        throw new IllegalArgumentException("Default instance must be immutable.");
    }
}
