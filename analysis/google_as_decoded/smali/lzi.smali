.class public final Llzi;
.super Llyw;
.source "PG"


# instance fields
.field private b:Llzh;


# direct methods
.method public constructor <init>(Llgh;ZLjava/util/concurrent/Executor;Ljava/util/concurrent/Callable;)V
    .locals 1

    const/4 v0, 0x0

    .line 4
    invoke-direct {p0, p1, p2, v0}, Llyw;-><init>(Llgh;ZZ)V

    new-instance p1, Llzg;

    .line 5
    invoke-direct {p1, p0, p4, p3}, Llzg;-><init>(Llzi;Ljava/util/concurrent/Callable;Ljava/util/concurrent/Executor;)V

    iput-object p1, p0, Llzi;->b:Llzh;

    .line 6
    invoke-virtual {p0}, Llyw;->q()V

    return-void
.end method

.method public constructor <init>(Llgh;ZLjava/util/concurrent/Executor;Llzb;)V
    .locals 1

    const/4 v0, 0x0

    .line 1
    invoke-direct {p0, p1, p2, v0}, Llyw;-><init>(Llgh;ZZ)V

    new-instance p1, Llzf;

    .line 2
    invoke-direct {p1, p0, p4, p3}, Llzf;-><init>(Llzi;Llzb;Ljava/util/concurrent/Executor;)V

    iput-object p1, p0, Llzi;->b:Llzh;

    .line 3
    invoke-virtual {p0}, Llyw;->q()V

    return-void
.end method

.method static bridge synthetic t(Llzi;)V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    iput-object v0, p0, Llzi;->b:Llzh;

    .line 3
    .line 4
    return-void
    .line 5
    .line 6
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
.method public final f(ILjava/lang/Object;)V
    .locals 0

    .line 1
    return-void
    .line 2
    .line 3
    .line 4
    .line 5
    .line 6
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

.method public final h()V
    .locals 0

    .line 1
    iget-object p0, p0, Llzi;->b:Llzh;

    .line 2
    .line 3
    if-eqz p0, :cond_0

    .line 4
    .line 5
    invoke-virtual {p0}, Llzh;->f()V

    .line 6
    .line 7
    .line 8
    :cond_0
    return-void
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
.end method

.method protected final l()V
    .locals 0

    .line 1
    iget-object p0, p0, Llzi;->b:Llzh;

    .line 2
    .line 3
    if-eqz p0, :cond_0

    .line 4
    .line 5
    invoke-virtual {p0}, Lmal;->h()V

    .line 6
    .line 7
    .line 8
    :cond_0
    return-void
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
.end method

.method public final s(Llyv;)V
    .locals 1

    .line 1
    invoke-super {p0, p1}, Llyw;->s(Llyv;)V

    .line 2
    .line 3
    .line 4
    sget-object v0, Llyv;->a:Llyv;

    .line 5
    .line 6
    if-ne p1, v0, :cond_0

    .line 7
    .line 8
    const/4 p1, 0x0

    .line 9
    iput-object p1, p0, Llzi;->b:Llzh;

    .line 10
    .line 11
    :cond_0
    return-void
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
