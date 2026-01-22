.class Lj0/g$a;
.super Landroidx/camera/core/impl/k;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lj0/g;->p()Landroidx/camera/core/impl/k;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic a:Lj0/g;


# direct methods
.method constructor <init>(Lj0/g;)V
    .locals 0

    iput-object p1, p0, Lj0/g$a;->a:Lj0/g;

    invoke-direct {p0}, Landroidx/camera/core/impl/k;-><init>()V

    return-void
.end method


# virtual methods
.method public b(Landroidx/camera/core/impl/t;)V
    .locals 2

    invoke-super {p0, p1}, Landroidx/camera/core/impl/k;->b(Landroidx/camera/core/impl/t;)V

    iget-object v0, p0, Lj0/g$a;->a:Lj0/g;

    iget-object v0, v0, Lj0/g;->e:Ljava/util/Set;

    invoke-interface {v0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_0

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Landroidx/camera/core/w;

    invoke-virtual {v1}, Landroidx/camera/core/w;->t()Landroidx/camera/core/impl/h2;

    move-result-object v1

    invoke-static {p1, v1}, Lj0/g;->F(Landroidx/camera/core/impl/t;Landroidx/camera/core/impl/h2;)V

    goto :goto_0

    :cond_0
    return-void
.end method
