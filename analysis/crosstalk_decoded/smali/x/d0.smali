.class public final synthetic Lx/d0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroidx/camera/core/f$a;


# instance fields
.field public final synthetic a:Landroidx/camera/core/f$a;


# direct methods
.method public synthetic constructor <init>(Landroidx/camera/core/f$a;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lx/d0;->a:Landroidx/camera/core/f$a;

    return-void
.end method


# virtual methods
.method public synthetic a()Landroid/util/Size;
    .locals 1

    invoke-static {p0}, Lx/f0;->a(Landroidx/camera/core/f$a;)Landroid/util/Size;

    move-result-object v0

    return-object v0
.end method

.method public final b(Landroidx/camera/core/o;)V
    .locals 1

    iget-object v0, p0, Lx/d0;->a:Landroidx/camera/core/f$a;

    invoke-static {v0, p1}, Landroidx/camera/core/f;->X(Landroidx/camera/core/f$a;Landroidx/camera/core/o;)V

    return-void
.end method
