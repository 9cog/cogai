.class public final synthetic Ldzu;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Ljava/util/function/Function;


# instance fields
.field public final synthetic a:Ldzx;

.field public final synthetic b:Ldzo;

.field public final synthetic c:Ldzc;


# direct methods
.method public synthetic constructor <init>(Ldzx;Ldzo;Ldzc;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Ldzu;->a:Ldzx;

    .line 5
    .line 6
    iput-object p2, p0, Ldzu;->b:Ldzo;

    .line 7
    .line 8
    iput-object p3, p0, Ldzu;->c:Ldzc;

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
.method public final synthetic andThen(Ljava/util/function/Function;)Ljava/util/function/Function;
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lj$/util/function/Function$-CC;->$default$andThen(Ljava/util/function/Function;Ljava/util/function/Function;)Ljava/util/function/Function;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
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

.method public final apply(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 9

    .line 1
    move-object v5, p1

    .line 2
    check-cast v5, Ldzn;

    .line 3
    .line 4
    iget-object p1, v5, Ldzn;->a:Ljava/lang/String;

    .line 5
    .line 6
    const/4 v0, 0x0

    .line 7
    const/4 v6, 0x1

    .line 8
    invoke-static {p1, v0, p1, v6}, Lhql;->b(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;I)Lmnu;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    iget-object v3, p0, Ldzu;->b:Ldzo;

    .line 13
    .line 14
    iget-object v4, p0, Ldzu;->c:Ldzc;

    .line 15
    .line 16
    iget-boolean v0, v4, Ldzc;->f:Z

    .line 17
    .line 18
    if-eqz v0, :cond_0

    .line 19
    .line 20
    invoke-interface {v3}, Ldzo;->l()Lman;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    goto :goto_0

    .line 25
    :cond_0
    invoke-static {}, Lj$/util/Optional;->empty()Lj$/util/Optional;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    invoke-static {v0}, Lmgb;->I(Ljava/lang/Object;)Lman;

    .line 30
    .line 31
    .line 32
    move-result-object v0

    .line 33
    :goto_0
    iget-object p0, p0, Ldzu;->a:Ldzx;

    .line 34
    .line 35
    invoke-static {v0}, Lmaf;->q(Lman;)Lmaf;

    .line 36
    .line 37
    .line 38
    move-result-object v7

    .line 39
    new-instance v8, Leaf;

    .line 40
    .line 41
    iget-object p0, p0, Ldzx;->a:Lbdy;

    .line 42
    .line 43
    move-object v0, v8

    .line 44
    move-object v1, p0

    .line 45
    move-object v2, p1

    .line 46
    invoke-direct/range {v0 .. v5}, Leaf;-><init>(Lbdy;Lmnu;Ldzo;Ldzc;Ldzn;)V

    .line 47
    .line 48
    .line 49
    iget-object v0, p0, Lbdy;->a:Ljava/lang/Object;

    .line 50
    .line 51
    invoke-static {v7, v8, v0}, Llys;->h(Lman;Llzc;Ljava/util/concurrent/Executor;)Lman;

    .line 52
    .line 53
    .line 54
    move-result-object v0

    .line 55
    new-instance v1, Leak;

    .line 56
    .line 57
    invoke-direct {v1, p1, v6}, Leak;-><init>(Lmnu;I)V

    .line 58
    .line 59
    .line 60
    iget-object p0, p0, Lbdy;->a:Ljava/lang/Object;

    .line 61
    .line 62
    invoke-static {v0, v1, p0}, Llys;->g(Lman;Lkza;Ljava/util/concurrent/Executor;)Lman;

    .line 63
    .line 64
    .line 65
    move-result-object p0

    .line 66
    return-object p0
    .line 67
    .line 68
    .line 69
.end method

.method public final synthetic compose(Ljava/util/function/Function;)Ljava/util/function/Function;
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lj$/util/function/Function$-CC;->$default$compose(Ljava/util/function/Function;Ljava/util/function/Function;)Ljava/util/function/Function;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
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
