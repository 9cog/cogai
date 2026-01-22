package defpackage;

import android.graphics.Typeface;
import android.view.ViewGroup;
import com.google.android.as.R;
import j$.util.function.Consumer$CC;
import java.util.Locale;
import java.util.function.Consumer;
/* compiled from: PG */
/* renamed from: diy  reason: default package */
/* loaded from: classes.dex */
public final /* synthetic */ class diy implements Consumer {
    public final /* synthetic */ Object a;
    private final /* synthetic */ int b;

    public /* synthetic */ diy(Object obj, int i) {
        this.b = i;
        this.a = obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v0, types: [java.lang.Object, cxc] */
    /* JADX WARN: Type inference failed for: r9v5, types: [java.lang.Object, clw] */
    /* JADX WARN: Type inference failed for: r9v8, types: [java.util.List, java.lang.Object] */
    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        int i = this.b;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i != 4) {
                            if (i != 5) {
                                lph lphVar = djf.B;
                                ((cxc) obj).n((chu) this.a);
                                return;
                            }
                            ((djf) this.a).ak((lgq) obj);
                            return;
                        }
                        lph lphVar2 = djf.B;
                        ((dme) obj).j(this.a);
                        return;
                    }
                    lph lphVar3 = djf.B;
                    ((dme) obj).b().ac((Typeface) this.a);
                    return;
                }
                ((clx) obj).t(this.a);
                return;
            }
            lph lphVar4 = djf.B;
            ((dme) obj).i((Locale) this.a);
            return;
        }
        dme dmeVar = (dme) obj;
        ?? r4 = this.a;
        dit ditVar = (dit) r4;
        ViewGroup viewGroup = (ViewGroup) ditVar.n.findViewById(R.id.bottom_wrapper);
        ViewGroup viewGroup2 = (ViewGroup) ditVar.n.findViewById(R.id.top_wrapper);
        ViewGroup viewGroup3 = (ViewGroup) ditVar.n.findViewById(R.id.captions_calls_box_content);
        dlc dlcVar = ditVar.t;
        hgz.at(dlcVar);
        djf djfVar = (djf) r4;
        dmeVar.c(viewGroup, viewGroup2, viewGroup3, r4, dlcVar, ditVar.k, djfVar.G, djfVar.E);
    }

    public final /* synthetic */ Consumer andThen(Consumer consumer) {
        int i = this.b;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i != 4) {
                            if (i != 5) {
                                return Consumer$CC.$default$andThen(this, consumer);
                            }
                            return Consumer$CC.$default$andThen(this, consumer);
                        }
                        return Consumer$CC.$default$andThen(this, consumer);
                    }
                    return Consumer$CC.$default$andThen(this, consumer);
                }
                return Consumer$CC.$default$andThen(this, consumer);
            }
            return Consumer$CC.$default$andThen(this, consumer);
        }
        return Consumer$CC.$default$andThen(this, consumer);
    }
}
