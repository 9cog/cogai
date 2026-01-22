.class public final Lp3/l0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lp3/i0;


# instance fields
.field final a:Ljava/util/List;


# direct methods
.method public constructor <init>(Landroid/content/Context;Lp3/k0;)V
    .locals 2

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    iput-object v0, p0, Lp3/l0;->a:Ljava/util/List;

    invoke-virtual {p2}, Lp3/k0;->c()Z

    move-result v1

    if-eqz v1, :cond_0

    new-instance v1, Lp3/t0;

    invoke-direct {v1, p1, p2}, Lp3/t0;-><init>(Landroid/content/Context;Lp3/k0;)V

    invoke-interface {v0, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    :cond_0
    return-void
.end method
