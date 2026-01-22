.class final Ldjd;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Lky;


# instance fields
.field final synthetic a:Ldjf;


# direct methods
.method public constructor <init>(Ldjf;)V
    .locals 0

    .line 1
    iput-object p1, p0, Ldjd;->a:Ldjf;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
    .line 7
    .line 8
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


# virtual methods
.method public final d(Landroid/support/v7/widget/RecyclerView;Landroid/view/MotionEvent;)V
    .locals 2

    .line 1
    iget-object p0, p0, Ldjd;->a:Ldjf;

    .line 2
    .line 3
    iget-object p0, p0, Ldit;->q:Ldkp;

    .line 4
    .line 5
    if-nez p0, :cond_0

    .line 6
    .line 7
    sget-object p0, Ldit;->a:Llph;

    .line 8
    .line 9
    invoke-virtual {p0}, Llns;->e()Lloq;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    check-cast p0, Llpe;

    .line 14
    .line 15
    const-string p1, "handleTouchEvent"

    .line 16
    .line 17
    const/16 p2, 0x25f

    .line 18
    .line 19
    const-string v0, "com/google/android/apps/miphone/aiai/captions/ui/impl/AbstractCaptionOverlayLifecycleOwner"

    .line 20
    .line 21
    const-string v1, "AbstractCaptionOverlayLifecycleOwner.java"

    .line 22
    .line 23
    invoke-interface {p0, v0, p1, p2, v1}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 24
    .line 25
    .line 26
    move-result-object p0

    .line 27
    check-cast p0, Llpe;

    .line 28
    .line 29
    const-string p1, "handleTouchEvent(): gesture listener is null, ignoring touch"

    .line 30
    .line 31
    invoke-interface {p0, p1}, Llpe;->s(Ljava/lang/String;)V

    .line 32
    .line 33
    .line 34
    return-void

    .line 35
    :cond_0
    invoke-virtual {p0, p1, p2}, Ldkp;->onTouch(Landroid/view/View;Landroid/view/MotionEvent;)Z

    .line 36
    .line 37
    .line 38
    return-void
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

.method public final k(Landroid/view/MotionEvent;)Z
    .locals 0

    .line 1
    const/4 p0, 0x1

    .line 2
    return p0
    .line 3
    .line 4
    .line 5
    .line 6
    .line 7
    .line 8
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

.method public final l()V
    .locals 0

    .line 1
    return-void
    .line 2
    .line 3
    .line 4
    .line 5
    .line 6
    .line 7
    .line 8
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
.end method
