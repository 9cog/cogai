.class public final synthetic Lx5/y;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic e:Lx5/k;

.field public final synthetic f:Lw3/m;


# direct methods
.method public synthetic constructor <init>(Lx5/k;Lw3/m;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lx5/y;->e:Lx5/k;

    iput-object p2, p0, Lx5/y;->f:Lw3/m;

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 2

    iget-object v0, p0, Lx5/y;->e:Lx5/k;

    iget-object v1, p0, Lx5/y;->f:Lw3/m;

    invoke-virtual {v0, v1}, Lx5/k;->h(Lw3/m;)V

    return-void
.end method
