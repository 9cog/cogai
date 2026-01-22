.class public final synthetic Lx/v0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic e:Landroidx/camera/core/s$c;

.field public final synthetic f:Lx/l1;


# direct methods
.method public synthetic constructor <init>(Landroidx/camera/core/s$c;Lx/l1;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lx/v0;->e:Landroidx/camera/core/s$c;

    iput-object p2, p0, Lx/v0;->f:Lx/l1;

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 2

    iget-object v0, p0, Lx/v0;->e:Landroidx/camera/core/s$c;

    iget-object v1, p0, Lx/v0;->f:Lx/l1;

    invoke-static {v0, v1}, Landroidx/camera/core/s;->X(Landroidx/camera/core/s$c;Lx/l1;)V

    return-void
.end method
