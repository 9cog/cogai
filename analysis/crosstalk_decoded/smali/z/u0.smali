.class public final synthetic Lz/u0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic e:Lz/v0;

.field public final synthetic f:Landroidx/camera/core/o;


# direct methods
.method public synthetic constructor <init>(Lz/v0;Landroidx/camera/core/o;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lz/u0;->e:Lz/v0;

    iput-object p2, p0, Lz/u0;->f:Landroidx/camera/core/o;

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 2

    iget-object v0, p0, Lz/u0;->e:Lz/v0;

    iget-object v1, p0, Lz/u0;->f:Landroidx/camera/core/o;

    invoke-static {v0, v1}, Lz/v0;->c(Lz/v0;Landroidx/camera/core/o;)V

    return-void
.end method
