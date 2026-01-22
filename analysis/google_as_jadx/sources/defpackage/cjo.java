package defpackage;

import com.google.android.libraries.barhopper.Barcode;
import j$.util.Iterator$EL;
import j$.util.function.Consumer$CC;
import java.util.function.Consumer;
/* compiled from: PG */
/* renamed from: cjo  reason: default package */
/* loaded from: classes.dex */
final class cjo implements hel {
    final /* synthetic */ cjp a;

    public cjo(cjp cjpVar) {
        this.a = cjpVar;
    }

    @Override // defpackage.hel
    public final /* synthetic */ void m(Object obj, Object obj2) {
        cjk cjkVar = (cjk) obj;
        cjk cjkVar2 = (cjk) obj2;
        ((lpe) cjp.a.l().j("com/google/android/apps/miphone/aiai/captions/config/impl/CaptionsConfigImpl$CaptionsConfigListener", "onUpdate", 736, "CaptionsConfigImpl.java")).v("onSettingsChanged(): flags updated: %s", cjkVar.a(cjkVar2));
        boolean z = cjkVar2.d;
        boolean z2 = cjkVar.d;
        lhz G = lhz.G(this.a.g);
        if (z != z2) {
            Iterator$EL.forEachRemaining(G.iterator(), new Consumer() { // from class: cjm
                @Override // java.util.function.Consumer
                public final void accept(Object obj3) {
                    switch (r1) {
                        case 0:
                            ((cjh) obj3).c();
                            return;
                        case 1:
                            ((cjh) obj3).e();
                            return;
                        case 2:
                            ((cjh) obj3).a();
                            return;
                        case 3:
                            ((cjh) obj3).f();
                            return;
                        case 4:
                            ((cjh) obj3).h();
                            return;
                        case Barcode.PRODUCT /* 5 */:
                            ((cjh) obj3).d();
                            return;
                        case Barcode.SMS /* 6 */:
                            ((cjh) obj3).b();
                            return;
                        default:
                            ((cjh) obj3).g();
                            return;
                    }
                }

                public final /* synthetic */ Consumer andThen(Consumer consumer) {
                    switch (r1) {
                        case 0:
                            return Consumer$CC.$default$andThen(this, consumer);
                        case 1:
                            return Consumer$CC.$default$andThen(this, consumer);
                        case 2:
                            return Consumer$CC.$default$andThen(this, consumer);
                        case 3:
                            return Consumer$CC.$default$andThen(this, consumer);
                        case 4:
                            return Consumer$CC.$default$andThen(this, consumer);
                        case Barcode.PRODUCT /* 5 */:
                            return Consumer$CC.$default$andThen(this, consumer);
                        case Barcode.SMS /* 6 */:
                            return Consumer$CC.$default$andThen(this, consumer);
                        default:
                            return Consumer$CC.$default$andThen(this, consumer);
                    }
                }
            });
        }
        if (!cjkVar2.N.equals(cjkVar.N) || cjkVar2.D != cjkVar.D || cjkVar2.E != cjkVar.E || cjkVar2.F != cjkVar.F || cjkVar2.G != cjkVar.G || cjkVar2.H != cjkVar.H || cjkVar2.I != cjkVar.I || cjkVar2.ad != cjkVar.ad) {
            if (cjkVar2.ad != cjkVar.ad) {
                this.a.c.set(null);
            }
            Iterator$EL.forEachRemaining(G.iterator(), new Consumer() { // from class: cjm
                @Override // java.util.function.Consumer
                public final void accept(Object obj3) {
                    switch (r1) {
                        case 0:
                            ((cjh) obj3).c();
                            return;
                        case 1:
                            ((cjh) obj3).e();
                            return;
                        case 2:
                            ((cjh) obj3).a();
                            return;
                        case 3:
                            ((cjh) obj3).f();
                            return;
                        case 4:
                            ((cjh) obj3).h();
                            return;
                        case Barcode.PRODUCT /* 5 */:
                            ((cjh) obj3).d();
                            return;
                        case Barcode.SMS /* 6 */:
                            ((cjh) obj3).b();
                            return;
                        default:
                            ((cjh) obj3).g();
                            return;
                    }
                }

                public final /* synthetic */ Consumer andThen(Consumer consumer) {
                    switch (r1) {
                        case 0:
                            return Consumer$CC.$default$andThen(this, consumer);
                        case 1:
                            return Consumer$CC.$default$andThen(this, consumer);
                        case 2:
                            return Consumer$CC.$default$andThen(this, consumer);
                        case 3:
                            return Consumer$CC.$default$andThen(this, consumer);
                        case 4:
                            return Consumer$CC.$default$andThen(this, consumer);
                        case Barcode.PRODUCT /* 5 */:
                            return Consumer$CC.$default$andThen(this, consumer);
                        case Barcode.SMS /* 6 */:
                            return Consumer$CC.$default$andThen(this, consumer);
                        default:
                            return Consumer$CC.$default$andThen(this, consumer);
                    }
                }
            });
        }
        if (cjkVar2.e != cjkVar.e) {
            Iterator$EL.forEachRemaining(G.iterator(), new Consumer() { // from class: cjm
                @Override // java.util.function.Consumer
                public final void accept(Object obj3) {
                    switch (r1) {
                        case 0:
                            ((cjh) obj3).c();
                            return;
                        case 1:
                            ((cjh) obj3).e();
                            return;
                        case 2:
                            ((cjh) obj3).a();
                            return;
                        case 3:
                            ((cjh) obj3).f();
                            return;
                        case 4:
                            ((cjh) obj3).h();
                            return;
                        case Barcode.PRODUCT /* 5 */:
                            ((cjh) obj3).d();
                            return;
                        case Barcode.SMS /* 6 */:
                            ((cjh) obj3).b();
                            return;
                        default:
                            ((cjh) obj3).g();
                            return;
                    }
                }

                public final /* synthetic */ Consumer andThen(Consumer consumer) {
                    switch (r1) {
                        case 0:
                            return Consumer$CC.$default$andThen(this, consumer);
                        case 1:
                            return Consumer$CC.$default$andThen(this, consumer);
                        case 2:
                            return Consumer$CC.$default$andThen(this, consumer);
                        case 3:
                            return Consumer$CC.$default$andThen(this, consumer);
                        case 4:
                            return Consumer$CC.$default$andThen(this, consumer);
                        case Barcode.PRODUCT /* 5 */:
                            return Consumer$CC.$default$andThen(this, consumer);
                        case Barcode.SMS /* 6 */:
                            return Consumer$CC.$default$andThen(this, consumer);
                        default:
                            return Consumer$CC.$default$andThen(this, consumer);
                    }
                }
            });
        }
        if (cjkVar2.g != cjkVar.g) {
            Iterator$EL.forEachRemaining(G.iterator(), new Consumer() { // from class: cjm
                @Override // java.util.function.Consumer
                public final void accept(Object obj3) {
                    switch (r1) {
                        case 0:
                            ((cjh) obj3).c();
                            return;
                        case 1:
                            ((cjh) obj3).e();
                            return;
                        case 2:
                            ((cjh) obj3).a();
                            return;
                        case 3:
                            ((cjh) obj3).f();
                            return;
                        case 4:
                            ((cjh) obj3).h();
                            return;
                        case Barcode.PRODUCT /* 5 */:
                            ((cjh) obj3).d();
                            return;
                        case Barcode.SMS /* 6 */:
                            ((cjh) obj3).b();
                            return;
                        default:
                            ((cjh) obj3).g();
                            return;
                    }
                }

                public final /* synthetic */ Consumer andThen(Consumer consumer) {
                    switch (r1) {
                        case 0:
                            return Consumer$CC.$default$andThen(this, consumer);
                        case 1:
                            return Consumer$CC.$default$andThen(this, consumer);
                        case 2:
                            return Consumer$CC.$default$andThen(this, consumer);
                        case 3:
                            return Consumer$CC.$default$andThen(this, consumer);
                        case 4:
                            return Consumer$CC.$default$andThen(this, consumer);
                        case Barcode.PRODUCT /* 5 */:
                            return Consumer$CC.$default$andThen(this, consumer);
                        case Barcode.SMS /* 6 */:
                            return Consumer$CC.$default$andThen(this, consumer);
                        default:
                            return Consumer$CC.$default$andThen(this, consumer);
                    }
                }
            });
        }
        if (cjkVar2.A != cjkVar.A) {
            Iterator$EL.forEachRemaining(G.iterator(), new Consumer() { // from class: cjm
                @Override // java.util.function.Consumer
                public final void accept(Object obj3) {
                    switch (r1) {
                        case 0:
                            ((cjh) obj3).c();
                            return;
                        case 1:
                            ((cjh) obj3).e();
                            return;
                        case 2:
                            ((cjh) obj3).a();
                            return;
                        case 3:
                            ((cjh) obj3).f();
                            return;
                        case 4:
                            ((cjh) obj3).h();
                            return;
                        case Barcode.PRODUCT /* 5 */:
                            ((cjh) obj3).d();
                            return;
                        case Barcode.SMS /* 6 */:
                            ((cjh) obj3).b();
                            return;
                        default:
                            ((cjh) obj3).g();
                            return;
                    }
                }

                public final /* synthetic */ Consumer andThen(Consumer consumer) {
                    switch (r1) {
                        case 0:
                            return Consumer$CC.$default$andThen(this, consumer);
                        case 1:
                            return Consumer$CC.$default$andThen(this, consumer);
                        case 2:
                            return Consumer$CC.$default$andThen(this, consumer);
                        case 3:
                            return Consumer$CC.$default$andThen(this, consumer);
                        case 4:
                            return Consumer$CC.$default$andThen(this, consumer);
                        case Barcode.PRODUCT /* 5 */:
                            return Consumer$CC.$default$andThen(this, consumer);
                        case Barcode.SMS /* 6 */:
                            return Consumer$CC.$default$andThen(this, consumer);
                        default:
                            return Consumer$CC.$default$andThen(this, consumer);
                    }
                }
            });
        }
        if (!cjkVar2.a.equals(cjkVar.a)) {
            this.a.d.set(null);
            Iterator$EL.forEachRemaining(G.iterator(), new Consumer() { // from class: cjm
                @Override // java.util.function.Consumer
                public final void accept(Object obj3) {
                    switch (r1) {
                        case 0:
                            ((cjh) obj3).c();
                            return;
                        case 1:
                            ((cjh) obj3).e();
                            return;
                        case 2:
                            ((cjh) obj3).a();
                            return;
                        case 3:
                            ((cjh) obj3).f();
                            return;
                        case 4:
                            ((cjh) obj3).h();
                            return;
                        case Barcode.PRODUCT /* 5 */:
                            ((cjh) obj3).d();
                            return;
                        case Barcode.SMS /* 6 */:
                            ((cjh) obj3).b();
                            return;
                        default:
                            ((cjh) obj3).g();
                            return;
                    }
                }

                public final /* synthetic */ Consumer andThen(Consumer consumer) {
                    switch (r1) {
                        case 0:
                            return Consumer$CC.$default$andThen(this, consumer);
                        case 1:
                            return Consumer$CC.$default$andThen(this, consumer);
                        case 2:
                            return Consumer$CC.$default$andThen(this, consumer);
                        case 3:
                            return Consumer$CC.$default$andThen(this, consumer);
                        case 4:
                            return Consumer$CC.$default$andThen(this, consumer);
                        case Barcode.PRODUCT /* 5 */:
                            return Consumer$CC.$default$andThen(this, consumer);
                        case Barcode.SMS /* 6 */:
                            return Consumer$CC.$default$andThen(this, consumer);
                        default:
                            return Consumer$CC.$default$andThen(this, consumer);
                    }
                }
            });
        }
        if (!cjkVar2.b.equals(cjkVar.b)) {
            this.a.e.set(null);
            Iterator$EL.forEachRemaining(G.iterator(), new Consumer() { // from class: cjm
                @Override // java.util.function.Consumer
                public final void accept(Object obj3) {
                    switch (r1) {
                        case 0:
                            ((cjh) obj3).c();
                            return;
                        case 1:
                            ((cjh) obj3).e();
                            return;
                        case 2:
                            ((cjh) obj3).a();
                            return;
                        case 3:
                            ((cjh) obj3).f();
                            return;
                        case 4:
                            ((cjh) obj3).h();
                            return;
                        case Barcode.PRODUCT /* 5 */:
                            ((cjh) obj3).d();
                            return;
                        case Barcode.SMS /* 6 */:
                            ((cjh) obj3).b();
                            return;
                        default:
                            ((cjh) obj3).g();
                            return;
                    }
                }

                public final /* synthetic */ Consumer andThen(Consumer consumer) {
                    switch (r1) {
                        case 0:
                            return Consumer$CC.$default$andThen(this, consumer);
                        case 1:
                            return Consumer$CC.$default$andThen(this, consumer);
                        case 2:
                            return Consumer$CC.$default$andThen(this, consumer);
                        case 3:
                            return Consumer$CC.$default$andThen(this, consumer);
                        case 4:
                            return Consumer$CC.$default$andThen(this, consumer);
                        case Barcode.PRODUCT /* 5 */:
                            return Consumer$CC.$default$andThen(this, consumer);
                        case Barcode.SMS /* 6 */:
                            return Consumer$CC.$default$andThen(this, consumer);
                        default:
                            return Consumer$CC.$default$andThen(this, consumer);
                    }
                }
            });
        }
        if (!cjkVar2.c.equals(cjkVar.c)) {
            this.a.f.set(null);
            Iterator$EL.forEachRemaining(G.iterator(), new Consumer() { // from class: cjm
                @Override // java.util.function.Consumer
                public final void accept(Object obj3) {
                    switch (r1) {
                        case 0:
                            ((cjh) obj3).c();
                            return;
                        case 1:
                            ((cjh) obj3).e();
                            return;
                        case 2:
                            ((cjh) obj3).a();
                            return;
                        case 3:
                            ((cjh) obj3).f();
                            return;
                        case 4:
                            ((cjh) obj3).h();
                            return;
                        case Barcode.PRODUCT /* 5 */:
                            ((cjh) obj3).d();
                            return;
                        case Barcode.SMS /* 6 */:
                            ((cjh) obj3).b();
                            return;
                        default:
                            ((cjh) obj3).g();
                            return;
                    }
                }

                public final /* synthetic */ Consumer andThen(Consumer consumer) {
                    switch (r1) {
                        case 0:
                            return Consumer$CC.$default$andThen(this, consumer);
                        case 1:
                            return Consumer$CC.$default$andThen(this, consumer);
                        case 2:
                            return Consumer$CC.$default$andThen(this, consumer);
                        case 3:
                            return Consumer$CC.$default$andThen(this, consumer);
                        case 4:
                            return Consumer$CC.$default$andThen(this, consumer);
                        case Barcode.PRODUCT /* 5 */:
                            return Consumer$CC.$default$andThen(this, consumer);
                        case Barcode.SMS /* 6 */:
                            return Consumer$CC.$default$andThen(this, consumer);
                        default:
                            return Consumer$CC.$default$andThen(this, consumer);
                    }
                }
            });
        }
    }
}
