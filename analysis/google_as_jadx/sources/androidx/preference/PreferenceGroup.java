package androidx.preference;

import android.content.Context;
import android.content.res.TypedArray;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
/* compiled from: PG */
/* loaded from: classes.dex */
public abstract class PreferenceGroup extends Preference {
    public final qa a;
    public final List b;
    public boolean c;
    public int d;
    private final Handler e;
    private int f;
    private boolean g;
    private final Runnable h;

    public PreferenceGroup(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    @Override // androidx.preference.Preference
    public final void A() {
        super.E();
        this.g = true;
        int j = j();
        for (int i = 0; i < j; i++) {
            o(i).A();
        }
    }

    @Override // androidx.preference.Preference
    public final void C() {
        super.O();
        this.g = false;
        int j = j();
        for (int i = 0; i < j; i++) {
            o(i).C();
        }
    }

    public final void ac() {
        synchronized (this) {
            List list = this.b;
            int size = list.size();
            while (true) {
                size--;
                if (size >= 0) {
                    Preference preference = (Preference) list.get(0);
                    synchronized (this) {
                        super.O();
                        if (preference.z == this) {
                            preference.v(null);
                        }
                        if (this.b.remove(preference)) {
                            String str = preference.q;
                            if (str != null) {
                                this.a.put(str, Long.valueOf(preference.aO()));
                                this.e.removeCallbacks(this.h);
                                this.e.post(this.h);
                            }
                            if (this.g) {
                                preference.C();
                            }
                        }
                    }
                } else {
                    z();
                    return;
                }
            }
        }
    }

    public final void ad(int i) {
        if (i != Integer.MAX_VALUE && !R()) {
            Log.e("PreferenceGroup", String.valueOf(getClass().getSimpleName()).concat(" should have a key defined if it contains an expandable preference"));
        }
        this.d = i;
    }

    public boolean ae() {
        return true;
    }

    public final void af(Preference preference) {
        long a;
        if (!this.b.contains(preference)) {
            if (preference.q != null) {
                PreferenceGroup preferenceGroup = this;
                while (true) {
                    PreferenceGroup preferenceGroup2 = preferenceGroup.z;
                    if (preferenceGroup2 == null) {
                        break;
                    }
                    preferenceGroup = preferenceGroup2;
                }
                String str = preference.q;
                if (preferenceGroup.l(str) != null) {
                    Log.e("PreferenceGroup", a.am(str, "Found duplicated key: \"", "\". This can cause unintended behaviour, please use unique keys for every preference."));
                }
            }
            if (preference.o == Integer.MAX_VALUE) {
                if (this.c) {
                    int i = this.f;
                    this.f = i + 1;
                    preference.J(i);
                }
                if (preference instanceof PreferenceGroup) {
                    ((PreferenceGroup) preference).c = this.c;
                }
            }
            int binarySearch = Collections.binarySearch(this.b, preference);
            if (binarySearch < 0) {
                binarySearch = (-binarySearch) - 1;
            }
            preference.V(k());
            synchronized (this) {
                this.b.add(binarySearch, preference);
            }
            aez aezVar = this.j;
            String str2 = preference.q;
            if (str2 != null && this.a.containsKey(str2)) {
                a = ((Long) this.a.get(str2)).longValue();
                this.a.remove(str2);
            } else {
                a = aezVar.a();
            }
            preference.k = a;
            preference.l = true;
            try {
                preference.B(aezVar);
                preference.l = false;
                preference.v(this);
                if (this.g) {
                    preference.A();
                }
                z();
            } catch (Throwable th) {
                preference.l = false;
                throw th;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.preference.Preference
    public final Parcelable f() {
        return new aeq(super.f(), this.d);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.preference.Preference
    public final void h(Parcelable parcelable) {
        if (!parcelable.getClass().equals(aeq.class)) {
            super.h(parcelable);
            return;
        }
        aeq aeqVar = (aeq) parcelable;
        this.d = aeqVar.a;
        super.h(aeqVar.getSuperState());
    }

    public final int j() {
        return this.b.size();
    }

    public final Preference l(CharSequence charSequence) {
        Preference l;
        if (charSequence != null) {
            if (TextUtils.equals(this.q, charSequence)) {
                return this;
            }
            int j = j();
            for (int i = 0; i < j; i++) {
                Preference o = o(i);
                if (TextUtils.equals(o.q, charSequence)) {
                    return o;
                }
                if ((o instanceof PreferenceGroup) && (l = ((PreferenceGroup) o).l(charSequence)) != null) {
                    return l;
                }
            }
            return null;
        }
        throw new IllegalArgumentException("Key cannot be null");
    }

    public final Preference o(int i) {
        return (Preference) this.b.get(i);
    }

    @Override // androidx.preference.Preference
    public final void w(Bundle bundle) {
        super.w(bundle);
        int j = j();
        for (int i = 0; i < j; i++) {
            o(i).w(bundle);
        }
    }

    @Override // androidx.preference.Preference
    public final void x(Bundle bundle) {
        super.x(bundle);
        int j = j();
        for (int i = 0; i < j; i++) {
            o(i).x(bundle);
        }
    }

    @Override // androidx.preference.Preference
    public final void y(boolean z) {
        super.y(z);
        int j = j();
        for (int i = 0; i < j; i++) {
            o(i).V(z);
        }
    }

    public PreferenceGroup(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, 0);
    }

    public PreferenceGroup(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        this.a = new qa();
        this.e = new Handler(Looper.getMainLooper());
        this.c = true;
        this.f = 0;
        this.g = false;
        this.d = Integer.MAX_VALUE;
        this.h = new aeo(this);
        this.b = new ArrayList();
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, afd.i, i, i2);
        this.c = ta.X(obtainStyledAttributes, 2, 2, true);
        if (obtainStyledAttributes.hasValue(1)) {
            ad(ta.aa(obtainStyledAttributes, 1, 1));
        }
        obtainStyledAttributes.recycle();
    }
}
