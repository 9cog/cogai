.class public abstract Landroidx/camera/core/impl/h2$e;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/camera/core/impl/h2;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x409
    name = "e"
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/camera/core/impl/h2$e$a;
    }
.end annotation


# direct methods
.method public constructor <init>()V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public static a(Landroidx/camera/core/impl/x0;)Landroidx/camera/core/impl/h2$e$a;
    .locals 1

    new-instance v0, Landroidx/camera/core/impl/g$b;

    invoke-direct {v0}, Landroidx/camera/core/impl/g$b;-><init>()V

    invoke-virtual {v0, p0}, Landroidx/camera/core/impl/g$b;->f(Landroidx/camera/core/impl/x0;)Landroidx/camera/core/impl/h2$e$a;

    move-result-object p0

    invoke-static {}, Ljava/util/Collections;->emptyList()Ljava/util/List;

    move-result-object v0

    invoke-virtual {p0, v0}, Landroidx/camera/core/impl/h2$e$a;->d(Ljava/util/List;)Landroidx/camera/core/impl/h2$e$a;

    move-result-object p0

    const/4 v0, 0x0

    invoke-virtual {p0, v0}, Landroidx/camera/core/impl/h2$e$a;->c(Ljava/lang/String;)Landroidx/camera/core/impl/h2$e$a;

    move-result-object p0

    const/4 v0, -0x1

    invoke-virtual {p0, v0}, Landroidx/camera/core/impl/h2$e$a;->e(I)Landroidx/camera/core/impl/h2$e$a;

    move-result-object p0

    sget-object v0, Lx/z;->d:Lx/z;

    invoke-virtual {p0, v0}, Landroidx/camera/core/impl/h2$e$a;->b(Lx/z;)Landroidx/camera/core/impl/h2$e$a;

    move-result-object p0

    return-object p0
.end method


# virtual methods
.method public abstract b()Lx/z;
.end method

.method public abstract c()Ljava/lang/String;
.end method

.method public abstract d()Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Landroidx/camera/core/impl/x0;",
            ">;"
        }
    .end annotation
.end method

.method public abstract e()Landroidx/camera/core/impl/x0;
.end method

.method public abstract f()I
.end method
