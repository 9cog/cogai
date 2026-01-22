.class public final synthetic Lh0/n0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic e:Landroidx/camera/core/impl/x0;


# direct methods
.method public synthetic constructor <init>(Landroidx/camera/core/impl/x0;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lh0/n0;->e:Landroidx/camera/core/impl/x0;

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 1

    iget-object v0, p0, Lh0/n0;->e:Landroidx/camera/core/impl/x0;

    invoke-virtual {v0}, Landroidx/camera/core/impl/x0;->e()V

    return-void
.end method
