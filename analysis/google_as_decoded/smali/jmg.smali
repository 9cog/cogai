.class public final synthetic Ljmg;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Llzb;


# instance fields
.field public final synthetic a:Ljmn;

.field public final synthetic b:Lman;

.field public final synthetic c:Lman;


# direct methods
.method public synthetic constructor <init>(Ljmn;Lman;Lman;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Ljmg;->a:Ljmn;

    .line 5
    .line 6
    iput-object p2, p0, Ljmg;->b:Lman;

    .line 7
    .line 8
    iput-object p3, p0, Ljmg;->c:Lman;

    .line 9
    .line 10
    return-void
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
    .line 51
    .line 52
    .line 53
    .line 54
    .line 55
    .line 56
    .line 57
    .line 58
    .line 59
    .line 60
    .line 61
    .line 62
    .line 63
    .line 64
    .line 65
    .line 66
    .line 67
    .line 68
    .line 69
    .line 70
    .line 71
    .line 72
    .line 73
    .line 74
    .line 75
    .line 76
    .line 77
    .line 78
    .line 79
    .line 80
    .line 81
    .line 82
    .line 83
    .line 84
    .line 85
    .line 86
    .line 87
    .line 88
    .line 89
    .line 90
    .line 91
    .line 92
    .line 93
    .line 94
    .line 95
    .line 96
    .line 97
.end method


# virtual methods
.method public final a()Lman;
    .locals 4

    .line 1
    iget-object v0, p0, Ljmg;->b:Lman;

    .line 2
    .line 3
    invoke-static {v0}, Lmgb;->P(Ljava/util/concurrent/Future;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Llgq;

    .line 8
    .line 9
    iget-object v1, p0, Ljmg;->c:Lman;

    .line 10
    .line 11
    invoke-static {v1}, Lmgb;->P(Ljava/util/concurrent/Future;)Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    move-result-object v1

    .line 15
    check-cast v1, Llgq;

    .line 16
    .line 17
    new-instance v2, Llhx;

    .line 18
    .line 19
    invoke-direct {v2}, Llhx;-><init>()V

    .line 20
    .line 21
    .line 22
    invoke-virtual {v2, v0}, Llhx;->i(Ljava/lang/Iterable;)V

    .line 23
    .line 24
    .line 25
    invoke-virtual {v2, v1}, Llhx;->i(Ljava/lang/Iterable;)V

    .line 26
    .line 27
    .line 28
    invoke-virtual {v2}, Llhx;->g()Llhz;

    .line 29
    .line 30
    .line 31
    move-result-object v0

    .line 32
    iget-object p0, p0, Ljmg;->a:Ljmn;

    .line 33
    .line 34
    iget-object v2, p0, Ljmn;->c:Ljlv;

    .line 35
    .line 36
    invoke-virtual {v2, v0}, Ljlv;->d(Llhz;)Lman;

    .line 37
    .line 38
    .line 39
    move-result-object v0

    .line 40
    new-instance v2, Ljmf;

    .line 41
    .line 42
    const/4 v3, 0x1

    .line 43
    invoke-direct {v2, v1, v3}, Ljmf;-><init>(Ljava/lang/Object;I)V

    .line 44
    .line 45
    .line 46
    iget-object p0, p0, Ljmn;->b:Lmaq;

    .line 47
    .line 48
    invoke-static {v0, v2, p0}, Lknj;->D(Lman;Llzc;Ljava/util/concurrent/Executor;)Lman;

    .line 49
    .line 50
    .line 51
    move-result-object p0

    .line 52
    return-object p0
    .line 53
    .line 54
    .line 55
    .line 56
    .line 57
    .line 58
    .line 59
.end method
