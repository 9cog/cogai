.class public final synthetic Lu/v;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lb0/a;


# instance fields
.field public final synthetic a:Lu/x$b;

.field public final synthetic b:Landroid/hardware/camera2/CameraDevice;

.field public final synthetic c:Ls/p;

.field public final synthetic d:Ljava/util/List;


# direct methods
.method public synthetic constructor <init>(Lu/x$b;Landroid/hardware/camera2/CameraDevice;Ls/p;Ljava/util/List;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lu/v;->a:Lu/x$b;

    iput-object p2, p0, Lu/v;->b:Landroid/hardware/camera2/CameraDevice;

    iput-object p3, p0, Lu/v;->c:Ls/p;

    iput-object p4, p0, Lu/v;->d:Ljava/util/List;

    return-void
.end method


# virtual methods
.method public final apply(Ljava/lang/Object;)Lb5/a;
    .locals 4

    iget-object v0, p0, Lu/v;->a:Lu/x$b;

    iget-object v1, p0, Lu/v;->b:Landroid/hardware/camera2/CameraDevice;

    iget-object v2, p0, Lu/v;->c:Ls/p;

    iget-object v3, p0, Lu/v;->d:Ljava/util/List;

    check-cast p1, Ljava/util/List;

    invoke-static {v0, v1, v2, v3, p1}, Lu/x;->b(Lu/x$b;Landroid/hardware/camera2/CameraDevice;Ls/p;Ljava/util/List;Ljava/util/List;)Lb5/a;

    move-result-object p1

    return-object p1
.end method
