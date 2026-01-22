.class public final synthetic Ljhx;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Llzc;


# instance fields
.field public final synthetic a:Lnzn;


# direct methods
.method public synthetic constructor <init>(Lnzn;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Ljhx;->a:Lnzn;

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
.method public final a(Ljava/lang/Object;)Lman;
    .locals 1

    .line 1
    check-cast p1, Ljif;

    .line 2
    .line 3
    new-instance v0, Ljie;

    .line 4
    .line 5
    iget-object p0, p0, Ljhx;->a:Lnzn;

    .line 6
    .line 7
    invoke-direct {v0, p0, p1}, Ljie;-><init>(Lnzn;Ljif;)V

    .line 8
    .line 9
    .line 10
    iget-object p0, p0, Lnzn;->c:Ljava/lang/Object;

    .line 11
    .line 12
    check-cast p0, Ljgz;

    .line 13
    .line 14
    invoke-virtual {p0}, Ljgz;->b()Lmar;

    .line 15
    .line 16
    .line 17
    move-result-object p0

    .line 18
    invoke-static {v0, p0}, Lmgb;->M(Ljava/util/concurrent/Callable;Ljava/util/concurrent/Executor;)Lman;

    .line 19
    .line 20
    .line 21
    move-result-object p0

    .line 22
    return-object p0
    .line 23
    .line 24
    .line 25
.end method
