.class public final synthetic Ljqi;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:Ljqk;


# direct methods
.method public synthetic constructor <init>(Ljqk;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Ljqi;->a:Ljqk;

    .line 5
    .line 6
    return-void
    .line 7
    .line 8
    .line 9
    .line 10
    .line 11
    .line 12
    .line 13
    .line 14
    .line 15
    .line 16
    .line 17
    .line 18
    .line 19
    .line 20
    .line 21
    .line 22
    .line 23
    .line 24
    .line 25
.end method


# virtual methods
.method public final run()V
    .locals 2

    .line 1
    new-instance v0, Ljqe;

    .line 2
    .line 3
    iget-object p0, p0, Ljqi;->a:Ljqk;

    .line 4
    .line 5
    const/4 v1, 0x1

    .line 6
    invoke-direct {v0, p0, v1}, Ljqe;-><init>(Ljqk;I)V

    .line 7
    .line 8
    .line 9
    iget-object v1, p0, Ljqk;->k:Lbdy;

    .line 10
    .line 11
    iget-object p0, p0, Ljqk;->e:Lmar;

    .line 12
    .line 13
    invoke-virtual {v1, v0, p0}, Lbdy;->p(Llzb;Ljava/util/concurrent/Executor;)Lman;

    .line 14
    .line 15
    .line 16
    return-void
    .line 17
    .line 18
.end method
