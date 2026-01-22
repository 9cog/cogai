.class final Letq;
.super Logp;
.source "PG"

# interfaces
.implements Loft;


# instance fields
.field final synthetic a:Ljava/lang/String;


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    const-string v0, "SELECT * FROM fa_score_p_query ORDER BY trigger_time asc, result_type asc; "

    .line 2
    .line 3
    iput-object v0, p0, Letq;->a:Ljava/lang/String;

    .line 4
    .line 5
    const/4 v0, 0x1

    .line 6
    invoke-direct {p0, v0}, Logp;-><init>(I)V

    .line 7
    .line 8
    .line 9
    return-void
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


# virtual methods
.method public final synthetic a(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 13

    .line 1
    check-cast p1, Lbdx;

    .line 2
    .line 3
    const-string v0, "_connection"

    .line 4
    .line 5
    invoke-static {p1, v0}, Logo;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    iget-object p0, p0, Letq;->a:Ljava/lang/String;

    .line 9
    .line 10
    invoke-virtual {p1, p0}, Lbdx;->l(Ljava/lang/String;)Laih;

    .line 11
    .line 12
    .line 13
    move-result-object p0

    .line 14
    :try_start_0
    const-string p1, "fa_score_p_query_id"

    .line 15
    .line 16
    invoke-static {p0, p1}, Lwn;->w(Lajk;Ljava/lang/String;)I

    .line 17
    .line 18
    .line 19
    move-result p1

    .line 20
    const-string v0, "trigger_time"

    .line 21
    .line 22
    invoke-static {p0, v0}, Lwn;->w(Lajk;Ljava/lang/String;)I

    .line 23
    .line 24
    .line 25
    move-result v0

    .line 26
    const-string v1, "result_type"

    .line 27
    .line 28
    invoke-static {p0, v1}, Lwn;->w(Lajk;Ljava/lang/String;)I

    .line 29
    .line 30
    .line 31
    move-result v1

    .line 32
    const-string v2, "query"

    .line 33
    .line 34
    invoke-static {p0, v2}, Lwn;->w(Lajk;Ljava/lang/String;)I

    .line 35
    .line 36
    .line 37
    move-result v2

    .line 38
    const-string v3, "probability"

    .line 39
    .line 40
    invoke-static {p0, v3}, Lwn;->w(Lajk;Ljava/lang/String;)I

    .line 41
    .line 42
    .line 43
    move-result v3

    .line 44
    new-instance v4, Ljava/util/ArrayList;

    .line 45
    .line 46
    invoke-direct {v4}, Ljava/util/ArrayList;-><init>()V

    .line 47
    .line 48
    .line 49
    :goto_0
    invoke-interface {p0}, Lajk;->m()Z

    .line 50
    .line 51
    .line 52
    move-result v5

    .line 53
    if-eqz v5, :cond_1

    .line 54
    .line 55
    invoke-interface {p0, p1}, Lajk;->l(I)Z

    .line 56
    .line 57
    .line 58
    move-result v5

    .line 59
    if-eqz v5, :cond_0

    .line 60
    .line 61
    const/4 v5, 0x0

    .line 62
    :goto_1
    move-object v7, v5

    .line 63
    goto :goto_2

    .line 64
    :cond_0
    invoke-interface {p0, p1}, Lajk;->c(I)J

    .line 65
    .line 66
    .line 67
    move-result-wide v5

    .line 68
    long-to-int v5, v5

    .line 69
    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 70
    .line 71
    .line 72
    move-result-object v5

    .line 73
    goto :goto_1

    .line 74
    :goto_2
    invoke-interface {p0, v0}, Lajk;->c(I)J

    .line 75
    .line 76
    .line 77
    move-result-wide v8

    .line 78
    invoke-interface {p0, v1}, Lajk;->c(I)J

    .line 79
    .line 80
    .line 81
    move-result-wide v5

    .line 82
    long-to-int v10, v5

    .line 83
    invoke-interface {p0, v2}, Lajk;->e(I)Ljava/lang/String;

    .line 84
    .line 85
    .line 86
    move-result-object v11

    .line 87
    invoke-interface {p0, v3}, Lajk;->a(I)D

    .line 88
    .line 89
    .line 90
    move-result-wide v5

    .line 91
    double-to-float v12, v5

    .line 92
    new-instance v5, Lets;

    .line 93
    .line 94
    move-object v6, v5

    .line 95
    invoke-direct/range {v6 .. v12}, Lets;-><init>(Ljava/lang/Integer;JILjava/lang/String;F)V

    .line 96
    .line 97
    .line 98
    invoke-interface {v4, v5}, Ljava/util/List;->add(Ljava/lang/Object;)Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 99
    .line 100
    .line 101
    goto :goto_0

    .line 102
    :cond_1
    invoke-interface {p0}, Lajk;->j()V

    .line 103
    .line 104
    .line 105
    return-object v4

    .line 106
    :catchall_0
    move-exception p1

    .line 107
    invoke-interface {p0}, Lajk;->j()V

    .line 108
    .line 109
    .line 110
    throw p1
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
