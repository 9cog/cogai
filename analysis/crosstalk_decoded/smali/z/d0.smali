.class public final synthetic Lz/d0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic e:Lz/f0;

.field public final synthetic f:Lx/j0;


# direct methods
.method public synthetic constructor <init>(Lz/f0;Lx/j0;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lz/d0;->e:Lz/f0;

    iput-object p2, p0, Lz/d0;->f:Lx/j0;

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 2

    iget-object v0, p0, Lz/d0;->e:Lz/f0;

    iget-object v1, p0, Lz/d0;->f:Lx/j0;

    invoke-static {v0, v1}, Lz/e0;->e(Lz/f0;Lx/j0;)V

    return-void
.end method
