.class public Landroidx/camera/core/impl/g1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroidx/camera/core/impl/f0;


# instance fields
.field private final a:Landroidx/camera/core/impl/f0;


# direct methods
.method public constructor <init>(Landroidx/camera/core/impl/f0;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Landroidx/camera/core/impl/g1;->a:Landroidx/camera/core/impl/f0;

    return-void
.end method


# virtual methods
.method public a()I
    .locals 1

    iget-object v0, p0, Landroidx/camera/core/impl/g1;->a:Landroidx/camera/core/impl/f0;

    invoke-interface {v0}, Lx/p;->a()I

    move-result v0

    return v0
.end method

.method public b()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Landroidx/camera/core/impl/g1;->a:Landroidx/camera/core/impl/f0;

    invoke-interface {v0}, Landroidx/camera/core/impl/f0;->b()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method

.method public e()Landroidx/lifecycle/LiveData;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Landroidx/lifecycle/LiveData<",
            "Lx/r;",
            ">;"
        }
    .end annotation

    iget-object v0, p0, Landroidx/camera/core/impl/g1;->a:Landroidx/camera/core/impl/f0;

    invoke-interface {v0}, Lx/p;->e()Landroidx/lifecycle/LiveData;

    move-result-object v0

    return-object v0
.end method

.method public f()I
    .locals 1

    iget-object v0, p0, Landroidx/camera/core/impl/g1;->a:Landroidx/camera/core/impl/f0;

    invoke-interface {v0}, Lx/p;->f()I

    move-result v0

    return v0
.end method

.method public g(I)Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I)",
            "Ljava/util/List<",
            "Landroid/util/Size;",
            ">;"
        }
    .end annotation

    iget-object v0, p0, Landroidx/camera/core/impl/g1;->a:Landroidx/camera/core/impl/f0;

    invoke-interface {v0, p1}, Landroidx/camera/core/impl/f0;->g(I)Ljava/util/List;

    move-result-object p1

    return-object p1
.end method

.method public h(I)I
    .locals 1

    iget-object v0, p0, Landroidx/camera/core/impl/g1;->a:Landroidx/camera/core/impl/f0;

    invoke-interface {v0, p1}, Lx/p;->h(I)I

    move-result p1

    return p1
.end method

.method public j()Landroidx/camera/core/impl/b2;
    .locals 1

    iget-object v0, p0, Landroidx/camera/core/impl/g1;->a:Landroidx/camera/core/impl/f0;

    invoke-interface {v0}, Landroidx/camera/core/impl/f0;->j()Landroidx/camera/core/impl/b2;

    move-result-object v0

    return-object v0
.end method

.method public k(I)Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I)",
            "Ljava/util/List<",
            "Landroid/util/Size;",
            ">;"
        }
    .end annotation

    iget-object v0, p0, Landroidx/camera/core/impl/g1;->a:Landroidx/camera/core/impl/f0;

    invoke-interface {v0, p1}, Landroidx/camera/core/impl/f0;->k(I)Ljava/util/List;

    move-result-object p1

    return-object p1
.end method
