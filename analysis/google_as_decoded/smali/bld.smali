.class final Lbld;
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
    iput p1, p0, Lbld;->b:I

    const-string p1, "DELETE FROM action_invocations"

    iput-object p1, p0, Lbld;->a:Ljava/lang/String;

    const/4 p1, 0x1

    invoke-direct {p0, p1}, Logp;-><init>(I)V

    return-void
.end method

.method public constructor <init>(I[B)V
    .locals 0

    .line 2
    iput p1, p0, Lbld;->b:I

    const-string p1, "SELECT COUNT(*) FROM action_invocations"

    iput-object p1, p0, Lbld;->a:Ljava/lang/String;

    const/4 p1, 0x1

    invoke-direct {p0, p1}, Logp;-><init>(I)V

    return-void
.end method

.method public constructor <init>(I[C)V
    .locals 0

    .line 3
    iput p1, p0, Lbld;->b:I

    const-string p1, "SELECT * from action_invocations"

    iput-object p1, p0, Lbld;->a:Ljava/lang/String;

    const/4 p1, 0x1

    invoke-direct {p0, p1}, Logp;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final synthetic a(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 10

    .line 1
    iget v0, p0, Lbld;->b:I

    .line 2
    .line 3
    const-string v1, "_connection"

    .line 4
    .line 5
    if-eqz v0, :cond_3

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
    iget-object p0, p0, Lbld;->a:Ljava/lang/String;

    .line 16
    .line 17
    invoke-virtual {p1, p0}, Lbdx;->l(Ljava/lang/String;)Laih;

    .line 18
    .line 19
    .line 20
    move-result-object p0

    .line 21
    :try_start_0
    const-string p1, "app_key"

    .line 22
    .line 23
    invoke-static {p0, p1}, Lwn;->w(Lajk;Ljava/lang/String;)I

    .line 24
    .line 25
    .line 26
    move-result p1

    .line 27
    const-string v0, "frequency_score"

    .line 28
    .line 29
    invoke-static {p0, v0}, Lwn;->w(Lajk;Ljava/lang/String;)I

    .line 30
    .line 31
    .line 32
    move-result v0

    .line 33
    const-string v1, "last_invoke_time_in_millis"

    .line 34
    .line 35
    invoke-static {p0, v1}, Lwn;->w(Lajk;Ljava/lang/String;)I

    .line 36
    .line 37
    .line 38
    move-result v1

    .line 39
    new-instance v2, Ljava/util/ArrayList;

    .line 40
    .line 41
    invoke-direct {v2}, Ljava/util/ArrayList;-><init>()V

    .line 42
    .line 43
    .line 44
    :goto_0
    invoke-interface {p0}, Lajk;->m()Z

    .line 45
    .line 46
    .line 47
    move-result v3

    .line 48
    if-eqz v3, :cond_0

    .line 49
    .line 50
    invoke-interface {p0, p1}, Lajk;->e(I)Ljava/lang/String;

    .line 51
    .line 52
    .line 53
    move-result-object v5

    .line 54
    invoke-interface {p0, v0}, Lajk;->a(I)D

    .line 55
    .line 56
    .line 57
    move-result-wide v6

    .line 58
    invoke-interface {p0, v1}, Lajk;->c(I)J

    .line 59
    .line 60
    .line 61
    move-result-wide v8

    .line 62
    new-instance v3, Lbla;

    .line 63
    .line 64
    move-object v4, v3

    .line 65
    invoke-direct/range {v4 .. v9}, Lbla;-><init>(Ljava/lang/String;DJ)V

    .line 66
    .line 67
    .line 68
    invoke-interface {v2, v3}, Ljava/util/List;->add(Ljava/lang/Object;)Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 69
    .line 70
    .line 71
    goto :goto_0

    .line 72
    :cond_0
    invoke-interface {p0}, Lajk;->j()V

    .line 73
    .line 74
    .line 75
    return-object v2

    .line 76
    :catchall_0
    move-exception p1

    .line 77
    invoke-interface {p0}, Lajk;->j()V

    .line 78
    .line 79
    .line 80
    throw p1

    .line 81
    :cond_1
    check-cast p1, Lbdx;

    .line 82
    .line 83
    invoke-static {p1, v1}, Logo;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 84
    .line 85
    .line 86
    iget-object p0, p0, Lbld;->a:Ljava/lang/String;

    .line 87
    .line 88
    invoke-virtual {p1, p0}, Lbdx;->l(Ljava/lang/String;)Laih;

    .line 89
    .line 90
    .line 91
    move-result-object p0

    .line 92
    :try_start_1
    invoke-interface {p0}, Lajk;->m()Z

    .line 93
    .line 94
    .line 95
    move-result p1

    .line 96
    const/4 v0, 0x0

    .line 97
    if-eqz p1, :cond_2

    .line 98
    .line 99
    invoke-interface {p0, v0}, Lajk;->c(I)J

    .line 100
    .line 101
    .line 102
    move-result-wide v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 103
    long-to-int v0, v0

    .line 104
    :cond_2
    invoke-interface {p0}, Lajk;->j()V

    .line 105
    .line 106
    .line 107
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 108
    .line 109
    .line 110
    move-result-object p0

    .line 111
    return-object p0

    .line 112
    :catchall_1
    move-exception p1

    .line 113
    invoke-interface {p0}, Lajk;->j()V

    .line 114
    .line 115
    .line 116
    throw p1

    .line 117
    :cond_3
    check-cast p1, Lbdx;

    .line 118
    .line 119
    invoke-static {p1, v1}, Logo;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 120
    .line 121
    .line 122
    iget-object p0, p0, Lbld;->a:Ljava/lang/String;

    .line 123
    .line 124
    invoke-virtual {p1, p0}, Lbdx;->l(Ljava/lang/String;)Laih;

    .line 125
    .line 126
    .line 127
    move-result-object p0

    .line 128
    :try_start_2
    invoke-interface {p0}, Lajk;->m()Z
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_2

    .line 129
    .line 130
    .line 131
    invoke-interface {p0}, Lajk;->j()V

    .line 132
    .line 133
    .line 134
    sget-object p0, Locn;->a:Locn;

    .line 135
    .line 136
    return-object p0

    .line 137
    :catchall_2
    move-exception p1

    .line 138
    invoke-interface {p0}, Lajk;->j()V

    .line 139
    .line 140
    .line 141
    throw p1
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
