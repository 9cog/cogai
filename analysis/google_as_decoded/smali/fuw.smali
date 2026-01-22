.class public final Lfuw;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Lfus;


# static fields
.field public static final synthetic a:I

.field private static final b:Llph;


# instance fields
.field private final c:Landroid/content/Context;

.field private final d:Lbpq;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    sget-object v0, Lflo;->a:Llph;

    .line 2
    .line 3
    sput-object v0, Lfuw;->b:Llph;

    .line 4
    .line 5
    return-void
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

.method public constructor <init>(Landroid/content/Context;Lbpq;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lfuw;->c:Landroid/content/Context;

    .line 5
    .line 6
    iput-object p2, p0, Lfuw;->d:Lbpq;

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

.method private final e(Ljava/lang/String;)Llgq;
    .locals 5

    .line 1
    const/4 v0, 0x3

    .line 2
    new-array v0, v0, [Lfpt;

    .line 3
    .line 4
    new-instance v1, Landroid/content/Intent;

    .line 5
    .line 6
    invoke-direct {v1}, Landroid/content/Intent;-><init>()V

    .line 7
    .line 8
    .line 9
    const-string v2, "text/plain"

    .line 10
    .line 11
    invoke-virtual {v1, v2}, Landroid/content/Intent;->setType(Ljava/lang/String;)Landroid/content/Intent;

    .line 12
    .line 13
    .line 14
    move-result-object v1

    .line 15
    const-string v3, "com.google.android.as"

    .line 16
    .line 17
    const-string v4, "com.google.android.apps.miphone.aiai.matchmaker.CopyIntentReceiver"

    .line 18
    .line 19
    invoke-virtual {v1, v3, v4}, Landroid/content/Intent;->setClassName(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    .line 20
    .line 21
    .line 22
    move-result-object v1

    .line 23
    const/high16 v3, 0x10000000

    .line 24
    .line 25
    invoke-virtual {v1, v3}, Landroid/content/Intent;->setFlags(I)Landroid/content/Intent;

    .line 26
    .line 27
    .line 28
    move-result-object v1

    .line 29
    const-string v4, "text"

    .line 30
    .line 31
    invoke-virtual {v1, v4, p1}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    .line 32
    .line 33
    .line 34
    move-result-object v1

    .line 35
    iget-object p0, p0, Lfuw;->c:Landroid/content/Context;

    .line 36
    .line 37
    const v4, 0x7f130154

    .line 38
    .line 39
    .line 40
    invoke-virtual {p0, v4}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 41
    .line 42
    .line 43
    move-result-object v4

    .line 44
    invoke-static {v4, v1}, Ldor;->T(Ljava/lang/String;Landroid/content/Intent;)Lfpt;

    .line 45
    .line 46
    .line 47
    move-result-object v1

    .line 48
    const/4 v4, 0x0

    .line 49
    aput-object v1, v0, v4

    .line 50
    .line 51
    new-instance v1, Landroid/content/Intent;

    .line 52
    .line 53
    const-string v4, "android.intent.action.SEND"

    .line 54
    .line 55
    invoke-direct {v1, v4}, Landroid/content/Intent;-><init>(Ljava/lang/String;)V

    .line 56
    .line 57
    .line 58
    const-string v4, "android.intent.extra.TEXT"

    .line 59
    .line 60
    invoke-virtual {v1, v4, p1}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    .line 61
    .line 62
    .line 63
    move-result-object v1

    .line 64
    invoke-virtual {v1, v3}, Landroid/content/Intent;->setFlags(I)Landroid/content/Intent;

    .line 65
    .line 66
    .line 67
    move-result-object v1

    .line 68
    invoke-virtual {v1, v2}, Landroid/content/Intent;->setType(Ljava/lang/String;)Landroid/content/Intent;

    .line 69
    .line 70
    .line 71
    move-result-object v1

    .line 72
    const/4 v2, 0x0

    .line 73
    invoke-static {v1, v2}, Landroid/content/Intent;->createChooser(Landroid/content/Intent;Ljava/lang/CharSequence;)Landroid/content/Intent;

    .line 74
    .line 75
    .line 76
    move-result-object v1

    .line 77
    invoke-virtual {v1, v3}, Landroid/content/Intent;->setFlags(I)Landroid/content/Intent;

    .line 78
    .line 79
    .line 80
    move-result-object v1

    .line 81
    const v2, 0x7f13038e

    .line 82
    .line 83
    .line 84
    invoke-virtual {p0, v2}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 85
    .line 86
    .line 87
    move-result-object v2

    .line 88
    invoke-static {v2, v1}, Ldor;->T(Ljava/lang/String;Landroid/content/Intent;)Lfpt;

    .line 89
    .line 90
    .line 91
    move-result-object v1

    .line 92
    const/4 v2, 0x1

    .line 93
    aput-object v1, v0, v2

    .line 94
    .line 95
    new-instance v1, Landroid/content/Intent;

    .line 96
    .line 97
    const-string v2, "android.intent.action.WEB_SEARCH"

    .line 98
    .line 99
    invoke-direct {v1, v2}, Landroid/content/Intent;-><init>(Ljava/lang/String;)V

    .line 100
    .line 101
    .line 102
    const-string v2, "query"

    .line 103
    .line 104
    invoke-virtual {v1, v2, p1}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    .line 105
    .line 106
    .line 107
    move-result-object p1

    .line 108
    invoke-virtual {p1, v3}, Landroid/content/Intent;->setFlags(I)Landroid/content/Intent;

    .line 109
    .line 110
    .line 111
    move-result-object p1

    .line 112
    const v1, 0x7f13001d

    .line 113
    .line 114
    .line 115
    invoke-virtual {p0, v1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 116
    .line 117
    .line 118
    move-result-object p0

    .line 119
    invoke-static {p0, p1}, Ldor;->T(Ljava/lang/String;Landroid/content/Intent;)Lfpt;

    .line 120
    .line 121
    .line 122
    move-result-object p0

    .line 123
    const/4 p1, 0x2

    .line 124
    aput-object p0, v0, p1

    .line 125
    .line 126
    invoke-static {v0}, Llgq;->l([Ljava/lang/Object;)Llgq;

    .line 127
    .line 128
    .line 129
    move-result-object p0

    .line 130
    return-object p0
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


# virtual methods
.method public final a(Ljava/lang/String;Lfpy;)Lfpy;
    .locals 5

    .line 1
    invoke-static {p1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const-string v1, "suggestSelection"

    .line 6
    .line 7
    const-string v2, "com/google/android/apps/miphone/aiai/matchmaker/textmatcher/impl/TextMatcherImpl"

    .line 8
    .line 9
    const-string v3, "TextMatcherImpl.java"

    .line 10
    .line 11
    if-nez v0, :cond_1

    .line 12
    .line 13
    invoke-virtual {p2}, Lfpy;->b()Z

    .line 14
    .line 15
    .line 16
    move-result v0

    .line 17
    if-eqz v0, :cond_0

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    iget-object p0, p0, Lfuw;->d:Lbpq;

    .line 21
    .line 22
    iget v0, p2, Lfpy;->b:I

    .line 23
    .line 24
    iget p2, p2, Lfpy;->c:I

    .line 25
    .line 26
    invoke-static {}, Lbqa;->a()Lbpz;

    .line 27
    .line 28
    .line 29
    move-result-object v4

    .line 30
    invoke-virtual {v4, p1}, Lbpz;->e(Ljava/lang/CharSequence;)V

    .line 31
    .line 32
    .line 33
    invoke-virtual {v4, v0}, Lbpz;->d(I)V

    .line 34
    .line 35
    .line 36
    invoke-virtual {v4, p2}, Lbpz;->b(I)V

    .line 37
    .line 38
    .line 39
    const/4 p1, 0x0

    .line 40
    iput-object p1, v4, Lbpz;->c:Ljava/lang/Boolean;

    .line 41
    .line 42
    invoke-virtual {v4}, Lbpz;->a()Lbqa;

    .line 43
    .line 44
    .line 45
    move-result-object p1

    .line 46
    const/4 p2, 0x1

    .line 47
    invoke-interface {p0, p1, p2}, Lbpq;->e(Lbqa;Z)Lbqc;

    .line 48
    .line 49
    .line 50
    move-result-object p0

    .line 51
    sget-object p1, Lfuw;->b:Llph;

    .line 52
    .line 53
    invoke-virtual {p1}, Llpf;->l()Lloq;

    .line 54
    .line 55
    .line 56
    move-result-object p1

    .line 57
    const/16 v0, 0x79

    .line 58
    .line 59
    invoke-interface {p1, v2, v1, v0, v3}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 60
    .line 61
    .line 62
    move-result-object p1

    .line 63
    check-cast p1, Llpe;

    .line 64
    .line 65
    iget-object v0, p0, Lbqc;->c:Ljava/lang/String;

    .line 66
    .line 67
    const-string v1, "TextMatcherImpl.suggestSelectiontextSelection id = %s"

    .line 68
    .line 69
    invoke-interface {p1, v1, v0}, Llpe;->v(Ljava/lang/String;Ljava/lang/Object;)V

    .line 70
    .line 71
    .line 72
    iget p1, p0, Lbqc;->a:I

    .line 73
    .line 74
    iget v0, p0, Lbqc;->b:I

    .line 75
    .line 76
    iget-object p0, p0, Lbqc;->d:Llgq;

    .line 77
    .line 78
    invoke-virtual {p0}, Llgq;->isEmpty()Z

    .line 79
    .line 80
    .line 81
    move-result p0

    .line 82
    xor-int/2addr p0, p2

    .line 83
    new-instance p2, Lfpq;

    .line 84
    .line 85
    const/4 v1, 0x4

    .line 86
    invoke-static {v1}, Ldor;->U(I)I

    .line 87
    .line 88
    .line 89
    move-result v1

    .line 90
    invoke-direct {p2, p1, v0, p0, v1}, Lfpq;-><init>(IIZI)V

    .line 91
    .line 92
    .line 93
    return-object p2

    .line 94
    :cond_1
    :goto_0
    sget-object p0, Lfuw;->b:Llph;

    .line 95
    .line 96
    invoke-virtual {p0}, Llns;->g()Lloq;

    .line 97
    .line 98
    .line 99
    move-result-object p0

    .line 100
    check-cast p0, Llpe;

    .line 101
    .line 102
    const/16 p1, 0x70

    .line 103
    .line 104
    invoke-interface {p0, v2, v1, p1, v3}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 105
    .line 106
    .line 107
    move-result-object p0

    .line 108
    check-cast p0, Llpe;

    .line 109
    .line 110
    const-string p1, "The text provided was empty."

    .line 111
    .line 112
    invoke-interface {p0, p1}, Llpe;->s(Ljava/lang/String;)V

    .line 113
    .line 114
    .line 115
    sget-object p0, Lfpy;->a:Lfpy;

    .line 116
    .line 117
    return-object p0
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
    .line 175
    .line 176
    .line 177
    .line 178
    .line 179
    .line 180
    .line 181
    .line 182
    .line 183
    .line 184
    .line 185
    .line 186
    .line 187
    .line 188
    .line 189
    .line 190
    .line 191
    .line 192
    .line 193
    .line 194
    .line 195
    .line 196
    .line 197
    .line 198
    .line 199
    .line 200
    .line 201
    .line 202
    .line 203
    .line 204
    .line 205
    .line 206
    .line 207
    .line 208
    .line 209
    .line 210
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

.method public final b(Ljava/lang/String;)Ljava/lang/String;
    .locals 4

    .line 1
    invoke-static {p1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_1

    .line 6
    .line 7
    invoke-virtual {p1}, Ljava/lang/String;->length()I

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    const/16 v1, 0x32

    .line 12
    .line 13
    if-gt v0, v1, :cond_0

    .line 14
    .line 15
    goto :goto_0

    .line 16
    :cond_0
    iget-object p0, p0, Lfuw;->d:Lbpq;

    .line 17
    .line 18
    invoke-static {}, Lbpr;->a()Lnqj;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    invoke-virtual {v0, p1}, Lnqj;->v(Ljava/lang/CharSequence;)V

    .line 23
    .line 24
    .line 25
    invoke-virtual {v0}, Lnqj;->t()Lbpr;

    .line 26
    .line 27
    .line 28
    move-result-object p1

    .line 29
    const/4 v0, 0x1

    .line 30
    invoke-interface {p0, p1, v0}, Lbpq;->c(Lbpr;Z)Lbpt;

    .line 31
    .line 32
    .line 33
    move-result-object p0

    .line 34
    iget-object p1, p0, Lbpt;->b:Llgq;

    .line 35
    .line 36
    invoke-virtual {p1}, Llgq;->isEmpty()Z

    .line 37
    .line 38
    .line 39
    move-result p1

    .line 40
    if-nez p1, :cond_1

    .line 41
    .line 42
    iget-object p0, p0, Lbpt;->b:Llgq;

    .line 43
    .line 44
    invoke-static {p0}, Lj$/util/Collection$-EL;->stream(Ljava/util/Collection;)Lj$/util/stream/Stream;

    .line 45
    .line 46
    .line 47
    move-result-object p0

    .line 48
    new-instance p1, Lfuv;

    .line 49
    .line 50
    invoke-direct {p1}, Lfuv;-><init>()V

    .line 51
    .line 52
    .line 53
    invoke-interface {p0, p1}, Lj$/util/stream/Stream;->max(Ljava/util/Comparator;)Lj$/util/Optional;

    .line 54
    .line 55
    .line 56
    move-result-object p0

    .line 57
    invoke-virtual {p0}, Lj$/util/Optional;->get()Ljava/lang/Object;

    .line 58
    .line 59
    .line 60
    move-result-object p0

    .line 61
    check-cast p0, Lbpg;

    .line 62
    .line 63
    iget p1, p0, Lbpg;->b:F

    .line 64
    .line 65
    float-to-double v0, p1

    .line 66
    const-wide v2, 0x3fe999999999999aL    # 0.8

    .line 67
    .line 68
    .line 69
    .line 70
    .line 71
    cmpl-double p1, v0, v2

    .line 72
    .line 73
    if-ltz p1, :cond_1

    .line 74
    .line 75
    iget-object p0, p0, Lbpg;->a:Ljava/lang/String;

    .line 76
    .line 77
    return-object p0

    .line 78
    :cond_1
    :goto_0
    const/4 p0, 0x0

    .line 79
    return-object p0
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

.method public final c(Ljava/lang/String;Lfpy;Lfpy;ZLjava/lang/String;)Lfpx;
    .locals 16

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    move-object/from16 v2, p2

    .line 6
    .line 7
    iget v3, v2, Lfpy;->b:I

    .line 8
    .line 9
    invoke-virtual {v2, v1}, Lfpy;->a(Ljava/lang/String;)Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    move-result-object v4

    .line 13
    move-object/from16 v6, p3

    .line 14
    .line 15
    invoke-virtual {v6, v1}, Lfpy;->a(Ljava/lang/String;)Ljava/lang/String;

    .line 16
    .line 17
    .line 18
    move-result-object v7

    .line 19
    iget v5, v2, Lfpy;->c:I

    .line 20
    .line 21
    if-ne v3, v5, :cond_0

    .line 22
    .line 23
    invoke-direct {v0, v4}, Lfuw;->e(Ljava/lang/String;)Llgq;

    .line 24
    .line 25
    .line 26
    move-result-object v9

    .line 27
    const/4 v0, 0x5

    .line 28
    invoke-static {v0}, Ldor;->U(I)I

    .line 29
    .line 30
    .line 31
    move-result v12

    .line 32
    const/4 v10, 0x5

    .line 33
    sget-object v11, Lmfa;->a:Lmfa;

    .line 34
    .line 35
    const-string v5, ""

    .line 36
    .line 37
    const/4 v8, -0x1

    .line 38
    const-string v13, ""

    .line 39
    .line 40
    const-string v14, ""

    .line 41
    .line 42
    move-object/from16 v6, p3

    .line 43
    .line 44
    invoke-static/range {v5 .. v14}, Lfpx;->a(Ljava/lang/String;Lfpy;Ljava/lang/String;ILlgq;ILmfa;ILjava/lang/String;Ljava/lang/String;)Lfpx;

    .line 45
    .line 46
    .line 47
    move-result-object v0

    .line 48
    return-object v0

    .line 49
    :cond_0
    iget-object v3, v0, Lfuw;->d:Lbpq;

    .line 50
    .line 51
    invoke-static {}, Lbpn;->a()Lbpm;

    .line 52
    .line 53
    .line 54
    move-result-object v5

    .line 55
    invoke-virtual {v5, v1}, Lbpm;->e(Ljava/lang/CharSequence;)V

    .line 56
    .line 57
    .line 58
    iget v1, v2, Lfpy;->b:I

    .line 59
    .line 60
    invoke-virtual {v5, v1}, Lbpm;->d(I)V

    .line 61
    .line 62
    .line 63
    iget v1, v2, Lfpy;->c:I

    .line 64
    .line 65
    invoke-virtual {v5, v1}, Lbpm;->b(I)V

    .line 66
    .line 67
    .line 68
    invoke-static {}, Lj$/time/ZoneId;->systemDefault()Lj$/time/ZoneId;

    .line 69
    .line 70
    .line 71
    move-result-object v1

    .line 72
    invoke-static {v1}, Lj$/time/ZonedDateTime;->now(Lj$/time/ZoneId;)Lj$/time/ZonedDateTime;

    .line 73
    .line 74
    .line 75
    move-result-object v1

    .line 76
    iput-object v1, v5, Lbpm;->b:Lj$/time/ZonedDateTime;

    .line 77
    .line 78
    const-string v1, "overview"

    .line 79
    .line 80
    iput-object v1, v5, Lbpm;->e:Ljava/lang/String;

    .line 81
    .line 82
    sget-object v1, Landroid/os/Bundle;->EMPTY:Landroid/os/Bundle;

    .line 83
    .line 84
    invoke-virtual {v5, v1}, Lbpm;->c(Landroid/os/Bundle;)V

    .line 85
    .line 86
    .line 87
    move-object/from16 v1, p5

    .line 88
    .line 89
    iput-object v1, v5, Lbpm;->c:Ljava/lang/String;

    .line 90
    .line 91
    invoke-virtual {v5}, Lbpm;->a()Lbpn;

    .line 92
    .line 93
    .line 94
    move-result-object v1

    .line 95
    const/4 v5, 0x1

    .line 96
    invoke-interface {v3, v1, v5}, Lbpq;->b(Lbpn;Z)Lbpp;

    .line 97
    .line 98
    .line 99
    move-result-object v1

    .line 100
    sget-object v3, Lfuw;->b:Llph;

    .line 101
    .line 102
    invoke-virtual {v3}, Llpf;->l()Lloq;

    .line 103
    .line 104
    .line 105
    move-result-object v3

    .line 106
    const-string v6, "getEntity"

    .line 107
    .line 108
    const/16 v7, 0xbc

    .line 109
    .line 110
    const-string v8, "com/google/android/apps/miphone/aiai/matchmaker/textmatcher/impl/TextMatcherImpl"

    .line 111
    .line 112
    const-string v9, "TextMatcherImpl.java"

    .line 113
    .line 114
    invoke-interface {v3, v8, v6, v7, v9}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 115
    .line 116
    .line 117
    move-result-object v3

    .line 118
    check-cast v3, Llpe;

    .line 119
    .line 120
    const-string v6, "getEntity textClassification %s"

    .line 121
    .line 122
    invoke-interface {v3, v6, v1}, Llpe;->v(Ljava/lang/String;Ljava/lang/Object;)V

    .line 123
    .line 124
    .line 125
    iget-object v3, v1, Lbpp;->e:Ljava/lang/String;

    .line 126
    .line 127
    invoke-static {v3}, Lgng;->c(Ljava/lang/String;)Ljava/lang/String;

    .line 128
    .line 129
    .line 130
    move-result-object v6

    .line 131
    invoke-virtual {v6}, Ljava/lang/String;->isEmpty()Z

    .line 132
    .line 133
    .line 134
    move-result v7

    .line 135
    if-eqz v7, :cond_1

    .line 136
    .line 137
    :catch_0
    move v6, v5

    .line 138
    goto :goto_0

    .line 139
    :cond_1
    :try_start_0
    sget-object v7, Ljava/util/Locale;->ENGLISH:Ljava/util/Locale;

    .line 140
    .line 141
    invoke-virtual {v6, v7}, Ljava/lang/String;->toUpperCase(Ljava/util/Locale;)Ljava/lang/String;

    .line 142
    .line 143
    .line 144
    move-result-object v6

    .line 145
    invoke-static {v6}, Lmgb;->d(Ljava/lang/String;)I

    .line 146
    .line 147
    .line 148
    move-result v6
    :try_end_0
    .catch Ljava/lang/IllegalArgumentException; {:try_start_0 .. :try_end_0} :catch_0

    .line 149
    :goto_0
    invoke-direct {v0, v4}, Lfuw;->e(Ljava/lang/String;)Llgq;

    .line 150
    .line 151
    .line 152
    move-result-object v7

    .line 153
    iget-object v8, v1, Lbpp;->d:Llgq;

    .line 154
    .line 155
    sget-object v9, Lmfa;->a:Lmfa;

    .line 156
    .line 157
    const/4 v11, 0x0

    .line 158
    move-object v13, v11

    .line 159
    const/4 v12, 0x0

    .line 160
    :goto_1
    move-object v14, v8

    .line 161
    check-cast v14, Llmc;

    .line 162
    .line 163
    iget v14, v14, Llmc;->c:I

    .line 164
    .line 165
    if-ge v12, v14, :cond_4

    .line 166
    .line 167
    invoke-interface {v8, v12}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 168
    .line 169
    .line 170
    move-result-object v14

    .line 171
    check-cast v14, Lbpg;

    .line 172
    .line 173
    if-eqz v13, :cond_2

    .line 174
    .line 175
    iget v15, v14, Lbpg;->b:F

    .line 176
    .line 177
    iget v5, v13, Lbpg;->b:F

    .line 178
    .line 179
    cmpg-float v5, v5, v15

    .line 180
    .line 181
    if-gez v5, :cond_3

    .line 182
    .line 183
    :cond_2
    move-object v13, v14

    .line 184
    :cond_3
    add-int/lit8 v12, v12, 0x1

    .line 185
    .line 186
    const/4 v5, 0x1

    .line 187
    goto :goto_1

    .line 188
    :cond_4
    if-eqz v13, :cond_5

    .line 189
    .line 190
    invoke-static {v13}, Ldoz;->y(Lbpg;)Lmfa;

    .line 191
    .line 192
    .line 193
    move-result-object v5

    .line 194
    move-object v9, v5

    .line 195
    goto :goto_2

    .line 196
    :cond_5
    move-object v13, v11

    .line 197
    :goto_2
    iget-object v5, v1, Lbpp;->c:Llgq;

    .line 198
    .line 199
    new-instance v8, Ljava/util/ArrayList;

    .line 200
    .line 201
    invoke-direct {v8}, Ljava/util/ArrayList;-><init>()V

    .line 202
    .line 203
    .line 204
    const/4 v12, 0x0

    .line 205
    :goto_3
    invoke-interface {v5}, Ljava/util/List;->size()I

    .line 206
    .line 207
    .line 208
    move-result v14

    .line 209
    if-ge v12, v14, :cond_9

    .line 210
    .line 211
    invoke-interface {v5, v12}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 212
    .line 213
    .line 214
    move-result-object v14

    .line 215
    check-cast v14, Landroid/app/RemoteAction;

    .line 216
    .line 217
    new-instance v15, Loto;

    .line 218
    .line 219
    invoke-direct {v15, v11, v11, v11, v11}, Loto;-><init>([B[B[B[B)V

    .line 220
    .line 221
    .line 222
    invoke-virtual {v14}, Landroid/app/RemoteAction;->getActionIntent()Landroid/app/PendingIntent;

    .line 223
    .line 224
    .line 225
    move-result-object v11

    .line 226
    invoke-virtual {v15, v11}, Loto;->k(Landroid/app/PendingIntent;)V

    .line 227
    .line 228
    .line 229
    invoke-virtual {v14}, Landroid/app/RemoteAction;->shouldShowIcon()Z

    .line 230
    .line 231
    .line 232
    move-result v11

    .line 233
    if-eqz v11, :cond_6

    .line 234
    .line 235
    invoke-virtual {v14}, Landroid/app/RemoteAction;->getIcon()Landroid/graphics/drawable/Icon;

    .line 236
    .line 237
    .line 238
    move-result-object v11

    .line 239
    iget-object v10, v0, Lfuw;->c:Landroid/content/Context;

    .line 240
    .line 241
    invoke-virtual {v11, v10}, Landroid/graphics/drawable/Icon;->loadDrawable(Landroid/content/Context;)Landroid/graphics/drawable/Drawable;

    .line 242
    .line 243
    .line 244
    move-result-object v10

    .line 245
    goto :goto_4

    .line 246
    :cond_6
    const/4 v10, 0x0

    .line 247
    :goto_4
    invoke-virtual {v15, v10}, Loto;->i(Landroid/graphics/drawable/Drawable;)V

    .line 248
    .line 249
    .line 250
    invoke-virtual {v15}, Loto;->h()Lfps;

    .line 251
    .line 252
    .line 253
    move-result-object v10

    .line 254
    invoke-virtual {v14}, Landroid/app/RemoteAction;->getTitle()Ljava/lang/CharSequence;

    .line 255
    .line 256
    .line 257
    move-result-object v11

    .line 258
    invoke-interface {v11}, Ljava/lang/CharSequence;->toString()Ljava/lang/String;

    .line 259
    .line 260
    .line 261
    move-result-object v11

    .line 262
    if-eqz v12, :cond_7

    .line 263
    .line 264
    const/4 v14, 0x1

    .line 265
    goto :goto_5

    .line 266
    :cond_7
    const/4 v14, 0x0

    .line 267
    :goto_5
    invoke-static {v10}, Llgq;->m(Ljava/lang/Object;)Llgq;

    .line 268
    .line 269
    .line 270
    move-result-object v10

    .line 271
    new-instance v15, Lfpm;

    .line 272
    .line 273
    invoke-direct {v15, v11, v10, v14}, Lfpm;-><init>(Ljava/lang/String;Llgq;Z)V

    .line 274
    .line 275
    .line 276
    invoke-interface {v8, v15}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 277
    .line 278
    .line 279
    if-eqz p4, :cond_8

    .line 280
    .line 281
    goto :goto_6

    .line 282
    :cond_8
    add-int/lit8 v12, v12, 0x1

    .line 283
    .line 284
    const/4 v11, 0x0

    .line 285
    goto :goto_3

    .line 286
    :cond_9
    if-nez p4, :cond_a

    .line 287
    .line 288
    goto :goto_7

    .line 289
    :cond_a
    :goto_6
    new-instance v7, Ljava/util/ArrayList;

    .line 290
    .line 291
    invoke-direct {v7}, Ljava/util/ArrayList;-><init>()V

    .line 292
    .line 293
    .line 294
    :goto_7
    new-instance v5, Llgl;

    .line 295
    .line 296
    invoke-direct {v5}, Llgl;-><init>()V

    .line 297
    .line 298
    .line 299
    invoke-interface {v8}, Ljava/util/List;->isEmpty()Z

    .line 300
    .line 301
    .line 302
    move-result v10

    .line 303
    if-nez v10, :cond_b

    .line 304
    .line 305
    const/4 v10, 0x0

    .line 306
    invoke-interface {v8, v10}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 307
    .line 308
    .line 309
    move-result-object v11

    .line 310
    check-cast v11, Lfpt;

    .line 311
    .line 312
    invoke-virtual {v5, v11}, Llgl;->h(Ljava/lang/Object;)V

    .line 313
    .line 314
    .line 315
    :cond_b
    invoke-virtual {v5, v7}, Llgl;->i(Ljava/lang/Iterable;)V

    .line 316
    .line 317
    .line 318
    invoke-interface {v8}, Ljava/util/List;->size()I

    .line 319
    .line 320
    .line 321
    move-result v7

    .line 322
    const/4 v10, 0x1

    .line 323
    if-le v7, v10, :cond_c

    .line 324
    .line 325
    invoke-interface {v8, v10}, Ljava/util/List;->listIterator(I)Ljava/util/ListIterator;

    .line 326
    .line 327
    .line 328
    move-result-object v7

    .line 329
    invoke-virtual {v5, v7}, Llgl;->j(Ljava/util/Iterator;)V

    .line 330
    .line 331
    .line 332
    :cond_c
    invoke-virtual {v5}, Llgl;->g()Llgq;

    .line 333
    .line 334
    .line 335
    move-result-object v5

    .line 336
    invoke-static {v6}, Ldor;->U(I)I

    .line 337
    .line 338
    .line 339
    move-result v7

    .line 340
    iget-object v1, v1, Lbpp;->b:Landroid/os/Bundle;

    .line 341
    .line 342
    const-string v8, ""

    .line 343
    .line 344
    if-eqz v1, :cond_d

    .line 345
    .line 346
    const-string v10, "actions-intents"

    .line 347
    .line 348
    invoke-virtual {v1, v10}, Landroid/os/Bundle;->getParcelableArrayList(Ljava/lang/String;)Ljava/util/ArrayList;

    .line 349
    .line 350
    .line 351
    move-result-object v1

    .line 352
    if-eqz v1, :cond_d

    .line 353
    .line 354
    invoke-interface {v1}, Ljava/util/List;->isEmpty()Z

    .line 355
    .line 356
    .line 357
    move-result v10

    .line 358
    if-nez v10, :cond_d

    .line 359
    .line 360
    const/4 v10, 0x0

    .line 361
    invoke-interface {v1, v10}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 362
    .line 363
    .line 364
    move-result-object v1

    .line 365
    check-cast v1, Landroid/content/Intent;

    .line 366
    .line 367
    iget-object v0, v0, Lfuw;->c:Landroid/content/Context;

    .line 368
    .line 369
    invoke-virtual {v0}, Landroid/content/Context;->getPackageManager()Landroid/content/pm/PackageManager;

    .line 370
    .line 371
    .line 372
    move-result-object v0

    .line 373
    invoke-virtual {v0, v1, v10}, Landroid/content/pm/PackageManager;->queryIntentActivities(Landroid/content/Intent;I)Ljava/util/List;

    .line 374
    .line 375
    .line 376
    move-result-object v0

    .line 377
    if-eqz v0, :cond_d

    .line 378
    .line 379
    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    .line 380
    .line 381
    .line 382
    move-result v1

    .line 383
    if-nez v1, :cond_d

    .line 384
    .line 385
    invoke-interface {v0, v10}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 386
    .line 387
    .line 388
    move-result-object v0

    .line 389
    check-cast v0, Landroid/content/pm/ResolveInfo;

    .line 390
    .line 391
    iget-object v0, v0, Landroid/content/pm/ResolveInfo;->activityInfo:Landroid/content/pm/ActivityInfo;

    .line 392
    .line 393
    iget-object v0, v0, Landroid/content/pm/ActivityInfo;->packageName:Ljava/lang/String;

    .line 394
    .line 395
    move-object v10, v0

    .line 396
    goto :goto_8

    .line 397
    :cond_d
    move-object v10, v8

    .line 398
    :goto_8
    if-eqz v13, :cond_e

    .line 399
    .line 400
    iget-object v0, v13, Lbpg;->a:Ljava/lang/String;

    .line 401
    .line 402
    move-object v11, v0

    .line 403
    goto :goto_9

    .line 404
    :cond_e
    move-object v11, v8

    .line 405
    :goto_9
    const/4 v8, -0x1

    .line 406
    move-object v0, v3

    .line 407
    move-object/from16 v1, p2

    .line 408
    .line 409
    move-object v2, v4

    .line 410
    move v3, v8

    .line 411
    move-object v4, v5

    .line 412
    move v5, v6

    .line 413
    move-object v6, v9

    .line 414
    move-object v8, v10

    .line 415
    move-object v9, v11

    .line 416
    invoke-static/range {v0 .. v9}, Lfpx;->a(Ljava/lang/String;Lfpy;Ljava/lang/String;ILlgq;ILmfa;ILjava/lang/String;Ljava/lang/String;)Lfpx;

    .line 417
    .line 418
    .line 419
    move-result-object v0

    .line 420
    return-object v0
    .line 421
    .line 422
    .line 423
    .line 424
    .line 425
    .line 426
    .line 427
    .line 428
    .line 429
    .line 430
    .line 431
    .line 432
    .line 433
    .line 434
    .line 435
    .line 436
    .line 437
    .line 438
    .line 439
    .line 440
    .line 441
    .line 442
    .line 443
    .line 444
    .line 445
    .line 446
    .line 447
    .line 448
    .line 449
    .line 450
    .line 451
    .line 452
    .line 453
    .line 454
    .line 455
    .line 456
    .line 457
    .line 458
    .line 459
    .line 460
    .line 461
    .line 462
    .line 463
    .line 464
    .line 465
    .line 466
    .line 467
    .line 468
    .line 469
    .line 470
    .line 471
    .line 472
    .line 473
    .line 474
    .line 475
    .line 476
    .line 477
    .line 478
    .line 479
    .line 480
    .line 481
    .line 482
    .line 483
    .line 484
    .line 485
    .line 486
    .line 487
    .line 488
    .line 489
    .line 490
    .line 491
    .line 492
    .line 493
    .line 494
    .line 495
    .line 496
    .line 497
    .line 498
    .line 499
    .line 500
    .line 501
    .line 502
    .line 503
    .line 504
    .line 505
    .line 506
    .line 507
    .line 508
    .line 509
    .line 510
    .line 511
    .line 512
    .line 513
    .line 514
    .line 515
    .line 516
    .line 517
    .line 518
    .line 519
    .line 520
    .line 521
    .line 522
    .line 523
    .line 524
    .line 525
    .line 526
    .line 527
    .line 528
    .line 529
    .line 530
.end method

.method public final d()V
    .locals 0

    .line 1
    return-void
    .line 2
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
