package defpackage;

import android.os.Binder;
import android.os.IBinder;
import android.util.Log;
import androidx.window.extensions.embedding.ActivityStack;
import androidx.window.extensions.embedding.AnimationBackground;
import androidx.window.extensions.embedding.AnimationParams;
import androidx.window.extensions.embedding.DividerAttributes;
import androidx.window.extensions.embedding.SplitAttributes;
import androidx.window.extensions.embedding.SplitInfo;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
/* compiled from: PG */
/* renamed from: amt  reason: default package */
/* loaded from: classes.dex */
public final class amt {
    private static final String a;
    private final pac c = new pac(this, null);
    private final pac b = new pac(this, null);

    static {
        int i = ogx.a;
        a = new ogj(amt.class).c();
        new Binder();
    }

    public static final amk b(ActivityStack activityStack) {
        List activities;
        boolean isEmpty;
        ActivityStack.Token activityStackToken;
        ogo.e(activityStack, "activityStack");
        int d = d();
        if (d > 0 && d < 5) {
            return ws.f(activityStack);
        }
        activities = activityStack.getActivities();
        ogo.d(activities, "getActivities(...)");
        isEmpty = activityStack.isEmpty();
        activityStackToken = activityStack.getActivityStackToken();
        return new amk(activities, isEmpty, activityStackToken);
    }

    /* JADX WARN: Code restructure failed: missing block: B:52:0x0152, code lost:
        if (r8 != false) goto L40;
     */
    /* JADX WARN: Removed duplicated region for block: B:51:0x014e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final aof c(SplitAttributes splitAttributes) {
        SplitAttributes.SplitType splitType;
        float ratio;
        aoe n;
        int layoutDirection;
        aoc aocVar;
        DividerAttributes dividerAttributes;
        int dividerType;
        int widthDp;
        int dividerColor;
        Object a2;
        int widthDp2;
        int dividerColor2;
        float primaryMinRatio;
        amo amnVar;
        float primaryMinRatio2;
        float primaryMaxRatio;
        boolean isDraggingToFullscreenAllowed;
        float primaryMaxRatio2;
        int widthDp3;
        int dividerColor3;
        AnimationParams animationParams;
        AnimationBackground animationBackground;
        AnimationParams animationParams2;
        int openAnimationResId;
        AnimationParams animationParams3;
        int closeAnimationResId;
        AnimationParams animationParams4;
        int changeAnimationResId;
        AnimationBackground animationBackground2;
        ogo.e(splitAttributes, "splitAttributes");
        bps bpsVar = new bps(null);
        splitType = splitAttributes.getSplitType();
        ogo.d(splitType, "getSplitType(...)");
        if (ame$$ExternalSyntheticApiModelOutline0.m$2(splitType)) {
            n = aoe.c;
        } else if (ame$$ExternalSyntheticApiModelOutline0.m$3(splitType)) {
            n = aoe.a;
        } else if (ame$$ExternalSyntheticApiModelOutline0.m25m((Object) splitType)) {
            aoe aoeVar = aoe.a;
            ratio = ame$$ExternalSyntheticApiModelOutline0.m13m((Object) splitType).getRatio();
            n = xf.n(ratio);
        } else {
            Objects.toString(splitType);
            throw new IllegalArgumentException("Unknown split type: ".concat(String.valueOf(splitType)));
        }
        bpsVar.f(n);
        layoutDirection = splitAttributes.getLayoutDirection();
        boolean z = true;
        if (layoutDirection != 0) {
            if (layoutDirection != 1) {
                if (layoutDirection != 3) {
                    if (layoutDirection != 4) {
                        if (layoutDirection == 5) {
                            aocVar = aoc.e;
                        } else {
                            throw new IllegalArgumentException(a.ak(layoutDirection, "Unknown layout direction: "));
                        }
                    } else {
                        aocVar = aoc.d;
                    }
                } else {
                    aocVar = aoc.a;
                }
            } else {
                aocVar = aoc.c;
            }
        } else {
            aocVar = aoc.b;
        }
        bpsVar.a = aocVar;
        int d = d();
        if (d >= 5 && d < 7) {
            amw amwVar = amw.a;
            amx amxVar = amx.a;
            animationBackground2 = splitAttributes.getAnimationBackground();
            ogo.d(animationBackground2, "getAnimationBackground(...)");
            bpsVar.b = ann.e(e(animationBackground2), amxVar, amxVar, amxVar);
        }
        if (d() >= 7) {
            amw amwVar2 = amw.a;
            animationParams = splitAttributes.getAnimationParams();
            animationBackground = animationParams.getAnimationBackground();
            ogo.d(animationBackground, "getAnimationBackground(...)");
            amw e = e(animationBackground);
            animationParams2 = splitAttributes.getAnimationParams();
            openAnimationResId = animationParams2.getOpenAnimationResId();
            amx f = f(openAnimationResId);
            animationParams3 = splitAttributes.getAnimationParams();
            closeAnimationResId = animationParams3.getCloseAnimationResId();
            amx f2 = f(closeAnimationResId);
            animationParams4 = splitAttributes.getAnimationParams();
            changeAnimationResId = animationParams4.getChangeAnimationResId();
            bpsVar.b = ann.e(e, f, f2, f(changeAnimationResId));
        }
        if (d() >= 6) {
            dividerAttributes = splitAttributes.getDividerAttributes();
            new aly().a(6);
            if (dividerAttributes != null) {
                dividerType = dividerAttributes.getDividerType();
                if (dividerType != 1) {
                    if (dividerType != 2) {
                        Log.w(a, a.al(dividerAttributes, "Unknown divider type ", ".dividerType, default to fixed divider type"));
                        amq amqVar = new amq();
                        widthDp3 = dividerAttributes.getWidthDp();
                        amqVar.c(widthDp3);
                        dividerColor3 = dividerAttributes.getDividerColor();
                        amqVar.b(dividerColor3);
                        a2 = amqVar.a();
                    } else {
                        amo amoVar = amo.a;
                        widthDp2 = dividerAttributes.getWidthDp();
                        ams amsVar = ams.a;
                        ws.h(widthDp2);
                        dividerColor2 = dividerAttributes.getDividerColor();
                        ws.g(dividerColor2);
                        primaryMinRatio = dividerAttributes.getPrimaryMinRatio();
                        if (primaryMinRatio == -1.0f) {
                            primaryMaxRatio2 = dividerAttributes.getPrimaryMaxRatio();
                            if (primaryMaxRatio2 == -1.0f) {
                                amnVar = amo.a;
                                if (d() >= 7) {
                                    isDraggingToFullscreenAllowed = dividerAttributes.isDraggingToFullscreenAllowed();
                                }
                                z = false;
                                a2 = new amp(widthDp2, dividerColor2, amnVar, z);
                            }
                        }
                        primaryMinRatio2 = dividerAttributes.getPrimaryMinRatio();
                        primaryMaxRatio = dividerAttributes.getPrimaryMaxRatio();
                        amnVar = new amn(primaryMinRatio2, primaryMaxRatio);
                        if (d() >= 7) {
                        }
                        z = false;
                        a2 = new amp(widthDp2, dividerColor2, amnVar, z);
                    }
                } else {
                    amq amqVar2 = new amq();
                    widthDp = dividerAttributes.getWidthDp();
                    amqVar2.c(widthDp);
                    dividerColor = dividerAttributes.getDividerColor();
                    amqVar2.b(dividerColor);
                    a2 = amqVar2.a();
                }
            } else {
                a2 = ams.a;
            }
            bpsVar.c = a2;
        }
        return bpsVar.e();
    }

    private static final int d() {
        return new aly().a;
    }

    private static final amw e(AnimationBackground animationBackground) {
        int color;
        new aly().a(5);
        if (ame$$ExternalSyntheticApiModelOutline0.m$1(animationBackground)) {
            amw amwVar = amw.a;
            color = ame$$ExternalSyntheticApiModelOutline0.m7m((Object) animationBackground).getColor();
            return new amu(color);
        }
        return amw.a;
    }

    private static final amx f(int i) {
        new aly().a(7);
        if (i == 0) {
            return amx.b;
        }
        return amx.a;
    }

    public final void a(List list) {
        aog aogVar;
        ActivityStack primaryActivityStack;
        ActivityStack secondaryActivityStack;
        SplitAttributes splitAttributes;
        SplitInfo.Token splitInfoToken;
        aog aogVar2;
        ActivityStack primaryActivityStack2;
        ActivityStack secondaryActivityStack2;
        SplitAttributes splitAttributes2;
        IBinder token;
        ActivityStack primaryActivityStack3;
        ActivityStack secondaryActivityStack3;
        SplitAttributes splitAttributes3;
        ActivityStack primaryActivityStack4;
        ActivityStack secondaryActivityStack4;
        float splitRatio;
        aoe n;
        ogo.e(list, "splitInfoList");
        ArrayList arrayList = new ArrayList(obr.aC(list));
        for (Object obj : list) {
            SplitInfo m17m = ame$$ExternalSyntheticApiModelOutline0.m17m(obj);
            int d = d();
            if (d == 1) {
                ogo.e(m17m, "splitInfo");
                primaryActivityStack4 = m17m.getPrimaryActivityStack();
                ogo.d(primaryActivityStack4, "getPrimaryActivityStack(...)");
                amk f = ws.f(primaryActivityStack4);
                secondaryActivityStack4 = m17m.getSecondaryActivityStack();
                ogo.d(secondaryActivityStack4, "getSecondaryActivityStack(...)");
                amk f2 = ws.f(secondaryActivityStack4);
                ogo.e(m17m, "splitInfo");
                bps bpsVar = new bps(null);
                aoe aoeVar = aoe.a;
                splitRatio = m17m.getSplitRatio();
                if (splitRatio == aoe.a.d) {
                    n = aoe.a;
                } else {
                    n = xf.n(splitRatio);
                }
                bpsVar.f(n);
                bpsVar.a = aoc.a;
                aogVar = new aog(f, f2, bpsVar.e());
            } else {
                if (d == 2) {
                    pac pacVar = this.c;
                    ogo.e(m17m, "splitInfo");
                    Object obj2 = pacVar.a;
                    primaryActivityStack3 = m17m.getPrimaryActivityStack();
                    ogo.d(primaryActivityStack3, "getPrimaryActivityStack(...)");
                    amk f3 = ws.f(primaryActivityStack3);
                    Object obj3 = pacVar.a;
                    secondaryActivityStack3 = m17m.getSecondaryActivityStack();
                    ogo.d(secondaryActivityStack3, "getSecondaryActivityStack(...)");
                    amk f4 = ws.f(secondaryActivityStack3);
                    Object obj4 = pacVar.a;
                    splitAttributes3 = m17m.getSplitAttributes();
                    ogo.d(splitAttributes3, "getSplitAttributes(...)");
                    aogVar2 = new aog(f3, f4, c(splitAttributes3));
                } else if (d < 3 || d >= 5) {
                    primaryActivityStack = m17m.getPrimaryActivityStack();
                    ogo.d(primaryActivityStack, "getPrimaryActivityStack(...)");
                    amk b = b(primaryActivityStack);
                    secondaryActivityStack = m17m.getSecondaryActivityStack();
                    ogo.d(secondaryActivityStack, "getSecondaryActivityStack(...)");
                    amk b2 = b(secondaryActivityStack);
                    splitAttributes = m17m.getSplitAttributes();
                    ogo.d(splitAttributes, "getSplitAttributes(...)");
                    aof c = c(splitAttributes);
                    splitInfoToken = m17m.getSplitInfoToken();
                    ogo.d(splitInfoToken, "getSplitInfoToken(...)");
                    ogo.e(splitInfoToken, "token");
                    aogVar = new aog(b, b2, c, null, splitInfoToken);
                } else {
                    pac pacVar2 = this.b;
                    ogo.e(m17m, "splitInfo");
                    Object obj5 = pacVar2.a;
                    primaryActivityStack2 = m17m.getPrimaryActivityStack();
                    ogo.d(primaryActivityStack2, "getPrimaryActivityStack(...)");
                    amk f5 = ws.f(primaryActivityStack2);
                    Object obj6 = pacVar2.a;
                    secondaryActivityStack2 = m17m.getSecondaryActivityStack();
                    ogo.d(secondaryActivityStack2, "getSecondaryActivityStack(...)");
                    amk f6 = ws.f(secondaryActivityStack2);
                    Object obj7 = pacVar2.a;
                    splitAttributes2 = m17m.getSplitAttributes();
                    ogo.d(splitAttributes2, "getSplitAttributes(...)");
                    aof c2 = c(splitAttributes2);
                    token = m17m.getToken();
                    ogo.d(token, "getToken(...)");
                    aogVar2 = new aog(f5, f6, c2, token);
                }
                aogVar = aogVar2;
            }
            arrayList.add(aogVar);
        }
    }
}
