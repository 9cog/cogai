.class public final synthetic Landroidx/camera/camera2/internal/b3;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic e:Landroidx/camera/camera2/internal/c3;


# direct methods
.method public synthetic constructor <init>(Landroidx/camera/camera2/internal/c3;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Landroidx/camera/camera2/internal/b3;->e:Landroidx/camera/camera2/internal/c3;

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 1

    iget-object v0, p0, Landroidx/camera/camera2/internal/b3;->e:Landroidx/camera/camera2/internal/c3;

    invoke-static {v0}, Landroidx/camera/camera2/internal/c3;->z(Landroidx/camera/camera2/internal/c3;)V

    return-void
.end method
