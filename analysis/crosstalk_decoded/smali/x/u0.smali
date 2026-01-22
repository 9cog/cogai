.class public final synthetic Lx/u0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic e:Landroidx/camera/core/s;

.field public final synthetic f:Lh0/o0;

.field public final synthetic g:Landroidx/camera/core/impl/h0;


# direct methods
.method public synthetic constructor <init>(Landroidx/camera/core/s;Lh0/o0;Landroidx/camera/core/impl/h0;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lx/u0;->e:Landroidx/camera/core/s;

    iput-object p2, p0, Lx/u0;->f:Lh0/o0;

    iput-object p3, p0, Lx/u0;->g:Landroidx/camera/core/impl/h0;

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 3

    iget-object v0, p0, Lx/u0;->e:Landroidx/camera/core/s;

    iget-object v1, p0, Lx/u0;->f:Lh0/o0;

    iget-object v2, p0, Lx/u0;->g:Landroidx/camera/core/impl/h0;

    invoke-static {v0, v1, v2}, Landroidx/camera/core/s;->Y(Landroidx/camera/core/s;Lh0/o0;Landroidx/camera/core/impl/h0;)V

    return-void
.end method
