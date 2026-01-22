package defpackage;

import android.view.View;
import android.widget.ImageView;
import com.google.android.as.R;
import j$.util.Objects;
import j$.util.Optional;
import j$.util.function.Consumer$CC;
import java.util.Locale;
import java.util.function.Consumer;
/* compiled from: PG */
/* renamed from: dne  reason: default package */
/* loaded from: classes.dex */
public final /* synthetic */ class dne implements Consumer {
    public final /* synthetic */ dnn a;
    public final /* synthetic */ dnl b;
    private final /* synthetic */ int c;

    public /* synthetic */ dne(dnn dnnVar, dnl dnlVar, int i) {
        this.c = i;
        this.a = dnnVar;
        this.b = dnlVar;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        boolean z;
        int i;
        int i2 = this.c;
        if (i2 != 0) {
            if (i2 != 1) {
                if (i2 != 2) {
                    dor.a(new dmy(this.a, (Optional) obj, this.b, 1));
                    return;
                }
                dor dorVar = (dor) obj;
                ImageView d = dor.d(this.b.a);
                if (d != null) {
                    dnn dnnVar = this.a;
                    boolean z2 = !d.isSelected();
                    d.setSelected(z2);
                    dnnVar.c.u(z2);
                    return;
                }
                return;
            }
            dor dorVar2 = (dor) obj;
            ImageView d2 = dor.d(this.b.a);
            if (d2 != null) {
                d2.setSelected(this.a.c.H());
                return;
            }
            return;
        }
        dor dorVar3 = (dor) obj;
        dnl dnlVar = this.b;
        if (!dnlVar.f) {
            dnn dnnVar2 = this.a;
            int i3 = 0;
            if (dnnVar2.Z() && Objects.equals(dnlVar.e, Locale.US) && dnnVar2.m.isPresent() && ((Boolean) dnnVar2.m.get()).booleanValue()) {
                z = true;
            } else {
                z = false;
            }
            ImageView d3 = dor.d(dnlVar.a);
            if (d3 != null) {
                if (true != z) {
                    i = 8;
                } else {
                    i = 0;
                }
                d3.setVisibility(i);
            }
            View findViewById = dnlVar.a.findViewById(R.id.ec_toggle_view_holder);
            if (findViewById != null) {
                if (true != z) {
                    i3 = 8;
                }
                findViewById.setVisibility(i3);
            }
        }
    }

    public final /* synthetic */ Consumer andThen(Consumer consumer) {
        int i = this.c;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    return Consumer$CC.$default$andThen(this, consumer);
                }
                return Consumer$CC.$default$andThen(this, consumer);
            }
            return Consumer$CC.$default$andThen(this, consumer);
        }
        return Consumer$CC.$default$andThen(this, consumer);
    }
}
