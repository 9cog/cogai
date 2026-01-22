.class public final Lilf;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Limj;


# instance fields
.field private final a:Ljava/io/File;

.field private final b:Lilg;


# direct methods
.method public constructor <init>(Ljava/io/File;Lilg;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lilf;->a:Ljava/io/File;

    .line 5
    .line 6
    iput-object p2, p0, Lilf;->b:Lilg;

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
.method public final v(Ljava/io/PrintWriter;Z)V
    .locals 10

    .line 1
    const-string v0, "## File status report"

    .line 2
    .line 3
    invoke-virtual {p1, v0}, Ljava/io/PrintWriter;->println(Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    sget-object v0, Ljava/util/Locale;->US:Ljava/util/Locale;

    .line 7
    .line 8
    iget-object v1, p0, Lilf;->a:Ljava/io/File;

    .line 9
    .line 10
    invoke-virtual {v1}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    .line 11
    .line 12
    .line 13
    move-result-object v1

    .line 14
    filled-new-array {v1}, [Ljava/lang/Object;

    .line 15
    .line 16
    .line 17
    move-result-object v1

    .line 18
    const-string v2, "- root dir: %s\n"

    .line 19
    .line 20
    invoke-virtual {p1, v0, v2, v1}, Ljava/io/PrintWriter;->printf(Ljava/util/Locale;Ljava/lang/String;[Ljava/lang/Object;)Ljava/io/PrintWriter;

    .line 21
    .line 22
    .line 23
    iget-object v0, p0, Lilf;->a:Ljava/io/File;

    .line 24
    .line 25
    invoke-virtual {v0}, Ljava/io/File;->exists()Z

    .line 26
    .line 27
    .line 28
    move-result v0

    .line 29
    if-eqz v0, :cond_4

    .line 30
    .line 31
    iget-object v0, p0, Lilf;->a:Ljava/io/File;

    .line 32
    .line 33
    new-instance v1, Lile;

    .line 34
    .line 35
    invoke-direct {v1}, Lile;-><init>()V

    .line 36
    .line 37
    .line 38
    invoke-static {v0, v1}, Lilg;->d(Ljava/io/File;Ljava/io/FilenameFilter;)Ljava/util/List;

    .line 39
    .line 40
    .line 41
    move-result-object v0

    .line 42
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 43
    .line 44
    .line 45
    move-result-object v0

    .line 46
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 47
    .line 48
    .line 49
    move-result v1

    .line 50
    if-eqz v1, :cond_3

    .line 51
    .line 52
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 53
    .line 54
    .line 55
    move-result-object v1

    .line 56
    check-cast v1, Ljava/io/File;

    .line 57
    .line 58
    invoke-virtual {p1}, Ljava/io/PrintWriter;->println()V

    .line 59
    .line 60
    .line 61
    invoke-virtual {v1}, Ljava/io/File;->getName()Ljava/lang/String;

    .line 62
    .line 63
    .line 64
    move-result-object v2

    .line 65
    invoke-static {v2}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 66
    .line 67
    .line 68
    move-result-object v3

    .line 69
    const-string v4, "### "

    .line 70
    .line 71
    invoke-virtual {v4, v3}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 72
    .line 73
    .line 74
    move-result-object v3

    .line 75
    invoke-virtual {p1, v3}, Ljava/io/PrintWriter;->println(Ljava/lang/String;)V

    .line 76
    .line 77
    .line 78
    invoke-static {}, Limq;->a()Limp;

    .line 79
    .line 80
    .line 81
    move-result-object v3

    .line 82
    const/16 v4, 0x7c

    .line 83
    .line 84
    invoke-virtual {v3, v4}, Limp;->b(C)V

    .line 85
    .line 86
    .line 87
    invoke-static {}, Lina;->a()Limo;

    .line 88
    .line 89
    .line 90
    move-result-object v4

    .line 91
    const-string v5, "file"

    .line 92
    .line 93
    iput-object v5, v3, Limp;->a:Ljava/lang/String;

    .line 94
    .line 95
    invoke-virtual {v3}, Limp;->a()Limq;

    .line 96
    .line 97
    .line 98
    move-result-object v5

    .line 99
    invoke-virtual {v4, v5}, Limo;->b(Limq;)V

    .line 100
    .line 101
    .line 102
    const-string v5, "last modified"

    .line 103
    .line 104
    iput-object v5, v3, Limp;->a:Ljava/lang/String;

    .line 105
    .line 106
    invoke-virtual {v3}, Limp;->a()Limq;

    .line 107
    .line 108
    .line 109
    move-result-object v5

    .line 110
    invoke-virtual {v4, v5}, Limo;->b(Limq;)V

    .line 111
    .line 112
    .line 113
    const-string v5, "size"

    .line 114
    .line 115
    iput-object v5, v3, Limp;->a:Ljava/lang/String;

    .line 116
    .line 117
    invoke-virtual {v3}, Limp;->a()Limq;

    .line 118
    .line 119
    .line 120
    move-result-object v3

    .line 121
    invoke-virtual {v4, v3}, Limo;->b(Limq;)V

    .line 122
    .line 123
    .line 124
    const-string v3, "-There are no files in this directory-"

    .line 125
    .line 126
    iput-object v3, v4, Limo;->b:Ljava/lang/String;

    .line 127
    .line 128
    invoke-static {v1}, Lilg;->e(Ljava/io/File;)Ljava/util/List;

    .line 129
    .line 130
    .line 131
    move-result-object v1

    .line 132
    invoke-interface {v1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 133
    .line 134
    .line 135
    move-result-object v1

    .line 136
    :goto_1
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 137
    .line 138
    .line 139
    move-result v3

    .line 140
    if-eqz v3, :cond_2

    .line 141
    .line 142
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 143
    .line 144
    .line 145
    move-result-object v3

    .line 146
    check-cast v3, Ljava/io/File;

    .line 147
    .line 148
    iget-object v5, p0, Lilf;->b:Lilg;

    .line 149
    .line 150
    invoke-virtual {v5, v3}, Lilg;->a(Ljava/io/File;)J

    .line 151
    .line 152
    .line 153
    move-result-wide v5

    .line 154
    invoke-virtual {v3}, Ljava/io/File;->getName()Ljava/lang/String;

    .line 155
    .line 156
    .line 157
    move-result-object v7

    .line 158
    if-eqz p2, :cond_0

    .line 159
    .line 160
    invoke-static {v2, v7}, Lina;->k(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 161
    .line 162
    .line 163
    move-result-object v7

    .line 164
    :cond_0
    invoke-virtual {v3}, Ljava/io/File;->lastModified()J

    .line 165
    .line 166
    .line 167
    move-result-wide v8

    .line 168
    invoke-static {v8, v9}, Lina;->e(J)Ljava/lang/String;

    .line 169
    .line 170
    .line 171
    move-result-object v3

    .line 172
    if-eqz p2, :cond_1

    .line 173
    .line 174
    invoke-static {v5, v6}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 175
    .line 176
    .line 177
    move-result-object v5

    .line 178
    invoke-static {v2, v5}, Lina;->j(Ljava/lang/String;Ljava/lang/Long;)Ljava/lang/String;

    .line 179
    .line 180
    .line 181
    move-result-object v5

    .line 182
    goto :goto_2

    .line 183
    :cond_1
    invoke-static {v5, v6}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 184
    .line 185
    .line 186
    move-result-object v5

    .line 187
    :goto_2
    filled-new-array {v7, v3, v5}, [Ljava/lang/Object;

    .line 188
    .line 189
    .line 190
    move-result-object v3

    .line 191
    invoke-virtual {v4, v3}, Limo;->c([Ljava/lang/Object;)V

    .line 192
    .line 193
    .line 194
    goto :goto_1

    .line 195
    :cond_2
    invoke-virtual {v4}, Limo;->a()Limt;

    .line 196
    .line 197
    .line 198
    move-result-object v1

    .line 199
    invoke-virtual {v1, p1}, Limt;->m(Ljava/io/PrintWriter;)V

    .line 200
    .line 201
    .line 202
    goto/16 :goto_0

    .line 203
    .line 204
    :cond_3
    return-void

    .line 205
    :cond_4
    const-string p0, "<root dir does not exist>"

    .line 206
    .line 207
    invoke-virtual {p1, p0}, Ljava/io/PrintWriter;->println(Ljava/lang/String;)V

    .line 208
    .line 209
    .line 210
    return-void
    .line 211
    .line 212
    .line 213
    .line 214
    .line 215
    .line 216
    .line 217
    .line 218
    .line 219
    .line 220
    .line 221
.end method
