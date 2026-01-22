.class abstract Lz/o$b;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lz/o;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x408
    name = "b"
.end annotation


# instance fields
.field private a:Landroidx/camera/core/impl/k;

.field private b:Landroidx/camera/core/impl/x0;


# direct methods
.method constructor <init>()V
    .locals 1

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    new-instance v0, Lz/o$b$a;

    invoke-direct {v0, p0}, Lz/o$b$a;-><init>(Lz/o$b;)V

    iput-object v0, p0, Lz/o$b;->a:Landroidx/camera/core/impl/k;

    return-void
.end method

.method static j(Landroid/util/Size;IIZLx/o0;)Lz/o$b;
    .locals 9

    new-instance v8, Lz/b;

    new-instance v6, Lh0/v;

    invoke-direct {v6}, Lh0/v;-><init>()V

    new-instance v7, Lh0/v;

    invoke-direct {v7}, Lh0/v;-><init>()V

    move-object v0, v8

    move-object v1, p0

    move v2, p1

    move v3, p2

    move v4, p3

    move-object v5, p4

    invoke-direct/range {v0 .. v7}, Lz/b;-><init>(Landroid/util/Size;IIZLx/o0;Lh0/v;Lh0/v;)V

    return-object v8
.end method


# virtual methods
.method a()Landroidx/camera/core/impl/k;
    .locals 1

    iget-object v0, p0, Lz/o$b;->a:Landroidx/camera/core/impl/k;

    return-object v0
.end method

.method abstract b()Lh0/v;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lh0/v<",
            "Lx/j0;",
            ">;"
        }
    .end annotation
.end method

.method abstract c()Lx/o0;
.end method

.method abstract d()I
.end method

.method abstract e()I
.end method

.method abstract f()Lh0/v;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lh0/v<",
            "Lz/f0;",
            ">;"
        }
    .end annotation
.end method

.method abstract g()Landroid/util/Size;
.end method

.method h()Landroidx/camera/core/impl/x0;
    .locals 1

    iget-object v0, p0, Lz/o$b;->b:Landroidx/camera/core/impl/x0;

    invoke-static {v0}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    return-object v0
.end method

.method abstract i()Z
.end method

.method k(Landroidx/camera/core/impl/k;)V
    .locals 0

    iput-object p1, p0, Lz/o$b;->a:Landroidx/camera/core/impl/k;

    return-void
.end method

.method l(Landroid/view/Surface;)V
    .locals 3

    iget-object v0, p0, Lz/o$b;->b:Landroidx/camera/core/impl/x0;

    if-nez v0, :cond_0

    const/4 v0, 0x1

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    const-string v1, "The surface is already set."

    invoke-static {v0, v1}, Lw0/h;->n(ZLjava/lang/String;)V

    new-instance v0, Landroidx/camera/core/impl/p1;

    invoke-virtual {p0}, Lz/o$b;->g()Landroid/util/Size;

    move-result-object v1

    invoke-virtual {p0}, Lz/o$b;->d()I

    move-result v2

    invoke-direct {v0, p1, v1, v2}, Landroidx/camera/core/impl/p1;-><init>(Landroid/view/Surface;Landroid/util/Size;I)V

    iput-object v0, p0, Lz/o$b;->b:Landroidx/camera/core/impl/x0;

    return-void
.end method
