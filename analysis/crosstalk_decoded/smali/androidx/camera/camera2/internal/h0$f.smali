.class final Landroidx/camera/camera2/internal/h0$f;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroidx/camera/core/impl/b0$c;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/camera/camera2/internal/h0;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x10
    name = "f"
.end annotation


# instance fields
.field final synthetic a:Landroidx/camera/camera2/internal/h0;


# direct methods
.method constructor <init>(Landroidx/camera/camera2/internal/h0;)V
    .locals 0

    iput-object p1, p0, Landroidx/camera/camera2/internal/h0$f;->a:Landroidx/camera/camera2/internal/h0;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public a()V
    .locals 1

    iget-object v0, p0, Landroidx/camera/camera2/internal/h0$f;->a:Landroidx/camera/camera2/internal/h0;

    invoke-virtual {v0}, Landroidx/camera/camera2/internal/h0;->y0()V

    return-void
.end method

.method public b(Ljava/util/List;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Landroidx/camera/core/impl/q0;",
            ">;)V"
        }
    .end annotation

    iget-object v0, p0, Landroidx/camera/camera2/internal/h0$f;->a:Landroidx/camera/camera2/internal/h0;

    invoke-static {p1}, Lw0/h;->k(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Ljava/util/List;

    invoke-virtual {v0, p1}, Landroidx/camera/camera2/internal/h0;->s0(Ljava/util/List;)V

    return-void
.end method
