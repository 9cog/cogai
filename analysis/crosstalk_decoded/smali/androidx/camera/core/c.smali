.class public final synthetic Landroidx/camera/core/c;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic e:Landroidx/camera/core/d;

.field public final synthetic f:Landroidx/camera/core/impl/o1$a;


# direct methods
.method public synthetic constructor <init>(Landroidx/camera/core/d;Landroidx/camera/core/impl/o1$a;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Landroidx/camera/core/c;->e:Landroidx/camera/core/d;

    iput-object p2, p0, Landroidx/camera/core/c;->f:Landroidx/camera/core/impl/o1$a;

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 2

    iget-object v0, p0, Landroidx/camera/core/c;->e:Landroidx/camera/core/d;

    iget-object v1, p0, Landroidx/camera/core/c;->f:Landroidx/camera/core/impl/o1$a;

    invoke-static {v0, v1}, Landroidx/camera/core/d;->g(Landroidx/camera/core/d;Landroidx/camera/core/impl/o1$a;)V

    return-void
.end method
