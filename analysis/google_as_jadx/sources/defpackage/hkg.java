package defpackage;
/* compiled from: PG */
/* renamed from: hkg  reason: default package */
/* loaded from: classes.dex */
public final class hkg extends hke {
    public final hkx b;

    public hkg(hkx hkxVar, ico icoVar) {
        super(icoVar);
        this.b = hkxVar;
    }

    @Override // defpackage.hkd
    public final boolean a(hks hksVar) {
        if (((icq) hksVar.d.get(this.b)) == null) {
            return false;
        }
        throw null;
    }

    @Override // defpackage.hkd
    public final hiv[] b(hks hksVar) {
        if (((icq) hksVar.d.get(this.b)) == null) {
            return null;
        }
        throw null;
    }

    @Override // defpackage.hke
    public final void c(hks hksVar) {
        if (((icq) hksVar.d.remove(this.b)) == null) {
            Object obj = this.a.a;
            hph hphVar = (hph) obj;
            synchronized (hphVar.a) {
                if (((hph) obj).b) {
                    return;
                }
                ((hph) obj).b = true;
                ((hph) obj).d = false;
                hphVar.f.d((hpd) obj);
                return;
            }
        }
        throw null;
    }

    @Override // defpackage.hke, defpackage.hkh
    public final /* bridge */ /* synthetic */ void g(icq icqVar, boolean z) {
    }
}
