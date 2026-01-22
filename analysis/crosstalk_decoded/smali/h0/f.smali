.class public final synthetic Lh0/f;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic e:Lh0/u;

.field public final synthetic f:Lx/a1;


# direct methods
.method public synthetic constructor <init>(Lh0/u;Lx/a1;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lh0/f;->e:Lh0/u;

    iput-object p2, p0, Lh0/f;->f:Lx/a1;

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 2

    iget-object v0, p0, Lh0/f;->e:Lh0/u;

    iget-object v1, p0, Lh0/f;->f:Lx/a1;

    invoke-static {v0, v1}, Lh0/u;->f(Lh0/u;Lx/a1;)V

    return-void
.end method
