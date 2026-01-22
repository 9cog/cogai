.class final Leuz;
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
    const-string v0, "SELECT * FROM echo_search_event ORDER BY trigger_time asc; "

    .line 2
    .line 3
    iput-object v0, p0, Leuz;->a:Ljava/lang/String;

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
    .locals 23

    .line 1
    move-object/from16 v0, p1

    .line 2
    .line 3
    check-cast v0, Lbdx;

    .line 4
    .line 5
    const-string v1, "_connection"

    .line 6
    .line 7
    invoke-static {v0, v1}, Logo;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    move-object/from16 v1, p0

    .line 11
    .line 12
    iget-object v1, v1, Leuz;->a:Ljava/lang/String;

    .line 13
    .line 14
    invoke-virtual {v0, v1}, Lbdx;->l(Ljava/lang/String;)Laih;

    .line 15
    .line 16
    .line 17
    move-result-object v1

    .line 18
    :try_start_0
    const-string v0, "echo_search_event_id"

    .line 19
    .line 20
    invoke-static {v1, v0}, Lwn;->w(Lajk;Ljava/lang/String;)I

    .line 21
    .line 22
    .line 23
    move-result v0

    .line 24
    const-string v2, "query"

    .line 25
    .line 26
    invoke-static {v1, v2}, Lwn;->w(Lajk;Ljava/lang/String;)I

    .line 27
    .line 28
    .line 29
    move-result v2

    .line 30
    const-string v3, "action_type"

    .line 31
    .line 32
    invoke-static {v1, v3}, Lwn;->w(Lajk;Ljava/lang/String;)I

    .line 33
    .line 34
    .line 35
    move-result v3

    .line 36
    const-string v4, "trigger_time"

    .line 37
    .line 38
    invoke-static {v1, v4}, Lwn;->w(Lajk;Ljava/lang/String;)I

    .line 39
    .line 40
    .line 41
    move-result v4

    .line 42
    const-string v5, "result_id"

    .line 43
    .line 44
    invoke-static {v1, v5}, Lwn;->w(Lajk;Ljava/lang/String;)I

    .line 45
    .line 46
    .line 47
    move-result v5

    .line 48
    const-string v6, "result_type_name"

    .line 49
    .line 50
    invoke-static {v1, v6}, Lwn;->w(Lajk;Ljava/lang/String;)I

    .line 51
    .line 52
    .line 53
    move-result v6

    .line 54
    const-string v7, "package_name"

    .line 55
    .line 56
    invoke-static {v1, v7}, Lwn;->w(Lajk;Ljava/lang/String;)I

    .line 57
    .line 58
    .line 59
    move-result v7

    .line 60
    const-string v8, "user_id"

    .line 61
    .line 62
    invoke-static {v1, v8}, Lwn;->w(Lajk;Ljava/lang/String;)I

    .line 63
    .line 64
    .line 65
    move-result v8

    .line 66
    const-string v9, "location"

    .line 67
    .line 68
    invoke-static {v1, v9}, Lwn;->w(Lajk;Ljava/lang/String;)I

    .line 69
    .line 70
    .line 71
    move-result v9

    .line 72
    new-instance v10, Ljava/util/ArrayList;

    .line 73
    .line 74
    invoke-direct {v10}, Ljava/util/ArrayList;-><init>()V

    .line 75
    .line 76
    .line 77
    :goto_0
    invoke-interface {v1}, Lajk;->m()Z

    .line 78
    .line 79
    .line 80
    move-result v11

    .line 81
    if-eqz v11, :cond_1

    .line 82
    .line 83
    invoke-interface {v1, v0}, Lajk;->l(I)Z

    .line 84
    .line 85
    .line 86
    move-result v11

    .line 87
    if-eqz v11, :cond_0

    .line 88
    .line 89
    const/4 v11, 0x0

    .line 90
    :goto_1
    move-object v13, v11

    .line 91
    goto :goto_2

    .line 92
    :cond_0
    invoke-interface {v1, v0}, Lajk;->c(I)J

    .line 93
    .line 94
    .line 95
    move-result-wide v11

    .line 96
    long-to-int v11, v11

    .line 97
    invoke-static {v11}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 98
    .line 99
    .line 100
    move-result-object v11

    .line 101
    goto :goto_1

    .line 102
    :goto_2
    invoke-interface {v1, v2}, Lajk;->e(I)Ljava/lang/String;

    .line 103
    .line 104
    .line 105
    move-result-object v14

    .line 106
    invoke-interface {v1, v3}, Lajk;->c(I)J

    .line 107
    .line 108
    .line 109
    move-result-wide v11

    .line 110
    long-to-int v15, v11

    .line 111
    invoke-interface {v1, v4}, Lajk;->c(I)J

    .line 112
    .line 113
    .line 114
    move-result-wide v16

    .line 115
    invoke-interface {v1, v5}, Lajk;->e(I)Ljava/lang/String;

    .line 116
    .line 117
    .line 118
    move-result-object v18

    .line 119
    invoke-interface {v1, v6}, Lajk;->e(I)Ljava/lang/String;

    .line 120
    .line 121
    .line 122
    move-result-object v19

    .line 123
    invoke-interface {v1, v7}, Lajk;->e(I)Ljava/lang/String;

    .line 124
    .line 125
    .line 126
    move-result-object v20

    .line 127
    invoke-interface {v1, v8}, Lajk;->c(I)J

    .line 128
    .line 129
    .line 130
    move-result-wide v11

    .line 131
    long-to-int v11, v11

    .line 132
    invoke-interface {v1, v9}, Lajk;->e(I)Ljava/lang/String;

    .line 133
    .line 134
    .line 135
    move-result-object v22

    .line 136
    new-instance v12, Levb;

    .line 137
    .line 138
    move-object/from16 p0, v12

    .line 139
    .line 140
    move-object/from16 v12, p0

    .line 141
    .line 142
    move/from16 v21, v11

    .line 143
    .line 144
    invoke-direct/range {v12 .. v22}, Levb;-><init>(Ljava/lang/Integer;Ljava/lang/String;IJLjava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)V

    .line 145
    .line 146
    .line 147
    move-object/from16 v11, p0

    .line 148
    .line 149
    invoke-interface {v10, v11}, Ljava/util/List;->add(Ljava/lang/Object;)Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 150
    .line 151
    .line 152
    goto :goto_0

    .line 153
    :cond_1
    invoke-interface {v1}, Lajk;->j()V

    .line 154
    .line 155
    .line 156
    return-object v10

    .line 157
    :catchall_0
    move-exception v0

    .line 158
    invoke-interface {v1}, Lajk;->j()V

    .line 159
    .line 160
    .line 161
    throw v0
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
