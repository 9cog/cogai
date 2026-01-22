package defpackage;

import java.io.IOException;
import java.util.List;
import java.util.concurrent.CancellationException;
/* compiled from: PG */
/* renamed from: ikc  reason: default package */
/* loaded from: classes.dex */
public final /* synthetic */ class ikc implements lzb {
    public final /* synthetic */ ikf a;
    public final /* synthetic */ man b;
    public final /* synthetic */ String c;
    private final /* synthetic */ int d;

    public /* synthetic */ ikc(ikf ikfVar, String str, man manVar, int i) {
        this.d = i;
        this.a = ikfVar;
        this.c = str;
        this.b = manVar;
    }

    @Override // defpackage.lzb
    public final man a() {
        long currentTimeMillis;
        long currentTimeMillis2;
        long currentTimeMillis3;
        boolean z = false;
        if (this.d != 0) {
            man manVar = this.b;
            String str = this.c;
            try {
                ips ipsVar = this.a.e;
                its itsVar = its.POST_SYNC_GC;
                imm immVar = ipsVar.f;
                long currentTimeMillis4 = System.currentTimeMillis();
                synchronized (ipsVar.b) {
                    imm immVar2 = ipsVar.f;
                    currentTimeMillis = System.currentTimeMillis();
                    if (itsVar == its.POST_SYNC_GC) {
                        z = true;
                    }
                    List k = ipsVar.k(str, 0L, z);
                    imm immVar3 = ipsVar.f;
                    currentTimeMillis2 = System.currentTimeMillis();
                    ipsVar.t(k, itsVar);
                    imm immVar4 = ipsVar.f;
                    currentTimeMillis3 = System.currentTimeMillis();
                }
                hgz.s(str, 0L, itsVar, currentTimeMillis3 - currentTimeMillis4, currentTimeMillis - currentTimeMillis4, currentTimeMillis2 - currentTimeMillis, currentTimeMillis3 - currentTimeMillis2);
            } catch (IOException e) {
                ((lpe) ((lpe) ((lpe) ilj.a.h()).i(e)).j("com/google/android/libraries/micore/superpacks/Superpacks", "applyPostSyncGcBehavior", 1615, "Superpacks.java")).v("Error occurred during post-sync garbage collection on superpack: %s", str);
            }
            return manVar;
        }
        String str2 = this.c;
        man manVar2 = this.b;
        ikf ikfVar = this.a;
        try {
            if (((ikn) mgb.P(manVar2)).e()) {
                ikfVar.i.c(new ijk(str2, 2));
            }
        } catch (Throwable th) {
            Throwable t = hfc.t(th);
            if (!(t instanceof CancellationException)) {
                ikfVar.i.c(new ika(0));
                t.getMessage();
                ilh.a();
            }
        }
        return manVar2;
    }

    public /* synthetic */ ikc(ikf ikfVar, man manVar, String str, int i) {
        this.d = i;
        this.a = ikfVar;
        this.b = manVar;
        this.c = str;
    }
}
