package defpackage;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Configuration;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.Shader;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.os.Bundle;
import android.util.ArrayMap;
import android.view.WindowMetrics;
import androidx.window.extensions.core.util.function.Consumer;
import androidx.window.extensions.core.util.function.Function;
import androidx.window.extensions.embedding.ActivityEmbeddingComponent;
import androidx.window.extensions.embedding.ActivityStack;
import androidx.window.extensions.embedding.ActivityStackAttributes;
import androidx.window.extensions.embedding.ActivityStackAttributesCalculatorParams;
import androidx.window.extensions.embedding.ParentContainerInfo;
import androidx.window.extensions.embedding.WindowAttributes;
import androidx.window.extensions.layout.WindowLayoutInfo;
import androidx.work.impl.WorkDatabase;
import com.google.android.as.R;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.Executor;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;
/* compiled from: PG */
/* renamed from: anx  reason: default package */
/* loaded from: classes.dex */
public final class anx {
    public final Object a;
    public final Object b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;

    public anx() {
        this.b = new int[]{R.drawable.abc_textfield_search_default_mtrl_alpha, R.drawable.abc_textfield_default_mtrl_alpha, R.drawable.abc_ab_share_pack_mtrl_alpha};
        this.d = new int[]{R.drawable.abc_ic_commit_search_api_mtrl_alpha, R.drawable.abc_seekbar_tick_mark_material, R.drawable.abc_ic_menu_share_mtrl_alpha, R.drawable.abc_ic_menu_copy_mtrl_am_alpha, R.drawable.abc_ic_menu_cut_mtrl_alpha, R.drawable.abc_ic_menu_selectall_mtrl_alpha, R.drawable.abc_ic_menu_paste_mtrl_am_alpha};
        this.e = new int[]{R.drawable.abc_textfield_activated_mtrl_alpha, R.drawable.abc_textfield_search_activated_mtrl_alpha, R.drawable.abc_cab_background_top_mtrl_alpha, R.drawable.abc_text_cursor_material, R.drawable.abc_text_select_handle_left_mtrl, R.drawable.abc_text_select_handle_middle_mtrl, R.drawable.abc_text_select_handle_right_mtrl};
        this.f = new int[]{R.drawable.abc_popup_background_mtrl_mult, R.drawable.abc_cab_background_internal_bg, R.drawable.abc_menu_hardkey_panel_mtrl_mult};
        this.c = new int[]{R.drawable.abc_tab_indicator_material, R.drawable.abc_textfield_search_material};
        this.a = new int[]{R.drawable.abc_btn_check_material, R.drawable.abc_btn_radio_material, R.drawable.abc_btn_check_material_anim, R.drawable.abc_btn_radio_material_anim};
    }

    public static final boolean a(int[] iArr, int i) {
        for (int i2 : iArr) {
            if (i2 == i) {
                return true;
            }
        }
        return false;
    }

    public static final ColorStateList b(Context context, int i) {
        int b = ly.b(context, R.attr.colorControlHighlight);
        int a = ly.a(context, R.attr.colorButtonNormal);
        int[] iArr = ly.a;
        int[] iArr2 = ly.c;
        int b2 = ul.b(b, i);
        return new ColorStateList(new int[][]{iArr, iArr2, ly.b, ly.e}, new int[]{a, b2, ul.b(b, i), i});
    }

    public static final LayerDrawable c(ln lnVar, Context context, int i) {
        BitmapDrawable bitmapDrawable;
        BitmapDrawable bitmapDrawable2;
        BitmapDrawable bitmapDrawable3;
        int dimensionPixelSize = context.getResources().getDimensionPixelSize(i);
        Drawable c = lnVar.c(context, R.drawable.abc_star_black_48dp);
        Drawable c2 = lnVar.c(context, R.drawable.abc_star_half_black_48dp);
        if ((c instanceof BitmapDrawable) && c.getIntrinsicWidth() == dimensionPixelSize && c.getIntrinsicHeight() == dimensionPixelSize) {
            bitmapDrawable = (BitmapDrawable) c;
            bitmapDrawable2 = new BitmapDrawable(bitmapDrawable.getBitmap());
        } else {
            Bitmap createBitmap = Bitmap.createBitmap(dimensionPixelSize, dimensionPixelSize, Bitmap.Config.ARGB_8888);
            Canvas canvas = new Canvas(createBitmap);
            c.setBounds(0, 0, dimensionPixelSize, dimensionPixelSize);
            c.draw(canvas);
            bitmapDrawable = new BitmapDrawable(createBitmap);
            bitmapDrawable2 = new BitmapDrawable(createBitmap);
        }
        bitmapDrawable2.setTileModeX(Shader.TileMode.REPEAT);
        if ((c2 instanceof BitmapDrawable) && c2.getIntrinsicWidth() == dimensionPixelSize && c2.getIntrinsicHeight() == dimensionPixelSize) {
            bitmapDrawable3 = (BitmapDrawable) c2;
        } else {
            Bitmap createBitmap2 = Bitmap.createBitmap(dimensionPixelSize, dimensionPixelSize, Bitmap.Config.ARGB_8888);
            Canvas canvas2 = new Canvas(createBitmap2);
            c2.setBounds(0, 0, dimensionPixelSize, dimensionPixelSize);
            c2.draw(canvas2);
            bitmapDrawable3 = new BitmapDrawable(createBitmap2);
        }
        LayerDrawable layerDrawable = new LayerDrawable(new Drawable[]{bitmapDrawable, bitmapDrawable3, bitmapDrawable2});
        layerDrawable.setId(0, 16908288);
        layerDrawable.setId(1, 16908303);
        layerDrawable.setId(2, 16908301);
        return layerDrawable;
    }

    public static final void d(Drawable drawable, int i, PorterDuff.Mode mode) {
        Drawable mutate = drawable.mutate();
        if (mode == null) {
            mode = hd.a;
        }
        mutate.setColorFilter(hd.b(i, mode));
    }

    public anx(ActivityEmbeddingComponent activityEmbeddingComponent, amt amtVar) {
        ogo.e(activityEmbeddingComponent, "embeddingExtension");
        this.a = activityEmbeddingComponent;
        this.b = amtVar;
        this.c = new ReentrantLock();
        this.d = new ArrayMap();
        this.e = new ArrayMap();
        this.f = new ArrayMap();
        new ArrayMap();
        new aly().a(8);
        activityEmbeddingComponent.setActivityStackAttributesCalculator(new Function() { // from class: anu
            /* JADX WARN: Type inference failed for: r10v10, types: [java.util.concurrent.locks.Lock, java.lang.Object] */
            /* JADX WARN: Type inference failed for: r10v11, types: [java.util.Map, java.lang.Object] */
            /* JADX WARN: Type inference failed for: r10v7, types: [java.util.Map, java.lang.Object] */
            /* JADX WARN: Type inference failed for: r8v0, types: [java.util.concurrent.locks.Lock, java.lang.Object] */
            @Override // androidx.window.extensions.core.util.function.Function
            public final Object apply(Object obj) {
                Lock lock;
                ParentContainerInfo parentContainerInfo;
                Configuration configuration;
                WindowMetrics windowMetrics;
                WindowMetrics windowMetrics2;
                String activityStackTag;
                Bundle launchOptions;
                ang angVar;
                ant antVar;
                ParentContainerInfo parentContainerInfo2;
                WindowMetrics windowMetrics3;
                ParentContainerInfo parentContainerInfo3;
                Configuration configuration2;
                WindowLayoutInfo windowLayoutInfo;
                Bundle launchOptions2;
                Configuration configuration3;
                Configuration configuration4;
                WindowMetrics windowMetrics4;
                WindowMetrics windowMetrics5;
                WindowLayoutInfo windowLayoutInfo2;
                anf anfVar;
                anf anfVar2;
                Object obj2;
                int i;
                Object obj3;
                int i2;
                int i3;
                int i4;
                ama d;
                ActivityStackAttributes.Builder relativeBounds;
                ActivityStackAttributes.Builder windowAttributes;
                ActivityStackAttributes build;
                ActivityStackAttributesCalculatorParams m6m = ame$$ExternalSyntheticApiModelOutline0.m6m(obj);
                anx anxVar = anx.this;
                ?? r8 = anxVar.c;
                r8.lock();
                try {
                    parentContainerInfo = m6m.getParentContainerInfo();
                    ogo.d(parentContainerInfo, "getParentContainerInfo(...)");
                    configuration = parentContainerInfo.getConfiguration();
                    ogo.d(configuration, "getConfiguration(...)");
                    windowMetrics = parentContainerInfo.getWindowMetrics();
                    ogo.d(windowMetrics, "getWindowMetrics(...)");
                    aoq.a(configuration, windowMetrics);
                    aon aonVar = aoo.a;
                    windowMetrics2 = parentContainerInfo.getWindowMetrics();
                    ogo.d(windowMetrics2, "getWindowMetrics(...)");
                    aom a = aonVar.a(windowMetrics2);
                    activityStackTag = m6m.getActivityStackTag();
                    ogo.d(activityStackTag, "getActivityStackTag(...)");
                    launchOptions = m6m.getLaunchOptions();
                    ogo.d(launchOptions, "getLaunchOptions(...)");
                    ogo.e(launchOptions, "<this>");
                    Bundle bundle = launchOptions.getBundle("androidx.window.embedding.EmbeddingBounds");
                    if (bundle == null) {
                        lock = r8;
                        angVar = null;
                    } else {
                        lock = r8;
                        try {
                            angVar = new ang(new anc(bundle.getInt("androidx.window.embedding.EmbeddingBounds.alignment")), ws.i(bundle, "androidx.window.embedding.EmbeddingBounds.width"), ws.i(bundle, "androidx.window.embedding.EmbeddingBounds.height"));
                        } catch (Throwable th) {
                            th = th;
                            lock.unlock();
                            throw th;
                        }
                    }
                    if (angVar == null) {
                        antVar = null;
                    } else {
                        antVar = new ant(angVar);
                    }
                    aon aonVar2 = aoo.a;
                    parentContainerInfo2 = m6m.getParentContainerInfo();
                    windowMetrics3 = parentContainerInfo2.getWindowMetrics();
                    ogo.d(windowMetrics3, "getWindowMetrics(...)");
                    aonVar2.a(windowMetrics3);
                    parentContainerInfo3 = m6m.getParentContainerInfo();
                    configuration2 = parentContainerInfo3.getConfiguration();
                    ogo.d(configuration2, "getConfiguration(...)");
                    windowLayoutInfo = parentContainerInfo.getWindowLayoutInfo();
                    ogo.d(windowLayoutInfo, "getWindowLayoutInfo(...)");
                    xf.m(a, windowLayoutInfo);
                    ogo.e(activityStackTag, "tag");
                    ogo.e(configuration2, "configuration");
                    ogo.e(activityStackTag, "overlayTag");
                    ant antVar2 = (ant) anxVar.d.get(activityStackTag);
                    if (antVar2 == null) {
                        if (antVar == null) {
                            throw new IllegalArgumentException("Can't retrieve overlay attributes from launch options");
                        }
                    } else {
                        antVar = antVar2;
                    }
                    ?? r10 = anxVar.c;
                    r10.lock();
                    r10.unlock();
                    anxVar.e.put(activityStackTag, antVar);
                    launchOptions2 = m6m.getLaunchOptions();
                    ogo.d(launchOptions2, "getLaunchOptions(...)");
                    ang angVar2 = antVar.a;
                    ogo.e(launchOptions2, "<this>");
                    ogo.e(angVar2, "embeddingBounds");
                    launchOptions2.putInt("androidx.window.embedding.ActivityStackAlignment", angVar2.b.e);
                    ActivityStackAttributes.Builder builder = new ActivityStackAttributes.Builder();
                    ang angVar3 = antVar.a;
                    Object obj4 = anxVar.b;
                    ogo.e(parentContainerInfo, "parentContainerInfo");
                    configuration3 = parentContainerInfo.getConfiguration();
                    ogo.d(configuration3, "getConfiguration(...)");
                    configuration4 = parentContainerInfo.getConfiguration();
                    ogo.d(configuration4, "getConfiguration(...)");
                    windowMetrics4 = parentContainerInfo.getWindowMetrics();
                    ogo.d(windowMetrics4, "getWindowMetrics(...)");
                    float a2 = aoq.a(configuration4, windowMetrics4);
                    aon aonVar3 = aoo.a;
                    windowMetrics5 = parentContainerInfo.getWindowMetrics();
                    ogo.d(windowMetrics5, "getWindowMetrics(...)");
                    aom a3 = aonVar3.a(windowMetrics5);
                    ama amaVar = new ama(a3.a());
                    windowLayoutInfo2 = parentContainerInfo.getWindowLayoutInfo();
                    ogo.d(windowLayoutInfo2, "getWindowLayoutInfo(...)");
                    any anyVar = new any(amaVar, xf.m(a3, windowLayoutInfo2), configuration3, a2);
                    ogo.e(angVar3, "embeddingBounds");
                    ama amaVar2 = anyVar.a;
                    aol aolVar = anyVar.b;
                    ogo.e(angVar3, "embeddingBounds");
                    int i5 = 2;
                    if (ogo.i(angVar3.c, anf.b) && ogo.i(angVar3.d, anf.b)) {
                        d = ama.a;
                    } else {
                        if (angVar3.b(aolVar)) {
                            anfVar = new ane(0.5f);
                        } else {
                            anfVar = angVar3.c;
                        }
                        if (angVar3.a(aolVar)) {
                            anfVar2 = new ane(0.5f);
                        } else {
                            anfVar2 = angVar3.d;
                        }
                        ang angVar4 = new ang(angVar3.b, anfVar, anfVar2);
                        int b = amaVar2.b();
                        if (angVar4.b(aolVar)) {
                            obj2 = new ane(0.5f);
                        } else {
                            obj2 = angVar4.c;
                        }
                        if (obj2 instanceof ane) {
                            i = ((ane) obj2).a(b);
                        } else if (obj2 instanceof and) {
                            i = Math.min(b, ((and) obj2).a);
                        } else if (ogo.i(obj2, anf.c)) {
                            aok c = ang.c(aolVar);
                            ogo.b(c);
                            Rect a4 = c.a();
                            anc ancVar = angVar4.b;
                            if (ogo.i(ancVar, anc.a)) {
                                i = a4.left - amaVar2.b;
                            } else if (ogo.i(ancVar, anc.c)) {
                                i = amaVar2.d - a4.right;
                            } else {
                                throw new IllegalStateException("Unhandled condition to get height in pixel! embeddingBounds=" + angVar4 + " taskBounds=" + amaVar2 + " windowLayoutInfo=" + aolVar);
                            }
                        } else {
                            anf anfVar3 = angVar4.c;
                            Objects.toString(anfVar3);
                            throw new IllegalArgumentException("Unhandled width dimension=".concat(String.valueOf(anfVar3)));
                        }
                        int a5 = amaVar2.a();
                        if (angVar4.a(aolVar)) {
                            obj3 = new ane(0.5f);
                        } else {
                            obj3 = angVar4.d;
                        }
                        if (obj3 instanceof ane) {
                            i4 = ((ane) obj3).a(a5);
                        } else if (obj3 instanceof and) {
                            i4 = Math.min(a5, ((and) obj3).a);
                        } else if (ogo.i(obj3, anf.c)) {
                            aok c2 = ang.c(aolVar);
                            ogo.b(c2);
                            Rect a6 = c2.a();
                            anc ancVar2 = angVar4.b;
                            if (ogo.i(ancVar2, anc.b)) {
                                i2 = a6.top;
                                i3 = amaVar2.c;
                            } else if (ogo.i(ancVar2, anc.d)) {
                                i2 = amaVar2.e;
                                i3 = a6.bottom;
                            } else {
                                throw new IllegalStateException("Unhandled condition to get height in pixel! embeddingBounds=" + angVar4 + " taskBounds=" + amaVar2 + " windowLayoutInfo=" + aolVar);
                            }
                            i4 = i2 - i3;
                        } else {
                            anf anfVar4 = angVar4.c;
                            Objects.toString(anfVar4);
                            throw new IllegalArgumentException("Unhandled width dimension=".concat(String.valueOf(anfVar4)));
                        }
                        int b2 = amaVar2.b();
                        int a7 = amaVar2.a();
                        if (i == b2 && i4 == a7) {
                            d = ama.a;
                        } else {
                            ama amaVar3 = new ama(0, 0, i, i4);
                            anc ancVar3 = angVar3.b;
                            if (ogo.i(ancVar3, anc.b)) {
                                d = ann.d(amaVar3, (b2 - i) / 2, 0);
                            } else if (ogo.i(ancVar3, anc.a)) {
                                d = ann.d(amaVar3, 0, (a7 - i4) / 2);
                            } else if (ogo.i(ancVar3, anc.d)) {
                                d = ann.d(amaVar3, (b2 - i) / 2, a7 - i4);
                            } else if (ogo.i(ancVar3, anc.c)) {
                                d = ann.d(amaVar3, b2 - i, (a7 - i4) / 2);
                            } else {
                                anc ancVar4 = angVar3.b;
                                Objects.toString(ancVar4);
                                throw new IllegalArgumentException("Unknown alignment: ".concat(String.valueOf(ancVar4)));
                            }
                        }
                    }
                    relativeBounds = builder.setRelativeBounds(d.c());
                    Object obj5 = anxVar.b;
                    new aly().a(5);
                    if (true == ogo.i(null, ano.a)) {
                        i5 = 1;
                    }
                    windowAttributes = relativeBounds.setWindowAttributes(new WindowAttributes(i5));
                    build = windowAttributes.build();
                    ogo.d(build, "build(...)");
                    lock.unlock();
                    return build;
                } catch (Throwable th2) {
                    th = th2;
                    lock = r8;
                }
            }
        });
        activityEmbeddingComponent.registerActivityStackCallback(new Executor() { // from class: anv
            @Override // java.util.concurrent.Executor
            public final void execute(Runnable runnable) {
                runnable.run();
            }
        }, new Consumer() { // from class: anw
            /* JADX WARN: Type inference failed for: r1v0, types: [java.util.concurrent.locks.Lock, java.lang.Object] */
            /* JADX WARN: Type inference failed for: r3v2, types: [java.util.Map, java.lang.Object] */
            /* JADX WARN: Type inference failed for: r4v2, types: [java.util.Map, java.lang.Object] */
            /* JADX WARN: Type inference failed for: r4v6, types: [java.lang.Object, androidx.window.extensions.embedding.ActivityEmbeddingComponent] */
            @Override // androidx.window.extensions.core.util.function.Consumer
            public final void accept(Object obj) {
                ActivityStack.Token activityStackToken;
                String tag;
                String tag2;
                anx anxVar = anx.this;
                List list = (List) obj;
                ?? r1 = anxVar.c;
                r1.lock();
                try {
                    Set<String> keySet = ((ArrayMap) anxVar.f).keySet();
                    ogo.d(keySet, "<get-keys>(...)");
                    ((ArrayMap) anxVar.f).clear();
                    ?? r3 = anxVar.f;
                    ogo.b(list);
                    ArrayList arrayList = new ArrayList();
                    for (Object obj2 : list) {
                        tag2 = ame$$ExternalSyntheticApiModelOutline0.m5m(obj2).getTag();
                        if (tag2 != null) {
                            arrayList.add(obj2);
                        }
                    }
                    List<Object> as = obr.as(arrayList);
                    ArrayList arrayList2 = new ArrayList(obr.aC(as));
                    for (Object obj3 : as) {
                        ActivityStack m5m = ame$$ExternalSyntheticApiModelOutline0.m5m(obj3);
                        tag = m5m.getTag();
                        ogo.b(tag);
                        arrayList2.add(new ocb(tag, m5m));
                    }
                    obr.I(r3, arrayList2);
                    if (!keySet.isEmpty()) {
                        ArrayList arrayList3 = new ArrayList();
                        Set keySet2 = ((ArrayMap) anxVar.f).keySet();
                        ogo.d(keySet2, "<get-keys>(...)");
                        for (String str : keySet) {
                            if (!keySet2.contains(str)) {
                                activityStackToken = anxVar.a.getActivityStackToken(str);
                                if (activityStackToken == null) {
                                    arrayList3.add(str);
                                }
                            }
                        }
                        int size = arrayList3.size();
                        for (int i = 0; i < size; i++) {
                            String str2 = (String) arrayList3.get(i);
                            anxVar.d.remove(str2);
                            ((ArrayMap) anxVar.e).remove(str2);
                        }
                    }
                } finally {
                    r1.unlock();
                }
            }
        });
    }

    public anx(Context context, aot aotVar, anm anmVar, WorkDatabase workDatabase, awp awpVar, List list) {
        ogo.e(context, "context");
        ogo.e(workDatabase, "workDatabase");
        this.a = aotVar;
        this.e = anmVar;
        this.c = workDatabase;
        this.f = awpVar;
        this.d = list;
        Context applicationContext = context.getApplicationContext();
        ogo.d(applicationContext, "context.applicationContext");
        this.b = applicationContext;
        new abo(null);
    }
}
