.class public final synthetic Landroidx/camera/camera2/internal/m;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic e:Landroidx/camera/camera2/internal/s;


# direct methods
.method public synthetic constructor <init>(Landroidx/camera/camera2/internal/s;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Landroidx/camera/camera2/internal/m;->e:Landroidx/camera/camera2/internal/s;

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 1

    iget-object v0, p0, Landroidx/camera/camera2/internal/m;->e:Landroidx/camera/camera2/internal/s;

    invoke-static {v0}, Landroidx/camera/camera2/internal/s;->n(Landroidx/camera/camera2/internal/s;)V

    return-void
.end method
