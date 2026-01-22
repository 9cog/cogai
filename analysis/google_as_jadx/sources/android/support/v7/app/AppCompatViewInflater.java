package android.support.v7.app;

import android.content.Context;
import android.support.v7.widget.AppCompatCheckBox;
import android.util.AttributeSet;
import android.view.View;
import java.lang.reflect.Constructor;
/* compiled from: PG */
/* loaded from: classes.dex */
public class AppCompatViewInflater {
    public final Object[] c = new Object[2];
    private static final Class[] d = {Context.class, AttributeSet.class};
    public static final int[] a = {16843375};
    public static final String[] b = {"android.widget.", "android.view.", "android.webkit."};
    private static final qa e = new qa();

    public gx a(Context context, AttributeSet attributeSet) {
        return new gx(context, attributeSet);
    }

    public gz b(Context context, AttributeSet attributeSet) {
        return new gz(context, attributeSet);
    }

    public AppCompatCheckBox c(Context context, AttributeSet attributeSet) {
        return new AppCompatCheckBox(context, attributeSet);
    }

    public hk d(Context context, AttributeSet attributeSet) {
        return new hk(context, attributeSet);
    }

    public ig e(Context context, AttributeSet attributeSet) {
        return new ig(context, attributeSet);
    }

    public final View f(Context context, String str, String str2) {
        String str3;
        qa qaVar = e;
        Constructor constructor = (Constructor) qaVar.get(str);
        if (constructor == null) {
            if (str2 != null) {
                try {
                    str3 = str2 + str;
                } catch (Exception unused) {
                    return null;
                }
            } else {
                str3 = str;
            }
            constructor = Class.forName(str3, false, context.getClassLoader()).asSubclass(View.class).getConstructor(d);
            qaVar.put(str, constructor);
        }
        constructor.setAccessible(true);
        return (View) constructor.newInstance(this.c);
    }
}
