package defpackage;

import android.content.Context;
import android.hardware.display.DisplayManager;
import android.view.ContextThemeWrapper;
import java.util.concurrent.atomic.AtomicReference;
/* compiled from: PG */
/* renamed from: dle  reason: default package */
/* loaded from: classes.dex */
public final class dle {
    private static final lph b = flc.a;
    public final AtomicReference a = new AtomicReference();
    private final Context c;
    private int d;

    public dle(Context context) {
        this.c = context;
    }

    public static Context c(Context context) {
        return d(context, 0);
    }

    public static Context d(Context context, int i) {
        return new dle(context).b(i);
    }

    public final Context a() {
        return b(0);
    }

    public final Context b(int i) {
        Context context = (Context) this.a.get();
        if (context == null || i != this.d) {
            context = this.c;
            try {
                DisplayManager displayManager = (DisplayManager) context.getSystemService(DisplayManager.class);
                if (displayManager == null) {
                    ((lpe) ((lpe) b.h()).j("com/google/android/apps/miphone/aiai/captions/ui/impl/CaptionsUiContextProvider", "createWindowContext", 107, "CaptionsUiContextProvider.java")).s("createWindowContext(): displayManager was null, returning unwrapped context");
                } else {
                    Context createDisplayContext = context.createDisplayContext(displayManager.getDisplay(i));
                    int i2 = us.a;
                    context = createDisplayContext.createWindowContext(2038, null);
                }
            } catch (RuntimeException e) {
                ((lpe) ((lpe) ((lpe) b.g()).i(e)).j("com/google/android/apps/miphone/aiai/captions/ui/impl/CaptionsUiContextProvider", "createWindowContext", '~', "CaptionsUiContextProvider.java")).s("Couldn't create WindowContext");
            }
            this.a.set(context);
            this.d = i;
        }
        return new ContextThemeWrapper(context, 2132018508);
    }
}
