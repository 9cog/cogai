.class public final synthetic Lx/g1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic e:Lx/l1$i;

.field public final synthetic f:Lx/l1$h;


# direct methods
.method public synthetic constructor <init>(Lx/l1$i;Lx/l1$h;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lx/g1;->e:Lx/l1$i;

    iput-object p2, p0, Lx/g1;->f:Lx/l1$h;

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 2

    iget-object v0, p0, Lx/g1;->e:Lx/l1$i;

    iget-object v1, p0, Lx/g1;->f:Lx/l1$h;

    invoke-static {v0, v1}, Lx/l1;->b(Lx/l1$i;Lx/l1$h;)V

    return-void
.end method
