.class public final synthetic Ln6/k;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroidx/camera/core/f$a;


# instance fields
.field public final synthetic a:Ln6/t;


# direct methods
.method public synthetic constructor <init>(Ln6/t;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Ln6/k;->a:Ln6/t;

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

    iget-object v0, p0, Ln6/k;->a:Ln6/t;

    invoke-static {v0, p1}, Ln6/t;->h(Ln6/t;Landroidx/camera/core/o;)V

    return-void
.end method
