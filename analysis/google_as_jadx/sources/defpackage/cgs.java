package defpackage;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.TextView;
import com.google.android.as.R;
import j$.util.Collection;
import j$.util.function.Consumer$CC;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.function.Consumer;
/* compiled from: PG */
/* renamed from: cgs  reason: default package */
/* loaded from: classes.dex */
public final class cgs {
    public final AtomicBoolean a = new AtomicBoolean(false);
    public final Set b = hie.u();
    public final Set c = hie.u();
    View d;
    public CharSequence e;
    private final Context f;
    private final WindowManager g;

    public cgs(Context context) {
        this.f = context;
        this.g = (WindowManager) context.getSystemService(WindowManager.class);
    }

    public final synchronized void a() {
        if (!this.a.getAndSet(false)) {
            return;
        }
        this.g.removeView(this.d);
    }

    public final synchronized void b() {
        if (this.a.getAndSet(true)) {
            return;
        }
        View inflate = LayoutInflater.from(dle.c(this.f)).inflate(R.layout.captions_promo_chip_view, (ViewGroup) null);
        this.d = inflate;
        View requireViewById = this.d.requireViewById(R.id.promo_chip_dismiss);
        ((TextView) inflate.requireViewById(R.id.promo_chip_text)).setText(this.e);
        View view = this.d;
        hgz.at(view);
        view.setOnClickListener(new View.OnClickListener(this) { // from class: cgq
            public final /* synthetic */ cgs a;

            {
                this.a = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(final View view2) {
                if (r2 != 0) {
                    Collection.EL.forEach(this.a.c, new Consumer() { // from class: cgr
                        @Override // java.util.function.Consumer
                        public final void accept(Object obj) {
                            if (r2 != 0) {
                                ((View.OnClickListener) obj).onClick(view2);
                            } else {
                                ((View.OnClickListener) obj).onClick(view2);
                            }
                        }

                        public final /* synthetic */ Consumer andThen(Consumer consumer) {
                            if (r2 != 0) {
                                return Consumer$CC.$default$andThen(this, consumer);
                            }
                            return Consumer$CC.$default$andThen(this, consumer);
                        }
                    });
                    return;
                }
                Collection.EL.forEach(this.a.b, new Consumer() { // from class: cgr
                    @Override // java.util.function.Consumer
                    public final void accept(Object obj) {
                        if (r2 != 0) {
                            ((View.OnClickListener) obj).onClick(view2);
                        } else {
                            ((View.OnClickListener) obj).onClick(view2);
                        }
                    }

                    public final /* synthetic */ Consumer andThen(Consumer consumer) {
                        if (r2 != 0) {
                            return Consumer$CC.$default$andThen(this, consumer);
                        }
                        return Consumer$CC.$default$andThen(this, consumer);
                    }
                });
            }
        });
        requireViewById.setOnClickListener(new View.OnClickListener(this) { // from class: cgq
            public final /* synthetic */ cgs a;

            {
                this.a = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(final View view2) {
                if (r2 != 0) {
                    Collection.EL.forEach(this.a.c, new Consumer() { // from class: cgr
                        @Override // java.util.function.Consumer
                        public final void accept(Object obj) {
                            if (r2 != 0) {
                                ((View.OnClickListener) obj).onClick(view2);
                            } else {
                                ((View.OnClickListener) obj).onClick(view2);
                            }
                        }

                        public final /* synthetic */ Consumer andThen(Consumer consumer) {
                            if (r2 != 0) {
                                return Consumer$CC.$default$andThen(this, consumer);
                            }
                            return Consumer$CC.$default$andThen(this, consumer);
                        }
                    });
                    return;
                }
                Collection.EL.forEach(this.a.b, new Consumer() { // from class: cgr
                    @Override // java.util.function.Consumer
                    public final void accept(Object obj) {
                        if (r2 != 0) {
                            ((View.OnClickListener) obj).onClick(view2);
                        } else {
                            ((View.OnClickListener) obj).onClick(view2);
                        }
                    }

                    public final /* synthetic */ Consumer andThen(Consumer consumer) {
                        if (r2 != 0) {
                            return Consumer$CC.$default$andThen(this, consumer);
                        }
                        return Consumer$CC.$default$andThen(this, consumer);
                    }
                });
            }
        });
        WindowManager windowManager = this.g;
        View view2 = this.d;
        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams(-2, -2, 2038, 131592, -3);
        layoutParams.y = this.f.getResources().getDimensionPixelSize(R.dimen.chip_margin_top);
        layoutParams.layoutInDisplayCutoutMode = 3;
        layoutParams.gravity = 48;
        windowManager.addView(view2, layoutParams);
    }
}
