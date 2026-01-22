package defpackage;

import java.util.ArrayList;
import java.util.List;
/* compiled from: PG */
/* renamed from: mnu  reason: default package */
/* loaded from: classes.dex */
public final class mnu extends mns implements mpl {
    public mnu() {
        throw null;
    }

    @Override // defpackage.mns, defpackage.mpj
    /* renamed from: ap */
    public final mnv n() {
        if (!((mnv) this.b).isMutable()) {
            return (mnv) this.b;
        }
        ((mnv) this.b).i.e();
        return (mnv) super.n();
    }

    public final void aq(Iterable iterable) {
        if (!this.b.isMutable()) {
            o();
        }
        nbo nboVar = (nbo) this.b;
        nbo nboVar2 = nbo.a;
        moo mooVar = nboVar.e;
        if (!mooVar.c()) {
            nboVar.e = mnz.mutableCopy(mooVar);
        }
        mmh.addAll(iterable, nboVar.e);
    }

    public final void ar(mns mnsVar) {
        if (!this.b.isMutable()) {
            o();
        }
        mys mysVar = (mys) this.b;
        myr myrVar = (myr) mnsVar.m();
        mys mysVar2 = mys.a;
        myrVar.getClass();
        moo mooVar = mysVar.c;
        if (!mooVar.c()) {
            mysVar.c = mnz.mutableCopy(mooVar);
        }
        mysVar.c.add(myrVar);
    }

    public final void as(mic micVar, Object obj) {
        int i = mnz.aB;
        mnx mnxVar = (mnx) micVar;
        if (mnxVar.a == this.a) {
            if (!this.b.isMutable()) {
                o();
            }
            mnn mnnVar = ((mnv) this.b).i;
            if (mnnVar.c) {
                mnnVar = mnnVar.clone();
                ((mnv) this.b).i = mnnVar;
            }
            mnw mnwVar = mnxVar.d;
            if (mnwVar.c) {
                if (mnwVar.a() == mqs.ENUM) {
                    ArrayList arrayList = new ArrayList();
                    for (Object obj2 : (List) obj) {
                        arrayList.add(mnxVar.ag(obj2));
                    }
                    obj = arrayList;
                }
            } else {
                obj = mnxVar.ag(obj);
            }
            mnnVar.m(mnwVar, obj);
            return;
        }
        throw new IllegalArgumentException("This extension is for a different message type.  Please make sure that you are not suppressing any generics type warnings.");
    }

    @Override // defpackage.mns
    public final void o() {
        super.o();
        if (((mnv) this.b).i != mnn.a) {
            mnv mnvVar = (mnv) this.b;
            mnvVar.i = mnvVar.i.clone();
        }
    }

    public mnu(mnv mnvVar) {
        super(mnvVar);
    }
}
