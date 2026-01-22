.class public final synthetic Lq/a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroidx/camera/core/impl/d0$a;


# direct methods
.method public synthetic constructor <init>()V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final a(Landroid/content/Context;Landroidx/camera/core/impl/n0;Lx/q;)Landroidx/camera/core/impl/d0;
    .locals 1

    new-instance v0, Landroidx/camera/camera2/internal/u;

    invoke-direct {v0, p1, p2, p3}, Landroidx/camera/camera2/internal/u;-><init>(Landroid/content/Context;Landroidx/camera/core/impl/n0;Lx/q;)V

    return-object v0
.end method
