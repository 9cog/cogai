.class public final Lx/x$a;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lx/x;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "a"
.end annotation


# instance fields
.field private final a:Landroidx/camera/core/impl/u1;


# direct methods
.method public constructor <init>()V
    .locals 1

    invoke-static {}, Landroidx/camera/core/impl/u1;->V()Landroidx/camera/core/impl/u1;

    move-result-object v0

    invoke-direct {p0, v0}, Lx/x$a;-><init>(Landroidx/camera/core/impl/u1;)V

    return-void
.end method

.method private constructor <init>(Landroidx/camera/core/impl/u1;)V
    .locals 3

    const-class v0, Lx/w;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lx/x$a;->a:Landroidx/camera/core/impl/u1;

    sget-object v1, Lc0/k;->D:Landroidx/camera/core/impl/t0$a;

    const/4 v2, 0x0

    invoke-virtual {p1, v1, v2}, Landroidx/camera/core/impl/x1;->d(Landroidx/camera/core/impl/t0$a;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Ljava/lang/Class;

    if-eqz p1, :cond_1

    invoke-virtual {p1, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_0

    goto :goto_0

    :cond_0
    new-instance v0, Ljava/lang/IllegalArgumentException;

    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    const-string v2, "Invalid target class configuration for "

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v2, ": "

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-direct {v0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_1
    :goto_0
    invoke-virtual {p0, v0}, Lx/x$a;->e(Ljava/lang/Class;)Lx/x$a;

    return-void
.end method

.method private b()Landroidx/camera/core/impl/t1;
    .locals 1

    iget-object v0, p0, Lx/x$a;->a:Landroidx/camera/core/impl/u1;

    return-object v0
.end method


# virtual methods
.method public a()Lx/x;
    .locals 2

    new-instance v0, Lx/x;

    iget-object v1, p0, Lx/x$a;->a:Landroidx/camera/core/impl/u1;

    invoke-static {v1}, Landroidx/camera/core/impl/x1;->T(Landroidx/camera/core/impl/t0;)Landroidx/camera/core/impl/x1;

    move-result-object v1

    invoke-direct {v0, v1}, Lx/x;-><init>(Landroidx/camera/core/impl/x1;)V

    return-object v0
.end method

.method public c(Landroidx/camera/core/impl/d0$a;)Lx/x$a;
    .locals 2

    invoke-direct {p0}, Lx/x$a;->b()Landroidx/camera/core/impl/t1;

    move-result-object v0

    sget-object v1, Lx/x;->H:Landroidx/camera/core/impl/t0$a;

    invoke-interface {v0, v1, p1}, Landroidx/camera/core/impl/t1;->v(Landroidx/camera/core/impl/t0$a;Ljava/lang/Object;)V

    return-object p0
.end method

.method public d(Landroidx/camera/core/impl/c0$a;)Lx/x$a;
    .locals 2

    invoke-direct {p0}, Lx/x$a;->b()Landroidx/camera/core/impl/t1;

    move-result-object v0

    sget-object v1, Lx/x;->I:Landroidx/camera/core/impl/t0$a;

    invoke-interface {v0, v1, p1}, Landroidx/camera/core/impl/t1;->v(Landroidx/camera/core/impl/t0$a;Ljava/lang/Object;)V

    return-object p0
.end method

.method public e(Ljava/lang/Class;)Lx/x$a;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Class<",
            "Lx/w;",
            ">;)",
            "Lx/x$a;"
        }
    .end annotation

    invoke-direct {p0}, Lx/x$a;->b()Landroidx/camera/core/impl/t1;

    move-result-object v0

    sget-object v1, Lc0/k;->D:Landroidx/camera/core/impl/t0$a;

    invoke-interface {v0, v1, p1}, Landroidx/camera/core/impl/t1;->v(Landroidx/camera/core/impl/t0$a;Ljava/lang/Object;)V

    invoke-direct {p0}, Lx/x$a;->b()Landroidx/camera/core/impl/t1;

    move-result-object v0

    sget-object v1, Lc0/k;->C:Landroidx/camera/core/impl/t0$a;

    const/4 v2, 0x0

    invoke-interface {v0, v1, v2}, Landroidx/camera/core/impl/t0;->d(Landroidx/camera/core/impl/t0$a;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    if-nez v0, :cond_0

    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {p1}, Ljava/lang/Class;->getCanonicalName()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string p1, "-"

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-static {}, Ljava/util/UUID;->randomUUID()Ljava/util/UUID;

    move-result-object p1

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {p0, p1}, Lx/x$a;->f(Ljava/lang/String;)Lx/x$a;

    :cond_0
    return-object p0
.end method

.method public f(Ljava/lang/String;)Lx/x$a;
    .locals 2

    invoke-direct {p0}, Lx/x$a;->b()Landroidx/camera/core/impl/t1;

    move-result-object v0

    sget-object v1, Lc0/k;->C:Landroidx/camera/core/impl/t0$a;

    invoke-interface {v0, v1, p1}, Landroidx/camera/core/impl/t1;->v(Landroidx/camera/core/impl/t0$a;Ljava/lang/Object;)V

    return-object p0
.end method

.method public g(Landroidx/camera/core/impl/v2$c;)Lx/x$a;
    .locals 2

    invoke-direct {p0}, Lx/x$a;->b()Landroidx/camera/core/impl/t1;

    move-result-object v0

    sget-object v1, Lx/x;->J:Landroidx/camera/core/impl/t0$a;

    invoke-interface {v0, v1, p1}, Landroidx/camera/core/impl/t1;->v(Landroidx/camera/core/impl/t0$a;Ljava/lang/Object;)V

    return-object p0
.end method
