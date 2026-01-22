.class public final synthetic Lh0/x0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic e:Lh0/z0;

.field public final synthetic f:Lx/l1;


# direct methods
.method public synthetic constructor <init>(Lh0/z0;Lx/l1;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lh0/x0;->e:Lh0/z0;

    iput-object p2, p0, Lh0/x0;->f:Lx/l1;

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 2

    iget-object v0, p0, Lh0/x0;->e:Lh0/z0;

    iget-object v1, p0, Lh0/x0;->f:Lx/l1;

    invoke-static {v0, v1}, Lh0/z0;->d(Lh0/z0;Lx/l1;)V

    return-void
.end method
