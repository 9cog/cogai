.class public final synthetic Ldgo;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Llzc;


# instance fields
.field public final synthetic a:Ldgw;

.field public final synthetic b:Ljava/util/Set;


# direct methods
.method public synthetic constructor <init>(Ldgw;Ljava/util/Set;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Ldgo;->a:Ldgw;

    .line 5
    .line 6
    iput-object p2, p0, Ldgo;->b:Ljava/util/Set;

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
.method public final a(Ljava/lang/Object;)Lman;
    .locals 9

    .line 1
    check-cast p1, Ljava/lang/Void;

    .line 2
    .line 3
    iget-object p1, p0, Ldgo;->b:Ljava/util/Set;

    .line 4
    .line 5
    new-instance v0, Ljava/util/ArrayList;

    .line 6
    .line 7
    invoke-interface {p1}, Ljava/util/Set;->size()I

    .line 8
    .line 9
    .line 10
    move-result v1

    .line 11
    invoke-direct {v0, v1}, Ljava/util/ArrayList;-><init>(I)V

    .line 12
    .line 13
    .line 14
    invoke-interface {p1}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 15
    .line 16
    .line 17
    move-result-object v1

    .line 18
    :goto_0
    iget-object v2, p0, Ldgo;->a:Ldgw;

    .line 19
    .line 20
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 21
    .line 22
    .line 23
    move-result v3

    .line 24
    if-eqz v3, :cond_0

    .line 25
    .line 26
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 27
    .line 28
    .line 29
    move-result-object v3

    .line 30
    check-cast v3, Ljava/util/Locale;

    .line 31
    .line 32
    invoke-static {}, Ldgh;->a()Ldgg;

    .line 33
    .line 34
    .line 35
    move-result-object v4

    .line 36
    invoke-virtual {v4, v3}, Ldgg;->c(Ljava/util/Locale;)V

    .line 37
    .line 38
    .line 39
    iget-object v5, v2, Ldgw;->c:Landroid/content/Context;

    .line 40
    .line 41
    invoke-virtual {v5}, Landroid/content/Context;->getCacheDir()Ljava/io/File;

    .line 42
    .line 43
    .line 44
    move-result-object v5

    .line 45
    sget-object v6, Ljava/io/File;->separator:Ljava/lang/String;

    .line 46
    .line 47
    const-string v7, "prewarm"

    .line 48
    .line 49
    invoke-virtual {v3}, Ljava/util/Locale;->toLanguageTag()Ljava/lang/String;

    .line 50
    .line 51
    .line 52
    move-result-object v8

    .line 53
    filled-new-array {v5, v6, v7, v8}, [Ljava/lang/Object;

    .line 54
    .line 55
    .line 56
    move-result-object v5

    .line 57
    const-string v6, "%s%s%s_%s.mp3"

    .line 58
    .line 59
    invoke-static {v6, v5}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 60
    .line 61
    .line 62
    move-result-object v5

    .line 63
    invoke-virtual {v4, v5}, Ldgg;->d(Ljava/lang/String;)V

    .line 64
    .line 65
    .line 66
    const-string v5, "1"

    .line 67
    .line 68
    invoke-virtual {v4, v5}, Ldgg;->e(Ljava/lang/String;)V

    .line 69
    .line 70
    .line 71
    sget-object v5, Ldgm;->l:Ldgm;

    .line 72
    .line 73
    invoke-virtual {v4, v5}, Ldgg;->f(Ldgm;)V

    .line 74
    .line 75
    .line 76
    invoke-virtual {v4}, Ldgg;->a()Ldgh;

    .line 77
    .line 78
    .line 79
    move-result-object v4

    .line 80
    iget-object v5, v2, Ldgw;->d:Ldgk;

    .line 81
    .line 82
    invoke-interface {v5, v4}, Ldgk;->d(Ldgh;)Lman;

    .line 83
    .line 84
    .line 85
    move-result-object v4

    .line 86
    new-instance v5, Ldgu;

    .line 87
    .line 88
    invoke-direct {v5, v3}, Ldgu;-><init>(Ljava/util/Locale;)V

    .line 89
    .line 90
    .line 91
    iget-object v2, v2, Ldgw;->b:Lmaq;

    .line 92
    .line 93
    invoke-static {v4, v5, v2}, Lmgb;->Q(Lman;Lmaa;Ljava/util/concurrent/Executor;)V

    .line 94
    .line 95
    .line 96
    invoke-interface {v0, v4}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 97
    .line 98
    .line 99
    goto :goto_0

    .line 100
    :cond_0
    new-instance p0, Llze;

    .line 101
    .line 102
    invoke-static {v0}, Llgq;->i(Ljava/lang/Iterable;)Llgq;

    .line 103
    .line 104
    .line 105
    move-result-object v0

    .line 106
    const/4 v1, 0x0

    .line 107
    invoke-direct {p0, v0, v1}, Llze;-><init>(Llgh;Z)V

    .line 108
    .line 109
    .line 110
    invoke-static {p0}, Lmaf;->q(Lman;)Lmaf;

    .line 111
    .line 112
    .line 113
    move-result-object p0

    .line 114
    new-instance v0, Ldgp;

    .line 115
    .line 116
    invoke-direct {v0, v2, p1}, Ldgp;-><init>(Ldgw;Ljava/util/Set;)V

    .line 117
    .line 118
    .line 119
    iget-object p1, v2, Ldgw;->b:Lmaq;

    .line 120
    .line 121
    invoke-static {p0, v0, p1}, Llys;->g(Lman;Lkza;Ljava/util/concurrent/Executor;)Lman;

    .line 122
    .line 123
    .line 124
    move-result-object p0

    .line 125
    return-object p0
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
