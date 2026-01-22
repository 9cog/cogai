.class public final synthetic Lgoc;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Ljava/util/concurrent/Callable;


# instance fields
.field public final synthetic a:Lgoe;

.field public final synthetic b:Ljava/lang/Object;

.field private final synthetic c:I


# direct methods
.method public synthetic constructor <init>(Lgoe;Ljava/lang/Object;I)V
    .locals 0

    .line 1
    iput p3, p0, Lgoc;->c:I

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    iput-object p1, p0, Lgoc;->a:Lgoe;

    .line 7
    .line 8
    iput-object p2, p0, Lgoc;->b:Ljava/lang/Object;

    .line 9
    .line 10
    return-void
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


# virtual methods
.method public final call()Ljava/lang/Object;
    .locals 8

    .line 1
    iget v0, p0, Lgoc;->c:I

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-eqz v0, :cond_2

    .line 5
    .line 6
    const/4 v2, 0x1

    .line 7
    if-eq v0, v2, :cond_0

    .line 8
    .line 9
    iget-object v0, p0, Lgoc;->a:Lgoe;

    .line 10
    .line 11
    iget-object p0, p0, Lgoc;->b:Ljava/lang/Object;

    .line 12
    .line 13
    iget-object v0, v0, Lgoe;->b:Lbpq;

    .line 14
    .line 15
    check-cast p0, Lbpr;

    .line 16
    .line 17
    invoke-interface {v0, p0, v1}, Lbpq;->c(Lbpr;Z)Lbpt;

    .line 18
    .line 19
    .line 20
    move-result-object p0

    .line 21
    return-object p0

    .line 22
    :cond_0
    iget-object v0, p0, Lgoc;->b:Ljava/lang/Object;

    .line 23
    .line 24
    iget-object p0, p0, Lgoc;->a:Lgoe;

    .line 25
    .line 26
    iget-object p0, p0, Lgoe;->b:Lbpq;

    .line 27
    .line 28
    check-cast v0, Lbpc;

    .line 29
    .line 30
    invoke-interface {p0, v0, v1}, Lbpq;->a(Lbpc;Z)Lbpe;

    .line 31
    .line 32
    .line 33
    move-result-object p0

    .line 34
    iget-object v0, p0, Lbpe;->a:Llgq;

    .line 35
    .line 36
    if-eqz v0, :cond_1

    .line 37
    .line 38
    :goto_0
    move-object v2, v0

    .line 39
    check-cast v2, Llmc;

    .line 40
    .line 41
    iget v2, v2, Llmc;->c:I

    .line 42
    .line 43
    if-ge v1, v2, :cond_1

    .line 44
    .line 45
    invoke-interface {v0, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 46
    .line 47
    .line 48
    move-result-object v2

    .line 49
    check-cast v2, Lbpb;

    .line 50
    .line 51
    sget-object v3, Lgoe;->a:Llph;

    .line 52
    .line 53
    invoke-virtual {v3}, Llpf;->l()Lloq;

    .line 54
    .line 55
    .line 56
    move-result-object v3

    .line 57
    const-string v4, "suggestConversationActions"

    .line 58
    .line 59
    const/16 v5, 0xf8

    .line 60
    .line 61
    const-string v6, "com/google/android/apps/miphone/aiai/textclassifier/connectors/impl/AiaiTextClassifierServiceConnectorImpl"

    .line 62
    .line 63
    const-string v7, "AiaiTextClassifierServiceConnectorImpl.java"

    .line 64
    .line 65
    invoke-interface {v3, v6, v4, v5, v7}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 66
    .line 67
    .line 68
    move-result-object v3

    .line 69
    check-cast v3, Llpe;

    .line 70
    .line 71
    iget-object v4, v2, Lbpb;->a:Ljava/lang/String;

    .line 72
    .line 73
    iget-object v2, v2, Lbpb;->b:Ljava/lang/CharSequence;

    .line 74
    .line 75
    const-string v5, "AiaiTextClassifierServiceConnector.onSuggestConversationActions %s %s"

    .line 76
    .line 77
    invoke-interface {v3, v5, v4, v2}, Llpe;->G(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 78
    .line 79
    .line 80
    add-int/lit8 v1, v1, 0x1

    .line 81
    .line 82
    goto :goto_0

    .line 83
    :cond_1
    return-object p0

    .line 84
    :cond_2
    iget-object v0, p0, Lgoc;->a:Lgoe;

    .line 85
    .line 86
    iget-object p0, p0, Lgoc;->b:Ljava/lang/Object;

    .line 87
    .line 88
    iget-object v0, v0, Lgoe;->b:Lbpq;

    .line 89
    .line 90
    check-cast p0, Lbpx;

    .line 91
    .line 92
    invoke-interface {v0, p0, v1}, Lbpq;->d(Lbpx;Z)Lbpy;

    .line 93
    .line 94
    .line 95
    move-result-object p0

    .line 96
    return-object p0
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
