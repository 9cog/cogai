package defpackage;

import java.util.Iterator;
import java.util.logging.Level;
/* compiled from: PG */
/* renamed from: oud  reason: default package */
/* loaded from: classes.dex */
public final class oud implements Runnable {
    final /* synthetic */ oue a;

    public oud(oue oueVar) {
        this.a = oueVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        oua ouaVar;
        long j;
        boolean z;
        while (true) {
            oue oueVar = this.a;
            synchronized (oueVar) {
                byte[] bArr = oty.a;
                while (true) {
                    ouaVar = null;
                    if (oueVar.f.isEmpty()) {
                        break;
                    }
                    long nanoTime = System.nanoTime();
                    Iterator it = oueVar.f.iterator();
                    long j2 = Long.MAX_VALUE;
                    oua ouaVar2 = null;
                    while (true) {
                        if (it.hasNext()) {
                            oua ouaVar3 = (oua) ((ouc) it.next()).e.get(0);
                            long max = Math.max(0L, ouaVar3.c - nanoTime);
                            if (max > 0) {
                                j2 = Math.min(max, j2);
                            } else if (ouaVar2 != null) {
                                z = true;
                                break;
                            } else {
                                ouaVar2 = ouaVar3;
                            }
                        } else {
                            z = false;
                            break;
                        }
                    }
                    if (ouaVar2 != null) {
                        ouaVar2.c = -1L;
                        ouc oucVar = ouaVar2.b;
                        ogo.b(oucVar);
                        oucVar.e.remove(ouaVar2);
                        oueVar.f.remove(oucVar);
                        oucVar.d = ouaVar2;
                        oueVar.e.add(oucVar);
                        if (z || (!oueVar.c && !oueVar.f.isEmpty())) {
                            oueVar.h.R(oueVar.g);
                        }
                        ouaVar = ouaVar2;
                    } else if (oueVar.c) {
                        if (j2 < oueVar.d - nanoTime) {
                            oueVar.notify();
                        }
                    } else {
                        oueVar.c = true;
                        oueVar.d = nanoTime + j2;
                        try {
                            long j3 = j2 / 1000000;
                            if (j3 > 0 || j2 > 0) {
                                oueVar.wait(j3, (int) (j2 - (1000000 * j3)));
                            }
                            oueVar.c = false;
                        } catch (InterruptedException unused) {
                            int size = oueVar.e.size();
                            while (true) {
                                size--;
                                if (size < 0) {
                                    break;
                                }
                                ((ouc) oueVar.e.get(size)).c();
                            }
                            int size2 = oueVar.f.size();
                            while (true) {
                                size2--;
                                if (size2 < 0) {
                                    break;
                                }
                                ouc oucVar2 = (ouc) oueVar.f.get(size2);
                                oucVar2.c();
                                if (oucVar2.e.isEmpty()) {
                                    oueVar.f.remove(size2);
                                }
                            }
                            oueVar.c = false;
                        }
                    }
                }
            }
            if (ouaVar == null) {
                return;
            }
            ouc oucVar3 = ouaVar.b;
            ogo.b(oucVar3);
            oue oueVar2 = this.a;
            boolean isLoggable = oue.b.isLoggable(Level.FINE);
            if (isLoggable) {
                oue oueVar3 = oucVar3.a;
                j = System.nanoTime();
                nxl.H(ouaVar, oucVar3, "starting");
            } else {
                j = -1;
            }
            try {
                Thread currentThread = Thread.currentThread();
                String name = currentThread.getName();
                currentThread.setName(ouaVar.a);
                long a = ouaVar.a();
                synchronized (oueVar2) {
                    oueVar2.b(ouaVar, a);
                }
                currentThread.setName(name);
                if (isLoggable) {
                    oue oueVar4 = oucVar3.a;
                    nxl.H(ouaVar, oucVar3, "finished run in ".concat(String.valueOf(nxl.G(System.nanoTime() - j))));
                }
            } finally {
            }
        }
    }
}
