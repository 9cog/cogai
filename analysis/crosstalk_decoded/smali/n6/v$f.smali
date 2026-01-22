.class final Ln6/v$f;
.super Lkotlin/jvm/internal/l;
.source "SourceFile"

# interfaces
.implements Ly7/l;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Ln6/v;->h(Lf7/j;Lf7/k$d;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/l;",
        "Ly7/l<",
        "Lo6/c;",
        "Lo7/r;",
        ">;"
    }
.end annotation


# instance fields
.field final synthetic e:Lf7/k$d;


# direct methods
.method constructor <init>(Lf7/k$d;)V
    .locals 0

    iput-object p1, p0, Ln6/v$f;->e:Lf7/k$d;

    const/4 p1, 0x1

    invoke-direct {p0, p1}, Lkotlin/jvm/internal/l;-><init>(I)V

    return-void
.end method

.method public static synthetic a(Lf7/k$d;Lo6/c;)V
    .locals 0

    invoke-static {p0, p1}, Ln6/v$f;->e(Lf7/k$d;Lo6/c;)V

    return-void
.end method

.method private static final e(Lf7/k$d;Lo6/c;)V
    .locals 6

    const-string v0, "$result"

    invoke-static {p0, v0}, Lkotlin/jvm/internal/k;->e(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "$it"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/k;->e(Ljava/lang/Object;Ljava/lang/String;)V

    const/4 v0, 0x4

    new-array v0, v0, [Lo7/j;

    invoke-virtual {p1}, Lo6/c;->c()J

    move-result-wide v1

    invoke-static {v1, v2}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v1

    const-string v2, "textureId"

    invoke-static {v2, v1}, Lo7/o;->a(Ljava/lang/Object;Ljava/lang/Object;)Lo7/j;

    move-result-object v1

    const/4 v2, 0x0

    aput-object v1, v0, v2

    const/4 v1, 0x2

    new-array v3, v1, [Lo7/j;

    invoke-virtual {p1}, Lo6/c;->e()D

    move-result-wide v4

    invoke-static {v4, v5}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    move-result-object v4

    const-string v5, "width"

    invoke-static {v5, v4}, Lo7/o;->a(Ljava/lang/Object;Ljava/lang/Object;)Lo7/j;

    move-result-object v4

    aput-object v4, v3, v2

    invoke-virtual {p1}, Lo6/c;->b()D

    move-result-wide v4

    invoke-static {v4, v5}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    move-result-object v2

    const-string v4, "height"

    invoke-static {v4, v2}, Lo7/o;->a(Ljava/lang/Object;Ljava/lang/Object;)Lo7/j;

    move-result-object v2

    const/4 v4, 0x1

    aput-object v2, v3, v4

    invoke-static {v3}, Lp7/b0;->f([Lo7/j;)Ljava/util/Map;

    move-result-object v2

    const-string v3, "size"

    invoke-static {v3, v2}, Lo7/o;->a(Ljava/lang/Object;Ljava/lang/Object;)Lo7/j;

    move-result-object v2

    aput-object v2, v0, v4

    invoke-virtual {p1}, Lo6/c;->a()I

    move-result v2

    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v2

    const-string v3, "currentTorchState"

    invoke-static {v3, v2}, Lo7/o;->a(Ljava/lang/Object;Ljava/lang/Object;)Lo7/j;

    move-result-object v2

    aput-object v2, v0, v1

    invoke-virtual {p1}, Lo6/c;->d()I

    move-result p1

    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p1

    const-string v1, "numberOfCameras"

    invoke-static {v1, p1}, Lo7/o;->a(Ljava/lang/Object;Ljava/lang/Object;)Lo7/j;

    move-result-object p1

    const/4 v1, 0x3

    aput-object p1, v0, v1

    invoke-static {v0}, Lp7/b0;->f([Lo7/j;)Ljava/util/Map;

    move-result-object p1

    invoke-interface {p0, p1}, Lf7/k$d;->success(Ljava/lang/Object;)V

    return-void
.end method


# virtual methods
.method public final d(Lo6/c;)V
    .locals 3

    const-string v0, "it"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/k;->e(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance v0, Landroid/os/Handler;

    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    move-result-object v1

    invoke-direct {v0, v1}, Landroid/os/Handler;-><init>(Landroid/os/Looper;)V

    iget-object v1, p0, Ln6/v$f;->e:Lf7/k$d;

    new-instance v2, Ln6/x;

    invoke-direct {v2, v1, p1}, Ln6/x;-><init>(Lf7/k$d;Lo6/c;)V

    invoke-virtual {v0, v2}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    return-void
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, Lo6/c;

    invoke-virtual {p0, p1}, Ln6/v$f;->d(Lo6/c;)V

    sget-object p1, Lo7/r;->a:Lo7/r;

    return-object p1
.end method
