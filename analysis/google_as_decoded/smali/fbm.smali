.class final Lfbm;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Lhel;


# instance fields
.field final synthetic a:Lfbo;


# direct methods
.method public constructor <init>(Lfbo;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lfbm;->a:Lfbo;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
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
.method public final bridge synthetic m(Ljava/lang/Object;Ljava/lang/Object;)V
    .locals 2

    .line 1
    check-cast p1, Lgaa;

    .line 2
    .line 3
    iget-boolean v0, p1, Lgaa;->b:Z

    .line 4
    .line 5
    check-cast p2, Lgaa;

    .line 6
    .line 7
    iget-boolean p2, p2, Lgaa;->b:Z

    .line 8
    .line 9
    if-eq v0, p2, :cond_0

    .line 10
    .line 11
    iget-object p2, p0, Lfbm;->a:Lfbo;

    .line 12
    .line 13
    new-instance v0, Lfbl;

    .line 14
    .line 15
    const/4 v1, 0x0

    .line 16
    invoke-direct {v0, p0, p1, v1}, Lfbl;-><init>(Lfbm;Lgaa;I)V

    .line 17
    .line 18
    .line 19
    iget-object p0, p2, Lfbo;->b:Lmar;

    .line 20
    .line 21
    invoke-interface {p0, v0}, Lmar;->execute(Ljava/lang/Runnable;)V

    .line 22
    .line 23
    .line 24
    :cond_0
    return-void
    .line 25
    .line 26
    .line 27
    .line 28
    .line 29
    .line 30
    .line 31
    .line 32
    .line 33
    .line 34
    .line 35
    .line 36
    .line 37
    .line 38
    .line 39
    .line 40
    .line 41
    .line 42
    .line 43
    .line 44
    .line 45
    .line 46
    .line 47
    .line 48
    .line 49
    .line 50
.end method
