.class public final synthetic Lz/c0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic e:Lz/f0;

.field public final synthetic f:Landroidx/camera/core/n$h;


# direct methods
.method public synthetic constructor <init>(Lz/f0;Landroidx/camera/core/n$h;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lz/c0;->e:Lz/f0;

    iput-object p2, p0, Lz/c0;->f:Landroidx/camera/core/n$h;

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 2

    iget-object v0, p0, Lz/c0;->e:Lz/f0;

    iget-object v1, p0, Lz/c0;->f:Landroidx/camera/core/n$h;

    invoke-static {v0, v1}, Lz/e0;->c(Lz/f0;Landroidx/camera/core/n$h;)V

    return-void
.end method
