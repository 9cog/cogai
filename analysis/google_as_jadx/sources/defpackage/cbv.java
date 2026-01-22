package defpackage;

import android.app.UiModeManager;
import android.content.Context;
import android.content.pm.PackageManager;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.Icon;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.google.android.as.R;
import com.google.android.libraries.barhopper.Barcode;
import j$.util.Optional;
import j$.util.function.Function$CC;
import java.util.function.Function;
/* compiled from: PG */
/* renamed from: cbv  reason: default package */
/* loaded from: classes.dex */
public final class cbv implements cbs {
    public static final /* synthetic */ int b = 0;
    private static final lph c = flb.a;
    public final Context a;
    private final UiModeManager d;

    public cbv(Context context, UiModeManager uiModeManager) {
        this.a = context;
        if (uiModeManager == null) {
            ((lpe) ((lpe) c.h()).j("com/google/android/apps/miphone/aiai/autofill/ui/impl/SuggestionsViewMakerImpl", "<init>", 171, "SuggestionsViewMakerImpl.java")).s("UiModeManager is null.");
        }
        this.d = uiModeManager;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // defpackage.cbs
    public final View a(boa boaVar, final Runnable runnable, final Runnable runnable2) {
        boolean z;
        char c2;
        UiModeManager uiModeManager = this.d;
        int i = 2132018674;
        if (uiModeManager != null && uiModeManager.getNightMode() == 2) {
            i = 2132018673;
        }
        View inflate = LayoutInflater.from(new ContextThemeWrapper(this.a, i)).inflate(R.layout.suggestion_view, (ViewGroup) null);
        boolean z2 = true;
        inflate.setOnClickListener(new View.OnClickListener() { // from class: cbu
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                if (r2 != 0) {
                    int i2 = cbv.b;
                    runnable.run();
                    return;
                }
                int i3 = cbv.b;
                runnable.run();
            }
        });
        ImageView imageView = (ImageView) inflate.findViewById(R.id.suggestion_icon);
        Optional optional = boaVar.h;
        String str = boaVar.b.b;
        gax gaxVar = boaVar.d;
        String str2 = boaVar.c.a;
        Optional map = optional.map(new Function() { // from class: cbt
            @Override // java.util.function.Function
            /* renamed from: andThen */
            public final /* synthetic */ Function mo39andThen(Function function) {
                return Function$CC.$default$andThen(this, function);
            }

            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return ((Icon) obj).loadDrawable(cbv.this.a);
            }

            public final /* synthetic */ Function compose(Function function) {
                return Function$CC.$default$compose(this, function);
            }
        });
        if (map.isEmpty()) {
            switch (str.hashCode()) {
                case -1772467395:
                    if (str.equals("restaurant")) {
                        c2 = 5;
                        break;
                    }
                    c2 = 65535;
                    break;
                case -1271823248:
                    if (str.equals("flight")) {
                        c2 = 4;
                        break;
                    }
                    c2 = 65535;
                    break;
                case -1159567795:
                    if (str.equals("restaurant_name")) {
                        c2 = 6;
                        break;
                    }
                    c2 = 65535;
                    break;
                case -1147692044:
                    if (str.equals("address")) {
                        c2 = 0;
                        break;
                    }
                    c2 = 65535;
                    break;
                case 116079:
                    if (str.equals("url")) {
                        c2 = 3;
                        break;
                    }
                    c2 = 65535;
                    break;
                case 96619420:
                    if (str.equals("email")) {
                        c2 = 1;
                        break;
                    }
                    c2 = 65535;
                    break;
                case 106642798:
                    if (str.equals("phone")) {
                        c2 = 2;
                        break;
                    }
                    c2 = 65535;
                    break;
                case 843889169:
                    if (str.equals("musician")) {
                        c2 = 7;
                        break;
                    }
                    c2 = 65535;
                    break;
                default:
                    c2 = 65535;
                    break;
            }
            switch (c2) {
                case 0:
                    map = Optional.of(this.a.getDrawable(R.drawable.quantum_ic_room_white_24));
                    break;
                case 1:
                    map = Optional.of(this.a.getDrawable(R.drawable.quantum_ic_email_white_24));
                    break;
                case 2:
                    map = Optional.of(this.a.getDrawable(R.drawable.quantum_ic_phone_white_24));
                    break;
                case 3:
                    map = Optional.of(this.a.getDrawable(R.drawable.quantum_ic_link_white_24));
                    break;
                case 4:
                    map = Optional.of(this.a.getDrawable(R.drawable.quantum_ic_flight_takeoff_white_24));
                    break;
                case Barcode.PRODUCT /* 5 */:
                case Barcode.SMS /* 6 */:
                    map = Optional.of(this.a.getDrawable(R.drawable.quantum_ic_restaurant_white_24));
                    break;
                case Barcode.TEXT /* 7 */:
                    map = Optional.of(this.a.getDrawable(R.drawable.quantum_ic_artist_white_24));
                    break;
                default:
                    map = Optional.empty();
                    break;
            }
            z = false;
        } else {
            z = true;
        }
        if (map.isEmpty()) {
            int ordinal = gaxVar.ordinal();
            if (ordinal != 2) {
                if (ordinal != 14) {
                    map = Optional.empty();
                } else {
                    map = Optional.of(this.a.getDrawable(R.drawable.quantum_ic_dashboard_white_24));
                }
            } else {
                map = Optional.of(this.a.getDrawable(R.drawable.quantum_ic_content_copy_white_24));
            }
            z = false;
        }
        if (map.isEmpty()) {
            try {
                Drawable applicationIcon = this.a.getPackageManager().getApplicationIcon(str2);
                applicationIcon.setTintList(null);
                map = Optional.of(applicationIcon);
            } catch (PackageManager.NameNotFoundException unused) {
                map = Optional.empty();
            }
            z = true;
        }
        if (map.isEmpty()) {
            map = Optional.of(this.a.getDrawable(R.drawable.quantum_ic_content_copy_white_24));
        } else {
            z2 = z;
        }
        if (z2) {
            imageView.setImageTintList(null);
        }
        imageView.setImageDrawable((Drawable) map.get());
        ((TextView) inflate.findViewById(R.id.suggestion_text)).setText(boaVar.b.a);
        boaVar.g.isPresent();
        ((TextView) inflate.findViewById(R.id.suggestion_attribution)).setVisibility(8);
        ((ImageView) inflate.findViewById(R.id.suggestion_dismiss)).setOnClickListener(new View.OnClickListener() { // from class: cbu
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                if (r2 != 0) {
                    int i2 = cbv.b;
                    runnable2.run();
                    return;
                }
                int i3 = cbv.b;
                runnable2.run();
            }
        });
        return inflate;
    }
}
