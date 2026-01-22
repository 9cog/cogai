.class public final synthetic Lh0/y;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic e:Lh0/z;

.field public final synthetic f:Lx/n0$a;

.field public final synthetic g:Landroidx/concurrent/futures/c$a;


# direct methods
.method public synthetic constructor <init>(Lh0/z;Lx/n0$a;Landroidx/concurrent/futures/c$a;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lh0/y;->e:Lh0/z;

    iput-object p2, p0, Lh0/y;->f:Lx/n0$a;

    iput-object p3, p0, Lh0/y;->g:Landroidx/concurrent/futures/c$a;

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 3

    iget-object v0, p0, Lh0/y;->e:Lh0/z;

    iget-object v1, p0, Lh0/y;->f:Lx/n0$a;

    iget-object v2, p0, Lh0/y;->g:Landroidx/concurrent/futures/c$a;

    invoke-static {v0, v1, v2}, Lh0/z;->a(Lh0/z;Lx/n0$a;Landroidx/concurrent/futures/c$a;)V

    return-void
.end method
