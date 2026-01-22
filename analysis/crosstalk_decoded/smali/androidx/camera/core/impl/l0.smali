.class public final synthetic Landroidx/camera/core/impl/l0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic e:Landroidx/camera/core/impl/m0$b;


# direct methods
.method public synthetic constructor <init>(Landroidx/camera/core/impl/m0$b;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Landroidx/camera/core/impl/l0;->e:Landroidx/camera/core/impl/m0$b;

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 1

    iget-object v0, p0, Landroidx/camera/core/impl/l0;->e:Landroidx/camera/core/impl/m0$b;

    invoke-interface {v0}, Landroidx/camera/core/impl/m0$b;->a()V

    return-void
.end method
