package defpackage;

import android.os.Bundle;
import java.lang.reflect.Constructor;
import java.util.ArrayList;
/* compiled from: PG */
/* renamed from: ajc  reason: default package */
/* loaded from: classes.dex */
public final class ajc implements aba {
    private final ajg a;

    public ajc(ajg ajgVar) {
        this.a = ajgVar;
    }

    @Override // defpackage.aba
    public final void a(abc abcVar, aax aaxVar) {
        ArrayList<String> stringArrayList;
        if (aaxVar == aax.ON_CREATE) {
            abcVar.J().d(this);
            Bundle b = this.a.au().b("androidx.savedstate.Restarter");
            if (b != null) {
                if (b.containsKey("classes_to_restore") && (stringArrayList = b.getStringArrayList("classes_to_restore")) != null) {
                    for (String str : stringArrayList) {
                        try {
                            Class<? extends U> asSubclass = Class.forName(str, false, ajc.class.getClassLoader()).asSubclass(ajd.class);
                            ogo.b(asSubclass);
                            try {
                                Constructor declaredConstructor = asSubclass.getDeclaredConstructor(null);
                                declaredConstructor.setAccessible(true);
                                try {
                                    Object newInstance = declaredConstructor.newInstance(null);
                                    ogo.b(newInstance);
                                    ((ajd) newInstance).a(this.a);
                                } catch (Exception e) {
                                    throw new RuntimeException("Failed to instantiate ".concat(String.valueOf(str)), e);
                                }
                            } catch (NoSuchMethodException e2) {
                                throw new IllegalStateException("Class " + asSubclass.getSimpleName() + " must have default constructor in order to be automatically recreated", e2);
                            }
                        } catch (ClassNotFoundException e3) {
                            throw new RuntimeException(a.am(str, "Class ", " wasn't found"), e3);
                        }
                    }
                    return;
                }
                throw new IllegalStateException("SavedState with restored state for the component \"androidx.savedstate.Restarter\" must contain list of strings by the key \"classes_to_restore\"");
            }
            return;
        }
        throw new AssertionError("Next event must be ON_CREATE");
    }
}
