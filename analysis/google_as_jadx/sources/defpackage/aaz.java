package defpackage;

import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicReference;
/* compiled from: PG */
/* renamed from: aaz  reason: default package */
/* loaded from: classes.dex */
public final class aaz {
    public aay a;
    private ox b;
    private final WeakReference c;
    private int d;
    private boolean e;
    private boolean f;
    private final ArrayList g;
    private final ope h;

    public aaz() {
        new AtomicReference(null);
    }

    private final aay f(abb abbVar) {
        pa paVar;
        Object obj;
        ArrayList arrayList;
        ox oxVar = this.b;
        aay aayVar = null;
        if (oxVar.c(abbVar)) {
            paVar = ((pa) oxVar.a.get(abbVar)).d;
        } else {
            paVar = null;
        }
        if (paVar != null) {
            obj = ((bpd) paVar.b).b;
        } else {
            obj = null;
        }
        if (!this.g.isEmpty()) {
            aayVar = (aay) this.g.get(arrayList.size() - 1);
        }
        return wn.u(wn.u(this.a, (aay) obj), aayVar);
    }

    private final void g(aay aayVar) {
        if (this.a != aayVar) {
            abc abcVar = (abc) this.c.get();
            aay aayVar2 = this.a;
            ogo.e(aayVar2, "current");
            ogo.e(aayVar, "next");
            if (aayVar2 == aay.INITIALIZED && aayVar == aay.DESTROYED) {
                throw new IllegalStateException("State must be at least '" + aay.CREATED + "' to be moved to '" + aayVar + "' in component " + abcVar);
            } else if (aayVar2 == aay.DESTROYED && aayVar2 != aayVar) {
                throw new IllegalStateException("State is '" + aay.DESTROYED + "' and cannot be moved to `" + aayVar + "` in component " + abcVar);
            } else {
                this.a = aayVar;
                if (!this.e && this.d == 0) {
                    this.e = true;
                    j();
                    this.e = false;
                    if (this.a == aay.DESTROYED) {
                        this.b = new ox();
                        return;
                    }
                    return;
                }
                this.f = true;
            }
        }
    }

    private final void h() {
        ArrayList arrayList = this.g;
        arrayList.remove(arrayList.size() - 1);
    }

    private final void i(aay aayVar) {
        this.g.add(aayVar);
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x0031, code lost:
        r6.f = false;
        r6.h.d(r6.a);
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x003a, code lost:
        return;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void j() {
        aax aaxVar;
        abc abcVar = (abc) this.c.get();
        if (abcVar == null) {
            throw new IllegalStateException("LifecycleOwner of this LifecycleRegistry is already garbage collected. It is too late to change lifecycle state.");
        }
        while (true) {
            ox oxVar = this.b;
            if (oxVar.e != 0) {
                pa paVar = oxVar.b;
                ogo.b(paVar);
                Object obj = ((bpd) paVar.b).b;
                pa paVar2 = this.b.c;
                ogo.b(paVar2);
                Object obj2 = ((bpd) paVar2.b).b;
                if (obj == obj2 && this.a == obj2) {
                    break;
                }
                this.f = false;
                aay aayVar = this.a;
                pa paVar3 = this.b.b;
                ogo.b(paVar3);
                if (aayVar.compareTo((aay) ((bpd) paVar3.b).b) < 0) {
                    ox oxVar2 = this.b;
                    oz ozVar = new oz(oxVar2.c, oxVar2.b);
                    oxVar2.d.put(ozVar, false);
                    while (ozVar.hasNext() && !this.f) {
                        Map.Entry next = ozVar.next();
                        ogo.d(next, "next()");
                        pa paVar4 = (pa) next;
                        abb abbVar = (abb) paVar4.a;
                        bpd bpdVar = (bpd) paVar4.b;
                        while (true) {
                            if (((aay) bpdVar.b).compareTo(this.a) > 0 && !this.f && this.b.c(abbVar)) {
                                Object obj3 = bpdVar.b;
                                ogo.e(obj3, "state");
                                int ordinal = ((aay) obj3).ordinal();
                                if (ordinal != 2) {
                                    if (ordinal != 3) {
                                        if (ordinal != 4) {
                                            aaxVar = null;
                                        } else {
                                            aaxVar = aax.ON_PAUSE;
                                        }
                                    } else {
                                        aaxVar = aax.ON_STOP;
                                    }
                                } else {
                                    aaxVar = aax.ON_DESTROY;
                                }
                                if (aaxVar != null) {
                                    i(aaxVar.a());
                                    bpdVar.d(abcVar, aaxVar);
                                    h();
                                } else {
                                    Object obj4 = bpdVar.b;
                                    Objects.toString(obj4);
                                    throw new IllegalStateException("no event down from ".concat(String.valueOf(obj4)));
                                }
                            }
                        }
                    }
                }
                pa paVar5 = this.b.c;
                if (!this.f && paVar5 != null && this.a.compareTo((aay) ((bpd) paVar5.b).b) > 0) {
                    pb e = this.b.e();
                    while (e.hasNext() && !this.f) {
                        pa paVar6 = (pa) e.next();
                        abb abbVar2 = (abb) paVar6.a;
                        bpd bpdVar2 = (bpd) paVar6.b;
                        while (true) {
                            if (((aay) bpdVar2.b).compareTo(this.a) < 0 && !this.f && this.b.c(abbVar2)) {
                                i((aay) bpdVar2.b);
                                aax a = aaw.a((aay) bpdVar2.b);
                                if (a != null) {
                                    bpdVar2.d(abcVar, a);
                                    h();
                                } else {
                                    Object obj5 = bpdVar2.b;
                                    Objects.toString(obj5);
                                    throw new IllegalStateException("no event up from ".concat(String.valueOf(obj5)));
                                }
                            }
                        }
                    }
                }
            } else {
                break;
            }
        }
    }

    private static void k(String str) {
        if (ou.au().av()) {
            return;
        }
        throw new IllegalStateException(a.am(str, "Method ", " must be called on the main thread"));
    }

    public final void a(abb abbVar) {
        Object obj;
        abc abcVar;
        boolean z;
        ogo.e(abbVar, "observer");
        k("addObserver");
        aay aayVar = this.a;
        aay aayVar2 = aay.DESTROYED;
        if (aayVar != aayVar2) {
            aayVar2 = aay.INITIALIZED;
        }
        bpd bpdVar = new bpd(abbVar, aayVar2);
        ox oxVar = this.b;
        pa a = oxVar.a(abbVar);
        if (a != null) {
            obj = a.b;
        } else {
            oxVar.a.put(abbVar, oxVar.d(abbVar, bpdVar));
            obj = null;
        }
        if (((bpd) obj) == null && (abcVar = (abc) this.c.get()) != null) {
            if (this.d == 0 && !this.e) {
                z = false;
            } else {
                z = true;
            }
            aay f = f(abbVar);
            this.d++;
            while (((aay) bpdVar.b).compareTo(f) < 0 && this.b.c(abbVar)) {
                i((aay) bpdVar.b);
                aax a2 = aaw.a((aay) bpdVar.b);
                if (a2 != null) {
                    bpdVar.d(abcVar, a2);
                    h();
                    f = f(abbVar);
                } else {
                    Object obj2 = bpdVar.b;
                    Objects.toString(obj2);
                    throw new IllegalStateException("no event up from ".concat(String.valueOf(obj2)));
                }
            }
            if (!z) {
                j();
            }
            this.d--;
        }
    }

    public final void b(aax aaxVar) {
        ogo.e(aaxVar, "event");
        k("handleLifecycleEvent");
        g(aaxVar.a());
    }

    public final void c(aay aayVar) {
        ogo.e(aayVar, "state");
        k("markState");
        e(aayVar);
    }

    public final void d(abb abbVar) {
        ogo.e(abbVar, "observer");
        k("removeObserver");
        this.b.b(abbVar);
    }

    public final void e(aay aayVar) {
        ogo.e(aayVar, "state");
        k("setCurrentState");
        g(aayVar);
    }

    public aaz(abc abcVar) {
        this();
        this.b = new ox();
        this.a = aay.INITIALIZED;
        this.g = new ArrayList();
        this.c = new WeakReference(abcVar);
        this.h = opf.a(aay.INITIALIZED);
    }
}
