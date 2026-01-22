.class public final Lgoe;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Lgnv;
.implements Lekd;


# static fields
.field public static final a:Llph;


# instance fields
.field public final b:Lbpq;

.field public final c:Legv;

.field public final d:Lbko;

.field public final e:Lbkp;

.field public final f:Lhdy;

.field public final g:Llgq;

.field public final h:Llgq;

.field public final i:Lpz;

.field public final j:Licq;

.field public final k:Lnzn;

.field public final l:Lnzn;

.field private final m:Lj$/util/Optional;

.field private final n:Ljava/util/concurrent/Executor;

.field private final o:Lnzn;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    sget-object v0, Lfmf;->a:Llph;

    .line 2
    .line 3
    sput-object v0, Lgoe;->a:Llph;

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

.method public constructor <init>(Lbpq;Legv;Lnzn;Lnzn;Lbkp;Lbko;Lhdy;Ljava/util/Set;Ljava/util/Set;Lj$/util/Optional;Licq;Ljava/util/concurrent/Executor;Lnzn;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lgoe;->b:Lbpq;

    .line 5
    .line 6
    iput-object p2, p0, Lgoe;->c:Legv;

    .line 7
    .line 8
    iput-object p3, p0, Lgoe;->k:Lnzn;

    .line 9
    .line 10
    iput-object p4, p0, Lgoe;->l:Lnzn;

    .line 11
    .line 12
    iput-object p5, p0, Lgoe;->e:Lbkp;

    .line 13
    .line 14
    iput-object p6, p0, Lgoe;->d:Lbko;

    .line 15
    .line 16
    iput-object p7, p0, Lgoe;->f:Lhdy;

    .line 17
    .line 18
    invoke-static {p8}, Llgq;->j(Ljava/util/Collection;)Llgq;

    .line 19
    .line 20
    .line 21
    move-result-object p1

    .line 22
    iput-object p1, p0, Lgoe;->g:Llgq;

    .line 23
    .line 24
    invoke-static {p9}, Llgq;->j(Ljava/util/Collection;)Llgq;

    .line 25
    .line 26
    .line 27
    move-result-object p1

    .line 28
    iput-object p1, p0, Lgoe;->h:Llgq;

    .line 29
    .line 30
    iput-object p10, p0, Lgoe;->m:Lj$/util/Optional;

    .line 31
    .line 32
    iput-object p11, p0, Lgoe;->j:Licq;

    .line 33
    .line 34
    iput-object p12, p0, Lgoe;->n:Ljava/util/concurrent/Executor;

    .line 35
    .line 36
    new-instance p1, Lpz;

    .line 37
    .line 38
    const/16 p2, 0x14

    .line 39
    .line 40
    invoke-direct {p1, p2}, Lpz;-><init>(I)V

    .line 41
    .line 42
    .line 43
    iput-object p1, p0, Lgoe;->i:Lpz;

    .line 44
    .line 45
    iput-object p13, p0, Lgoe;->o:Lnzn;

    .line 46
    .line 47
    return-void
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
.end method


# virtual methods
.method public final a(Landroid/view/textclassifier/TextClassificationSessionId;Lbpn;Landroid/service/textclassifier/TextClassifierService$Callback;)V
    .locals 8

    .line 1
    sget-object v0, Lgoe;->a:Llph;

    .line 2
    .line 3
    invoke-virtual {v0}, Llns;->f()Lloq;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Llpe;

    .line 8
    .line 9
    const-string v1, "onClassifyText"

    .line 10
    .line 11
    const/16 v2, 0x96

    .line 12
    .line 13
    const-string v3, "com/google/android/apps/miphone/aiai/textclassifier/connectors/impl/AiaiTextClassifierServiceConnectorImpl"

    .line 14
    .line 15
    const-string v4, "AiaiTextClassifierServiceConnectorImpl.java"

    .line 16
    .line 17
    invoke-interface {v0, v3, v1, v2, v4}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    check-cast v0, Llpe;

    .line 22
    .line 23
    const-string v1, "AiaiTextClassifierServiceConnector.onClassifyText"

    .line 24
    .line 25
    invoke-interface {v0, v1}, Llpe;->s(Ljava/lang/String;)V

    .line 26
    .line 27
    .line 28
    new-instance v0, Lgnz;

    .line 29
    .line 30
    const/4 v7, 0x1

    .line 31
    move-object v2, v0

    .line 32
    move-object v3, p0

    .line 33
    move-object v4, p3

    .line 34
    move-object v5, p1

    .line 35
    move-object v6, p2

    .line 36
    invoke-direct/range {v2 .. v7}, Lgnz;-><init>(Lgoe;Landroid/service/textclassifier/TextClassifierService$Callback;Landroid/view/textclassifier/TextClassificationSessionId;Ljava/lang/Object;I)V

    .line 37
    .line 38
    .line 39
    invoke-static {v0}, Ldwy;->h(Ljava/lang/Runnable;)V

    .line 40
    .line 41
    .line 42
    return-void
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

.method public final b(Landroid/view/textclassifier/TextClassificationSessionId;Lbpr;Landroid/service/textclassifier/TextClassifierService$Callback;)V
    .locals 4

    .line 1
    sget-object p1, Lgoe;->a:Llph;

    .line 2
    .line 3
    invoke-virtual {p1}, Llpf;->l()Lloq;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    const-string v0, "onDetectLanguage"

    .line 8
    .line 9
    const/16 v1, 0x107

    .line 10
    .line 11
    const-string v2, "com/google/android/apps/miphone/aiai/textclassifier/connectors/impl/AiaiTextClassifierServiceConnectorImpl"

    .line 12
    .line 13
    const-string v3, "AiaiTextClassifierServiceConnectorImpl.java"

    .line 14
    .line 15
    invoke-interface {p1, v2, v0, v1, v3}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    check-cast p1, Llpe;

    .line 20
    .line 21
    const-string v0, "AiaiTextClassifierServiceConnector.onDetectLanguage"

    .line 22
    .line 23
    invoke-interface {p1, v0}, Llpe;->s(Ljava/lang/String;)V

    .line 24
    .line 25
    .line 26
    new-instance p1, Lgny;

    .line 27
    .line 28
    const/4 v0, 0x5

    .line 29
    invoke-direct {p1, p0, p3, p2, v0}, Lgny;-><init>(Lgoe;Landroid/service/textclassifier/TextClassifierService$Callback;Ljava/lang/Object;I)V

    .line 30
    .line 31
    .line 32
    invoke-static {p1}, Ldwy;->h(Ljava/lang/Runnable;)V

    .line 33
    .line 34
    .line 35
    return-void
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

.method public final c(Landroid/view/textclassifier/TextClassificationSessionId;Lbpx;Landroid/service/textclassifier/TextClassifierService$Callback;)V
    .locals 4

    .line 1
    sget-object p1, Lgoe;->a:Llph;

    .line 2
    .line 3
    invoke-virtual {p1}, Llpf;->l()Lloq;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    const-string v0, "onGenerateLinks"

    .line 8
    .line 9
    const/16 v1, 0xb8

    .line 10
    .line 11
    const-string v2, "com/google/android/apps/miphone/aiai/textclassifier/connectors/impl/AiaiTextClassifierServiceConnectorImpl"

    .line 12
    .line 13
    const-string v3, "AiaiTextClassifierServiceConnectorImpl.java"

    .line 14
    .line 15
    invoke-interface {p1, v2, v0, v1, v3}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    check-cast p1, Llpe;

    .line 20
    .line 21
    const-string v0, "AiaiTextClassifierServiceConnector.onGenerateLinks"

    .line 22
    .line 23
    invoke-interface {p1, v0}, Llpe;->s(Ljava/lang/String;)V

    .line 24
    .line 25
    .line 26
    new-instance p1, Lgny;

    .line 27
    .line 28
    const/4 v0, 0x6

    .line 29
    invoke-direct {p1, p0, p3, p2, v0}, Lgny;-><init>(Lgoe;Landroid/service/textclassifier/TextClassifierService$Callback;Ljava/lang/Object;I)V

    .line 30
    .line 31
    .line 32
    invoke-static {p1}, Ldwy;->h(Ljava/lang/Runnable;)V

    .line 33
    .line 34
    .line 35
    return-void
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

.method public final d(I)Lman;
    .locals 0

    .line 1
    const/4 p0, 0x1

    .line 2
    invoke-static {p0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 3
    .line 4
    .line 5
    move-result-object p0

    .line 6
    invoke-static {p0}, Lmgb;->I(Ljava/lang/Object;)Lman;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    return-object p0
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

.method public final e(IJJ)Lman;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lgoe;->d(I)Lman;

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

.method public final synthetic f()Lj$/util/Optional;
    .locals 0

    .line 1
    invoke-static {}, Lj$/util/Optional;->empty()Lj$/util/Optional;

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
.end method

.method public final g(Landroid/view/textclassifier/TextClassificationSessionId;Lbpc;Landroid/service/textclassifier/TextClassifierService$Callback;)V
    .locals 4

    .line 1
    sget-object p1, Lgoe;->a:Llph;

    .line 2
    .line 3
    invoke-virtual {p1}, Llpf;->l()Lloq;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    const-string v0, "onSuggestConversationActions"

    .line 8
    .line 9
    const/16 v1, 0xe8

    .line 10
    .line 11
    const-string v2, "com/google/android/apps/miphone/aiai/textclassifier/connectors/impl/AiaiTextClassifierServiceConnectorImpl"

    .line 12
    .line 13
    const-string v3, "AiaiTextClassifierServiceConnectorImpl.java"

    .line 14
    .line 15
    invoke-interface {p1, v2, v0, v1, v3}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    check-cast p1, Llpe;

    .line 20
    .line 21
    const-string v0, "AiaiTextClassifierServiceConnector.onSuggestConversationActions"

    .line 22
    .line 23
    invoke-interface {p1, v0}, Llpe;->s(Ljava/lang/String;)V

    .line 24
    .line 25
    .line 26
    new-instance p1, Lgny;

    .line 27
    .line 28
    const/4 v0, 0x4

    .line 29
    invoke-direct {p1, p0, p3, p2, v0}, Lgny;-><init>(Lgoe;Landroid/service/textclassifier/TextClassifierService$Callback;Ljava/lang/Object;I)V

    .line 30
    .line 31
    .line 32
    invoke-static {p1}, Ldwy;->h(Ljava/lang/Runnable;)V

    .line 33
    .line 34
    .line 35
    return-void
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

.method public final h(Landroid/view/textclassifier/TextClassificationSessionId;Lbqa;Landroid/service/textclassifier/TextClassifierService$Callback;)V
    .locals 8

    .line 1
    sget-object v0, Lgoe;->a:Llph;

    .line 2
    .line 3
    invoke-virtual {v0}, Llns;->f()Lloq;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Llpe;

    .line 8
    .line 9
    const-string v1, "onSuggestSelection"

    .line 10
    .line 11
    const/16 v2, 0x68

    .line 12
    .line 13
    const-string v3, "com/google/android/apps/miphone/aiai/textclassifier/connectors/impl/AiaiTextClassifierServiceConnectorImpl"

    .line 14
    .line 15
    const-string v4, "AiaiTextClassifierServiceConnectorImpl.java"

    .line 16
    .line 17
    invoke-interface {v0, v3, v1, v2, v4}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    check-cast v0, Llpe;

    .line 22
    .line 23
    const-string v1, "AiaiTextClassifierServiceConnector.onSuggestSelection"

    .line 24
    .line 25
    invoke-interface {v0, v1}, Llpe;->s(Ljava/lang/String;)V

    .line 26
    .line 27
    .line 28
    new-instance v0, Lgnz;

    .line 29
    .line 30
    const/4 v7, 0x0

    .line 31
    move-object v2, v0

    .line 32
    move-object v3, p0

    .line 33
    move-object v4, p3

    .line 34
    move-object v5, p1

    .line 35
    move-object v6, p2

    .line 36
    invoke-direct/range {v2 .. v7}, Lgnz;-><init>(Lgoe;Landroid/service/textclassifier/TextClassifierService$Callback;Landroid/view/textclassifier/TextClassificationSessionId;Ljava/lang/Object;I)V

    .line 37
    .line 38
    .line 39
    invoke-static {v0}, Ldwy;->h(Ljava/lang/Runnable;)V

    .line 40
    .line 41
    .line 42
    return-void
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

.method public final i(I)Z
    .locals 0

    .line 1
    const/4 p0, 0x5

    .line 2
    if-eq p1, p0, :cond_1

    .line 3
    .line 4
    const/4 p0, 0x6

    .line 5
    if-ne p1, p0, :cond_0

    .line 6
    .line 7
    goto :goto_0

    .line 8
    :cond_0
    const/4 p0, 0x0

    .line 9
    return p0

    .line 10
    :cond_1
    :goto_0
    const/4 p0, 0x1

    .line 11
    return p0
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

.method public final j()V
    .locals 5

    .line 1
    sget-object v0, Lgoe;->a:Llph;

    .line 2
    .line 3
    invoke-virtual {v0}, Llns;->f()Lloq;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Llpe;

    .line 8
    .line 9
    const-string v1, "onCreate"

    .line 10
    .line 11
    const/16 v2, 0x56

    .line 12
    .line 13
    const-string v3, "com/google/android/apps/miphone/aiai/textclassifier/connectors/impl/AiaiTextClassifierServiceConnectorImpl"

    .line 14
    .line 15
    const-string v4, "AiaiTextClassifierServiceConnectorImpl.java"

    .line 16
    .line 17
    invoke-interface {v0, v3, v1, v2, v4}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    check-cast v0, Llpe;

    .line 22
    .line 23
    const-string v1, "AiaiTextClassifierServiceConnector.onCreate()"

    .line 24
    .line 25
    invoke-interface {v0, v1}, Llpe;->s(Ljava/lang/String;)V

    .line 26
    .line 27
    .line 28
    iget-object v0, p0, Lgoe;->d:Lbko;

    .line 29
    .line 30
    invoke-interface {v0}, Lbko;->a()V

    .line 31
    .line 32
    .line 33
    invoke-virtual {p0}, Lgoe;->r()V

    .line 34
    .line 35
    .line 36
    return-void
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
.end method

.method public final k()V
    .locals 4

    .line 1
    sget-object p0, Lgoe;->a:Llph;

    .line 2
    .line 3
    invoke-virtual {p0}, Llns;->f()Lloq;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Llpe;

    .line 8
    .line 9
    const-string v0, "onDestroy"

    .line 10
    .line 11
    const/16 v1, 0x5f

    .line 12
    .line 13
    const-string v2, "com/google/android/apps/miphone/aiai/textclassifier/connectors/impl/AiaiTextClassifierServiceConnectorImpl"

    .line 14
    .line 15
    const-string v3, "AiaiTextClassifierServiceConnectorImpl.java"

    .line 16
    .line 17
    invoke-interface {p0, v2, v0, v1, v3}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 18
    .line 19
    .line 20
    move-result-object p0

    .line 21
    check-cast p0, Llpe;

    .line 22
    .line 23
    const-string v0, "AiaiTextClassifierServiceConnector.onDestroy()"

    .line 24
    .line 25
    invoke-interface {p0, v0}, Llpe;->s(Ljava/lang/String;)V

    .line 26
    .line 27
    .line 28
    return-void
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
.end method

.method public final l(Ljava/io/PrintWriter;)V
    .locals 7

    .line 1
    iget-object p0, p0, Lgoe;->o:Lnzn;

    .line 2
    .line 3
    iget-object v0, p0, Lnzn;->b:Ljava/lang/Object;

    .line 4
    .line 5
    invoke-interface {v0}, Lekz;->d()Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    check-cast v0, Leeb;

    .line 10
    .line 11
    iget-boolean v0, v0, Leeb;->a:Z

    .line 12
    .line 13
    xor-int/lit8 v0, v0, 0x1

    .line 14
    .line 15
    iget-object v1, p0, Lnzn;->a:Ljava/lang/Object;

    .line 16
    .line 17
    check-cast v1, Lggp;

    .line 18
    .line 19
    iget-object v1, v1, Lggp;->a:Ljava/lang/Object;

    .line 20
    .line 21
    new-instance v2, Llub;

    .line 22
    .line 23
    invoke-direct {v2}, Llub;-><init>()V

    .line 24
    .line 25
    .line 26
    :try_start_0
    new-instance v3, Ljava/io/StringWriter;

    .line 27
    .line 28
    invoke-direct {v3}, Ljava/io/StringWriter;-><init>()V

    .line 29
    .line 30
    .line 31
    invoke-virtual {v2, v3}, Llub;->c(Ljava/io/Closeable;)V

    .line 32
    .line 33
    .line 34
    new-instance v4, Ljava/io/PrintWriter;

    .line 35
    .line 36
    invoke-direct {v4, v3}, Ljava/io/PrintWriter;-><init>(Ljava/io/Writer;)V

    .line 37
    .line 38
    .line 39
    invoke-virtual {v2, v4}, Llub;->c(Ljava/io/Closeable;)V

    .line 40
    .line 41
    .line 42
    move-object v5, v1

    .line 43
    check-cast v5, Likf;

    .line 44
    .line 45
    iget-object v5, v5, Likf;->f:Lmaq;

    .line 46
    .line 47
    new-instance v6, Lijy;

    .line 48
    .line 49
    check-cast v1, Likf;

    .line 50
    .line 51
    invoke-direct {v6, v1, v4, v0}, Lijy;-><init>(Likf;Ljava/io/PrintWriter;Z)V

    .line 52
    .line 53
    .line 54
    invoke-interface {v5, v6}, Lmaq;->b(Ljava/util/concurrent/Callable;)Lman;

    .line 55
    .line 56
    .line 57
    move-result-object v1

    .line 58
    invoke-interface {v1}, Lman;->get()Ljava/lang/Object;

    .line 59
    .line 60
    .line 61
    invoke-virtual {v3}, Ljava/io/StringWriter;->toString()Ljava/lang/String;

    .line 62
    .line 63
    .line 64
    move-result-object v1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 65
    :try_start_1
    invoke-virtual {v2}, Llub;->close()V
    :try_end_1
    .catch Ljava/io/IOException; {:try_start_1 .. :try_end_1} :catch_0

    .line 66
    .line 67
    .line 68
    goto :goto_0

    .line 69
    :catchall_0
    move-exception v1

    .line 70
    :try_start_2
    invoke-virtual {v2, v1}, Llub;->a(Ljava/lang/Throwable;)Ljava/lang/RuntimeException;

    .line 71
    .line 72
    .line 73
    move-result-object v1

    .line 74
    throw v1
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 75
    :catchall_1
    move-exception v1

    .line 76
    :try_start_3
    invoke-virtual {v2}, Llub;->close()V

    .line 77
    .line 78
    .line 79
    throw v1
    :try_end_3
    .catch Ljava/io/IOException; {:try_start_3 .. :try_end_3} :catch_0

    .line 80
    :catch_0
    move-exception v1

    .line 81
    sget-object v2, Lilj;->a:Llph;

    .line 82
    .line 83
    invoke-virtual {v2}, Llns;->h()Lloq;

    .line 84
    .line 85
    .line 86
    move-result-object v2

    .line 87
    check-cast v2, Llpe;

    .line 88
    .line 89
    invoke-interface {v2, v1}, Llpe;->i(Ljava/lang/Throwable;)Lloq;

    .line 90
    .line 91
    .line 92
    move-result-object v1

    .line 93
    check-cast v1, Llpe;

    .line 94
    .line 95
    const-string v2, "getStatusReport"

    .line 96
    .line 97
    const/16 v3, 0x57f

    .line 98
    .line 99
    const-string v4, "com/google/android/libraries/micore/superpacks/Superpacks"

    .line 100
    .line 101
    const-string v5, "Superpacks.java"

    .line 102
    .line 103
    invoke-interface {v1, v4, v2, v3, v5}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 104
    .line 105
    .line 106
    move-result-object v1

    .line 107
    check-cast v1, Llpe;

    .line 108
    .line 109
    const-string v2, "%s"

    .line 110
    .line 111
    const-string v3, "IOException triggered when printing the status report."

    .line 112
    .line 113
    invoke-interface {v1, v2, v3}, Llpe;->v(Ljava/lang/String;Ljava/lang/Object;)V

    .line 114
    .line 115
    .line 116
    move-object v1, v3

    .line 117
    :goto_0
    invoke-virtual {p1, v1}, Ljava/io/PrintWriter;->print(Ljava/lang/String;)V

    .line 118
    .line 119
    .line 120
    invoke-virtual {p1}, Ljava/io/PrintWriter;->println()V

    .line 121
    .line 122
    .line 123
    iget-object p0, p0, Lnzn;->c:Ljava/lang/Object;

    .line 124
    .line 125
    invoke-interface {p0, p1, v0}, Lege;->c(Ljava/io/PrintWriter;Z)V

    .line 126
    .line 127
    .line 128
    return-void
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

.method public final m(Landroid/view/textclassifier/TextClassificationContext;Landroid/view/textclassifier/TextClassificationSessionId;)V
    .locals 8

    .line 1
    sget-object v0, Lgoe;->a:Llph;

    .line 2
    .line 3
    invoke-virtual {v0}, Llpf;->l()Lloq;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    const-string v1, "onCreateTextClassificationSession"

    .line 8
    .line 9
    const/16 v2, 0x125

    .line 10
    .line 11
    const-string v3, "com/google/android/apps/miphone/aiai/textclassifier/connectors/impl/AiaiTextClassifierServiceConnectorImpl"

    .line 12
    .line 13
    const-string v4, "AiaiTextClassifierServiceConnectorImpl.java"

    .line 14
    .line 15
    invoke-interface {v0, v3, v1, v2, v4}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    check-cast v0, Llpe;

    .line 20
    .line 21
    const-string v1, "onCreateTextClassificationSession = %s"

    .line 22
    .line 23
    invoke-interface {v0, v1, p2}, Llpe;->v(Ljava/lang/String;Ljava/lang/Object;)V

    .line 24
    .line 25
    .line 26
    new-instance v0, Lgny;

    .line 27
    .line 28
    const/4 v6, 0x2

    .line 29
    const/4 v7, 0x0

    .line 30
    move-object v2, v0

    .line 31
    move-object v3, p0

    .line 32
    move-object v4, p2

    .line 33
    move-object v5, p1

    .line 34
    invoke-direct/range {v2 .. v7}, Lgny;-><init>(Lgoe;Landroid/view/textclassifier/TextClassificationSessionId;Ljava/lang/Object;I[B)V

    .line 35
    .line 36
    .line 37
    invoke-static {v0}, Ldwy;->h(Ljava/lang/Runnable;)V

    .line 38
    .line 39
    .line 40
    return-void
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

.method public final n(Landroid/view/textclassifier/TextClassificationSessionId;)V
    .locals 5

    .line 1
    sget-object v0, Lgoe;->a:Llph;

    .line 2
    .line 3
    invoke-virtual {v0}, Llpf;->l()Lloq;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    const-string v1, "onDestroyTextClassificationSession"

    .line 8
    .line 9
    const/16 v2, 0x138

    .line 10
    .line 11
    const-string v3, "com/google/android/apps/miphone/aiai/textclassifier/connectors/impl/AiaiTextClassifierServiceConnectorImpl"

    .line 12
    .line 13
    const-string v4, "AiaiTextClassifierServiceConnectorImpl.java"

    .line 14
    .line 15
    invoke-interface {v0, v3, v1, v2, v4}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    check-cast v0, Llpe;

    .line 20
    .line 21
    const-string v1, "onDestroyTextClassificationSession = %s"

    .line 22
    .line 23
    invoke-interface {v0, v1, p1}, Llpe;->v(Ljava/lang/String;Ljava/lang/Object;)V

    .line 24
    .line 25
    .line 26
    new-instance v0, Lgod;

    .line 27
    .line 28
    const/4 v1, 0x0

    .line 29
    invoke-direct {v0, p0, p1, v1}, Lgod;-><init>(Lgoe;Landroid/view/textclassifier/TextClassificationSessionId;I)V

    .line 30
    .line 31
    .line 32
    invoke-static {v0}, Ldwy;->h(Ljava/lang/Runnable;)V

    .line 33
    .line 34
    .line 35
    return-void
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
.end method

.method public final o(Landroid/view/textclassifier/TextClassificationSessionId;Landroid/view/textclassifier/SelectionEvent;)V
    .locals 8

    .line 1
    sget-object v0, Lgoe;->a:Llph;

    .line 2
    .line 3
    invoke-virtual {v0}, Llpf;->l()Lloq;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    const-string v1, "onSelectionEvent"

    .line 8
    .line 9
    const/16 v2, 0xc9

    .line 10
    .line 11
    const-string v3, "com/google/android/apps/miphone/aiai/textclassifier/connectors/impl/AiaiTextClassifierServiceConnectorImpl"

    .line 12
    .line 13
    const-string v4, "AiaiTextClassifierServiceConnectorImpl.java"

    .line 14
    .line 15
    invoke-interface {v0, v3, v1, v2, v4}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    check-cast v0, Llpe;

    .line 20
    .line 21
    const-string v1, "onSelectionEvent = %s"

    .line 22
    .line 23
    invoke-interface {v0, v1, p2}, Llpe;->v(Ljava/lang/String;Ljava/lang/Object;)V

    .line 24
    .line 25
    .line 26
    new-instance v0, Lgny;

    .line 27
    .line 28
    const/4 v6, 0x0

    .line 29
    const/4 v7, 0x0

    .line 30
    move-object v2, v0

    .line 31
    move-object v3, p0

    .line 32
    move-object v4, p1

    .line 33
    move-object v5, p2

    .line 34
    invoke-direct/range {v2 .. v7}, Lgny;-><init>(Lgoe;Landroid/view/textclassifier/TextClassificationSessionId;Ljava/lang/Object;I[B)V

    .line 35
    .line 36
    .line 37
    invoke-static {v0}, Ldwy;->h(Ljava/lang/Runnable;)V

    .line 38
    .line 39
    .line 40
    return-void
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

.method public final p(Landroid/view/textclassifier/TextClassificationSessionId;Ljava/lang/Object;)V
    .locals 5

    .line 1
    sget-object v0, Lgoe;->a:Llph;

    .line 2
    .line 3
    invoke-virtual {v0}, Llpf;->l()Lloq;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    const-string v1, "onTextClassifierEvent"

    .line 8
    .line 9
    const/16 v2, 0x117

    .line 10
    .line 11
    const-string v3, "com/google/android/apps/miphone/aiai/textclassifier/connectors/impl/AiaiTextClassifierServiceConnectorImpl"

    .line 12
    .line 13
    const-string v4, "AiaiTextClassifierServiceConnectorImpl.java"

    .line 14
    .line 15
    invoke-interface {v0, v3, v1, v2, v4}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    check-cast v0, Llpe;

    .line 20
    .line 21
    const-string v1, "onTextClassifierEvent = %s for session = %s"

    .line 22
    .line 23
    invoke-interface {v0, v1, p2, p1}, Llpe;->G(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 24
    .line 25
    .line 26
    new-instance v0, Lgny;

    .line 27
    .line 28
    const/4 v1, 0x3

    .line 29
    invoke-direct {v0, p0, p1, p2, v1}, Lgny;-><init>(Lgoe;Landroid/view/textclassifier/TextClassificationSessionId;Ljava/lang/Object;I)V

    .line 30
    .line 31
    .line 32
    invoke-static {v0}, Ldwy;->h(Ljava/lang/Runnable;)V

    .line 33
    .line 34
    .line 35
    return-void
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

.method public final q(Landroid/service/textclassifier/TextClassifierService$Callback;Ljava/util/concurrent/Callable;Ljava/lang/String;)V
    .locals 6

    .line 1
    const/4 v0, 0x1

    .line 2
    :try_start_0
    invoke-interface {p2}, Ljava/util/concurrent/Callable;->call()Ljava/lang/Object;

    .line 3
    .line 4
    .line 5
    move-result-object p2

    .line 6
    invoke-interface {p1, p2}, Landroid/service/textclassifier/TextClassifierService$Callback;->onSuccess(Ljava/lang/Object;)V

    .line 7
    .line 8
    .line 9
    const-string p2, "AiaiTextClassifier."

    .line 10
    .line 11
    const-string v1, ".Succeeded"

    .line 12
    .line 13
    invoke-static {p3, p2, v1}, La;->am(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object p2

    .line 17
    iget-object v1, p0, Lgoe;->n:Ljava/util/concurrent/Executor;

    .line 18
    .line 19
    new-instance v2, Lgod;

    .line 20
    .line 21
    invoke-direct {v2, p0, p2, v0}, Lgod;-><init>(Lgoe;Ljava/lang/String;I)V

    .line 22
    .line 23
    .line 24
    invoke-interface {v1, v2}, Ljava/util/concurrent/Executor;->execute(Ljava/lang/Runnable;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 25
    .line 26
    .line 27
    return-void

    .line 28
    :catchall_0
    move-exception p2

    .line 29
    sget-object v1, Lgoe;->a:Llph;

    .line 30
    .line 31
    invoke-virtual {v1}, Llns;->g()Lloq;

    .line 32
    .line 33
    .line 34
    move-result-object v1

    .line 35
    check-cast v1, Llpe;

    .line 36
    .line 37
    invoke-interface {v1, p2}, Llpe;->i(Ljava/lang/Throwable;)Lloq;

    .line 38
    .line 39
    .line 40
    move-result-object v1

    .line 41
    check-cast v1, Llpe;

    .line 42
    .line 43
    const-string v2, "invokeCallback"

    .line 44
    .line 45
    const/16 v3, 0x17c

    .line 46
    .line 47
    const-string v4, "com/google/android/apps/miphone/aiai/textclassifier/connectors/impl/AiaiTextClassifierServiceConnectorImpl"

    .line 48
    .line 49
    const-string v5, "AiaiTextClassifierServiceConnectorImpl.java"

    .line 50
    .line 51
    invoke-interface {v1, v4, v2, v3, v5}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 52
    .line 53
    .line 54
    move-result-object v1

    .line 55
    check-cast v1, Llpe;

    .line 56
    .line 57
    const-string v2, "%s caught exception."

    .line 58
    .line 59
    invoke-interface {v1, v2, p3}, Llpe;->v(Ljava/lang/String;Ljava/lang/Object;)V

    .line 60
    .line 61
    .line 62
    invoke-virtual {p2}, Ljava/lang/Throwable;->toString()Ljava/lang/String;

    .line 63
    .line 64
    .line 65
    move-result-object v1

    .line 66
    invoke-interface {p1, v1}, Landroid/service/textclassifier/TextClassifierService$Callback;->onFailure(Ljava/lang/CharSequence;)V

    .line 67
    .line 68
    .line 69
    iget-object p1, p0, Lgoe;->n:Ljava/util/concurrent/Executor;

    .line 70
    .line 71
    new-instance v1, Lgny;

    .line 72
    .line 73
    invoke-direct {v1, p0, p3, p2, v0}, Lgny;-><init>(Lgoe;Ljava/lang/String;Ljava/lang/Throwable;I)V

    .line 74
    .line 75
    .line 76
    invoke-interface {p1, v1}, Ljava/util/concurrent/Executor;->execute(Ljava/lang/Runnable;)V

    .line 77
    .line 78
    .line 79
    return-void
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

.method public final r()V
    .locals 1

    .line 1
    iget-object v0, p0, Lgoe;->m:Lj$/util/Optional;

    .line 2
    .line 3
    invoke-virtual {v0}, Lj$/util/Optional;->isPresent()Z

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, Lgoe;->m:Lj$/util/Optional;

    .line 7
    .line 8
    invoke-virtual {p0}, Lj$/util/Optional;->get()Ljava/lang/Object;

    .line 9
    .line 10
    .line 11
    move-result-object p0

    .line 12
    sget-object v0, Lehc;->i:Lehc;

    .line 13
    .line 14
    invoke-interface {p0, v0}, Lehd;->b(Lehc;)V

    .line 15
    .line 16
    .line 17
    return-void
    .line 18
.end method
