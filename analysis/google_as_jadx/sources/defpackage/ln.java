package defpackage;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.util.TypedValue;
import com.google.android.as.R;
import java.lang.ref.WeakReference;
import java.util.Arrays;
import java.util.WeakHashMap;
/* compiled from: PG */
/* renamed from: ln  reason: default package */
/* loaded from: classes.dex */
public final class ln {
    private static ln b;
    private WeakHashMap c;
    private final WeakHashMap d = new WeakHashMap(0);
    private TypedValue e;
    private boolean f;
    private anx h;
    private static final PorterDuff.Mode a = PorterDuff.Mode.SRC_IN;
    private static final pz g = new pz(6);

    public static synchronized PorterDuffColorFilter b(int i, PorterDuff.Mode mode) {
        synchronized (ln.class) {
            pz pzVar = g;
            PorterDuffColorFilter porterDuffColorFilter = (PorterDuffColorFilter) pzVar.a(Integer.valueOf(pz.c(i, mode)));
            if (porterDuffColorFilter == null) {
                PorterDuffColorFilter porterDuffColorFilter2 = new PorterDuffColorFilter(i, mode);
                PorterDuffColorFilter porterDuffColorFilter3 = (PorterDuffColorFilter) pzVar.b(Integer.valueOf(pz.c(i, mode)), porterDuffColorFilter2);
                return porterDuffColorFilter2;
            }
            return porterDuffColorFilter;
        }
    }

    public static synchronized ln e() {
        ln lnVar;
        synchronized (ln.class) {
            if (b == null) {
                b = new ln();
            }
            lnVar = b;
        }
        return lnVar;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void g(Drawable drawable, mb mbVar, int[] iArr) {
        ColorStateList colorStateList;
        PorterDuff.Mode mode;
        int[] state = drawable.getState();
        if (drawable.mutate() == drawable) {
            if ((drawable instanceof LayerDrawable) && drawable.isStateful()) {
                drawable.setState(new int[0]);
                drawable.setState(state);
            }
            PorterDuffColorFilter porterDuffColorFilter = null;
            if (!mbVar.d) {
                if (mbVar.c) {
                    colorStateList = null;
                } else {
                    drawable.clearColorFilter();
                    return;
                }
            } else {
                colorStateList = mbVar.a;
            }
            if (mbVar.c) {
                mode = mbVar.b;
            } else {
                mode = a;
            }
            if (colorStateList != null && mode != null) {
                porterDuffColorFilter = b(colorStateList.getColorForState(iArr, 0), mode);
            }
            drawable.setColorFilter(porterDuffColorFilter);
        }
    }

    private final synchronized Drawable i(Context context, long j) {
        WeakReference weakReference;
        px pxVar = (px) this.d.get(context);
        if (pxVar != null && (weakReference = (WeakReference) pxVar.c(j)) != null) {
            Drawable.ConstantState constantState = (Drawable.ConstantState) weakReference.get();
            if (constantState == null) {
                int b2 = qd.b(pxVar.b, pxVar.d, j);
                if (b2 >= 0) {
                    Object[] objArr = pxVar.c;
                    Object obj = objArr[b2];
                    Object obj2 = py.a;
                    if (obj != obj2) {
                        objArr[b2] = obj2;
                        pxVar.a = true;
                    }
                }
            } else {
                return constantState.newDrawable(context.getResources());
            }
        }
        return null;
    }

    private final synchronized void j(Context context, long j, Drawable drawable) {
        Drawable.ConstantState constantState = drawable.getConstantState();
        if (constantState != null) {
            px pxVar = (px) this.d.get(context);
            if (pxVar == null) {
                pxVar = new px();
                this.d.put(context, pxVar);
            }
            pxVar.f(j, new WeakReference(constantState));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final synchronized ColorStateList a(Context context, int i) {
        ColorStateList colorStateList;
        qb qbVar;
        WeakHashMap weakHashMap = this.c;
        ColorStateList colorStateList2 = null;
        if (weakHashMap != null && (qbVar = (qb) weakHashMap.get(context)) != null) {
            colorStateList = (ColorStateList) qc.a(qbVar, i);
        } else {
            colorStateList = null;
        }
        if (colorStateList == null) {
            anx anxVar = this.h;
            if (anxVar != null) {
                if (i == R.drawable.abc_edit_text_material) {
                    colorStateList2 = tx.c(context, R.color.abc_tint_edittext);
                } else if (i == R.drawable.abc_switch_track_mtrl_alpha) {
                    colorStateList2 = tx.c(context, R.color.abc_tint_switch_track);
                } else if (i == R.drawable.abc_switch_thumb_material) {
                    int[][] iArr = new int[3];
                    int[] iArr2 = new int[3];
                    ColorStateList c = ly.c(context, R.attr.colorSwitchThumbNormal);
                    if (c != null && c.isStateful()) {
                        int[] iArr3 = ly.a;
                        iArr[0] = iArr3;
                        iArr2[0] = c.getColorForState(iArr3, 0);
                        iArr[1] = ly.d;
                        iArr2[1] = ly.b(context, R.attr.colorControlActivated);
                        iArr[2] = ly.e;
                        iArr2[2] = c.getDefaultColor();
                    } else {
                        iArr[0] = ly.a;
                        iArr2[0] = ly.a(context, R.attr.colorSwitchThumbNormal);
                        iArr[1] = ly.d;
                        iArr2[1] = ly.b(context, R.attr.colorControlActivated);
                        iArr[2] = ly.e;
                        iArr2[2] = ly.b(context, R.attr.colorSwitchThumbNormal);
                    }
                    colorStateList2 = new ColorStateList(iArr, iArr2);
                } else if (i == R.drawable.abc_btn_default_mtrl_shape) {
                    colorStateList2 = anx.b(context, ly.b(context, R.attr.colorButtonNormal));
                } else if (i == R.drawable.abc_btn_borderless_material) {
                    colorStateList2 = anx.b(context, 0);
                } else if (i == R.drawable.abc_btn_colored_material) {
                    colorStateList2 = anx.b(context, ly.b(context, R.attr.colorAccent));
                } else {
                    if (i != R.drawable.abc_spinner_mtrl_am_alpha && i != R.drawable.abc_spinner_textfield_background_material) {
                        if (anx.a((int[]) anxVar.d, i)) {
                            colorStateList2 = ly.c(context, R.attr.colorControlNormal);
                        } else if (anx.a((int[]) anxVar.c, i)) {
                            colorStateList2 = tx.c(context, R.color.abc_tint_default);
                        } else if (anx.a((int[]) anxVar.a, i)) {
                            colorStateList2 = tx.c(context, R.color.abc_tint_btn_checkable);
                        } else if (i == R.drawable.abc_seekbar_thumb_material) {
                            colorStateList2 = tx.c(context, R.color.abc_tint_seek_thumb);
                            i = R.drawable.abc_seekbar_thumb_material;
                        }
                    }
                    colorStateList2 = tx.c(context, R.color.abc_tint_spinner);
                }
            }
            if (colorStateList2 != null) {
                if (this.c == null) {
                    this.c = new WeakHashMap();
                }
                qb qbVar2 = (qb) this.c.get(context);
                if (qbVar2 == null) {
                    qbVar2 = new qb();
                    this.c.put(context, qbVar2);
                }
                int i2 = qbVar2.d;
                if (i2 != 0 && i <= qbVar2.b[i2 - 1]) {
                    qbVar2.d(i, colorStateList2);
                } else {
                    if (qbVar2.a && i2 >= qbVar2.b.length) {
                        qc.b(qbVar2);
                    }
                    int i3 = qbVar2.d;
                    int[] iArr4 = qbVar2.b;
                    if (i3 >= iArr4.length) {
                        int d = qd.d(i3 + 1);
                        int[] copyOf = Arrays.copyOf(iArr4, d);
                        ogo.d(copyOf, "copyOf(...)");
                        qbVar2.b = copyOf;
                        Object[] copyOf2 = Arrays.copyOf(qbVar2.c, d);
                        ogo.d(copyOf2, "copyOf(...)");
                        qbVar2.c = copyOf2;
                    }
                    qbVar2.b[i3] = i;
                    qbVar2.c[i3] = colorStateList2;
                    qbVar2.d = i3 + 1;
                }
                return colorStateList2;
            }
            colorStateList = colorStateList2;
        }
        return colorStateList;
    }

    public final synchronized Drawable c(Context context, int i) {
        return d(context, i, false);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x00cb, code lost:
        r0.setTintMode(r12);
     */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00a0 A[Catch: all -> 0x01ba, TryCatch #0 {, blocks: (B:4:0x0007, B:13:0x002d, B:15:0x0031, B:16:0x0038, B:34:0x00aa, B:36:0x00b0, B:38:0x00b6, B:45:0x00cb, B:83:0x01ab, B:43:0x00c7, B:47:0x00d1, B:51:0x00e8, B:55:0x011a, B:57:0x0148, B:76:0x0190, B:78:0x01a1, B:62:0x0159, B:65:0x0165, B:67:0x0172, B:70:0x017a, B:19:0x005c, B:32:0x00a0, B:24:0x0067, B:26:0x0081, B:28:0x008b, B:30:0x0095, B:7:0x000e, B:9:0x0019, B:11:0x001d, B:86:0x01b0, B:87:0x01b9), top: B:91:0x0007 }] */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0190 A[Catch: all -> 0x01ba, TryCatch #0 {, blocks: (B:4:0x0007, B:13:0x002d, B:15:0x0031, B:16:0x0038, B:34:0x00aa, B:36:0x00b0, B:38:0x00b6, B:45:0x00cb, B:83:0x01ab, B:43:0x00c7, B:47:0x00d1, B:51:0x00e8, B:55:0x011a, B:57:0x0148, B:76:0x0190, B:78:0x01a1, B:62:0x0159, B:65:0x0165, B:67:0x0172, B:70:0x017a, B:19:0x005c, B:32:0x00a0, B:24:0x0067, B:26:0x0081, B:28:0x008b, B:30:0x0095, B:7:0x000e, B:9:0x0019, B:11:0x001d, B:86:0x01b0, B:87:0x01b9), top: B:91:0x0007 }] */
    /* JADX WARN: Removed duplicated region for block: B:83:0x01ab A[Catch: all -> 0x01ba, TRY_LEAVE, TryCatch #0 {, blocks: (B:4:0x0007, B:13:0x002d, B:15:0x0031, B:16:0x0038, B:34:0x00aa, B:36:0x00b0, B:38:0x00b6, B:45:0x00cb, B:83:0x01ab, B:43:0x00c7, B:47:0x00d1, B:51:0x00e8, B:55:0x011a, B:57:0x0148, B:76:0x0190, B:78:0x01a1, B:62:0x0159, B:65:0x0165, B:67:0x0172, B:70:0x017a, B:19:0x005c, B:32:0x00a0, B:24:0x0067, B:26:0x0081, B:28:0x008b, B:30:0x0095, B:7:0x000e, B:9:0x0019, B:11:0x001d, B:86:0x01b0, B:87:0x01b9), top: B:91:0x0007 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final synchronized Drawable d(Context context, int i, boolean z) {
        Drawable drawable;
        int i2;
        int i3;
        int i4 = i;
        synchronized (this) {
            boolean z2 = false;
            if (!this.f) {
                this.f = true;
                Drawable c = c(context, R.drawable.abc_vector_test);
                if (c == null || (!(c instanceof alg) && !"android.graphics.drawable.VectorDrawable".equals(c.getClass().getName()))) {
                    this.f = false;
                    throw new IllegalStateException("This app has been built with an incorrect configuration. Please configure your build for VectorDrawableCompat.");
                }
            }
            if (this.e == null) {
                this.e = new TypedValue();
            }
            TypedValue typedValue = this.e;
            context.getResources().getValue(i4, typedValue, true);
            long j = (typedValue.assetCookie << 32) | typedValue.data;
            LayerDrawable i5 = i(context, j);
            drawable = null;
            r12 = null;
            PorterDuff.Mode mode = null;
            if (i5 == null) {
                if (this.h != null) {
                    if (i4 == R.drawable.abc_cab_background_top_material) {
                        i5 = new LayerDrawable(new Drawable[]{c(context, R.drawable.abc_cab_background_internal_bg), c(context, R.drawable.abc_cab_background_top_mtrl_alpha)});
                    } else if (i4 == R.drawable.abc_ratingbar_material) {
                        i5 = anx.c(this, context, R.dimen.abc_star_big);
                    } else if (i4 == R.drawable.abc_ratingbar_indicator_material) {
                        i5 = anx.c(this, context, R.dimen.abc_star_medium);
                    } else if (i4 == R.drawable.abc_ratingbar_small_material) {
                        i5 = anx.c(this, context, R.dimen.abc_star_small);
                        i4 = R.drawable.abc_ratingbar_small_material;
                    }
                    if (i5 != null) {
                        i5.setChangingConfigurations(typedValue.changingConfigurations);
                        j(context, j, i5);
                    }
                }
                i5 = null;
                if (i5 != null) {
                }
            }
            if (i5 == null) {
                i5 = context.getDrawable(i4);
            }
            if (i5 != null) {
                ColorStateList a2 = a(context, i4);
                if (a2 != null) {
                    Drawable mutate = i5.mutate();
                    mutate.setTintList(a2);
                    if (this.h != null && i4 == R.drawable.abc_switch_thumb_material) {
                        mode = PorterDuff.Mode.MULTIPLY;
                    }
                    drawable = mutate;
                } else {
                    anx anxVar = this.h;
                    if (anxVar != null) {
                        if (i4 == R.drawable.abc_seekbar_track_material) {
                            LayerDrawable layerDrawable = (LayerDrawable) i5;
                            anx.d(layerDrawable.findDrawableByLayerId(16908288), ly.b(context, R.attr.colorControlNormal), hd.a);
                            anx.d(layerDrawable.findDrawableByLayerId(16908303), ly.b(context, R.attr.colorControlNormal), hd.a);
                            anx.d(layerDrawable.findDrawableByLayerId(16908301), ly.b(context, R.attr.colorControlActivated), hd.a);
                        } else if (i4 == R.drawable.abc_ratingbar_material || i4 == R.drawable.abc_ratingbar_indicator_material || i4 == R.drawable.abc_ratingbar_small_material) {
                            LayerDrawable layerDrawable2 = (LayerDrawable) i5;
                            anx.d(layerDrawable2.findDrawableByLayerId(16908288), ly.a(context, R.attr.colorControlNormal), hd.a);
                            anx.d(layerDrawable2.findDrawableByLayerId(16908303), ly.b(context, R.attr.colorControlActivated), hd.a);
                            anx.d(layerDrawable2.findDrawableByLayerId(16908301), ly.b(context, R.attr.colorControlActivated), hd.a);
                        }
                    }
                    if (anxVar != null) {
                        Object obj = anxVar.b;
                        PorterDuff.Mode mode2 = hd.a;
                        if (anx.a((int[]) obj, i4)) {
                            i2 = R.attr.colorControlNormal;
                        } else if (anx.a((int[]) anxVar.e, i4)) {
                            i2 = R.attr.colorControlActivated;
                        } else {
                            i2 = 16842801;
                            if (anx.a((int[]) anxVar.f, i4)) {
                                mode2 = PorterDuff.Mode.MULTIPLY;
                            } else if (i4 == R.drawable.abc_list_divider_mtrl_alpha) {
                                i3 = Math.round(40.8f);
                                i2 = 16842800;
                                z2 = true;
                                if (z2) {
                                    Drawable mutate2 = i5.mutate();
                                    mutate2.setColorFilter(hd.b(ly.b(context, i2), mode2));
                                    if (i3 != -1) {
                                        mutate2.setAlpha(i3);
                                    }
                                }
                            } else if (i4 != R.drawable.abc_dialog_material_background) {
                                i2 = 0;
                                i3 = -1;
                                if (z2) {
                                }
                            }
                        }
                        i3 = -1;
                        z2 = true;
                        if (z2) {
                        }
                    }
                    if (z) {
                    }
                }
                if (drawable != null) {
                    ja.b(drawable);
                }
            }
            drawable = i5;
            if (drawable != null) {
            }
        }
        return drawable;
    }

    public final synchronized void f(Context context) {
        px pxVar = (px) this.d.get(context);
        if (pxVar != null) {
            pxVar.e();
        }
    }

    public final synchronized void h(anx anxVar) {
        this.h = anxVar;
    }
}
