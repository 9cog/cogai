.class public final synthetic Ljik;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Llab;


# instance fields
.field public final synthetic a:Ljava/lang/Object;

.field private final synthetic b:I


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;I)V
    .locals 0

    .line 1
    iput p2, p0, Ljik;->b:I

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    iput-object p1, p0, Ljik;->a:Ljava/lang/Object;

    .line 7
    .line 8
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
.method public final a()Ljava/lang/Object;
    .locals 6

    .line 1
    iget v0, p0, Ljik;->b:I

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    iget-object p0, p0, Ljik;->a:Ljava/lang/Object;

    .line 6
    .line 7
    check-cast p0, Ljim;

    .line 8
    .line 9
    iget-object v0, p0, Ljim;->d:Llab;

    .line 10
    .line 11
    invoke-interface {v0}, Llab;->a()Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    check-cast v0, Lmar;

    .line 16
    .line 17
    invoke-static {v0}, Lhgz;->at(Ljava/lang/Object;)V

    .line 18
    .line 19
    .line 20
    iget-object v1, p0, Ljim;->c:Llab;

    .line 21
    .line 22
    invoke-interface {v1}, Llab;->a()Ljava/lang/Object;

    .line 23
    .line 24
    .line 25
    move-result-object v1

    .line 26
    check-cast v1, Lico;

    .line 27
    .line 28
    invoke-static {v1}, Lhgz;->at(Ljava/lang/Object;)V

    .line 29
    .line 30
    .line 31
    new-instance v2, Lnzi;

    .line 32
    .line 33
    const/4 v3, 0x0

    .line 34
    invoke-direct {v2, v3}, Lnzi;-><init>([B)V

    .line 35
    .line 36
    .line 37
    new-instance v3, Lhoa;

    .line 38
    .line 39
    invoke-direct {v3}, Lhoa;-><init>()V

    .line 40
    .line 41
    .line 42
    iput-object v3, v2, Lnzi;->b:Ljava/lang/Object;

    .line 43
    .line 44
    const/4 v3, 0x1

    .line 45
    new-array v3, v3, [Lhiv;

    .line 46
    .line 47
    sget-object v4, Lhnp;->i:Lhiv;

    .line 48
    .line 49
    const/4 v5, 0x0

    .line 50
    aput-object v4, v3, v5

    .line 51
    .line 52
    iput-object v3, v2, Lnzi;->c:[Ljava/lang/Object;

    .line 53
    .line 54
    iput-boolean v5, v2, Lnzi;->a:Z

    .line 55
    .line 56
    invoke-virtual {v2}, Lnzi;->d()Lhlf;

    .line 57
    .line 58
    .line 59
    move-result-object v2

    .line 60
    iget-object v1, v1, Lico;->a:Ljava/lang/Object;

    .line 61
    .line 62
    check-cast v1, Lhjr;

    .line 63
    .line 64
    invoke-virtual {v1, v2}, Lhjr;->b(Lhlf;)Lhpd;

    .line 65
    .line 66
    .line 67
    move-result-object v1

    .line 68
    invoke-static {v1}, Lico;->h(Lhpd;)Lman;

    .line 69
    .line 70
    .line 71
    move-result-object v1

    .line 72
    invoke-static {v1}, Lmaf;->q(Lman;)Lmaf;

    .line 73
    .line 74
    .line 75
    move-result-object v1

    .line 76
    new-instance v2, Ljih;

    .line 77
    .line 78
    invoke-direct {v2}, Ljih;-><init>()V

    .line 79
    .line 80
    .line 81
    const-class v3, Ljhg;

    .line 82
    .line 83
    invoke-static {v1, v3, v2, v0}, Llxz;->g(Lman;Ljava/lang/Class;Lkza;Ljava/util/concurrent/Executor;)Lman;

    .line 84
    .line 85
    .line 86
    move-result-object v1

    .line 87
    new-instance v2, Ljii;

    .line 88
    .line 89
    invoke-direct {v2, p0}, Ljii;-><init>(Ljim;)V

    .line 90
    .line 91
    .line 92
    invoke-static {v1, v2, v0}, Llys;->g(Lman;Lkza;Ljava/util/concurrent/Executor;)Lman;

    .line 93
    .line 94
    .line 95
    move-result-object p0

    .line 96
    new-instance v1, Ljij;

    .line 97
    .line 98
    invoke-direct {v1, p0}, Ljij;-><init>(Lman;)V

    .line 99
    .line 100
    .line 101
    invoke-interface {p0, v1, v0}, Lman;->c(Ljava/lang/Runnable;Ljava/util/concurrent/Executor;)V

    .line 102
    .line 103
    .line 104
    return-object p0

    .line 105
    :cond_0
    iget-object p0, p0, Ljik;->a:Ljava/lang/Object;

    .line 106
    .line 107
    invoke-interface {p0}, Llab;->a()Ljava/lang/Object;

    .line 108
    .line 109
    .line 110
    move-result-object p0

    .line 111
    check-cast p0, Lmar;

    .line 112
    .line 113
    invoke-static {p0}, Lhgz;->at(Ljava/lang/Object;)V

    .line 114
    .line 115
    .line 116
    new-instance v0, Ljil;

    .line 117
    .line 118
    invoke-direct {v0}, Ljil;-><init>()V

    .line 119
    .line 120
    .line 121
    const-wide/16 v1, 0x2710

    .line 122
    .line 123
    sget-object v3, Ljava/util/concurrent/TimeUnit;->MILLISECONDS:Ljava/util/concurrent/TimeUnit;

    .line 124
    .line 125
    invoke-interface {p0, v0, v1, v2, v3}, Lmar;->e(Ljava/util/concurrent/Callable;JLjava/util/concurrent/TimeUnit;)Lmap;

    .line 126
    .line 127
    .line 128
    move-result-object p0

    .line 129
    return-object p0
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
.end method
