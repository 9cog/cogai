.class public final Laxp;
.super Logp;
.source "PG"

# interfaces
.implements Lofi;


# instance fields
.field final synthetic a:Lask;

.field final synthetic b:Ljava/lang/Object;

.field private final synthetic c:I


# direct methods
.method public constructor <init>(Lask;Ljava/lang/Object;I)V
    .locals 0

    .line 1
    iput p3, p0, Laxp;->c:I

    iput-object p1, p0, Laxp;->a:Lask;

    iput-object p2, p0, Laxp;->b:Ljava/lang/Object;

    const/4 p1, 0x0

    invoke-direct {p0, p1}, Logp;-><init>(I)V

    return-void
.end method

.method public constructor <init>(Ljava/lang/String;Lask;I)V
    .locals 0

    .line 2
    iput p3, p0, Laxp;->c:I

    iput-object p1, p0, Laxp;->b:Ljava/lang/Object;

    iput-object p2, p0, Laxp;->a:Lask;

    const/4 p1, 0x0

    invoke-direct {p0, p1}, Logp;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final synthetic a()Ljava/lang/Object;
    .locals 5

    .line 1
    iget v0, p0, Laxp;->c:I

    .line 2
    .line 3
    if-eqz v0, :cond_1

    .line 4
    .line 5
    const/4 v1, 0x1

    .line 6
    const-string v2, "workManagerImpl.workDatabase"

    .line 7
    .line 8
    if-eq v0, v1, :cond_0

    .line 9
    .line 10
    iget-object v0, p0, Laxp;->a:Lask;

    .line 11
    .line 12
    iget-object v0, v0, Lask;->d:Landroidx/work/impl/WorkDatabase;

    .line 13
    .line 14
    invoke-static {v0, v2}, Logo;->d(Ljava/lang/Object;Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    iget-object v1, p0, Laxp;->a:Lask;

    .line 18
    .line 19
    iget-object v2, p0, Laxp;->b:Ljava/lang/Object;

    .line 20
    .line 21
    new-instance v3, Laxq;

    .line 22
    .line 23
    check-cast v2, Ljava/lang/String;

    .line 24
    .line 25
    const/4 v4, 0x0

    .line 26
    invoke-direct {v3, v0, v2, v1, v4}, Laxq;-><init>(Landroidx/work/impl/WorkDatabase;Ljava/lang/String;Lask;I)V

    .line 27
    .line 28
    .line 29
    invoke-virtual {v0, v3}, Lagp;->r(Ljava/lang/Runnable;)V

    .line 30
    .line 31
    .line 32
    iget-object p0, p0, Laxp;->a:Lask;

    .line 33
    .line 34
    invoke-static {p0}, Lwn;->B(Lask;)V

    .line 35
    .line 36
    .line 37
    sget-object p0, Locn;->a:Locn;

    .line 38
    .line 39
    return-object p0

    .line 40
    :cond_0
    iget-object v0, p0, Laxp;->a:Lask;

    .line 41
    .line 42
    iget-object v0, v0, Lask;->d:Landroidx/work/impl/WorkDatabase;

    .line 43
    .line 44
    invoke-static {v0, v2}, Logo;->d(Ljava/lang/Object;Ljava/lang/String;)V

    .line 45
    .line 46
    .line 47
    iget-object v1, p0, Laxp;->b:Ljava/lang/Object;

    .line 48
    .line 49
    new-instance v2, Laxo;

    .line 50
    .line 51
    iget-object v3, p0, Laxp;->a:Lask;

    .line 52
    .line 53
    check-cast v1, Ljava/util/UUID;

    .line 54
    .line 55
    invoke-direct {v2, v3, v1}, Laxo;-><init>(Lask;Ljava/util/UUID;)V

    .line 56
    .line 57
    .line 58
    invoke-virtual {v0, v2}, Lagp;->r(Ljava/lang/Runnable;)V

    .line 59
    .line 60
    .line 61
    iget-object p0, p0, Laxp;->a:Lask;

    .line 62
    .line 63
    invoke-static {p0}, Lwn;->B(Lask;)V

    .line 64
    .line 65
    .line 66
    sget-object p0, Locn;->a:Locn;

    .line 67
    .line 68
    return-object p0

    .line 69
    :cond_1
    iget-object v0, p0, Laxp;->a:Lask;

    .line 70
    .line 71
    iget-object v1, p0, Laxp;->b:Ljava/lang/Object;

    .line 72
    .line 73
    check-cast v1, Ljava/lang/String;

    .line 74
    .line 75
    invoke-static {v1, v0}, Lwn;->A(Ljava/lang/String;Lask;)V

    .line 76
    .line 77
    .line 78
    iget-object p0, p0, Laxp;->a:Lask;

    .line 79
    .line 80
    invoke-static {p0}, Lwn;->B(Lask;)V

    .line 81
    .line 82
    .line 83
    sget-object p0, Locn;->a:Locn;

    .line 84
    .line 85
    return-object p0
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
.end method
