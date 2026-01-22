.class final Lcci;
.super Landroid/view/accessibility/CaptioningManager$CaptioningChangeListener;
.source "PG"


# instance fields
.field final synthetic a:Landroid/view/accessibility/CaptioningManager;

.field final synthetic b:Lcom/google/android/apps/miphone/aiai/captions/CaptionsForegroundService;


# direct methods
.method public constructor <init>(Lcom/google/android/apps/miphone/aiai/captions/CaptionsForegroundService;Landroid/view/accessibility/CaptioningManager;)V
    .locals 0

    .line 1
    iput-object p2, p0, Lcci;->a:Landroid/view/accessibility/CaptioningManager;

    .line 2
    .line 3
    iput-object p1, p0, Lcci;->b:Lcom/google/android/apps/miphone/aiai/captions/CaptionsForegroundService;

    .line 4
    .line 5
    invoke-direct {p0}, Landroid/view/accessibility/CaptioningManager$CaptioningChangeListener;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
    .line 9
    .line 10
    .line 11
    .line 12
    .line 13
    .line 14
    .line 15
    .line 16
    .line 17
    .line 18
    .line 19
    .line 20
    .line 21
    .line 22
    .line 23
    .line 24
    .line 25
    .line 26
    .line 27
    .line 28
    .line 29
    .line 30
    .line 31
    .line 32
    .line 33
    .line 34
    .line 35
    .line 36
    .line 37
    .line 38
    .line 39
    .line 40
    .line 41
    .line 42
    .line 43
    .line 44
    .line 45
    .line 46
    .line 47
    .line 48
    .line 49
    .line 50
.end method


# virtual methods
.method public final onEnabledChanged(Z)V
    .locals 0

    .line 1
    sget p1, Lus;->a:I

    .line 2
    .line 3
    iget-object p1, p0, Lcci;->b:Lcom/google/android/apps/miphone/aiai/captions/CaptionsForegroundService;

    .line 4
    .line 5
    iget-object p0, p0, Lcci;->a:Landroid/view/accessibility/CaptioningManager;

    .line 6
    .line 7
    invoke-virtual {p1, p0}, Lcom/google/android/apps/miphone/aiai/captions/CaptionsForegroundService;->e(Landroid/view/accessibility/CaptioningManager;)V

    .line 8
    .line 9
    .line 10
    return-void
    .line 11
    .line 12
    .line 13
    .line 14
    .line 15
    .line 16
    .line 17
    .line 18
    .line 19
    .line 20
    .line 21
    .line 22
    .line 23
    .line 24
    .line 25
.end method

.method public final onFontScaleChanged(F)V
    .locals 0

    .line 1
    iget-object p0, p0, Lcci;->b:Lcom/google/android/apps/miphone/aiai/captions/CaptionsForegroundService;

    .line 2
    .line 3
    iget-object p0, p0, Lcom/google/android/apps/miphone/aiai/captions/CaptionsForegroundService;->c:Ldhw;

    .line 4
    .line 5
    invoke-static {p1}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    invoke-interface {p0, p1}, Ldhw;->e(Ljava/lang/Float;)V

    .line 10
    .line 11
    .line 12
    return-void
    .line 13
    .line 14
    .line 15
    .line 16
    .line 17
    .line 18
    .line 19
    .line 20
    .line 21
    .line 22
    .line 23
    .line 24
    .line 25
.end method

.method public final onUserStyleChanged(Landroid/view/accessibility/CaptioningManager$CaptionStyle;)V
    .locals 0

    .line 1
    iget-object p0, p0, Lcci;->b:Lcom/google/android/apps/miphone/aiai/captions/CaptionsForegroundService;

    .line 2
    .line 3
    iget-object p0, p0, Lcom/google/android/apps/miphone/aiai/captions/CaptionsForegroundService;->c:Ldhw;

    .line 4
    .line 5
    invoke-interface {p0, p1}, Ldhw;->b(Landroid/view/accessibility/CaptioningManager$CaptionStyle;)V

    .line 6
    .line 7
    .line 8
    return-void
    .line 9
    .line 10
    .line 11
    .line 12
    .line 13
    .line 14
    .line 15
    .line 16
    .line 17
    .line 18
    .line 19
    .line 20
    .line 21
    .line 22
    .line 23
    .line 24
    .line 25
.end method
