.class Landroidx/browser/customtabs/j$a;
.super Lb/c$a;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/browser/customtabs/j;->c(Landroidx/browser/customtabs/k;)Lb/c$a;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field private final f:Landroid/os/Handler;

.field final synthetic g:Landroidx/browser/customtabs/k;

.field final synthetic h:Landroidx/browser/customtabs/j;


# direct methods
.method constructor <init>(Landroidx/browser/customtabs/j;Landroidx/browser/customtabs/k;)V
    .locals 0

    iput-object p1, p0, Landroidx/browser/customtabs/j$a;->h:Landroidx/browser/customtabs/j;

    iput-object p2, p0, Landroidx/browser/customtabs/j$a;->g:Landroidx/browser/customtabs/k;

    invoke-direct {p0}, Lb/c$a;-><init>()V

    new-instance p1, Landroid/os/Handler;

    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    move-result-object p2

    invoke-direct {p1, p2}, Landroid/os/Handler;-><init>(Landroid/os/Looper;)V

    iput-object p1, p0, Landroidx/browser/customtabs/j$a;->f:Landroid/os/Handler;

    return-void
.end method

.method private static synthetic G1(Landroidx/browser/customtabs/k;ILandroid/os/Bundle;)V
    .locals 0

    invoke-interface {p0, p1, p2}, Landroidx/browser/customtabs/k;->onGreatestScrollPercentageIncreased(ILandroid/os/Bundle;)V

    return-void
.end method

.method private static synthetic H1(Landroidx/browser/customtabs/k;ZLandroid/os/Bundle;)V
    .locals 0

    invoke-interface {p0, p1, p2}, Landroidx/browser/customtabs/k;->onSessionEnded(ZLandroid/os/Bundle;)V

    return-void
.end method

.method private static synthetic I1(Landroidx/browser/customtabs/k;ZLandroid/os/Bundle;)V
    .locals 0

    invoke-interface {p0, p1, p2}, Landroidx/browser/customtabs/k;->onVerticalScrollEvent(ZLandroid/os/Bundle;)V

    return-void
.end method

.method public static synthetic g(Landroidx/browser/customtabs/k;ILandroid/os/Bundle;)V
    .locals 0

    invoke-static {p0, p1, p2}, Landroidx/browser/customtabs/j$a;->G1(Landroidx/browser/customtabs/k;ILandroid/os/Bundle;)V

    return-void
.end method

.method public static synthetic j(Landroidx/browser/customtabs/k;ZLandroid/os/Bundle;)V
    .locals 0

    invoke-static {p0, p1, p2}, Landroidx/browser/customtabs/j$a;->H1(Landroidx/browser/customtabs/k;ZLandroid/os/Bundle;)V

    return-void
.end method

.method public static synthetic l(Landroidx/browser/customtabs/k;ZLandroid/os/Bundle;)V
    .locals 0

    invoke-static {p0, p1, p2}, Landroidx/browser/customtabs/j$a;->I1(Landroidx/browser/customtabs/k;ZLandroid/os/Bundle;)V

    return-void
.end method


# virtual methods
.method public onGreatestScrollPercentageIncreased(ILandroid/os/Bundle;)V
    .locals 3

    iget-object v0, p0, Landroidx/browser/customtabs/j$a;->f:Landroid/os/Handler;

    iget-object v1, p0, Landroidx/browser/customtabs/j$a;->g:Landroidx/browser/customtabs/k;

    new-instance v2, Landroidx/browser/customtabs/i;

    invoke-direct {v2, v1, p1, p2}, Landroidx/browser/customtabs/i;-><init>(Landroidx/browser/customtabs/k;ILandroid/os/Bundle;)V

    invoke-virtual {v0, v2}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    return-void
.end method

.method public onSessionEnded(ZLandroid/os/Bundle;)V
    .locals 3

    iget-object v0, p0, Landroidx/browser/customtabs/j$a;->f:Landroid/os/Handler;

    iget-object v1, p0, Landroidx/browser/customtabs/j$a;->g:Landroidx/browser/customtabs/k;

    new-instance v2, Landroidx/browser/customtabs/h;

    invoke-direct {v2, v1, p1, p2}, Landroidx/browser/customtabs/h;-><init>(Landroidx/browser/customtabs/k;ZLandroid/os/Bundle;)V

    invoke-virtual {v0, v2}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    return-void
.end method

.method public onVerticalScrollEvent(ZLandroid/os/Bundle;)V
    .locals 3

    iget-object v0, p0, Landroidx/browser/customtabs/j$a;->f:Landroid/os/Handler;

    iget-object v1, p0, Landroidx/browser/customtabs/j$a;->g:Landroidx/browser/customtabs/k;

    new-instance v2, Landroidx/browser/customtabs/g;

    invoke-direct {v2, v1, p1, p2}, Landroidx/browser/customtabs/g;-><init>(Landroidx/browser/customtabs/k;ZLandroid/os/Bundle;)V

    invoke-virtual {v0, v2}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    return-void
.end method
