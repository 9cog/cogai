.class public final Lojg;
.super Lolq;
.source "PG"


# instance fields
.field public a:Loku;

.field public final b:Lojc;

.field final synthetic c:Lpar;

.field private final h:Lkotlinx/coroutines/CancellableContinuationImpl;


# direct methods
.method public constructor <init>(Lpar;Lkotlinx/coroutines/CancellableContinuationImpl;)V
    .locals 1

    .line 1
    iput-object p1, p0, Lojg;->c:Lpar;

    .line 2
    .line 3
    invoke-direct {p0}, Lolq;-><init>()V

    .line 4
    .line 5
    .line 6
    iput-object p2, p0, Lojg;->h:Lkotlinx/coroutines/CancellableContinuationImpl;

    .line 7
    .line 8
    sget-object p1, Lojd;->a:Lojd;

    .line 9
    .line 10
    new-instance p2, Lojc;

    .line 11
    .line 12
    const/4 v0, 0x0

    .line 13
    invoke-direct {p2, v0, p1}, Lojc;-><init>(Ljava/lang/Object;Logl;)V

    .line 14
    .line 15
    .line 16
    iput-object p2, p0, Lojg;->b:Lojc;

    .line 17
    .line 18
    return-void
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


# virtual methods
.method public final a(Ljava/lang/Throwable;)V
    .locals 4

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    iget-object v0, p0, Lojg;->h:Lkotlinx/coroutines/CancellableContinuationImpl;

    .line 4
    .line 5
    new-instance v1, Lojv;

    .line 6
    .line 7
    invoke-direct {v1, p1}, Lojv;-><init>(Ljava/lang/Throwable;)V

    .line 8
    .line 9
    .line 10
    invoke-virtual {v0, v1}, Lkotlinx/coroutines/CancellableContinuationImpl;->E(Ljava/lang/Object;)Lorr;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    if-eqz p1, :cond_2

    .line 15
    .line 16
    iget-object p1, p0, Lojg;->h:Lkotlinx/coroutines/CancellableContinuationImpl;

    .line 17
    .line 18
    invoke-virtual {p1}, Lkotlinx/coroutines/CancellableContinuationImpl;->B()V

    .line 19
    .line 20
    .line 21
    iget-object p0, p0, Lojg;->b:Lojc;

    .line 22
    .line 23
    iget-object p0, p0, Lojc;->a:Ljava/lang/Object;

    .line 24
    .line 25
    check-cast p0, Lojh;

    .line 26
    .line 27
    if-eqz p0, :cond_2

    .line 28
    .line 29
    invoke-virtual {p0}, Lojh;->a()V

    .line 30
    .line 31
    .line 32
    return-void

    .line 33
    :cond_0
    iget-object p1, p0, Lojg;->c:Lpar;

    .line 34
    .line 35
    iget-object p1, p1, Lpar;->a:Ljava/lang/Object;

    .line 36
    .line 37
    check-cast p1, Loja;

    .line 38
    .line 39
    invoke-virtual {p1}, Loja;->a()I

    .line 40
    .line 41
    .line 42
    move-result p1

    .line 43
    if-nez p1, :cond_2

    .line 44
    .line 45
    iget-object p1, p0, Lojg;->h:Lkotlinx/coroutines/CancellableContinuationImpl;

    .line 46
    .line 47
    iget-object p0, p0, Lojg;->c:Lpar;

    .line 48
    .line 49
    iget-object p0, p0, Lpar;->b:Ljava/lang/Object;

    .line 50
    .line 51
    new-instance v0, Ljava/util/ArrayList;

    .line 52
    .line 53
    check-cast p0, [Lokn;

    .line 54
    .line 55
    array-length v1, p0

    .line 56
    invoke-direct {v0, v1}, Ljava/util/ArrayList;-><init>(I)V

    .line 57
    .line 58
    .line 59
    const/4 v2, 0x0

    .line 60
    :goto_0
    if-ge v2, v1, :cond_1

    .line 61
    .line 62
    aget-object v3, p0, v2

    .line 63
    .line 64
    invoke-interface {v3}, Lokn;->bO()Ljava/lang/Object;

    .line 65
    .line 66
    .line 67
    move-result-object v3

    .line 68
    invoke-interface {v0, v3}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 69
    .line 70
    .line 71
    add-int/lit8 v2, v2, 0x1

    .line 72
    .line 73
    goto :goto_0

    .line 74
    :cond_1
    invoke-interface {p1, v0}, Loei;->bN(Ljava/lang/Object;)V

    .line 75
    .line 76
    .line 77
    :cond_2
    return-void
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
    .line 98
    .line 99
    .line 100
    .line 101
    .line 102
    .line 103
    .line 104
    .line 105
    .line 106
    .line 107
    .line 108
    .line 109
    .line 110
    .line 111
    .line 112
    .line 113
    .line 114
    .line 115
    .line 116
    .line 117
    .line 118
    .line 119
    .line 120
    .line 121
    .line 122
    .line 123
    .line 124
    .line 125
    .line 126
    .line 127
    .line 128
    .line 129
    .line 130
    .line 131
    .line 132
    .line 133
    .line 134
    .line 135
    .line 136
    .line 137
    .line 138
    .line 139
    .line 140
    .line 141
    .line 142
    .line 143
    .line 144
    .line 145
    .line 146
    .line 147
    .line 148
    .line 149
    .line 150
    .line 151
    .line 152
    .line 153
    .line 154
    .line 155
    .line 156
    .line 157
    .line 158
    .line 159
    .line 160
    .line 161
    .line 162
    .line 163
    .line 164
    .line 165
    .line 166
    .line 167
    .line 168
    .line 169
    .line 170
    .line 171
    .line 172
    .line 173
    .line 174
.end method

.method public final b()Z
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return p0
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
.end method
