.class public final synthetic Lx/k1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic e:Lw0/a;

.field public final synthetic f:Landroid/view/Surface;


# direct methods
.method public synthetic constructor <init>(Lw0/a;Landroid/view/Surface;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lx/k1;->e:Lw0/a;

    iput-object p2, p0, Lx/k1;->f:Landroid/view/Surface;

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 2

    iget-object v0, p0, Lx/k1;->e:Lw0/a;

    iget-object v1, p0, Lx/k1;->f:Landroid/view/Surface;

    invoke-static {v0, v1}, Lx/l1;->d(Lw0/a;Landroid/view/Surface;)V

    return-void
.end method
