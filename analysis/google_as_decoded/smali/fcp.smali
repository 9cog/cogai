.class final Lfcp;
.super Logp;
.source "PG"

# interfaces
.implements Loft;


# instance fields
.field final synthetic a:Ljava/lang/String;

.field private final synthetic b:I


# direct methods
.method public constructor <init>(I)V
    .locals 0

    .line 1
    iput p1, p0, Lfcp;->b:I

    const-string p1, "DELETE FROM echo_events where length(blob) > 5000"

    iput-object p1, p0, Lfcp;->a:Ljava/lang/String;

    const/4 p1, 0x1

    invoke-direct {p0, p1}, Logp;-><init>(I)V

    return-void
.end method

.method public constructor <init>(I[B)V
    .locals 0

    .line 2
    iput p1, p0, Lfcp;->b:I

    const-string p1, "DELETE FROM echo_events"

    iput-object p1, p0, Lfcp;->a:Ljava/lang/String;

    const/4 p1, 0x1

    invoke-direct {p0, p1}, Logp;-><init>(I)V

    return-void
.end method

.method public constructor <init>(I[C)V
    .locals 0

    .line 3
    iput p1, p0, Lfcp;->b:I

    const-string p1, "SELECT * FROM echo_events ORDER BY trigger_time asc; "

    iput-object p1, p0, Lfcp;->a:Ljava/lang/String;

    const/4 p1, 0x1

    invoke-direct {p0, p1}, Logp;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final synthetic a(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 14

    .line 1
    iget v0, p0, Lfcp;->b:I

    .line 2
    .line 3
    const-string v1, "_connection"

    .line 4
    .line 5
    if-eqz v0, :cond_2

    .line 6
    .line 7
    const/4 v2, 0x1

    .line 8
    if-eq v0, v2, :cond_1

    .line 9
    .line 10
    check-cast p1, Lbdx;

    .line 11
    .line 12
    invoke-static {p1, v1}, Logo;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 13
    .line 14
    .line 15
    iget-object p0, p0, Lfcp;->a:Ljava/lang/String;

    .line 16
    .line 17
    invoke-virtual {p1, p0}, Lbdx;->l(Ljava/lang/String;)Laih;

    .line 18
    .line 19
    .line 20
    move-result-object p0

    .line 21
    :try_start_0
    const-string p1, "event_id"

    .line 22
    .line 23
    invoke-static {p0, p1}, Lwn;->w(Lajk;Ljava/lang/String;)I

    .line 24
    .line 25
    .line 26
    move-result p1

    .line 27
    const-string v0, "entity_type"

    .line 28
    .line 29
    invoke-static {p0, v0}, Lwn;->w(Lajk;Ljava/lang/String;)I

    .line 30
    .line 31
    .line 32
    move-result v0

    .line 33
    const-string v1, "entity_version"

    .line 34
    .line 35
    invoke-static {p0, v1}, Lwn;->w(Lajk;Ljava/lang/String;)I

    .line 36
    .line 37
    .line 38
    move-result v1

    .line 39
    const-string v2, "trigger_time"

    .line 40
    .line 41
    invoke-static {p0, v2}, Lwn;->w(Lajk;Ljava/lang/String;)I

    .line 42
    .line 43
    .line 44
    move-result v2

    .line 45
    const-string v3, "blob"

    .line 46
    .line 47
    invoke-static {p0, v3}, Lwn;->w(Lajk;Ljava/lang/String;)I

    .line 48
    .line 49
    .line 50
    move-result v3

    .line 51
    new-instance v4, Ljava/util/ArrayList;

    .line 52
    .line 53
    invoke-direct {v4}, Ljava/util/ArrayList;-><init>()V

    .line 54
    .line 55
    .line 56
    :goto_0
    invoke-interface {p0}, Lajk;->m()Z

    .line 57
    .line 58
    .line 59
    move-result v5

    .line 60
    if-eqz v5, :cond_0

    .line 61
    .line 62
    invoke-interface {p0, p1}, Lajk;->c(I)J

    .line 63
    .line 64
    .line 65
    move-result-wide v5

    .line 66
    long-to-int v8, v5

    .line 67
    invoke-interface {p0, v0}, Lajk;->c(I)J

    .line 68
    .line 69
    .line 70
    move-result-wide v5

    .line 71
    long-to-int v9, v5

    .line 72
    invoke-interface {p0, v1}, Lajk;->c(I)J

    .line 73
    .line 74
    .line 75
    move-result-wide v5

    .line 76
    long-to-int v10, v5

    .line 77
    invoke-interface {p0, v2}, Lajk;->c(I)J

    .line 78
    .line 79
    .line 80
    move-result-wide v11

    .line 81
    invoke-interface {p0, v3}, Lajk;->n(I)[B

    .line 82
    .line 83
    .line 84
    move-result-object v13

    .line 85
    new-instance v5, Lfcs;

    .line 86
    .line 87
    move-object v7, v5

    .line 88
    invoke-direct/range {v7 .. v13}, Lfcs;-><init>(IIIJ[B)V

    .line 89
    .line 90
    .line 91
    invoke-interface {v4, v5}, Ljava/util/List;->add(Ljava/lang/Object;)Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 92
    .line 93
    .line 94
    goto :goto_0

    .line 95
    :cond_0
    invoke-interface {p0}, Lajk;->j()V

    .line 96
    .line 97
    .line 98
    return-object v4

    .line 99
    :catchall_0
    move-exception p1

    .line 100
    invoke-interface {p0}, Lajk;->j()V

    .line 101
    .line 102
    .line 103
    throw p1

    .line 104
    :cond_1
    check-cast p1, Lbdx;

    .line 105
    .line 106
    invoke-static {p1, v1}, Logo;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 107
    .line 108
    .line 109
    iget-object p0, p0, Lfcp;->a:Ljava/lang/String;

    .line 110
    .line 111
    invoke-virtual {p1, p0}, Lbdx;->l(Ljava/lang/String;)Laih;

    .line 112
    .line 113
    .line 114
    move-result-object p0

    .line 115
    :try_start_1
    invoke-interface {p0}, Lajk;->m()Z
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 116
    .line 117
    .line 118
    invoke-interface {p0}, Lajk;->j()V

    .line 119
    .line 120
    .line 121
    sget-object p0, Locn;->a:Locn;

    .line 122
    .line 123
    return-object p0

    .line 124
    :catchall_1
    move-exception p1

    .line 125
    invoke-interface {p0}, Lajk;->j()V

    .line 126
    .line 127
    .line 128
    throw p1

    .line 129
    :cond_2
    check-cast p1, Lbdx;

    .line 130
    .line 131
    invoke-static {p1, v1}, Logo;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 132
    .line 133
    .line 134
    iget-object p0, p0, Lfcp;->a:Ljava/lang/String;

    .line 135
    .line 136
    invoke-virtual {p1, p0}, Lbdx;->l(Ljava/lang/String;)Laih;

    .line 137
    .line 138
    .line 139
    move-result-object p0

    .line 140
    :try_start_2
    invoke-interface {p0}, Lajk;->m()Z
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_2

    .line 141
    .line 142
    .line 143
    invoke-interface {p0}, Lajk;->j()V

    .line 144
    .line 145
    .line 146
    sget-object p0, Locn;->a:Locn;

    .line 147
    .line 148
    return-object p0

    .line 149
    :catchall_2
    move-exception p1

    .line 150
    invoke-interface {p0}, Lajk;->j()V

    .line 151
    .line 152
    .line 153
    throw p1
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
