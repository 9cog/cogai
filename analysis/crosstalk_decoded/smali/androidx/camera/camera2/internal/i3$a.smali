.class Landroidx/camera/camera2/internal/i3$a;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/camera/camera2/internal/i3;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x8
    name = "a"
.end annotation


# instance fields
.field private final a:Ljava/util/concurrent/Executor;

.field private final b:Ljava/util/concurrent/ScheduledExecutorService;

.field private final c:Landroid/os/Handler;

.field private final d:Landroidx/camera/camera2/internal/z1;

.field private final e:Landroidx/camera/core/impl/b2;

.field private final f:Landroidx/camera/core/impl/b2;

.field private final g:Z


# direct methods
.method constructor <init>(Ljava/util/concurrent/Executor;Ljava/util/concurrent/ScheduledExecutorService;Landroid/os/Handler;Landroidx/camera/camera2/internal/z1;Landroidx/camera/core/impl/b2;Landroidx/camera/core/impl/b2;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Landroidx/camera/camera2/internal/i3$a;->a:Ljava/util/concurrent/Executor;

    iput-object p2, p0, Landroidx/camera/camera2/internal/i3$a;->b:Ljava/util/concurrent/ScheduledExecutorService;

    iput-object p3, p0, Landroidx/camera/camera2/internal/i3$a;->c:Landroid/os/Handler;

    iput-object p4, p0, Landroidx/camera/camera2/internal/i3$a;->d:Landroidx/camera/camera2/internal/z1;

    iput-object p5, p0, Landroidx/camera/camera2/internal/i3$a;->e:Landroidx/camera/core/impl/b2;

    iput-object p6, p0, Landroidx/camera/camera2/internal/i3$a;->f:Landroidx/camera/core/impl/b2;

    new-instance p1, Lu/i;

    invoke-direct {p1, p5, p6}, Lu/i;-><init>(Landroidx/camera/core/impl/b2;Landroidx/camera/core/impl/b2;)V

    invoke-virtual {p1}, Lu/i;->b()Z

    move-result p1

    if-nez p1, :cond_1

    new-instance p1, Lu/x;

    invoke-direct {p1, p5}, Lu/x;-><init>(Landroidx/camera/core/impl/b2;)V

    invoke-virtual {p1}, Lu/x;->i()Z

    move-result p1

    if-nez p1, :cond_1

    new-instance p1, Lu/h;

    invoke-direct {p1, p6}, Lu/h;-><init>(Landroidx/camera/core/impl/b2;)V

    invoke-virtual {p1}, Lu/h;->d()Z

    move-result p1

    if-eqz p1, :cond_0

    goto :goto_0

    :cond_0
    const/4 p1, 0x0

    goto :goto_1

    :cond_1
    :goto_0
    const/4 p1, 0x1

    :goto_1
    iput-boolean p1, p0, Landroidx/camera/camera2/internal/i3$a;->g:Z

    return-void
.end method


# virtual methods
.method a()Landroidx/camera/camera2/internal/i3;
    .locals 9

    new-instance v0, Landroidx/camera/camera2/internal/i3;

    iget-boolean v1, p0, Landroidx/camera/camera2/internal/i3$a;->g:Z

    if-eqz v1, :cond_0

    new-instance v1, Landroidx/camera/camera2/internal/h3;

    iget-object v3, p0, Landroidx/camera/camera2/internal/i3$a;->e:Landroidx/camera/core/impl/b2;

    iget-object v4, p0, Landroidx/camera/camera2/internal/i3$a;->f:Landroidx/camera/core/impl/b2;

    iget-object v5, p0, Landroidx/camera/camera2/internal/i3$a;->d:Landroidx/camera/camera2/internal/z1;

    iget-object v6, p0, Landroidx/camera/camera2/internal/i3$a;->a:Ljava/util/concurrent/Executor;

    iget-object v7, p0, Landroidx/camera/camera2/internal/i3$a;->b:Ljava/util/concurrent/ScheduledExecutorService;

    iget-object v8, p0, Landroidx/camera/camera2/internal/i3$a;->c:Landroid/os/Handler;

    move-object v2, v1

    invoke-direct/range {v2 .. v8}, Landroidx/camera/camera2/internal/h3;-><init>(Landroidx/camera/core/impl/b2;Landroidx/camera/core/impl/b2;Landroidx/camera/camera2/internal/z1;Ljava/util/concurrent/Executor;Ljava/util/concurrent/ScheduledExecutorService;Landroid/os/Handler;)V

    goto :goto_0

    :cond_0
    new-instance v1, Landroidx/camera/camera2/internal/c3;

    iget-object v2, p0, Landroidx/camera/camera2/internal/i3$a;->d:Landroidx/camera/camera2/internal/z1;

    iget-object v3, p0, Landroidx/camera/camera2/internal/i3$a;->a:Ljava/util/concurrent/Executor;

    iget-object v4, p0, Landroidx/camera/camera2/internal/i3$a;->b:Ljava/util/concurrent/ScheduledExecutorService;

    iget-object v5, p0, Landroidx/camera/camera2/internal/i3$a;->c:Landroid/os/Handler;

    invoke-direct {v1, v2, v3, v4, v5}, Landroidx/camera/camera2/internal/c3;-><init>(Landroidx/camera/camera2/internal/z1;Ljava/util/concurrent/Executor;Ljava/util/concurrent/ScheduledExecutorService;Landroid/os/Handler;)V

    :goto_0
    invoke-direct {v0, v1}, Landroidx/camera/camera2/internal/i3;-><init>(Landroidx/camera/camera2/internal/i3$b;)V

    return-object v0
.end method
