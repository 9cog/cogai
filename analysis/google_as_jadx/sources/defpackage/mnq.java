package defpackage;

import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.ServiceConfigurationError;
import java.util.logging.Level;
import java.util.logging.Logger;
/* compiled from: PG */
/* renamed from: mnq  reason: default package */
/* loaded from: classes.dex */
public abstract class mnq {
    /* JADX INFO: Access modifiers changed from: package-private */
    public static mnl b(Class cls) {
        String format;
        ClassLoader classLoader = mnq.class.getClassLoader();
        if (cls.equals(mnl.class)) {
            format = "mmp";
        } else if (cls.getPackage().equals(mnq.class.getPackage())) {
            format = String.format("%s.BlazeGenerated%sLoader", cls.getPackage().getName(), cls.getSimpleName());
        } else {
            throw new IllegalArgumentException(cls.getName());
        }
        try {
            try {
                try {
                    return (mnl) cls.cast(((mnq) Class.forName(format, true, classLoader).getConstructor(null).newInstance(null)).a());
                } catch (InstantiationException e) {
                    throw new IllegalStateException(e);
                } catch (InvocationTargetException e2) {
                    throw new IllegalStateException(e2);
                }
            } catch (IllegalAccessException e3) {
                throw new IllegalStateException(e3);
            } catch (NoSuchMethodException e4) {
                throw new IllegalStateException(e4);
            }
        } catch (ClassNotFoundException unused) {
            ArrayList arrayList = new ArrayList();
            for (mnq mnqVar : Collections.singletonList(mqv.class.getDeclaredConstructor(null).newInstance(null))) {
                try {
                    arrayList.add((mnl) cls.cast(mnqVar.a()));
                } catch (ServiceConfigurationError e5) {
                    Logger.getLogger(mnh.class.getName()).logp(Level.SEVERE, "com.google.protobuf.GeneratedExtensionRegistryLoader", "load", "Unable to load ".concat(String.valueOf(cls.getSimpleName())), (Throwable) e5);
                }
            }
            if (arrayList.size() == 1) {
                return (mnl) arrayList.get(0);
            }
            if (arrayList.size() == 0) {
                return null;
            }
            try {
                return (mnl) cls.getMethod("combine", Collection.class).invoke(null, arrayList);
            } catch (IllegalAccessException e6) {
                throw new IllegalStateException(e6);
            } catch (NoSuchMethodException e7) {
                throw new IllegalStateException(e7);
            } catch (InvocationTargetException e8) {
                throw new IllegalStateException(e8);
            }
        }
    }

    protected abstract mnl a();
}
