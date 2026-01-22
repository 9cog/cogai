package defpackage;

import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.os.Looper;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.preference.Preference;
import androidx.preference.PreferenceGroup;
import androidx.preference.PreferenceScreen;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
/* compiled from: PG */
/* renamed from: aeu  reason: default package */
/* loaded from: classes.dex */
public final class aeu extends kp {
    public List d;
    private final PreferenceGroup e;
    private List f;
    private final List g;
    private final Runnable i = new aer(this);
    private final Handler h = new Handler(Looper.getMainLooper());

    public aeu(PreferenceGroup preferenceGroup) {
        this.e = preferenceGroup;
        preferenceGroup.B = this;
        this.f = new ArrayList();
        this.d = new ArrayList();
        this.g = new ArrayList();
        if (preferenceGroup instanceof PreferenceScreen) {
            s(((PreferenceScreen) preferenceGroup).e);
        } else {
            s(true);
        }
        v();
    }

    private final List x(PreferenceGroup preferenceGroup) {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        int j = preferenceGroup.j();
        int i = 0;
        for (int i2 = 0; i2 < j; i2++) {
            Preference o = preferenceGroup.o(i2);
            if (o.u) {
                if (z(preferenceGroup) && i >= preferenceGroup.d) {
                    arrayList2.add(o);
                } else {
                    arrayList.add(o);
                }
                if (!(o instanceof PreferenceGroup)) {
                    i++;
                } else {
                    PreferenceGroup preferenceGroup2 = (PreferenceGroup) o;
                    if (!preferenceGroup2.ae()) {
                        continue;
                    } else if (z(preferenceGroup) && z(preferenceGroup2)) {
                        throw new IllegalStateException("Nesting an expandable group inside of another expandable group is not supported!");
                    } else {
                        for (Preference preference : x(preferenceGroup2)) {
                            if (z(preferenceGroup) && i >= preferenceGroup.d) {
                                arrayList2.add(preference);
                            } else {
                                arrayList.add(preference);
                            }
                            i++;
                        }
                    }
                }
            }
        }
        if (z(preferenceGroup) && i > preferenceGroup.d) {
            adp adpVar = new adp(preferenceGroup.i, arrayList2, preferenceGroup.aO());
            adpVar.n = new aes(this, preferenceGroup);
            arrayList.add(adpVar);
        }
        return arrayList;
    }

    private final void y(List list, PreferenceGroup preferenceGroup) {
        synchronized (preferenceGroup) {
            Collections.sort(preferenceGroup.b);
        }
        int j = preferenceGroup.j();
        for (int i = 0; i < j; i++) {
            Preference o = preferenceGroup.o(i);
            list.add(o);
            aet aetVar = new aet(o);
            if (!this.g.contains(aetVar)) {
                this.g.add(aetVar);
            }
            if (o instanceof PreferenceGroup) {
                PreferenceGroup preferenceGroup2 = (PreferenceGroup) o;
                if (preferenceGroup2.ae()) {
                    y(list, preferenceGroup2);
                }
            }
            o.B = this;
        }
    }

    private static final boolean z(PreferenceGroup preferenceGroup) {
        if (preferenceGroup.d != Integer.MAX_VALUE) {
            return true;
        }
        return false;
    }

    @Override // defpackage.kp
    public final int b() {
        return this.d.size();
    }

    @Override // defpackage.kp
    public final int ba(int i) {
        aet aetVar = new aet(f(i));
        int indexOf = this.g.indexOf(aetVar);
        if (indexOf != -1) {
            return indexOf;
        }
        List list = this.g;
        int size = list.size();
        list.add(aetVar);
        return size;
    }

    @Override // defpackage.kp
    public final long bb(int i) {
        if (!this.b) {
            return -1L;
        }
        return f(i).aO();
    }

    @Override // defpackage.kp
    public final /* bridge */ /* synthetic */ lk e(ViewGroup viewGroup, int i) {
        aet aetVar = (aet) this.g.get(i);
        LayoutInflater from = LayoutInflater.from(viewGroup.getContext());
        TypedArray obtainStyledAttributes = viewGroup.getContext().obtainStyledAttributes((AttributeSet) null, afd.a);
        Drawable drawable = obtainStyledAttributes.getDrawable(0);
        if (drawable == null) {
            drawable = a.T(viewGroup.getContext(), 17301602);
        }
        obtainStyledAttributes.recycle();
        View inflate = from.inflate(aetVar.a, viewGroup, false);
        if (inflate.getBackground() == null) {
            inflate.setBackground(drawable);
        }
        ViewGroup viewGroup2 = (ViewGroup) inflate.findViewById(16908312);
        if (viewGroup2 != null) {
            int i2 = aetVar.b;
            if (i2 != 0) {
                from.inflate(i2, viewGroup2);
            } else {
                viewGroup2.setVisibility(8);
            }
        }
        return new afc(inflate);
    }

    public final Preference f(int i) {
        if (i >= 0 && i < b()) {
            return (Preference) this.d.get(i);
        }
        return null;
    }

    @Override // defpackage.kp
    public final /* bridge */ /* synthetic */ void h(lk lkVar, int i) {
        afc afcVar = (afc) lkVar;
        View view = afcVar.a;
        Preference f = f(i);
        Drawable background = view.getBackground();
        Drawable drawable = afcVar.s;
        if (background != drawable) {
            afcVar.a.setBackground(drawable);
        }
        TextView textView = (TextView) afcVar.C(16908310);
        if (textView != null && afcVar.t != null && !textView.getTextColors().equals(afcVar.t)) {
            textView.setTextColor(afcVar.t);
        }
        f.a(afcVar);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void v() {
        for (Preference preference : this.f) {
            preference.B = null;
        }
        ArrayList arrayList = new ArrayList(this.f.size());
        this.f = arrayList;
        y(arrayList, this.e);
        this.d = x(this.e);
        aez aezVar = this.e.j;
        o();
        for (Preference preference2 : this.f) {
        }
    }

    public final void w() {
        this.h.removeCallbacks(this.i);
        this.h.post(this.i);
    }
}
