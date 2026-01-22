.class Lj0/e;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroidx/camera/core/impl/u2$a;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Landroidx/camera/core/impl/u2$a<",
        "Lj0/d;",
        "Lj0/f;",
        "Lj0/e;",
        ">;"
    }
.end annotation


# instance fields
.field private final a:Landroidx/camera/core/impl/u1;


# direct methods
.method constructor <init>()V
    .locals 1

    invoke-static {}, Landroidx/camera/core/impl/u1;->V()Landroidx/camera/core/impl/u1;

    move-result-object v0

    invoke-direct {p0, v0}, Lj0/e;-><init>(Landroidx/camera/core/impl/u1;)V

    return-void
.end method

.method constructor <init>(Landroidx/camera/core/impl/u1;)V
    .locals 3

    const-class v0, Lj0/d;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lj0/e;->a:Landroidx/camera/core/impl/u1;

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
    invoke-virtual {p0, v0}, Lj0/e;->d(Ljava/lang/Class;)Lj0/e;

    return-void
.end method


# virtual methods
.method public a()Landroidx/camera/core/impl/t1;
    .locals 1

    iget-object v0, p0, Lj0/e;->a:Landroidx/camera/core/impl/u1;

    return-object v0
.end method

.method public bridge synthetic b()Landroidx/camera/core/impl/u2;
    .locals 1

    invoke-virtual {p0}, Lj0/e;->c()Lj0/f;

    move-result-object v0

    return-object v0
.end method

.method public c()Lj0/f;
    .locals 2

    new-instance v0, Lj0/f;

    iget-object v1, p0, Lj0/e;->a:Landroidx/camera/core/impl/u1;

    invoke-static {v1}, Landroidx/camera/core/impl/x1;->T(Landroidx/camera/core/impl/t0;)Landroidx/camera/core/impl/x1;

    move-result-object v1

    invoke-direct {v0, v1}, Lj0/f;-><init>(Landroidx/camera/core/impl/x1;)V

    return-object v0
.end method

.method public d(Ljava/lang/Class;)Lj0/e;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Class<",
            "Lj0/d;",
            ">;)",
            "Lj0/e;"
        }
    .end annotation

    invoke-virtual {p0}, Lj0/e;->a()Landroidx/camera/core/impl/t1;

    move-result-object v0

    sget-object v1, Lc0/k;->D:Landroidx/camera/core/impl/t0$a;

    invoke-interface {v0, v1, p1}, Landroidx/camera/core/impl/t1;->v(Landroidx/camera/core/impl/t0$a;Ljava/lang/Object;)V

    invoke-virtual {p0}, Lj0/e;->a()Landroidx/camera/core/impl/t1;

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

    invoke-virtual {p0, p1}, Lj0/e;->e(Ljava/lang/String;)Lj0/e;

    :cond_0
    return-object p0
.end method

.method public e(Ljava/lang/String;)Lj0/e;
    .locals 2

    invoke-virtual {p0}, Lj0/e;->a()Landroidx/camera/core/impl/t1;

    move-result-object v0

    sget-object v1, Lc0/k;->C:Landroidx/camera/core/impl/t0$a;

    invoke-interface {v0, v1, p1}, Landroidx/camera/core/impl/t1;->v(Landroidx/camera/core/impl/t0$a;Ljava/lang/Object;)V

    return-object p0
.end method
