package defpackage;

import android.content.ComponentName;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PG */
/* renamed from: bye  reason: default package */
/* loaded from: classes.dex */
public final class bye extends ogp implements oft {
    private final /* synthetic */ int e;
    public static final bye d = new bye(4);
    public static final bye c = new bye(3);
    public static final bye b = new bye(2);
    public static final bye a = new bye(1);

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bye(int i) {
        super(1);
        this.e = i;
    }

    @Override // defpackage.oft
    public final /* synthetic */ Object a(Object obj) {
        int i = this.e;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        ComponentName componentName = (ComponentName) obj;
                        ogo.e(componentName, "obj");
                        return componentName.getPackageName();
                    }
                    byc bycVar = (byc) obj;
                    ogo.e(bycVar, "it");
                    String name = bycVar.a.name();
                    int i2 = ((lmh) bycVar.d.a()).c;
                    Object orElse = bycVar.d.b().orElse("");
                    return "[" + name + "] generated " + i2 + " candidates " + orElse;
                }
                bon bonVar = (bon) obj;
                ogo.e(bonVar, "candidateProvider");
                return bonVar.c().name();
            }
            boh bohVar = (boh) obj;
            ogo.e(bohVar, "obj");
            return bohVar.f;
        }
        Boolean bool = (Boolean) obj;
        bool.booleanValue();
        return bool;
    }
}
