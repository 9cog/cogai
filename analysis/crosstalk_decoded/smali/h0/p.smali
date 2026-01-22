.class public final synthetic Lh0/p;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic e:Lh0/u;

.field public final synthetic f:Lx/z;

.field public final synthetic g:Lh0/e0;

.field public final synthetic h:Landroidx/concurrent/futures/c$a;


# direct methods
.method public synthetic constructor <init>(Lh0/u;Lx/z;Lh0/e0;Landroidx/concurrent/futures/c$a;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lh0/p;->e:Lh0/u;

    iput-object p2, p0, Lh0/p;->f:Lx/z;

    iput-object p3, p0, Lh0/p;->g:Lh0/e0;

    iput-object p4, p0, Lh0/p;->h:Landroidx/concurrent/futures/c$a;

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 4

    iget-object v0, p0, Lh0/p;->e:Lh0/u;

    iget-object v1, p0, Lh0/p;->f:Lx/z;

    iget-object v2, p0, Lh0/p;->g:Lh0/e0;

    iget-object v3, p0, Lh0/p;->h:Landroidx/concurrent/futures/c$a;

    invoke-static {v0, v1, v2, v3}, Lh0/u;->n(Lh0/u;Lx/z;Lh0/e0;Landroidx/concurrent/futures/c$a;)V

    return-void
.end method
