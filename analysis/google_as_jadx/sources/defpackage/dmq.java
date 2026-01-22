package defpackage;

import android.animation.LayoutTransition;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityManager;
import com.google.android.as.R;
import j$.time.Duration;
import j$.time.Instant;
import j$.util.Optional;
import java.util.concurrent.atomic.AtomicReference;
/* compiled from: PG */
/* renamed from: dmq  reason: default package */
/* loaded from: classes.dex */
public final class dmq {
    public static final lph a = flc.a;
    public static final Duration b = Duration.ofSeconds(3);
    public final ViewGroup c;
    public final View d;
    public final ViewGroup e;
    public final Optional f;
    public final int g;
    public final int h;
    public final dkh i;
    private final View l;
    public final AtomicReference j = new AtomicReference(Instant.MAX);
    public final AtomicReference k = new AtomicReference(true);
    private final AtomicReference m = new AtomicReference(null);

    public dmq(Context context, ViewGroup viewGroup, dkh dkhVar, int i) {
        this.c = viewGroup;
        this.i = dkhVar;
        this.g = i;
        this.d = viewGroup.findViewWithTag(context.getString(R.string.language_top_bar_tag));
        this.l = viewGroup.findViewWithTag(context.getString(R.string.language_top_bar_filler_tag));
        this.e = (ViewGroup) viewGroup.findViewWithTag(context.getString(R.string.captions_box_tag));
        this.f = Optional.ofNullable(viewGroup.findViewWithTag(context.getString(R.string.drag_bar_tag)));
        this.h = context.getResources().getDimensionPixelSize(R.dimen.resize_drag_bar_height) + context.getResources().getDimensionPixelSize(R.dimen.resize_drag_bar_margin_top);
    }

    private final LayoutTransition h() {
        LayoutTransition layoutTransition = new LayoutTransition();
        layoutTransition.enableTransitionType(4);
        layoutTransition.setDuration(200L);
        layoutTransition.addTransitionListener(new dmp(this, layoutTransition));
        return layoutTransition;
    }

    private final void i(Runnable runnable) {
        Runnable runnable2 = (Runnable) this.m.getAndSet(runnable);
        if (runnable2 != null) {
            this.c.removeCallbacks(runnable2);
        }
    }

    public final void a() {
        this.k.set(false);
        i(null);
    }

    public final void b() {
        this.k.set(true);
        d();
    }

    public final void c() {
        if (this.d.getVisibility() == 0 && this.c.isAttachedToWindow()) {
            this.c.setLayoutTransition(h());
            this.d.setVisibility(8);
            this.i.E();
            this.j.set(Instant.MAX);
            this.m.set(null);
        }
    }

    public final void d() {
        e(((AccessibilityManager) this.c.getContext().getSystemService(AccessibilityManager.class)).getRecommendedTimeoutMillis((int) b.toMillis(), 6));
    }

    public final void e(long j) {
        this.j.set(Instant.now().plus(Duration.ofMillis(j)));
        Runnable runnable = new Runnable() { // from class: dmo
            @Override // java.lang.Runnable
            public final void run() {
                dmq dmqVar = dmq.this;
                if (((Boolean) dmqVar.k.get()).booleanValue() && dmqVar.d.getVisibility() == 0 && dmqVar.c.isAttachedToWindow()) {
                    if (!Instant.now().isBefore((Instant) dmqVar.j.get())) {
                        dmqVar.c();
                    }
                }
            }
        };
        i(runnable);
        this.c.postDelayed(runnable, j);
    }

    public final void f() {
        if (!this.c.isAttachedToWindow()) {
            ((lpe) ((lpe) a.g()).j("com/google/android/apps/miphone/aiai/captions/ui/impl/multilang/LanguageBarAnimator", "surfaceTopBarAnimated", 87, "LanguageBarAnimator.java")).s("surfaceTopBarAnimated(): Called when rootView isn't attached, ignoring");
            return;
        }
        if (this.d.getVisibility() != 0) {
            this.l.setVisibility(0);
            this.c.setLayoutTransition(h());
            this.d.setAlpha(0.0f);
            this.d.setVisibility(0);
            this.d.animate().alpha(1.0f).setDuration(150L).setStartDelay(50L);
            this.l.setVisibility(8);
            this.i.E();
        }
        if (((Boolean) this.k.get()).booleanValue()) {
            d();
        }
    }

    public final boolean g() {
        View view = this.d;
        if (view != null && view.getVisibility() == 0) {
            return true;
        }
        return false;
    }
}
