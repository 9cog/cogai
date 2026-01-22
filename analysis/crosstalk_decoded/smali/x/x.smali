.class public final Lx/x;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lc0/k;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lx/x$a;,
        Lx/x$b;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lc0/k<",
        "Lx/w;",
        ">;"
    }
.end annotation


# static fields
.field static final H:Landroidx/camera/core/impl/t0$a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/camera/core/impl/t0$a<",
            "Landroidx/camera/core/impl/d0$a;",
            ">;"
        }
    .end annotation
.end field

.field static final I:Landroidx/camera/core/impl/t0$a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/camera/core/impl/t0$a<",
            "Landroidx/camera/core/impl/c0$a;",
            ">;"
        }
    .end annotation
.end field

.field static final J:Landroidx/camera/core/impl/t0$a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/camera/core/impl/t0$a<",
            "Landroidx/camera/core/impl/v2$c;",
            ">;"
        }
    .end annotation
.end field

.field static final K:Landroidx/camera/core/impl/t0$a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/camera/core/impl/t0$a<",
            "Ljava/util/concurrent/Executor;",
            ">;"
        }
    .end annotation
.end field

.field static final L:Landroidx/camera/core/impl/t0$a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/camera/core/impl/t0$a<",
            "Landroid/os/Handler;",
            ">;"
        }
    .end annotation
.end field

.field static final M:Landroidx/camera/core/impl/t0$a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/camera/core/impl/t0$a<",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation
.end field

.field static final N:Landroidx/camera/core/impl/t0$a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/camera/core/impl/t0$a<",
            "Lx/q;",
            ">;"
        }
    .end annotation
.end field


# instance fields
.field private final G:Landroidx/camera/core/impl/x1;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    const-class v0, Landroidx/camera/core/impl/d0$a;

    const-string v1, "camerax.core.appConfig.cameraFactoryProvider"

    invoke-static {v1, v0}, Landroidx/camera/core/impl/t0$a;->a(Ljava/lang/String;Ljava/lang/Class;)Landroidx/camera/core/impl/t0$a;

    move-result-object v0

    sput-object v0, Lx/x;->H:Landroidx/camera/core/impl/t0$a;

    const-class v0, Landroidx/camera/core/impl/c0$a;

    const-string v1, "camerax.core.appConfig.deviceSurfaceManagerProvider"

    invoke-static {v1, v0}, Landroidx/camera/core/impl/t0$a;->a(Ljava/lang/String;Ljava/lang/Class;)Landroidx/camera/core/impl/t0$a;

    move-result-object v0

    sput-object v0, Lx/x;->I:Landroidx/camera/core/impl/t0$a;

    const-class v0, Landroidx/camera/core/impl/v2$c;

    const-string v1, "camerax.core.appConfig.useCaseConfigFactoryProvider"

    invoke-static {v1, v0}, Landroidx/camera/core/impl/t0$a;->a(Ljava/lang/String;Ljava/lang/Class;)Landroidx/camera/core/impl/t0$a;

    move-result-object v0

    sput-object v0, Lx/x;->J:Landroidx/camera/core/impl/t0$a;

    const-class v0, Ljava/util/concurrent/Executor;

    const-string v1, "camerax.core.appConfig.cameraExecutor"

    invoke-static {v1, v0}, Landroidx/camera/core/impl/t0$a;->a(Ljava/lang/String;Ljava/lang/Class;)Landroidx/camera/core/impl/t0$a;

    move-result-object v0

    sput-object v0, Lx/x;->K:Landroidx/camera/core/impl/t0$a;

    const-class v0, Landroid/os/Handler;

    const-string v1, "camerax.core.appConfig.schedulerHandler"

    invoke-static {v1, v0}, Landroidx/camera/core/impl/t0$a;->a(Ljava/lang/String;Ljava/lang/Class;)Landroidx/camera/core/impl/t0$a;

    move-result-object v0

    sput-object v0, Lx/x;->L:Landroidx/camera/core/impl/t0$a;

    sget-object v0, Ljava/lang/Integer;->TYPE:Ljava/lang/Class;

    const-string v1, "camerax.core.appConfig.minimumLoggingLevel"

    invoke-static {v1, v0}, Landroidx/camera/core/impl/t0$a;->a(Ljava/lang/String;Ljava/lang/Class;)Landroidx/camera/core/impl/t0$a;

    move-result-object v0

    sput-object v0, Lx/x;->M:Landroidx/camera/core/impl/t0$a;

    const-class v0, Lx/q;

    const-string v1, "camerax.core.appConfig.availableCamerasLimiter"

    invoke-static {v1, v0}, Landroidx/camera/core/impl/t0$a;->a(Ljava/lang/String;Ljava/lang/Class;)Landroidx/camera/core/impl/t0$a;

    move-result-object v0

    sput-object v0, Lx/x;->N:Landroidx/camera/core/impl/t0$a;

    return-void
.end method

.method constructor <init>(Landroidx/camera/core/impl/x1;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lx/x;->G:Landroidx/camera/core/impl/x1;

    return-void
.end method


# virtual methods
.method public synthetic B(Landroidx/camera/core/impl/t0$a;)Landroidx/camera/core/impl/t0$c;
    .locals 0

    invoke-static {p0, p1}, Landroidx/camera/core/impl/c2;->c(Landroidx/camera/core/impl/d2;Landroidx/camera/core/impl/t0$a;)Landroidx/camera/core/impl/t0$c;

    move-result-object p1

    return-object p1
.end method

.method public synthetic C(Landroidx/camera/core/impl/t0$a;)Ljava/util/Set;
    .locals 0

    invoke-static {p0, p1}, Landroidx/camera/core/impl/c2;->d(Landroidx/camera/core/impl/d2;Landroidx/camera/core/impl/t0$a;)Ljava/util/Set;

    move-result-object p1

    return-object p1
.end method

.method public synthetic G()Ljava/lang/String;
    .locals 1

    invoke-static {p0}, Lc0/j;->a(Lc0/k;)Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method

.method public R(Lx/q;)Lx/q;
    .locals 2

    iget-object v0, p0, Lx/x;->G:Landroidx/camera/core/impl/x1;

    sget-object v1, Lx/x;->N:Landroidx/camera/core/impl/t0$a;

    invoke-virtual {v0, v1, p1}, Landroidx/camera/core/impl/x1;->d(Landroidx/camera/core/impl/t0$a;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Lx/q;

    return-object p1
.end method

.method public S(Ljava/util/concurrent/Executor;)Ljava/util/concurrent/Executor;
    .locals 2

    iget-object v0, p0, Lx/x;->G:Landroidx/camera/core/impl/x1;

    sget-object v1, Lx/x;->K:Landroidx/camera/core/impl/t0$a;

    invoke-virtual {v0, v1, p1}, Landroidx/camera/core/impl/x1;->d(Landroidx/camera/core/impl/t0$a;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Ljava/util/concurrent/Executor;

    return-object p1
.end method

.method public T(Landroidx/camera/core/impl/d0$a;)Landroidx/camera/core/impl/d0$a;
    .locals 2

    iget-object v0, p0, Lx/x;->G:Landroidx/camera/core/impl/x1;

    sget-object v1, Lx/x;->H:Landroidx/camera/core/impl/t0$a;

    invoke-virtual {v0, v1, p1}, Landroidx/camera/core/impl/x1;->d(Landroidx/camera/core/impl/t0$a;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Landroidx/camera/core/impl/d0$a;

    return-object p1
.end method

.method public U(Landroidx/camera/core/impl/c0$a;)Landroidx/camera/core/impl/c0$a;
    .locals 2

    iget-object v0, p0, Lx/x;->G:Landroidx/camera/core/impl/x1;

    sget-object v1, Lx/x;->I:Landroidx/camera/core/impl/t0$a;

    invoke-virtual {v0, v1, p1}, Landroidx/camera/core/impl/x1;->d(Landroidx/camera/core/impl/t0$a;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Landroidx/camera/core/impl/c0$a;

    return-object p1
.end method

.method public V(Landroid/os/Handler;)Landroid/os/Handler;
    .locals 2

    iget-object v0, p0, Lx/x;->G:Landroidx/camera/core/impl/x1;

    sget-object v1, Lx/x;->L:Landroidx/camera/core/impl/t0$a;

    invoke-virtual {v0, v1, p1}, Landroidx/camera/core/impl/x1;->d(Landroidx/camera/core/impl/t0$a;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Landroid/os/Handler;

    return-object p1
.end method

.method public W(Landroidx/camera/core/impl/v2$c;)Landroidx/camera/core/impl/v2$c;
    .locals 2

    iget-object v0, p0, Lx/x;->G:Landroidx/camera/core/impl/x1;

    sget-object v1, Lx/x;->J:Landroidx/camera/core/impl/t0$a;

    invoke-virtual {v0, v1, p1}, Landroidx/camera/core/impl/x1;->d(Landroidx/camera/core/impl/t0$a;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Landroidx/camera/core/impl/v2$c;

    return-object p1
.end method

.method public synthetic a(Landroidx/camera/core/impl/t0$a;)Ljava/lang/Object;
    .locals 0

    invoke-static {p0, p1}, Landroidx/camera/core/impl/c2;->f(Landroidx/camera/core/impl/d2;Landroidx/camera/core/impl/t0$a;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public synthetic b(Landroidx/camera/core/impl/t0$a;)Z
    .locals 0

    invoke-static {p0, p1}, Landroidx/camera/core/impl/c2;->a(Landroidx/camera/core/impl/d2;Landroidx/camera/core/impl/t0$a;)Z

    move-result p1

    return p1
.end method

.method public synthetic c()Ljava/util/Set;
    .locals 1

    invoke-static {p0}, Landroidx/camera/core/impl/c2;->e(Landroidx/camera/core/impl/d2;)Ljava/util/Set;

    move-result-object v0

    return-object v0
.end method

.method public synthetic d(Landroidx/camera/core/impl/t0$a;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    invoke-static {p0, p1, p2}, Landroidx/camera/core/impl/c2;->g(Landroidx/camera/core/impl/d2;Landroidx/camera/core/impl/t0$a;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public j()Landroidx/camera/core/impl/t0;
    .locals 1

    iget-object v0, p0, Lx/x;->G:Landroidx/camera/core/impl/x1;

    return-object v0
.end method

.method public synthetic p(Ljava/lang/String;Landroidx/camera/core/impl/t0$b;)V
    .locals 0

    invoke-static {p0, p1, p2}, Landroidx/camera/core/impl/c2;->b(Landroidx/camera/core/impl/d2;Ljava/lang/String;Landroidx/camera/core/impl/t0$b;)V

    return-void
.end method

.method public synthetic q(Landroidx/camera/core/impl/t0$a;Landroidx/camera/core/impl/t0$c;)Ljava/lang/Object;
    .locals 0

    invoke-static {p0, p1, p2}, Landroidx/camera/core/impl/c2;->h(Landroidx/camera/core/impl/d2;Landroidx/camera/core/impl/t0$a;Landroidx/camera/core/impl/t0$c;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public synthetic z(Ljava/lang/String;)Ljava/lang/String;
    .locals 0

    invoke-static {p0, p1}, Lc0/j;->b(Lc0/k;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    return-object p1
.end method
